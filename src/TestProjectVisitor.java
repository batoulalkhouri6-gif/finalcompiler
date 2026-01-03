import AST.*;
import Visitor.*;
import java.util.List;
import java.util.ArrayList;

public class TestProjectVisitor {
    public static void main(String[] args) {

        String pythonCode =
                "from flask import Flask, render_template_string\n" +
                "app = Flask(name)\n" +
                "@app.route('/')\n" +
                "def index():\n" +
                "    template = '<h1>Hello {{ username }}</h1>'\n" +
                "    return render_template_string(template)\n";


        List<String> htmlTemplates = new ArrayList<>();
        htmlTemplates.add("<h1>Hello {{ username }}</h1>");
        htmlTemplates.add("<ul>\n" +
                "    {% for item in items %}\n" +
                "        <li>{{ item }}</li>\n" +
                "    {% endfor %}\n" +
                "</ul>");


        ProjectVisitor visitor = new ProjectVisitor();
        Program programAst = visitor.visitFlaskProject(pythonCode, htmlTemplates);

        // طباعة الشجرة
        visitor.printProgramAST(programAst);
    }
}
