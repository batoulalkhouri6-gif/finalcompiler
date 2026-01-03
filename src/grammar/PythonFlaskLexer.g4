lexer grammar PythonFlaskLexer;

@lexer::header {
import java.util.Stack;
import java.util.ArrayDeque;
}

@lexer::members {
    // قائمة لتخزين الـ tokens المؤجلة مثل INDENT و DEDENT
    private ArrayDeque<Token> tokenQueue = new ArrayDeque<>();

    // Stack لتتبع مستويات الـ indentation الحالية
    private Stack<Integer> indentStack = new Stack<>();

    // لتخزين الـ token اللي هيطلع بعد الـ INDENT/DEDENT
    private Token pendingToken = null;

    // عداد للـ brackets المفتوحة عشان نتجاهل الـ indentation داخلها ( ) [ ] { }
    private int bracketLevel = 0;

    // أول تشغيل للـ lexer
    private boolean firstRun = true;

    private CommonToken createToken(int type, String text) {
        return new CommonToken(type, text);
    }

    // حساب طول الـ indentation (spaces = 1, tab = 4)
    private int calculateIndentLength(String indentText) {
        int length = 0;
        for (char c : indentText.toCharArray()) {
            if (c == ' ') length++;
            else if (c == '\t') length += 4; // يمكن تغييره إلى 8 لو حابب
            else break;
        }
        return length;
    }

    // إصدار INDENT و DEDENT بناءً على الـ indentation الجديد
    private void handleIndentation(String indentText) {
        int currentIndent = calculateIndentLength(indentText);

        if (firstRun) {
            indentStack.push(0);
            firstRun = false;
        }

        int lastIndent = indentStack.peek();

        if (currentIndent > lastIndent) {
            // زيادة في الـ indentation → INDENT
            indentStack.push(currentIndent);
            tokenQueue.addLast(createToken(PythonFlaskLexer.INDENT, "<INDENT>"));
        } else if (currentIndent < lastIndent) {
            // نقصان في الـ indentation → DEDENT (ممكن أكتر من واحد)
            while (!indentStack.isEmpty() && indentStack.peek() > currentIndent) {
                indentStack.pop();
                tokenQueue.addLast(createToken(PythonFlaskLexer.DEDENT, "<DEDENT>"));
            }
        }
        // لو متساوي → مفيش حاجة نعملها
    }

    @Override
    public Token nextToken() {
        // لو في INDENT/DEDENT جاهزين، نرجعهم أولاً
        if (!tokenQueue.isEmpty()) {
            return tokenQueue.pollFirst();
        }

        // لو في token محجوز من قبل
        if (pendingToken != null) {
            Token temp = pendingToken;
            pendingToken = null;
            return temp;
        }

        Token token = super.nextToken();

        // لو الـ token هو NEWLINE ومش داخل brackets
        if (token.getType() == NEWLINE && bracketLevel == 0) {
            // نحصل على النص بعد الـ NEWLINE (السطر الجديد)
            String remaining = getText();
            int i = 0;
            while (i < remaining.length() && (remaining.charAt(i) == ' ' || remaining.charAt(i) == '\t' ||
                                              remaining.charAt(i) == '\r' || remaining.charAt(i) == '\n')) {
                i++;
            }

            // لو السطر الجديد مش فارغ تمامًا ومش تعليق
            if (i < remaining.length() && remaining.charAt(i) != '#') {
                String indentText = remaining.substring(0, i);
                handleIndentation(indentText);

                // نحجز الـ token اللي جاي (الكود الفعلي)
                if (!tokenQueue.isEmpty()) {
                    pendingToken = super.nextToken();
                }
            }

            // نرجع أول INDENT/DEDENT لو موجود
            if (!tokenQueue.isEmpty()) {
                return tokenQueue.pollFirst();
            }
        }

        // تتبع الـ brackets
        int type = token.getType();
        if (type == OPEN_PAREN || type == OPEN_BRACK || type == OPEN_BRACE) {
            bracketLevel++;
        } else if (type == CLOSE_PAREN || type == CLOSE_BRACK || type == CLOSE_BRACE) {
            bracketLevel = Math.max(0, bracketLevel - 1);
        }

        return token;
    }
}

// ============================ Python Keywords ============================
DEF : 'def';
RETURN : 'return';
RAISE : 'raise';
FROM : 'from';
IMPORT : 'import';
AS : 'as';
GLOBAL : 'global';
NONLOCAL : 'nonlocal';
ASSERT : 'assert';
IF : 'if';
ELIF : 'elif';
ELSE : 'else';
WHILE : 'while';
FOR : 'for';
IN : 'in';
TRY : 'try';
FINALLY : 'finally';
WITH : 'with';
EXCEPT : 'except';
LAMBDA : 'lambda';
OR : 'or';
AND : 'and';
NOT : 'not';
IS : 'is';
NONE : 'None';
TRUE : 'True';
FALSE : 'False';
CLASS : 'class';
YIELD : 'yield';
DEL : 'del';
PASS : 'pass';
CONTINUE : 'continue';
BREAK : 'break';
ASYNC : 'async';
AWAIT : 'await';

