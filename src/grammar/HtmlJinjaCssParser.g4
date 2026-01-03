parser grammar HtmlJinjaCssParser;

options { tokenVocab = HtmlJinjaCssLexer; }

/* ================= ROOT ================= */

template
    : node* EOF
    ;

/* ================= NODES ================= */

node
    : element
    | jinjaExpr
    | jinjaStmt
    | HTML_TEXT
    | STYLE_OPEN cssBlock
    ;

/* ================= HTML ================= */

element
    : openTag node* closeTag
    | selfClosingTag
    ;

openTag
    : TAG_OPEN IDENT (TAG_WS attribute)* TAG_WS? TAG_CLOSE
    ;

closeTag
    : TAG_OPEN SLASH IDENT TAG_WS? TAG_CLOSE
    ;

selfClosingTag
    : TAG_OPEN IDENT (TAG_WS attribute)* TAG_WS? SELF_CLOSE
    ;

attribute
    : IDENT EQ STRING
    ;

/* ================= JINJA ================= */

jinjaExpr
    : JINJA_EXPR_OPEN expression JINJA_EXPR_CLOSE
    ;

expression
    : EXPR_ID (DOT EXPR_ID)* (PIPE EXPR_ID)*
    ;

jinjaStmt
    : JINJA_STMT_OPEN FOR EXPR_ID IN EXPR_ID JINJA_STMT_CLOSE
      node*
      JINJA_STMT_OPEN ENDFOR JINJA_STMT_CLOSE

    | JINJA_STMT_OPEN IF expression JINJA_STMT_CLOSE
      node*
      (JINJA_STMT_OPEN ELSE JINJA_STMT_CLOSE node*)?
      JINJA_STMT_OPEN ENDIF JINJA_STMT_CLOSE
    ;

/* ================= CSS ================= */

cssBlock
    : cssRule* STYLE_CLOSE
    ;

cssRule
    : CSS_IDENT LBRACE cssProp* RBRACE
    ;

cssProp
    : CSS_IDENT COLON cssValue SEMI?
    ;

cssValue
    : (CSS_IDENT | CSS_NUMBER CSS_UNIT?) +
    ;