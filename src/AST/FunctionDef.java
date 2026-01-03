package AST;

import java.util.ArrayList;
import java.util.List;

public class FunctionDef implements PythonStatement {
    public String name;
    public List<Decorator> decorators = new ArrayList<>();
    public List<PythonStatement> body = new ArrayList<>();

    // ================= Node Details =================
    public String nodeName;
    public int lineNumber;

    public FunctionDef(String name, int lineNumber) {
        this.name = name;
        this.nodeName = "FunctionDef";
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
        sb.appendLine("[" + nodeName + " | line " + lineNumber + "] def " + name + "():");
        sb.append(decorators);
        sb.openScope("body");
        sb.append(body);
        sb.closeScope();
        return sb.toString();
    }

    @Override
    public String toString() {
        return toString(new CustomStringBuilder());
    }
}
