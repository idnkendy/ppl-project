import json
import io
import sys
import os

from flask import (
    Flask,
    render_template,
    request,
    jsonify
)

from antlr4 import *

# =========================================
# ROOT PATH
# =========================================

ROOT_PATH = os.path.abspath(
    os.path.join(
        os.path.dirname(__file__),
        "../.."
    )
)

sys.path.append(ROOT_PATH)

# =========================================
# IMPORT GENERATED FILES
# =========================================

from generated.FlowScriptLexer import (
    FlowScriptLexer
)

from generated.FlowScriptParser import (
    FlowScriptParser
)

# =========================================
# IMPORT PROJECT MODULES
# =========================================

from scr.visitor.ast_builder import (
    ASTBuilder
)

from scr.semantic.analyzer import (
    SemanticAnalyzer
)

from scr.engine.rule_engine import (
    RuleEngine
)

from scr.engine.workflow_engine import (
    WorkflowEngine
)

from scr.database.db import (
    DatabaseManager
)

# =========================================
# FLASK APP
# =========================================

app = Flask(__name__)

db = DatabaseManager()

# =========================================
# WORKFLOW TEMPLATES
# =========================================

WORKFLOW_TEMPLATES = {

    "Scholarship": {

        "script": """
WORKFLOW ScholarshipFlow

START

SET level = "HIGH"

IF student.gpa >= 8.5
AND student.conduct == "GOOD"

THEN

    approve()

    sendEmail()

ELSE

    reject()

ENDIF

saveDatabase()

notifyStudent()

END
""",

        "json": {
            "student": {
                "gpa": 8.7,
                "conduct": "GOOD"
            }
        }
    },

    "Loan Approval": {

        "script": """
WORKFLOW LoanApproval

START

IF customer.creditScore >= 700
AND customer.income >= 5000

THEN

    approve()

ELSE

    review()

ENDIF

saveDatabase()

END
""",

        "json": {
            "customer": {
                "creditScore": 720,
                "income": 6000
            }
        }
    },

    "Insurance Claim": {

        "script": """
WORKFLOW InsuranceClaim

START

IF claim.amount <= 10000
AND claim.documents == "COMPLETE"

THEN

    approve()

ELSE

    investigate()

ENDIF

saveDatabase()

END
""",

        "json": {
            "claim": {
                "amount": 8000,
                "documents": "COMPLETE"
            }
        }
    }
}

# =========================================
# WORKFLOW EXECUTION
# =========================================

def run_workflow(
    script,
    json_input
):

    input_stream = InputStream(
        script
    )

    lexer = FlowScriptLexer(
        input_stream
    )

    stream = CommonTokenStream(
        lexer
    )

    parser = FlowScriptParser(
        stream
    )

    tree = parser.program()

    builder = ASTBuilder()

    ast = builder.visit(
        tree.statement(0)
    )

    analyzer = SemanticAnalyzer()

    analyzer.analyze(ast)

    data = json.loads(
        json_input
    )

    rule_engine = RuleEngine()

    workflow_engine = WorkflowEngine(
        rule_engine
    )

    # CAPTURE PRINT OUTPUT

    old_stdout = sys.stdout

    sys.stdout = mystdout = io.StringIO()

    try:

        workflow_engine.execute_workflow(
            ast,
            data
        )

        output = mystdout.getvalue()

        status = "SUCCESS"

    except Exception as e:

        output = str(e)

        status = "FAILED"

    finally:

        sys.stdout = old_stdout

    # SAVE DATABASE LOG

    db.save_workflow_log(

        ast.name,

        status,

        workflow_engine.context
    )

    return {

        "success": True,

        "output": output,

        "context": workflow_engine.context
    }

# =========================================
# DASHBOARD
# =========================================

@app.route(
    "/",
    methods=["GET", "POST"]
)
def index():

    selected_template = "Scholarship"

    script = WORKFLOW_TEMPLATES[
        selected_template
    ]["script"]

    json_input = json.dumps(

        WORKFLOW_TEMPLATES[
            selected_template
        ]["json"],

        indent=2
    )

    output = ""

    context = {}

    # =====================================
    # HANDLE EXECUTION
    # =====================================

    if request.method == "POST":

        script = request.form["script"]

        json_input = request.form["json"]

        try:

            result = run_workflow(
                script,
                json_input
            )

            output = result["output"]

            context = result["context"]

        except Exception as e:

            output = str(e)

    # =====================================
    # DATABASE METRICS
    # =====================================

    logs = db.get_logs()

    total_workflows = (
        db.get_total_workflows()
    )

    total_executions = (
        db.get_total_executions()
    )

    failed_runs = (
        db.get_failed_runs()
    )

    success_rate = (
        db.get_success_rate()
    )

    # =====================================
    # RENDER PAGE
    # =====================================

    return render_template(

        "dashboard.html",

        script=script,

        json_input=json_input,

        output=output,

        context=context,

        logs=logs,

        total_workflows=total_workflows,

        total_executions=total_executions,

        failed_runs=failed_runs,

        success_rate=success_rate
    )

# =========================================
# REST API
# =========================================

@app.route(
    "/run-workflow",
    methods=["POST"]
)
def api_run_workflow():

    try:

        body = request.json

        script = body["script"]

        data = body["data"]

        result = run_workflow(

            script,

            json.dumps(data)
        )

        return jsonify(result)

    except Exception as e:

        return jsonify({

            "success": False,

            "error": str(e)
        })

# =========================================
# GET LOGS API
# =========================================

@app.route(
    "/logs",
    methods=["GET"]
)
def get_logs():

    logs = db.get_logs()

    results = []

    for row in logs:

        results.append({

            "id": row[0],

            "workflow_name": row[1],

            "status": row[2],

            "context": row[3],

            "created_at": row[4]
        })

    return jsonify(results)

# =========================================
# RUN APP
# =========================================

if __name__ == "__main__":

    app.run(
        debug=True
    )