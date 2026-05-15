// Generated from c:/Users/HaiAu/OneDrive/Máy tính/Code/Project/PPL/FlowScript.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link FlowScriptParser}.
 */
public interface FlowScriptListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link FlowScriptParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(FlowScriptParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowScriptParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(FlowScriptParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowScriptParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatement(FlowScriptParser.StatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowScriptParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatement(FlowScriptParser.StatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowScriptParser#ruleStatement}.
	 * @param ctx the parse tree
	 */
	void enterRuleStatement(FlowScriptParser.RuleStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowScriptParser#ruleStatement}.
	 * @param ctx the parse tree
	 */
	void exitRuleStatement(FlowScriptParser.RuleStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowScriptParser#workflowStatement}.
	 * @param ctx the parse tree
	 */
	void enterWorkflowStatement(FlowScriptParser.WorkflowStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowScriptParser#workflowStatement}.
	 * @param ctx the parse tree
	 */
	void exitWorkflowStatement(FlowScriptParser.WorkflowStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowScriptParser#workflowBody}.
	 * @param ctx the parse tree
	 */
	void enterWorkflowBody(FlowScriptParser.WorkflowBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowScriptParser#workflowBody}.
	 * @param ctx the parse tree
	 */
	void exitWorkflowBody(FlowScriptParser.WorkflowBodyContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowScriptParser#workflowStep}.
	 * @param ctx the parse tree
	 */
	void enterWorkflowStep(FlowScriptParser.WorkflowStepContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowScriptParser#workflowStep}.
	 * @param ctx the parse tree
	 */
	void exitWorkflowStep(FlowScriptParser.WorkflowStepContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowScriptParser#checkStatement}.
	 * @param ctx the parse tree
	 */
	void enterCheckStatement(FlowScriptParser.CheckStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowScriptParser#checkStatement}.
	 * @param ctx the parse tree
	 */
	void exitCheckStatement(FlowScriptParser.CheckStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowScriptParser#actionStatement}.
	 * @param ctx the parse tree
	 */
	void enterActionStatement(FlowScriptParser.ActionStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowScriptParser#actionStatement}.
	 * @param ctx the parse tree
	 */
	void exitActionStatement(FlowScriptParser.ActionStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowScriptParser#condition}.
	 * @param ctx the parse tree
	 */
	void enterCondition(FlowScriptParser.ConditionContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowScriptParser#condition}.
	 * @param ctx the parse tree
	 */
	void exitCondition(FlowScriptParser.ConditionContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowScriptParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpression(FlowScriptParser.ExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowScriptParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpression(FlowScriptParser.ExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowScriptParser#field}.
	 * @param ctx the parse tree
	 */
	void enterField(FlowScriptParser.FieldContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowScriptParser#field}.
	 * @param ctx the parse tree
	 */
	void exitField(FlowScriptParser.FieldContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowScriptParser#comparator}.
	 * @param ctx the parse tree
	 */
	void enterComparator(FlowScriptParser.ComparatorContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowScriptParser#comparator}.
	 * @param ctx the parse tree
	 */
	void exitComparator(FlowScriptParser.ComparatorContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowScriptParser#value}.
	 * @param ctx the parse tree
	 */
	void enterValue(FlowScriptParser.ValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowScriptParser#value}.
	 * @param ctx the parse tree
	 */
	void exitValue(FlowScriptParser.ValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowScriptParser#action}.
	 * @param ctx the parse tree
	 */
	void enterAction(FlowScriptParser.ActionContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowScriptParser#action}.
	 * @param ctx the parse tree
	 */
	void exitAction(FlowScriptParser.ActionContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowScriptParser#parameterList}.
	 * @param ctx the parse tree
	 */
	void enterParameterList(FlowScriptParser.ParameterListContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowScriptParser#parameterList}.
	 * @param ctx the parse tree
	 */
	void exitParameterList(FlowScriptParser.ParameterListContext ctx);
}