// ============================ Literals ============================
STRING_LITERAL : FSTRING | ( 'r' | 'u' | 'R' | 'U' | 'b' | 'B' | 'fr' | 'Fr' | 'fR' | 'FR' | 'br' | 'Br' | 'bR' | 'BR' )? ( SHORT_STRING | LONG_STRING );
BYTES_LITERAL : ( 'rb' | 'RB' | 'rB' | 'Rb' )? ( SHORT_BYTES | LONG_BYTES );

// ============================ Numbers ============================
FLOAT_NUMBER : POINT_FLOAT | EXPONENT_FLOAT ;
NUMBER : FLOAT_NUMBER | IMAG_NUMBER | DECIMAL_INTEGER | HEX_INTEGER | OCT_INTEGER | BIN_INTEGER ;

// ============================ Operators & Punctuation ============================
DOT : '.';
ELLIPSIS : '...';
STAR : '*';
OPEN_PAREN : '(';
CLOSE_PAREN : ')';
COMMA : ',';
COLON : ':';
SEMI_COLON : ';';
POWER : '**';
ASSIGN : '=';
OPEN_BRACK : '[';
CLOSE_BRACK : ']';
OR_OP : '|';
XOR : '^';
AND_OP : '&';
LEFT_SHIFT : '<<';
RIGHT_SHIFT : '>>';
ADD : '+';
MINUS : '-';
DIV : '/';
MOD : '%';
IDIV : '//';
NOT_OP : '!';
AT : '@';
ARROW : '->';
ADD_ASSIGN : '+=';
SUB_ASSIGN : '-=';
MULT_ASSIGN : '*=';
DIV_ASSIGN : '/=';
MOD_ASSIGN : '%=';
AND_ASSIGN : '&=';
OR_ASSIGN : '|=';
XOR_ASSIGN : '^=';
LEFT_SHIFT_ASSIGN : '<<=';
RIGHT_SHIFT_ASSIGN : '>>=';
POWER_ASSIGN : '**=';
IDIV_ASSIGN : '//=';

OPEN_BRACE : '{';
CLOSE_BRACE : '}';

// ============================ Indentation Tokens ============================
INDENT : '<INDENT>';
DEDENT : '<DEDENT>';
NEWLINE : ('\r'? '\n' | '\r' | '\f')+ ;

// ============================ Identifiers ============================
NAME : [a-zA-Z_] [a-zA-Z0-9_]*;

// ============================ Whitespace & Comments ============================
SKIP_ : ( SPACES | COMMENT | LINE_JOINING ) -> skip ;

// ============================ Fragments ============================
fragment SHORT_STRING
    : '\'' ( STRING_ESCAPE_SEQ | ~[\\\r\n\f'] )* '\''
    | '"' ( STRING_ESCAPE_SEQ | ~[\\\r\n\f"] )* '"'
    ;

fragment LONG_STRING
    : '\'\'\'' LONG_STRING_ITEM*? '\'\'\''
    | '"""' LONG_STRING_ITEM*? '"""'
    ;

fragment LONG_STRING_ITEM : LONG_STRING_CHAR | STRING_ESCAPE_SEQ ;
fragment LONG_STRING_CHAR : ~'\\' | NEWLINE ;
fragment STRING_ESCAPE_SEQ : '\\' . ;

fragment SHORT_BYTES : '\'' ( ~[\\\r\n\f'] )* '\'' | '"' ( ~[\\\r\n\f"] )* '"' ;
fragment LONG_BYTES : '\'\'\'' LONG_BYTES_ITEM*? '\'\'\'' | '"""' LONG_BYTES_ITEM*? '"""' ;
fragment LONG_BYTES_ITEM : LONG_BYTES_CHAR | BYTES_ESCAPE_SEQ ;
fragment LONG_BYTES_CHAR : ~'\\' ;
fragment BYTES_ESCAPE_SEQ : '\\' . ;

fragment SPACES : [ \t]+ ;
fragment COMMENT : '#' ~[\r\n\f]* ;
fragment LINE_JOINING : '\\' SPACES? ( '\r'? '\n' | '\r' | '\f' ) ;

fragment NON_ZERO_DIGIT : [1-9] ;
fragment DIGIT : [0-9] ;
fragment OCT_DIGIT : [0-7] ;
fragment HEX_DIGIT : [0-9a-fA-F] ;
fragment BIN_DIGIT : [01] ;

fragment POINT_FLOAT : INT_PART? FRACTION | INT_PART '.' ;
fragment EXPONENT_FLOAT : ( INT_PART | POINT_FLOAT ) EXPONENT ;
fragment INT_PART : DIGIT+ ;
fragment FRACTION : '.' DIGIT+ ;
fragment EXPONENT : [eE] [+-]? DIGIT+ ;

fragment DECIMAL_INTEGER : NON_ZERO_DIGIT DIGIT* | '0'+ ;
fragment OCT_INTEGER : '0' ('o'|'O') OCT_DIGIT+ ;
fragment HEX_INTEGER : '0' ('x'|'X') HEX_DIGIT+ ;
fragment BIN_INTEGER : '0' ('b'|'B') BIN_DIGIT+ ;
fragment IMAG_NUMBER : ( FLOAT_NUMBER | INT_PART ) 'j' ;

fragment FSTRING : 'f' ( SHORT_STRING | LONG_STRING ) ;