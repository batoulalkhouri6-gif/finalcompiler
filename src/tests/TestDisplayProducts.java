package tests;
import Visitor.*;
import AST.*;
import SymbolTable.*;
import gen.*;
import org.antlr.v4.runtime.*;
import java.nio.file.*;
import java.util.*;
import java.util.Arrays;
import java.util.List;



public class TestDisplayProducts {
    public static void main(String[] args) throws Exception {
        // قراءة كود Python
        String pythonCode = Files.readString(Paths.get("tests/displayProducts.py"));

        // قراءة قالب HTML
        String templateCode = Files.readString(Paths.get("tests/template1.html"));

        // بناء AST
        ProjectVisitor visitor = new ProjectVisitor();
        Program program = visitor.visitFlaskProject(pythonCode, Arrays.asList(templateCode));

        // طباعة AST
        visitor.printProgramAST(program);

        // طباعة Symbol Table
        SymbolTable globalScope = new SymbolTable();

        globalScope.addSymbol(new Symbol("products", "variable", 1));
        globalScope.print();
    }
}
