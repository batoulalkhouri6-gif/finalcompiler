package AST;

public interface AstNode {
    // اسم العقدة
    default String getNodeName() {
        return this.getClass().getSimpleName();
    }

    // رقم السطر (يمكن لكل عقدة تعيينه في الـ Visitor)
    default int getLineNumber() {
        return -1;
    }

    // طريقة لتمثيل العقدة كسلسلة مع CustomStringBuilder
    String toString(CustomStringBuilder sb);
}
