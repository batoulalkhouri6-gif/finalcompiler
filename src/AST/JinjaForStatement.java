package AST;

import java.util.ArrayList;
import java.util.List;

public class JinjaForStatement implements TemplateNode {
    public String loopVar;
    public String iterable;
    public List<TemplateNode> body = new ArrayList<>();
    public int lineNumber;
    public String nodeName;

    public JinjaForStatement(String loopVar, String iterable, int lineNumber) {
        this.loopVar = loopVar;
        this.iterable = iterable;
        this.lineNumber = lineNumber;
        this.nodeName = "JinjaFor";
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
        sb.openScope("[" + nodeName + " | line " + lineNumber + "] {% for " + loopVar + " in " + iterable + " %}");
        sb.append(body);
        sb.closeScope();
        sb.appendLine("{% endfor %}");
        return sb.toString();
    }

    @Override
    public String toString() {
        return toString(new CustomStringBuilder());
    }
}
