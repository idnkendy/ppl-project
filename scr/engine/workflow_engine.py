class WorkflowEngine:

    def __init__(
        self,
        rule_engine
    ):

        self.rule_engine = rule_engine

        self.context = {}


    def execute_workflow(
        self,
        workflow,
        data
    ):

        print(
            f"Running workflow: {workflow.name}"
        )

        self.execute_steps(
            workflow.steps,
            data,
            workflow.name
        )

        print(
            "Workflow completed."
        )

        print(
            "Context:",
            self.context
        )


    def execute_steps(
        self,
        steps,
        data,
        workflow_name
    ):

        for step in steps:

            # CHECK
            if (
                step.__class__.__name__
                == "CheckStepNode"
            ):

                result = (
                    self.rule_engine
                    .evaluate_condition(
                        step.condition,
                        data
                    )
                )

                print(
                    f"CHECK result: {result}"
                )

                if not result:

                    print(
                        "Workflow stopped."
                    )

                    return


            # ACTION
            elif (
                step.__class__.__name__
                == "ActionStepNode"
            ):

                self.rule_engine.execute_action(
                    step.action,
                    workflow_name,
                    self.context
                )


            # SET
            elif (
                step.__class__.__name__
                == "SetVariableNode"
            ):

                self.context[
                    step.name
                ] = step.value

                print(
                    f"SET {step.name} = {step.value}"
                )


            # IF
            elif (
                step.__class__.__name__
                == "IfNode"
            ):

                result = (
                    self.rule_engine
                    .evaluate_condition(
                        step.condition,
                        data
                    )
                )

                print(
                    f"IF result: {result}"
                )

                if result:

                    self.execute_steps(
                        step.then_steps,
                        data,
                        workflow_name
                    )

                else:

                    self.execute_steps(
                        step.else_steps,
                        data,
                        workflow_name
                    )