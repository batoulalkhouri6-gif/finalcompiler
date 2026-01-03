package SymbolTable;

public class Symbol {

    private String name;        // اسم الرمز
    private String type;        // Variable / Function
    private int lineNumber;     // رقم السطر

    public Symbol(String name, String type, int lineNumber) {
        this.name = name;
        this.type = type;
        this.lineNumber = lineNumber;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public int getLineNumber() {
        return lineNumber;
    }

    @Override
    public String toString() {
        return "[" + type + "] " + name + " (line " + lineNumber + ")";
    }
}
