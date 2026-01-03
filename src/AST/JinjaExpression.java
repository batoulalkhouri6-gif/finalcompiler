package AST;

public class JinjaExpression implements TemplateNode {
    public String expression;
    public int lineNumber;
    public String nodeName;

    public JinjaExpression(String expression, int lineNumber, String nodeName) {
        this.expression = expression;
        this.lineNumber = lineNumber;
        this.nodeName = nodeName;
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
        sb.appendLine("[" + nodeName + " | line " + lineNumber + "] {{ " + expression + " }}");
        return sb.toString();
    }

    @Override
    public String toString() {
        return "[" + nodeName + " | line " + lineNumber + "] {{ " + expression + " }}";
    }
}
