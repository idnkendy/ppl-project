VALID_FIELDS = {
    "student.gpa": float,
    "student.conduct": str
}

VALID_ACTIONS = {

    "approve",
    "review",
    "reject",

    "sendEmail",
    "saveDatabase",
    "notifyStudent"
}


class SemanticError(Exception):
    pass


class SemanticAnalyzer:

    def analyze(
        self,
        node
    ):

        if node.__class__.__name__ == "RuleNode":

            self.analyze_rule(node)

        elif node.__class__.__name__ == "WorkflowNode":

            self.analyze_workflow(node)


    def analyze_rule(
        self,
        rule
    ):

        self.analyze_condition(
            rule.condition
        )

        self.analyze_action(
            rule.then_action
        )

        if rule.else_action:

            self.analyze_action(
                rule.else_action
            )


    def analyze_workflow(
        self,
        workflow
    ):

        for step in workflow.steps:

            if (
                step.__class__.__name__
                == "CheckStepNode"
            ):

                self.analyze_condition(
                    step.condition
                )

            elif (
                step.__class__.__name__
                == "ActionStepNode"
            ):

                self.analyze_action(
                    step.action
                )

            elif (
                step.__class__.__name__
                == "SetVariableNode"
            ):

                pass

            elif (
                step.__class__.__name__
                == "IfNode"
            ):

                self.analyze_condition(
                    step.condition
                )

                for s in step.then_steps:

                    if (
                        s.__class__.__name__
                        == "ActionStepNode"
                    ):

                        self.analyze_action(
                            s.action
                        )

                for s in step.else_steps:

                    if (
                        s.__class__.__name__
                        == "ActionStepNode"
                    ):

                        self.analyze_action(
                            s.action
                        )


    def analyze_condition(
        self,
        condition
    ):

        for expr in condition.expressions:

            self.analyze_expression(expr)


    def analyze_expression(
        self,
        expr
    ):

        if expr.field not in VALID_FIELDS:

            raise SemanticError(
                f"Unknown field: {expr.field}"
            )

        expected_type = VALID_FIELDS[
            expr.field
        ]

        if not isinstance(
            expr.value,
            expected_type
        ):

            raise SemanticError(
                f"Type mismatch for {expr.field}"
            )


    def analyze_action(
        self,
        action
    ):

        if action.name not in VALID_ACTIONS:

            raise SemanticError(
                f"Unknown action: {action.name}"
            )