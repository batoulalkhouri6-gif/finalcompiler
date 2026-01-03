package AST;

import java.util.List;

public class CustomStringBuilder {
    private final StringBuilder sb = new StringBuilder();
    private int indentLevel = 0;
    private static final String INDENT = "    ";

    // ===================== Scope =====================
    public CustomStringBuilder openScope(String text) {
        appendIndented(text + " {\n");
        indentLevel++;
        return this;
    }

    public CustomStringBuilder closeScope() {
        indentLevel--;
        appendIndented("}\n");
        return this;
    }

    // ===================== Indent =====================
    public CustomStringBuilder appendIndented(String text) {
        for (int i = 0; i < indentLevel; i++) sb.append(INDENT);
        sb.append(text);
        return this;
    }

    // ===================== Append =====================
    public CustomStringBuilder append(Object obj) {
        if (obj instanceof AstNode) {
            AstNode node = (AstNode) obj;
            // عرض العقدة مع الاسم ورقم السطر
            appendIndented("[" + node.getNodeName() + " | line " + node.getLineNumber() + "] ");
            sb.append(obj.toString() + "\n");
        } else if (obj instanceof List<?>) {
            List<?> list = (List<?>) obj;
            for (Object item : list) {
                if (item != null) append(item);
            }
        } else if (obj != null) {
            appendIndented(obj.toString() + "\n");
        }
        return this;
    }

    public CustomStringBuilder appendLine(String text) {
        appendIndented(text + "\n");
        return this;
    }

    public CustomStringBuilder appendWithoutNewline(Object obj) {
        if (obj != null) sb.append(obj.toString());
        return this;
    }

    @Override
    public String toString() {
        return sb.toString();
    }
}
