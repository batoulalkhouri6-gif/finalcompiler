package AST;

import java.util.ArrayList;
import java.util.List;

public class CallExpression implements Expression {
    public Expression callee;
    public List<Expression> args = new ArrayList<>();
    public List<KeywordArg> keywordArgs = new ArrayList<>();

    public int lineNumber;      // رقم السطر
    public String nodeName;     // اسم العقدة

    public CallExpression(Expression callee, int lineNumber) {
        this.callee = callee;
        this.lineNumber = lineNumber;
        this.nodeName = "CallExpression";
    }

    @Override
    public String getNodeName() {
        return nodeName;
    }

    @Override
    public int getLineNumber() {
        return lineNumber;
    }

    @Override
    public String toString(CustomStringBuilder sb) {
        sb.appendWithoutNewline("[" + nodeName + " | line " + lineNumber + "] " + callee.toString() + "(");
        for (int i = 0; i < args.size(); i++) {
            sb.appendWithoutNewline(args.get(i).toString());
            if (i < args.size() - 1 || !keywordArgs.isEmpty()) {
                sb.appendWithoutNewline(", ");
            }
        }
        for (int i = 0; i < keywordArgs.size(); i++) {
            sb.appendWithoutNewline(keywordArgs.get(i).toString());
            if (i < keywordArgs.size() - 1) sb.appendWithoutNewline(", ");
        }
        sb.appendWithoutNewline(")");
        return sb.toString();
    }

    @Override
    public String toString() {
        return toString(new CustomStringBuilder());
    }
}

class KeywordArg {
    public String name;
    public Expression value;

    public int lineNumber;
    public String nodeName;

    public KeywordArg(String name, Expression value, int lineNumber) {
        this.name = name;
        this.value = value;
        this.lineNumber = lineNumber;
        this.nodeName = "KeywordArg";
    }

    public String getNodeName() {
        return nodeName;
    }

    public int getLineNumber() {
        return lineNumber;
    }

    @Override
    public String toString() {
        return "[" + nodeName + " | line " + lineNumber + "] " + name + "=" + value;
    }
}
