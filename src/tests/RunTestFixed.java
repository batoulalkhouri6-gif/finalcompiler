package tests;

import Visitor.ProjectVisitor;
import AST.Program;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class RunTestFixed {

    private static final Logger logger = Logger.getLogger(RunTestFixed.class.getName());

    public static void main(String[] args) {

        // ← هنا حدد أي اختبار تريد تشغيله: "displayProducts", "addProduct", "productDetails"
        String testName = "displayProducts";

        String pythonFile;
        String htmlFile;

        switch (testName) {
            case "displayProducts":
                pythonFile = "src/tests/displayProducts.py";
                htmlFile = "src/tests/template1.html";
                break;
            case "addProduct":
                pythonFile = "src/tests/addProduct.py";
                htmlFile = "src/tests/template2.html";
                break;
            case "productDetails":
                pythonFile = "src/tests/productDetails.py";
                htmlFile = "src/tests/template3.html";
                break;
            default:
                System.out.println("Unknown test: " + testName);
                return;
        }

        try {
            // قراءة ملفات Python و HTML
            String pythonCode = Files.readString(Paths.get(pythonFile));
            String htmlCode = Files.readString(Paths.get(htmlFile));

            List<String> templates = new ArrayList<>();
            templates.add(htmlCode);

            ProjectVisitor visitor = new ProjectVisitor();
            Program program = visitor.visitFlaskProject(pythonCode, templates);

            System.out.println("--- AST for " + testName + " ---");
            visitor.printProgramAST(program);

        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error running test: " + testName, e);
        }
    }
}
