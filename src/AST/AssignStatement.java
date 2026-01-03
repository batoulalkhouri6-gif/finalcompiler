package AST;

public class AssignStatement implements PythonStatement {
    public String nodeName;   // اسم العقدة
    public int lineNumber;    // رقم السطر
    public String target;
    public Expression value;

    public AssignStatement(String target, Expression value, int line) {
        this.nodeName = "AssignStatement";
        this.lineNumber = -1; // سيتم تعيينه من الـ Visitor لاحقاً
        this.target = target;
        this.value = value;
    }

    // Setter لتعيين رقم السطر من الـ Visitor
    public void setLineNumber(int lineNumber) {
        this.lineNumber = lineNumber;
    }

    @Override
    public String toString(CustomStringBuilder sb) {
        sb.appendLine(nodeName + " (line " + lineNumber + "): " + target + " = " + value);
        return sb.toString();
    }

    @Override
    public String toString() {
        return nodeName + " (line " + lineNumber + "): " + target + " = " + value;
    }
}
