# Generated from FlowScript.g4 by ANTLR 4.13.2
from antlr4 import *
if "." in __name__:
    from .FlowScriptParser import FlowScriptParser
else:
    from FlowScriptParser import FlowScriptParser

# This class defines a complete listener for a parse tree produced by FlowScriptParser.
class FlowScriptListener(ParseTreeListener):

    # Enter a parse tree produced by FlowScriptParser#program.
    def enterProgram(self, ctx:FlowScriptParser.ProgramContext):
        pass

    # Exit a parse tree produced by FlowScriptParser#program.
    def exitProgram(self, ctx:FlowScriptParser.ProgramContext):
        pass


    # Enter a parse tree produced by FlowScriptParser#statement.
    def enterStatement(self, ctx:FlowScriptParser.StatementContext):
        pass

    # Exit a parse tree produced by FlowScriptParser#statement.
    def exitStatement(self, ctx:FlowScriptParser.StatementContext):
        pass


    # Enter a parse tree produced by FlowScriptParser#ruleStatement.
    def enterRuleStatement(self, ctx:FlowScriptParser.RuleStatementContext):
        pass

    # Exit a parse tree produced by FlowScriptParser#ruleStatement.
    def exitRuleStatement(self, ctx:FlowScriptParser.RuleStatementContext):
        pass


    # Enter a parse tree produced by FlowScriptParser#workflowStatement.
    def enterWorkflowStatement(self, ctx:FlowScriptParser.WorkflowStatementContext):
        pass

    # Exit a parse tree produced by FlowScriptParser#workflowStatement.
    def exitWorkflowStatement(self, ctx:FlowScriptParser.WorkflowStatementContext):
        pass


    # Enter a parse tree produced by FlowScriptParser#workflowBody.
    def enterWorkflowBody(self, ctx:FlowScriptParser.WorkflowBodyContext):
        pass

    # Exit a parse tree produced by FlowScriptParser#workflowBody.
    def exitWorkflowBody(self, ctx:FlowScriptParser.WorkflowBodyContext):
        pass


    # Enter a parse tree produced by FlowScriptParser#workflowStep.
    def enterWorkflowStep(self, ctx:FlowScriptParser.WorkflowStepContext):
        pass

    # Exit a parse tree produced by FlowScriptParser#workflowStep.
    def exitWorkflowStep(self, ctx:FlowScriptParser.WorkflowStepContext):
        pass


    # Enter a parse tree produced by FlowScriptParser#checkStatement.
    def enterCheckStatement(self, ctx:FlowScriptParser.CheckStatementContext):
        pass

    # Exit a parse tree produced by FlowScriptParser#checkStatement.
    def exitCheckStatement(self, ctx:FlowScriptParser.CheckStatementContext):
        pass


    # Enter a parse tree produced by FlowScriptParser#actionStatement.
    def enterActionStatement(self, ctx:FlowScriptParser.ActionStatementContext):
        pass

    # Exit a parse tree produced by FlowScriptParser#actionStatement.
    def exitActionStatement(self, ctx:FlowScriptParser.ActionStatementContext):
        pass


    # Enter a parse tree produced by FlowScriptParser#setStatement.
    def enterSetStatement(self, ctx:FlowScriptParser.SetStatementContext):
        pass

    # Exit a parse tree produced by FlowScriptParser#setStatement.
    def exitSetStatement(self, ctx:FlowScriptParser.SetStatementContext):
        pass


    # Enter a parse tree produced by FlowScriptParser#ifStatement.
    def enterIfStatement(self, ctx:FlowScriptParser.IfStatementContext):
        pass

    # Exit a parse tree produced by FlowScriptParser#ifStatement.
    def exitIfStatement(self, ctx:FlowScriptParser.IfStatementContext):
        pass


    # Enter a parse tree produced by FlowScriptParser#condition.
    def enterCondition(self, ctx:FlowScriptParser.ConditionContext):
        pass

    # Exit a parse tree produced by FlowScriptParser#condition.
    def exitCondition(self, ctx:FlowScriptParser.ConditionContext):
        pass


    # Enter a parse tree produced by FlowScriptParser#expression.
    def enterExpression(self, ctx:FlowScriptParser.ExpressionContext):
        pass

    # Exit a parse tree produced by FlowScriptParser#expression.
    def exitExpression(self, ctx:FlowScriptParser.ExpressionContext):
        pass


    # Enter a parse tree produced by FlowScriptParser#field.
    def enterField(self, ctx:FlowScriptParser.FieldContext):
        pass

    # Exit a parse tree produced by FlowScriptParser#field.
    def exitField(self, ctx:FlowScriptParser.FieldContext):
        pass


    # Enter a parse tree produced by FlowScriptParser#comparator.
    def enterComparator(self, ctx:FlowScriptParser.ComparatorContext):
        pass

    # Exit a parse tree produced by FlowScriptParser#comparator.
    def exitComparator(self, ctx:FlowScriptParser.ComparatorContext):
        pass


    # Enter a parse tree produced by FlowScriptParser#value.
    def enterValue(self, ctx:FlowScriptParser.ValueContext):
        pass

    # Exit a parse tree produced by FlowScriptParser#value.
    def exitValue(self, ctx:FlowScriptParser.ValueContext):
        pass


    # Enter a parse tree produced by FlowScriptParser#action.
    def enterAction(self, ctx:FlowScriptParser.ActionContext):
        pass

    # Exit a parse tree produced by FlowScriptParser#action.
    def exitAction(self, ctx:FlowScriptParser.ActionContext):
        pass



del FlowScriptParser