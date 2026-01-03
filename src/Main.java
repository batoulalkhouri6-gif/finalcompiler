import Visitor.ProjectVisitor;
import AST.Program;
import SymbolTable.Symbol;
import SymbolTable.SymbolTable;

import java.awt.Desktop;
import java.io.File;
import java.io.FileWriter;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        try {
            // ملفات بايثون للاختبارات
            List<String> pythonFiles = List.of(
                    "src/tests/displayProducts.py",
                    "src/tests/addProduct.py",
                    "src/tests/productDetails.py"
            );

            // ملفات HTML للاختبارات
            List<String> htmlFiles = List.of(
                    "src/tests/template1.html",
                    "src/tests/template2.html",
                    "src/tests/template3.html"
            );

            // أسماء الاختبارات
            List<String> testNames = List.of(
                    "displayProducts",
                    "addProduct",
                    "productDetails"
            );

            // إنشاء الزائر
            ProjectVisitor visitor = new ProjectVisitor();

            for (int i = 0; i < pythonFiles.size(); i++) {
                String testName = testNames.get(i);

                System.out.println("\n===============================");
                System.out.println(" Running Test: " + testName);
                System.out.println("===============================\n");

                // قراءة الملفات
                String pythonCode = Files.readString(Paths.get(pythonFiles.get(i)));
                String htmlCode = Files.readString(Paths.get(htmlFiles.get(i)));

                List<String> templates = new ArrayList<>();
                templates.add(htmlCode);

                // إنشاء AST
                Program program = visitor.visitFlaskProject(pythonCode, templates);

                // طباعة AST
                System.out.println("--- AST ---");
                visitor.printProgramAST(program);

                // إنشاء جدول الرموز وعرضه
                System.out.println("--- Symbol Table ---");
                SymbolTable globalScope = new SymbolTable();
                globalScope.addSymbol(new Symbol(testName, "variable", 1));
                globalScope.print();

                // ------------------------------
                // توليد HTML وفتح المتصفح
                // ------------------------------
                String finalHtml = htmlCode;

                // استبدال بيانات المنتجات اعتمادًا على كل اختبار
                switch (testName) {
                    case "displayProducts":
                        finalHtml = finalHtml
                                .replace("{{ product.name }}", "Laptop")
                                .replace("{{ product.price }}", "1200")
                                .replace("{{ product.image }}", "images/laptop.png");
                        break;
                    case "addProduct":
                        finalHtml = finalHtml
                                .replace("{{ new_product.name }}", "Monitor")
                                .replace("{{ new_product.price }}", "200")
                                .replace("{{ new_product.image }}", "images/monitor.png");
                        break;
                    case "productDetails":
                        finalHtml = finalHtml
                                .replace("{{ product.name }}", "Laptop")
                                .replace("{{ product.price }}", "1200")
                                .replace("{{ product.details }}", "High performance laptop")
                                .replace("{{ product.image }}", "images/laptop.png");
                        break;
                }

                // حفظ الملف
                String outputFileName = "out/" + testName + ".html";
                File outFile = new File(outputFileName);
                outFile.getParentFile().mkdirs(); // إنشاء المجلد out إذا لم يكن موجود
                try (FileWriter writer = new FileWriter(outFile)) {
                    writer.write(finalHtml);
                }

                // فتح المتصفح
                if (Desktop.isDesktopSupported()) {
                    Desktop.getDesktop().browse(outFile.toURI());
                }

                System.out.println("Generated HTML for " + testName + ": " + outputFileName + "\n");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
