lexer grammar python;

DEF_FUNC: 'def';
COLON: ':';
FUNC_CALL: ID LPAREN RPAREN;
FUNC_DEF: DEF_FUNC ID LPAREN ID* RPAREN COLON;
RET: 'return';
LPAREN: '(';
RPAREN: ')';
OP: [+-/><=];
STRING: '"'[a-zA-Z0-9_ -*+/:;?@#$%^&*()_=]*'"';
WHILE: 'while';
ID: [a-zA-Z_][a-zA-Z0-9_]*;
WHITESPACE: [ \t\r\n]+ -> skip; //asked to skip whitespace
INTEGER: [0-9]+;
