package SymbolTable;

import java.util.LinkedHashMap;
import java.util.Map;

public class SymbolTable {

    private Map<String, Symbol> symbols = new LinkedHashMap<>();

    // إضافة رمز
    public void addSymbol(Symbol symbol) {
        symbols.put(symbol.getName(), symbol);
    }

    // البحث عن رمز
    public Symbol lookup(String name) {
        return symbols.get(name);
    }

    // طباعة جدول الرموز
    public void print() {
        System.out.println("Symbol Table {");
        for (Symbol symbol : symbols.values()) {
            System.out.println("  " + symbol);
        }
        System.out.println("}");
    }
}
