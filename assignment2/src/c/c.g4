lexer grammar c;

PREPROCESSOR
    : '#' ~[\r\n]* -> channel(HIDDEN)
    ;
WHITESPACE
    : [ \t\r\n]+ -> skip
    ;
TYPE: 'int' |'char'| 'float' |'double' |'void';
CALL_ARGS
    : LPAREN (IDENTIFIER | STRING | INT (',' IDENTIFIER | STRING | INT)*)? RPAREN
    ;
DEF_ARGS
    : LPAREN (TYPE IDENTIFIER (',' TYPE IDENTIFIER)*)? RPAREN
    ;
COMMA: ',';
MAIN_FUNC: 'main' DEF_ARGS  LBRACE RBRACE;
SEMI: ';';
LPAREN: '(';
RPAREN: ')';
LBRACE: '{';
RBRACE: '}';
CHAR: '\'' ~'\'' '\'';
INT: [0-9]+;
FLOAT: [0-9]+ '.' [0-9]* | '.' [0-9]+;
STRING: '"' ~'"'* '"';
RETURN: 'return';
OP: [-*/+=><];
IDENTIFIER
    : [a-zA-Z_][a-zA-Z0-9_]*
    ;
FUNCTION_DEF
    : TYPE IDENTIFIER DEF_ARGS LBRACE RBRACE
    ;
FUNCTION_CALL
    : IDENTIFIER CALL_ARGS
    ;
