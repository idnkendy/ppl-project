grammar FlowScript;

program
    : statement* EOF
    ;

statement
    : ruleStatement
    | workflowStatement
    ;

ruleStatement
    : RULE ID
      IF condition
      THEN action
      (ELSE action)?
    ;

workflowStatement
    : WORKFLOW ID
      START
      workflowBody
      END
    ;

workflowBody
    : workflowStep*
    ;

workflowStep
    : checkStatement
    | actionStatement
    | setStatement
    | ifStatement
    ;

checkStatement
    : CHECK condition
    ;

actionStatement
    : action
    ;

setStatement
    : SET ID ASSIGN value
    ;

ifStatement
    : IF condition
      THEN workflowBody
      (ELSE workflowBody)?
      ENDIF
    ;

condition
    : expression (LOGIC expression)*
    ;

expression
    : field comparator value
    ;

field
    : ID (DOT ID)*
    ;

comparator
    : GT
    | LT
    | GTE
    | LTE
    | EQ
    | NEQ
    ;

value
    : NUMBER
    | STRING
    | BOOLEAN
    ;

action
    : ID LPAREN RPAREN
    ;

RULE : 'RULE';
WORKFLOW : 'WORKFLOW';

IF : 'IF';
THEN : 'THEN';
ELSE : 'ELSE';

START : 'START';
END : 'END';
ENDIF : 'ENDIF';

CHECK : 'CHECK';
SET : 'SET';

LOGIC : 'AND' | 'OR';

BOOLEAN : 'true' | 'false';

GT : '>';
LT : '<';
GTE : '>=';
LTE : '<=';
EQ : '==';
NEQ : '!=';

ASSIGN : '=';

LPAREN : '(';
RPAREN : ')';

DOT : '.';

ID : [a-zA-Z_][a-zA-Z0-9_]*;

NUMBER : [0-9]+('.'[0-9]+)?;

STRING : '"' .*? '"';

WS : [ \t\r\n]+ -> skip;