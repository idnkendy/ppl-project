from generated.FlowScriptVisitor import FlowScriptVisitor

from scr.ast.nodes import (
    RuleNode,
    ConditionNode,
    ExpressionNode,
    ActionNode,
    WorkflowNode,
    CheckStepNode,
    ActionStepNode,
    SetVariableNode,
    IfNode
)


class ASTBuilder(FlowScriptVisitor):

    def visitRuleStatement(
        self,
        ctx
    ):

        name = ctx.ID().getText()

        condition = self.visit(
            ctx.condition()
        )

        then_action = self.visit(
            ctx.action(0)
        )

        else_action = None

        if ctx.ELSE():

            else_action = self.visit(
                ctx.action(1)
            )

        return RuleNode(
            name,
            condition,
            then_action,
            else_action
        )


    def visitWorkflowStatement(
        self,
        ctx
    ):

        name = ctx.ID().getText()

        steps = []

        for step in ctx.workflowBody().workflowStep():

            steps.append(
                self.visit(step)
            )

        return WorkflowNode(
            name,
            steps
        )


    def visitCheckStatement(
        self,
        ctx
    ):

        condition = self.visit(
            ctx.condition()
        )

        return CheckStepNode(
            condition
        )


    def visitActionStatement(
        self,
        ctx
    ):

        action = self.visit(
            ctx.action()
        )

        return ActionStepNode(
            action
        )


    def visitSetStatement(
        self,
        ctx
    ):

        name = ctx.ID().getText()

        value_text = (
            ctx.value().getText()
        )

        if value_text.startswith('"'):

            value = value_text.replace(
                '"',
                ''
            )

        elif value_text == "true":

            value = True

        elif value_text == "false":

            value = False

        else:

            value = float(value_text)

        return SetVariableNode(
            name,
            value
        )


    def visitIfStatement(
        self,
        ctx
    ):

        condition = self.visit(
            ctx.condition()
        )

        then_steps = []

        else_steps = []

        first_body = ctx.workflowBody(0)

        for step in first_body.workflowStep():

            then_steps.append(
                self.visit(step)
            )

        if ctx.ELSE():

            second_body = (
                ctx.workflowBody(1)
            )

            for step in second_body.workflowStep():

                else_steps.append(
                    self.visit(step)
                )

        return IfNode(
            condition,
            then_steps,
            else_steps
        )


    def visitCondition(
        self,
        ctx
    ):

        expressions = []

        operators = []

        for expr in ctx.expression():

            expressions.append(
                self.visit(expr)
            )

        for op in ctx.LOGIC():

            operators.append(
                op.getText()
            )

        return ConditionNode(
            expressions,
            operators
        )


    def visitExpression(
        self,
        ctx
    ):

        field = ctx.field().getText()

        operator = (
            ctx.comparator().getText()
        )

        value_text = (
            ctx.value().getText()
        )

        if value_text.startswith('"'):

            value = value_text.replace(
                '"',
                ''
            )

        elif value_text == "true":

            value = True

        elif value_text == "false":

            value = False

        else:

            value = float(value_text)

        return ExpressionNode(
            field,
            operator,
            value
        )


    def visitAction(
        self,
        ctx
    ):

        name = ctx.ID().getText()

        return ActionNode(name)