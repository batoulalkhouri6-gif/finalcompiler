package AST;

public class StringLiteral implements Expression {
    public String value;
    public String nodeName;
    public int lineNumber;

    public StringLiteral(String value, int lineNumber) {
        this.value = value;
        this.lineNumber = lineNumber;
        this.nodeName = "StringLiteral";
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
        sb.appendWithoutNewline("[" + nodeName + " | line " + lineNumber + "] \"" + value + "\"");
        return sb.toString();
    }

    @Override
    public String toString() {
        return "[" + nodeName + " | line " + lineNumber + "] \"" + value + "\"";
    }
}
