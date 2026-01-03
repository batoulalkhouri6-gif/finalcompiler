package AST;

public interface Expression extends AstNode {
    String getNodeName();
    int getLineNumber();

    // لتحويل العقدة إلى نص منسق
    String toString(CustomStringBuilder sb);
}