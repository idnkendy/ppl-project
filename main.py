import json

from antlr4 import *

from generated.FlowScriptLexer import (
    FlowScriptLexer
)

from generated.FlowScriptParser import (
    FlowScriptParser
)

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


def main():

    with open(
        "resources/sample.flow",
        "r"
    ) as f:

        script = f.read()

    input_stream = InputStream(script)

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

    print(
        "Semantic analysis passed."
    )

    with open(
        "scr/data/student.json",
        "r"
    ) as f:

        data = json.load(f)

    rule_engine = RuleEngine()

    workflow_engine = WorkflowEngine(
        rule_engine
    )

    workflow_engine.execute_workflow(
        ast,
        data
    )


if __name__ == "__main__":
    main()