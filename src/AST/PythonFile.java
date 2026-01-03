package AST;

import java.util.ArrayList;
import java.util.List;

public class PythonFile implements AstNode {
    public String nodeName;
    public int lineNumber;
    public List<PythonStatement> statements = new ArrayList<>();

    public PythonFile() {
        this.nodeName = "PythonFile";
        this.lineNumber = 0; // يمكن ضبطه لاحقًا حسب سياق الملف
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
        sb.appendLine("[" + nodeName + " | line " + lineNumber + "] {");
        sb.append(statements);
        sb.appendLine("}");
        return sb.toString();
    }

    @Override
    public String toString() {
        return toString(new CustomStringBuilder());
    }
}
