lexer grammar java;

IF: 'if';
ELSE : 'else';
LPAREN: '(';
RPAREN: ')';
INT_T: 'int';
WHILE: 'while';
OP: '*'|'/'|'<'|'>'|'+'|'=';
ID: [a-zA-Z_][a-zA-Z0-9_]*;
LBRACE: '{';
RBRACE: '}';
INT: [0-9]+;
FUNC_DEF: ID LPAREN RPAREN LBRACE RBRACE;
FUNC_CALL: ID LPAREN RPAREN;
SEMICOLON: ';';
WHITESPACE: [ \t\r\n]+ -> skip;
FUNC_DOT: '.';

