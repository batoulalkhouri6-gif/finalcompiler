package AST;

public class Decorator implements AstNode {
    public CallExpression call;
    public int lineNumber;   // رقم السطر
    public String nodeName;  // اسم العقدة

    public Decorator(CallExpression call, int lineNumber) {
        this.call = call;
        this.lineNumber = lineNumber;
        this.nodeName = "Decorator";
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
        sb.appendLine("[" + nodeName + " | line " + lineNumber + "] @" + call);
        return sb.toString();
    }

    @Override
    public String toString() {
        return "@" + call;
    }
}
