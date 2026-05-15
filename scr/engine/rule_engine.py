from scr.engine.functions import (
    FUNCTION_REGISTRY
)


class RuleEngine:

    def execute_rule(
        self,
        rule,
        data
    ):

        result = self.evaluate_condition(
            rule.condition,
            data
        )

        if result:

            self.execute_action(
                rule.then_action
            )

        elif rule.else_action:

            self.execute_action(
                rule.else_action
            )


    def evaluate_condition(
        self,
        condition,
        data
    ):

        results = []

        for expr in condition.expressions:

            result = (
                self.evaluate_expression(
                    expr,
                    data
                )
            )

            results.append(result)

        final_result = results[0]

        for i, op in enumerate(
            condition.operators
        ):

            if op == "AND":

                final_result = (
                    final_result
                    and results[i + 1]
                )

            elif op == "OR":

                final_result = (
                    final_result
                    or results[i + 1]
                )

        return final_result


    def evaluate_expression(
        self,
        expr,
        data
    ):

        value = self.resolve_field(
            expr.field,
            data
        )

        operator = expr.operator

        compare = expr.value

        if operator == ">":

            return value > compare

        elif operator == "<":

            return value < compare

        elif operator == ">=":

            return value >= compare

        elif operator == "<=":

            return value <= compare

        elif operator == "==":

            return value == compare

        elif operator == "!=":

            return value != compare

        return False


    def resolve_field(
        self,
        field,
        data
    ):

        parts = field.split('.')

        current = data

        for p in parts:

            current = current[p]

        return current


    def execute_action(
        self,
        action,
        workflow_name=None,
        context=None
    ):

        print(
            f"Executing action: {action.name}"
        )

        func = FUNCTION_REGISTRY.get(
            action.name
        )

        if func:

            # DATABASE ACTION
            if action.name == "saveDatabase":

                func(
                    workflow_name,
                    context
                )

            else:

                func()

        else:

            print(
                f"No runtime function for {action.name}"
            )