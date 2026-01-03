package AST;

import java.util.ArrayList;
import java.util.List;

public class Element implements TemplateNode {
    public String tagName;
    public List<Attribute> attributes = new ArrayList<>();
    public List<TemplateNode> children = new ArrayList<>();

    public int lineNumber;   // رقم السطر
    public String nodeName;  // اسم العقدة

    public Element(String tagName, int lineNumber) {
        this.tagName = tagName;
        this.lineNumber = lineNumber;
        this.nodeName = "Element";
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
        sb.appendLine("[" + nodeName + " | line " + lineNumber + "] <" + tagName + ">");
        if (!attributes.isEmpty()) {
            sb.append(attributes);
        }
        if (!children.isEmpty()) {
            sb.append(children);
        }
        sb.appendLine("</" + tagName + ">");
        return sb.toString();
    }

    @Override
    public String toString() {
        return toString(new CustomStringBuilder());
    }
}
