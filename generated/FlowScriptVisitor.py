# Generated from FlowScript.g4 by ANTLR 4.13.2
from antlr4 import *
if "." in __name__:
    from .FlowScriptParser import FlowScriptParser
else:
    from FlowScriptParser import FlowScriptParser

# This class defines a complete generic visitor for a parse tree produced by FlowScriptParser.

class FlowScriptVisitor(ParseTreeVisitor):

    # Visit a parse tree produced by FlowScriptParser#program.
    def visitProgram(self, ctx:FlowScriptParser.ProgramContext):
        return self.visitChildren(ctx)


    # Visit a parse tree produced by FlowScriptParser#statement.
    def visitStatement(self, ctx:FlowScriptParser.StatementContext):
        return self.visitChildren(ctx)


    # Visit a parse tree produced by FlowScriptParser#ruleStatement.
    def visitRuleStatement(self, ctx:FlowScriptParser.RuleStatementContext):
        return self.visitChildren(ctx)


    # Visit a parse tree produced by FlowScriptParser#workflowStatement.
    def visitWorkflowStatement(self, ctx:FlowScriptParser.WorkflowStatementContext):
        return self.visitChildren(ctx)


    # Visit a parse tree produced by FlowScriptParser#workflowBody.
    def visitWorkflowBody(self, ctx:FlowScriptParser.WorkflowBodyContext):
        return self.visitChildren(ctx)


    # Visit a parse tree produced by FlowScriptParser#workflowStep.
    def visitWorkflowStep(self, ctx:FlowScriptParser.WorkflowStepContext):
        return self.visitChildren(ctx)


    # Visit a parse tree produced by FlowScriptParser#checkStatement.
    def visitCheckStatement(self, ctx:FlowScriptParser.CheckStatementContext):
        return self.visitChildren(ctx)


    # Visit a parse tree produced by FlowScriptParser#actionStatement.
    def visitActionStatement(self, ctx:FlowScriptParser.ActionStatementContext):
        return self.visitChildren(ctx)


    # Visit a parse tree produced by FlowScriptParser#setStatement.
    def visitSetStatement(self, ctx:FlowScriptParser.SetStatementContext):
        return self.visitChildren(ctx)


    # Visit a parse tree produced by FlowScriptParser#ifStatement.
    def visitIfStatement(self, ctx:FlowScriptParser.IfStatementContext):
        return self.visitChildren(ctx)


    # Visit a parse tree produced by FlowScriptParser#condition.
    def visitCondition(self, ctx:FlowScriptParser.ConditionContext):
        return self.visitChildren(ctx)


    # Visit a parse tree produced by FlowScriptParser#expression.
    def visitExpression(self, ctx:FlowScriptParser.ExpressionContext):
        return self.visitChildren(ctx)


    # Visit a parse tree produced by FlowScriptParser#field.
    def visitField(self, ctx:FlowScriptParser.FieldContext):
        return self.visitChildren(ctx)


    # Visit a parse tree produced by FlowScriptParser#comparator.
    def visitComparator(self, ctx:FlowScriptParser.ComparatorContext):
        return self.visitChildren(ctx)


    # Visit a parse tree produced by FlowScriptParser#value.
    def visitValue(self, ctx:FlowScriptParser.ValueContext):
        return self.visitChildren(ctx)


    # Visit a parse tree produced by FlowScriptParser#action.
    def visitAction(self, ctx:FlowScriptParser.ActionContext):
        return self.visitChildren(ctx)



del FlowScriptParser