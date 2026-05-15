class RuleNode:

    def __init__(
        self,
        name,
        condition,
        then_action,
        else_action
    ):

        self.name = name
        self.condition = condition
        self.then_action = then_action
        self.else_action = else_action


class ConditionNode:

    def __init__(
        self,
        expressions,
        operators
    ):

        self.expressions = expressions
        self.operators = operators


class ExpressionNode:

    def __init__(
        self,
        field,
        operator,
        value
    ):

        self.field = field
        self.operator = operator
        self.value = value


class ActionNode:

    def __init__(
        self,
        name
    ):

        self.name = name


class WorkflowNode:

    def __init__(
        self,
        name,
        steps
    ):

        self.name = name
        self.steps = steps


class CheckStepNode:

    def __init__(
        self,
        condition
    ):

        self.condition = condition


class ActionStepNode:

    def __init__(
        self,
        action
    ):

        self.action = action


class SetVariableNode:

    def __init__(
        self,
        name,
        value
    ):

        self.name = name
        self.value = value


class IfNode:

    def __init__(
        self,
        condition,
        then_steps,
        else_steps
    ):

        self.condition = condition
        self.then_steps = then_steps
        self.else_steps = else_steps