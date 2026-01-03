package AST;

public class Text implements TemplateNode {
    public String content;
    public int lineNumber;
    public String nodeName;

    public Text(String content, int lineNumber, String nodeName) {
        this.content = content.trim();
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
        if (!content.isEmpty()) {
            sb.appendLine("[" + nodeName + " | line " + lineNumber + "] Text: \"" + content + "\"");
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        return content.isEmpty() ? "" : "[" + nodeName + " | line " + lineNumber + "] Text: \"" + content + "\"";
    }
}
