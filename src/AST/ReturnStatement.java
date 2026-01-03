package AST;

public class ReturnStatement implements PythonStatement {
    public Expression value;
    public String nodeName;
    public int lineNumber;

    public ReturnStatement(Expression value, int lineNumber) {
        this.value = value;
        this.lineNumber = lineNumber;
        this.nodeName = "ReturnStatement";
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
        sb.appendLine("[" + nodeName + " | line " + lineNumber + "] return " + value);
        return sb.toString();
    }

    @Override
    public String toString() {
        return "[" + nodeName + " | line " + lineNumber + "] return " + value;
    }
}
