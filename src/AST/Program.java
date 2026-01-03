package AST;

import java.util.ArrayList;
import java.util.List;

public class Program implements AstNode {
    public String nodeName;    // اسم العقدة
    public int lineNumber;     // رقم السطر (يمكن ضبطه 0 هنا لأنه root)

    public PythonFile pythonFile = new PythonFile();
    public List<Template> templates = new ArrayList<>();

    public Program() {
        this.nodeName = "Program";
        this.lineNumber = 0; // root، يمكن تغييره لاحقًا إذا أردت تتبع السطر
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
        sb.append(pythonFile);
        sb.append(templates);
        sb.appendLine("}");
        return sb.toString();
    }

    @Override
    public String toString() {
        return toString(new CustomStringBuilder());
    }
}
