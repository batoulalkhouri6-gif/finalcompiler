package AST;

import java.util.ArrayList;
import java.util.List;

public class Template implements TemplateNode {
    public List<TemplateNode> nodes = new ArrayList<>();
    public int lineNumber;
    public String nodeName;

    public Template(int lineNumber, String nodeName) {
        this.lineNumber = lineNumber;
        this.nodeName = nodeName;
    }

    public Template() { // نسخة افتراضية
        this.lineNumber = 0;
        this.nodeName = "Template";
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
        sb.openScope("[" + nodeName + " | line " + lineNumber + "] Template");
        sb.append(nodes);
        sb.closeScope();
        return sb.toString();
    }

    @Override
    public String toString() {
        return toString(new CustomStringBuilder());
    }
}
