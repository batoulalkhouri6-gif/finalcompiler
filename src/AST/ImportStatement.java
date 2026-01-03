package AST;

import java.util.ArrayList;
import java.util.List;

public class ImportStatement implements PythonStatement {
    public String module;
    public List<String> names = new ArrayList<>();

    // ================= Node Details =================
    public String nodeName;
    public int lineNumber;

    public ImportStatement(String module, int lineNumber) {
        this.module = module;
        this.nodeName = "ImportStatement";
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
        sb.appendLine("[" + nodeName + " | line " + lineNumber + "] from " + module + " import " + String.join(", ", names));
        return sb.toString();
    }

    @Override
    public String toString() {
        return "[" + nodeName + " | line " + lineNumber + "] from " + module + " import " + String.join(", ", names);
    }
}
