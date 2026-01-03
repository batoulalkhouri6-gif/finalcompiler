package AST;

import java.util.ArrayList;
import java.util.List;

public class IfStatement implements PythonStatement {
    public Expression condition;
    public List<PythonStatement> thenBody = new ArrayList<>();
    public List<PythonStatement> elseBody = new ArrayList<>();

    // ================= Node Details =================
    public String nodeName;
    public int lineNumber;

    public IfStatement(Expression condition, int lineNumber) {
        this.condition = condition;
        this.nodeName = "IfStatement";
        this.lineNumber = lineNumber;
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
        sb.appendLine("[" + nodeName + " | line " + lineNumber + "] if " + condition + ":");
        sb.openScope("then");
        sb.append(thenBody);
        sb.closeScope();

        if (!elseBody.isEmpty()) {
            sb.appendLine("[" + nodeName + " | line " + lineNumber + "] else:");
            sb.openScope("else");
            sb.append(elseBody);
            sb.closeScope();
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        return toString(new CustomStringBuilder());
    }
}
