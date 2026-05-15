// Generated from c:/Users/HaiAu/OneDrive/Máy tính/Code/Project/PPL/FlowScript.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue"})
public class FlowScriptParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		RULE=1, WORKFLOW=2, IF=3, THEN=4, ELSE=5, START=6, END=7, ENDIF=8, CHECK=9, 
		SET=10, LOGIC=11, BOOLEAN=12, GT=13, LT=14, GTE=15, LTE=16, EQ=17, NEQ=18, 
		ASSIGN=19, LPAREN=20, RPAREN=21, DOT=22, ID=23, NUMBER=24, STRING=25, 
		WS=26;
	public static final int
		RULE_program = 0, RULE_statement = 1, RULE_ruleStatement = 2, RULE_workflowStatement = 3, 
		RULE_workflowBody = 4, RULE_workflowStep = 5, RULE_checkStatement = 6, 
		RULE_actionStatement = 7, RULE_setStatement = 8, RULE_ifStatement = 9, 
		RULE_condition = 10, RULE_expression = 11, RULE_field = 12, RULE_comparator = 13, 
		RULE_value = 14, RULE_action = 15;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "statement", "ruleStatement", "workflowStatement", "workflowBody", 
			"workflowStep", "checkStatement", "actionStatement", "setStatement", 
			"ifStatement", "condition", "expression", "field", "comparator", "value", 
			"action"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'RULE'", "'WORKFLOW'", "'IF'", "'THEN'", "'ELSE'", "'START'", 
			"'END'", "'ENDIF'", "'CHECK'", "'SET'", null, null, "'>'", "'<'", "'>='", 
			"'<='", "'=='", "'!='", "'='", "'('", "')'", "'.'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "RULE", "WORKFLOW", "IF", "THEN", "ELSE", "START", "END", "ENDIF", 
			"CHECK", "SET", "LOGIC", "BOOLEAN", "GT", "LT", "GTE", "LTE", "EQ", "NEQ", 
			"ASSIGN", "LPAREN", "RPAREN", "DOT", "ID", "NUMBER", "STRING", "WS"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "FlowScript.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public FlowScriptParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ParserRuleContext {
		public TerminalNode EOF() { return getToken(FlowScriptParser.EOF, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
	}

	public final ProgramContext program() throws RecognitionException {
		ProgramContext _localctx = new ProgramContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_program);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(35);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==RULE || _la==WORKFLOW) {
				{
				{
				setState(32);
				statement();
				}
				}
				setState(37);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(38);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StatementContext extends ParserRuleContext {
		public RuleStatementContext ruleStatement() {
			return getRuleContext(RuleStatementContext.class,0);
		}
		public WorkflowStatementContext workflowStatement() {
			return getRuleContext(WorkflowStatementContext.class,0);
		}
		public StatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statement; }
	}

	public final StatementContext statement() throws RecognitionException {
		StatementContext _localctx = new StatementContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_statement);
		try {
			setState(42);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case RULE:
				enterOuterAlt(_localctx, 1);
				{
				setState(40);
				ruleStatement();
				}
				break;
			case WORKFLOW:
				enterOuterAlt(_localctx, 2);
				{
				setState(41);
				workflowStatement();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class RuleStatementContext extends ParserRuleContext {
		public TerminalNode RULE() { return getToken(FlowScriptParser.RULE, 0); }
		public TerminalNode ID() { return getToken(FlowScriptParser.ID, 0); }
		public TerminalNode IF() { return getToken(FlowScriptParser.IF, 0); }
		public ConditionContext condition() {
			return getRuleContext(ConditionContext.class,0);
		}
		public TerminalNode THEN() { return getToken(FlowScriptParser.THEN, 0); }
		public List<ActionContext> action() {
			return getRuleContexts(ActionContext.class);
		}
		public ActionContext action(int i) {
			return getRuleContext(ActionContext.class,i);
		}
		public TerminalNode ELSE() { return getToken(FlowScriptParser.ELSE, 0); }
		public RuleStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ruleStatement; }
	}

	public final RuleStatementContext ruleStatement() throws RecognitionException {
		RuleStatementContext _localctx = new RuleStatementContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_ruleStatement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(44);
			match(RULE);
			setState(45);
			match(ID);
			setState(46);
			match(IF);
			setState(47);
			condition();
			setState(48);
			match(THEN);
			setState(49);
			action();
			setState(52);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ELSE) {
				{
				setState(50);
				match(ELSE);
				setState(51);
				action();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class WorkflowStatementContext extends ParserRuleContext {
		public TerminalNode WORKFLOW() { return getToken(FlowScriptParser.WORKFLOW, 0); }
		public TerminalNode ID() { return getToken(FlowScriptParser.ID, 0); }
		public TerminalNode START() { return getToken(FlowScriptParser.START, 0); }
		public WorkflowBodyContext workflowBody() {
			return getRuleContext(WorkflowBodyContext.class,0);
		}
		public TerminalNode END() { return getToken(FlowScriptParser.END, 0); }
		public WorkflowStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_workflowStatement; }
	}

	public final WorkflowStatementContext workflowStatement() throws RecognitionException {
		WorkflowStatementContext _localctx = new WorkflowStatementContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_workflowStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(54);
			match(WORKFLOW);
			setState(55);
			match(ID);
			setState(56);
			match(START);
			setState(57);
			workflowBody();
			setState(58);
			match(END);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class WorkflowBodyContext extends ParserRuleContext {
		public List<WorkflowStepContext> workflowStep() {
			return getRuleContexts(WorkflowStepContext.class);
		}
		public WorkflowStepContext workflowStep(int i) {
			return getRuleContext(WorkflowStepContext.class,i);
		}
		public WorkflowBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_workflowBody; }
	}

	public final WorkflowBodyContext workflowBody() throws RecognitionException {
		WorkflowBodyContext _localctx = new WorkflowBodyContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_workflowBody);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(63);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 8390152L) != 0)) {
				{
				{
				setState(60);
				workflowStep();
				}
				}
				setState(65);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class WorkflowStepContext extends ParserRuleContext {
		public CheckStatementContext checkStatement() {
			return getRuleContext(CheckStatementContext.class,0);
		}
		public ActionStatementContext actionStatement() {
			return getRuleContext(ActionStatementContext.class,0);
		}
		public SetStatementContext setStatement() {
			return getRuleContext(SetStatementContext.class,0);
		}
		public IfStatementContext ifStatement() {
			return getRuleContext(IfStatementContext.class,0);
		}
		public WorkflowStepContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_workflowStep; }
	}

	public final WorkflowStepContext workflowStep() throws RecognitionException {
		WorkflowStepContext _localctx = new WorkflowStepContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_workflowStep);
		try {
			setState(70);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case CHECK:
				enterOuterAlt(_localctx, 1);
				{
				setState(66);
				checkStatement();
				}
				break;
			case ID:
				enterOuterAlt(_localctx, 2);
				{
				setState(67);
				actionStatement();
				}
				break;
			case SET:
				enterOuterAlt(_localctx, 3);
				{
				setState(68);
				setStatement();
				}
				break;
			case IF:
				enterOuterAlt(_localctx, 4);
				{
				setState(69);
				ifStatement();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CheckStatementContext extends ParserRuleContext {
		public TerminalNode CHECK() { return getToken(FlowScriptParser.CHECK, 0); }
		public ConditionContext condition() {
			return getRuleContext(ConditionContext.class,0);
		}
		public CheckStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_checkStatement; }
	}

	public final CheckStatementContext checkStatement() throws RecognitionException {
		CheckStatementContext _localctx = new CheckStatementContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_checkStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(72);
			match(CHECK);
			setState(73);
			condition();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ActionStatementContext extends ParserRuleContext {
		public ActionContext action() {
			return getRuleContext(ActionContext.class,0);
		}
		public ActionStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_actionStatement; }
	}

	public final ActionStatementContext actionStatement() throws RecognitionException {
		ActionStatementContext _localctx = new ActionStatementContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_actionStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(75);
			action();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SetStatementContext extends ParserRuleContext {
		public TerminalNode SET() { return getToken(FlowScriptParser.SET, 0); }
		public TerminalNode ID() { return getToken(FlowScriptParser.ID, 0); }
		public TerminalNode ASSIGN() { return getToken(FlowScriptParser.ASSIGN, 0); }
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public SetStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_setStatement; }
	}

	public final SetStatementContext setStatement() throws RecognitionException {
		SetStatementContext _localctx = new SetStatementContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_setStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(77);
			match(SET);
			setState(78);
			match(ID);
			setState(79);
			match(ASSIGN);
			setState(80);
			value();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IfStatementContext extends ParserRuleContext {
		public TerminalNode IF() { return getToken(FlowScriptParser.IF, 0); }
		public ConditionContext condition() {
			return getRuleContext(ConditionContext.class,0);
		}
		public TerminalNode THEN() { return getToken(FlowScriptParser.THEN, 0); }
		public List<WorkflowBodyContext> workflowBody() {
			return getRuleContexts(WorkflowBodyContext.class);
		}
		public WorkflowBodyContext workflowBody(int i) {
			return getRuleContext(WorkflowBodyContext.class,i);
		}
		public TerminalNode ENDIF() { return getToken(FlowScriptParser.ENDIF, 0); }
		public TerminalNode ELSE() { return getToken(FlowScriptParser.ELSE, 0); }
		public IfStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ifStatement; }
	}

	public final IfStatementContext ifStatement() throws RecognitionException {
		IfStatementContext _localctx = new IfStatementContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_ifStatement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(82);
			match(IF);
			setState(83);
			condition();
			setState(84);
			match(THEN);
			setState(85);
			workflowBody();
			setState(88);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ELSE) {
				{
				setState(86);
				match(ELSE);
				setState(87);
				workflowBody();
				}
			}

			setState(90);
			match(ENDIF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ConditionContext extends ParserRuleContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public List<TerminalNode> LOGIC() { return getTokens(FlowScriptParser.LOGIC); }
		public TerminalNode LOGIC(int i) {
			return getToken(FlowScriptParser.LOGIC, i);
		}
		public ConditionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_condition; }
	}

	public final ConditionContext condition() throws RecognitionException {
		ConditionContext _localctx = new ConditionContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_condition);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(92);
			expression();
			setState(97);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==LOGIC) {
				{
				{
				setState(93);
				match(LOGIC);
				setState(94);
				expression();
				}
				}
				setState(99);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionContext extends ParserRuleContext {
		public FieldContext field() {
			return getRuleContext(FieldContext.class,0);
		}
		public ComparatorContext comparator() {
			return getRuleContext(ComparatorContext.class,0);
		}
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public ExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expression; }
	}

	public final ExpressionContext expression() throws RecognitionException {
		ExpressionContext _localctx = new ExpressionContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_expression);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(100);
			field();
			setState(101);
			comparator();
			setState(102);
			value();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FieldContext extends ParserRuleContext {
		public List<TerminalNode> ID() { return getTokens(FlowScriptParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(FlowScriptParser.ID, i);
		}
		public List<TerminalNode> DOT() { return getTokens(FlowScriptParser.DOT); }
		public TerminalNode DOT(int i) {
			return getToken(FlowScriptParser.DOT, i);
		}
		public FieldContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_field; }
	}

	public final FieldContext field() throws RecognitionException {
		FieldContext _localctx = new FieldContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_field);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(104);
			match(ID);
			setState(109);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==DOT) {
				{
				{
				setState(105);
				match(DOT);
				setState(106);
				match(ID);
				}
				}
				setState(111);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ComparatorContext extends ParserRuleContext {
		public TerminalNode GT() { return getToken(FlowScriptParser.GT, 0); }
		public TerminalNode LT() { return getToken(FlowScriptParser.LT, 0); }
		public TerminalNode GTE() { return getToken(FlowScriptParser.GTE, 0); }
		public TerminalNode LTE() { return getToken(FlowScriptParser.LTE, 0); }
		public TerminalNode EQ() { return getToken(FlowScriptParser.EQ, 0); }
		public TerminalNode NEQ() { return getToken(FlowScriptParser.NEQ, 0); }
		public ComparatorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_comparator; }
	}

	public final ComparatorContext comparator() throws RecognitionException {
		ComparatorContext _localctx = new ComparatorContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_comparator);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(112);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 516096L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ValueContext extends ParserRuleContext {
		public TerminalNode NUMBER() { return getToken(FlowScriptParser.NUMBER, 0); }
		public TerminalNode STRING() { return getToken(FlowScriptParser.STRING, 0); }
		public TerminalNode BOOLEAN() { return getToken(FlowScriptParser.BOOLEAN, 0); }
		public ValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_value; }
	}

	public final ValueContext value() throws RecognitionException {
		ValueContext _localctx = new ValueContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_value);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(114);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 50335744L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ActionContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(FlowScriptParser.ID, 0); }
		public TerminalNode LPAREN() { return getToken(FlowScriptParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(FlowScriptParser.RPAREN, 0); }
		public ActionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_action; }
	}

	public final ActionContext action() throws RecognitionException {
		ActionContext _localctx = new ActionContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_action);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(116);
			match(ID);
			setState(117);
			match(LPAREN);
			setState(118);
			match(RPAREN);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static final String _serializedATN =
		"\u0004\u0001\u001ay\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0001\u0000\u0005\u0000\"\b\u0000\n\u0000\f\u0000%\t\u0000\u0001\u0000"+
		"\u0001\u0000\u0001\u0001\u0001\u0001\u0003\u0001+\b\u0001\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0003\u00025\b\u0002\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0004\u0005\u0004>\b\u0004"+
		"\n\u0004\f\u0004A\t\u0004\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0003\u0005G\b\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0007"+
		"\u0001\u0007\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\t\u0001\t\u0001"+
		"\t\u0001\t\u0001\t\u0001\t\u0003\tY\b\t\u0001\t\u0001\t\u0001\n\u0001"+
		"\n\u0001\n\u0005\n`\b\n\n\n\f\nc\t\n\u0001\u000b\u0001\u000b\u0001\u000b"+
		"\u0001\u000b\u0001\f\u0001\f\u0001\f\u0005\fl\b\f\n\f\f\fo\t\f\u0001\r"+
		"\u0001\r\u0001\u000e\u0001\u000e\u0001\u000f\u0001\u000f\u0001\u000f\u0001"+
		"\u000f\u0001\u000f\u0000\u0000\u0010\u0000\u0002\u0004\u0006\b\n\f\u000e"+
		"\u0010\u0012\u0014\u0016\u0018\u001a\u001c\u001e\u0000\u0002\u0001\u0000"+
		"\r\u0012\u0002\u0000\f\f\u0018\u0019r\u0000#\u0001\u0000\u0000\u0000\u0002"+
		"*\u0001\u0000\u0000\u0000\u0004,\u0001\u0000\u0000\u0000\u00066\u0001"+
		"\u0000\u0000\u0000\b?\u0001\u0000\u0000\u0000\nF\u0001\u0000\u0000\u0000"+
		"\fH\u0001\u0000\u0000\u0000\u000eK\u0001\u0000\u0000\u0000\u0010M\u0001"+
		"\u0000\u0000\u0000\u0012R\u0001\u0000\u0000\u0000\u0014\\\u0001\u0000"+
		"\u0000\u0000\u0016d\u0001\u0000\u0000\u0000\u0018h\u0001\u0000\u0000\u0000"+
		"\u001ap\u0001\u0000\u0000\u0000\u001cr\u0001\u0000\u0000\u0000\u001et"+
		"\u0001\u0000\u0000\u0000 \"\u0003\u0002\u0001\u0000! \u0001\u0000\u0000"+
		"\u0000\"%\u0001\u0000\u0000\u0000#!\u0001\u0000\u0000\u0000#$\u0001\u0000"+
		"\u0000\u0000$&\u0001\u0000\u0000\u0000%#\u0001\u0000\u0000\u0000&\'\u0005"+
		"\u0000\u0000\u0001\'\u0001\u0001\u0000\u0000\u0000(+\u0003\u0004\u0002"+
		"\u0000)+\u0003\u0006\u0003\u0000*(\u0001\u0000\u0000\u0000*)\u0001\u0000"+
		"\u0000\u0000+\u0003\u0001\u0000\u0000\u0000,-\u0005\u0001\u0000\u0000"+
		"-.\u0005\u0017\u0000\u0000./\u0005\u0003\u0000\u0000/0\u0003\u0014\n\u0000"+
		"01\u0005\u0004\u0000\u000014\u0003\u001e\u000f\u000023\u0005\u0005\u0000"+
		"\u000035\u0003\u001e\u000f\u000042\u0001\u0000\u0000\u000045\u0001\u0000"+
		"\u0000\u00005\u0005\u0001\u0000\u0000\u000067\u0005\u0002\u0000\u0000"+
		"78\u0005\u0017\u0000\u000089\u0005\u0006\u0000\u00009:\u0003\b\u0004\u0000"+
		":;\u0005\u0007\u0000\u0000;\u0007\u0001\u0000\u0000\u0000<>\u0003\n\u0005"+
		"\u0000=<\u0001\u0000\u0000\u0000>A\u0001\u0000\u0000\u0000?=\u0001\u0000"+
		"\u0000\u0000?@\u0001\u0000\u0000\u0000@\t\u0001\u0000\u0000\u0000A?\u0001"+
		"\u0000\u0000\u0000BG\u0003\f\u0006\u0000CG\u0003\u000e\u0007\u0000DG\u0003"+
		"\u0010\b\u0000EG\u0003\u0012\t\u0000FB\u0001\u0000\u0000\u0000FC\u0001"+
		"\u0000\u0000\u0000FD\u0001\u0000\u0000\u0000FE\u0001\u0000\u0000\u0000"+
		"G\u000b\u0001\u0000\u0000\u0000HI\u0005\t\u0000\u0000IJ\u0003\u0014\n"+
		"\u0000J\r\u0001\u0000\u0000\u0000KL\u0003\u001e\u000f\u0000L\u000f\u0001"+
		"\u0000\u0000\u0000MN\u0005\n\u0000\u0000NO\u0005\u0017\u0000\u0000OP\u0005"+
		"\u0013\u0000\u0000PQ\u0003\u001c\u000e\u0000Q\u0011\u0001\u0000\u0000"+
		"\u0000RS\u0005\u0003\u0000\u0000ST\u0003\u0014\n\u0000TU\u0005\u0004\u0000"+
		"\u0000UX\u0003\b\u0004\u0000VW\u0005\u0005\u0000\u0000WY\u0003\b\u0004"+
		"\u0000XV\u0001\u0000\u0000\u0000XY\u0001\u0000\u0000\u0000YZ\u0001\u0000"+
		"\u0000\u0000Z[\u0005\b\u0000\u0000[\u0013\u0001\u0000\u0000\u0000\\a\u0003"+
		"\u0016\u000b\u0000]^\u0005\u000b\u0000\u0000^`\u0003\u0016\u000b\u0000"+
		"_]\u0001\u0000\u0000\u0000`c\u0001\u0000\u0000\u0000a_\u0001\u0000\u0000"+
		"\u0000ab\u0001\u0000\u0000\u0000b\u0015\u0001\u0000\u0000\u0000ca\u0001"+
		"\u0000\u0000\u0000de\u0003\u0018\f\u0000ef\u0003\u001a\r\u0000fg\u0003"+
		"\u001c\u000e\u0000g\u0017\u0001\u0000\u0000\u0000hm\u0005\u0017\u0000"+
		"\u0000ij\u0005\u0016\u0000\u0000jl\u0005\u0017\u0000\u0000ki\u0001\u0000"+
		"\u0000\u0000lo\u0001\u0000\u0000\u0000mk\u0001\u0000\u0000\u0000mn\u0001"+
		"\u0000\u0000\u0000n\u0019\u0001\u0000\u0000\u0000om\u0001\u0000\u0000"+
		"\u0000pq\u0007\u0000\u0000\u0000q\u001b\u0001\u0000\u0000\u0000rs\u0007"+
		"\u0001\u0000\u0000s\u001d\u0001\u0000\u0000\u0000tu\u0005\u0017\u0000"+
		"\u0000uv\u0005\u0014\u0000\u0000vw\u0005\u0015\u0000\u0000w\u001f\u0001"+
		"\u0000\u0000\u0000\b#*4?FXam";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}