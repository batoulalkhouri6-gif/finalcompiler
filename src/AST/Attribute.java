package AST;

public class Attribute implements AstNode {
    public String name;
    public String value;
    public int lineNumber; // رقم السطر
    public String nodeName; // اسم العقدة

    public Attribute(String name, String value, int lineNumber) {
        this.name = name;
        this.value = value;
        this.lineNumber = lineNumber;
        this.nodeName = "Attribute"; // يمكن تغييره إذا أحببت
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
        sb.appendLine("[" + nodeName + " | line " + lineNumber + "] " + name + " = \"" + value + "\"");
        return sb.toString();
    }

    @Override
    public String toString() {
        return "[" + nodeName + " | line " + lineNumber + "] " + name + "=\"" + value + "\"";
    }
}
