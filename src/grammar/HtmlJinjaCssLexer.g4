lexer grammar HtmlJinjaCssLexer;

/* ================= HTML DATA ================= */

STYLE_OPEN
    : '<style>' -> pushMode(CSS)
    ;

JINJA_EXPR_OPEN
    : '{{' -> pushMode(JINJA)
    ;

JINJA_STMT_OPEN
    : '{%' -> pushMode(JINJA)
    ;

TAG_OPEN
    : '<' -> pushMode(TAG)
    ;

HTML_TEXT
    : ~[<{]+
    ;

/* ================= TAG MODE ================= */

mode TAG;

TAG_CLOSE
    : '>' -> popMode
    ;

SELF_CLOSE
    : '/>' -> popMode
    ;

SLASH
    : '/'
    ;

IDENT
    : [a-zA-Z_:][a-zA-Z0-9_:-]*
    ;

EQ
    : '='
    ;

STRING
    : '"' (~["\r\n])* '"'
    | '\'' (~['\r\n])* '\''
    ;

TAG_WS
    : [ \t\r\n]+
    ;

/* ================= JINJA MODE ================= */

mode JINJA;

JINJA_EXPR_CLOSE
    : '}}' -> popMode
    ;

JINJA_STMT_CLOSE
    : '%}' -> popMode
    ;

FOR     : 'for' ;
IN      : 'in' ;
ENDFOR  : 'endfor' ;
IF      : 'if' ;
ELSE    : 'else' ;
ENDIF   : 'endif' ;

PIPE    : '|' ;
DOT     : '.' ;

EXPR_ID
    : [a-zA-Z_][a-zA-Z0-9_]*
    ;

JINJA_WS
    : [ \t\r\n]+ -> skip
    ;

/* ================= CSS MODE ================= */

mode CSS;

STYLE_CLOSE
    : '</style>' -> popMode
    ;

CSS_WS
    : [ \t\r\n]+ -> skip
    ;

LBRACE  : '{' ;
RBRACE  : '}' ;
COLON   : ':' ;
SEMI    : ';' ;

CSS_IDENT
    : [.#]?[a-zA-Z_][a-zA-Z0-9_-]*
    ;

CSS_NUMBER
    : [0-9]+
    ;

CSS_UNIT
    : 'px' | '%' | 'em' | 'rem'
    ;