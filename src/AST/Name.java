package AST;

public class Name implements Expression {
    public String identifier;

    // ================= Node Details =================
    public String nodeName;
    public int lineNumber;

    public Name(String identifier, int lineNumber) {
        this.identifier = identifier;
        this.lineNumber = lineNumber;
        this.nodeName = "Name";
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
        sb.appendWithoutNewline("[" + nodeName + " | line " + lineNumber + "] " + identifier);
        return sb.toString();
    }

    @Override
    public String toString() {
        return "[" + nodeName + " | line " + lineNumber + "] " + identifier;
    }
}
