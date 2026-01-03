package Visitor;

import gen.*;
import gen.*;
import AST.*;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;
import java.util.ArrayList;
import java.util.List;

public class ProjectVisitor {

    private PythonVisitor pythonVisitor = new PythonVisitor();
    private HtmlVisitor htmlVisitor = new HtmlVisitor();

    // ================= Flask Project =================
    public Program visitFlaskProject(String pythonCode, List<String> htmlTemplates) {
        Program program = new Program();
        program.templates = new ArrayList<>();

        // ================= Python =================
        try {
            PythonFlaskLexer pyLexer = new PythonFlaskLexer(CharStreams.fromString(pythonCode));
            CommonTokenStream pyTokens = new CommonTokenStream(pyLexer);
            PythonFlaskParser pyParser = new PythonFlaskParser(pyTokens);

            PythonFlaskParser.File_inputContext pyTree = pyParser.file_input();
            PythonFile pyFile = pythonVisitor.visitFile_input(pyTree);
            program.pythonFile = pyFile;
        } catch (Exception e) {
            System.err.println("Error parsing Python code:");
            e.printStackTrace();
        }

        // ================= HTML Templates =================
        for (String templateCode : htmlTemplates) {
            try {
                HtmlJinjaCssLexer htmlLexer = new HtmlJinjaCssLexer(CharStreams.fromString(templateCode));
                CommonTokenStream htmlTokens = new CommonTokenStream(htmlLexer);
                HtmlJinjaCssParser htmlParser = new HtmlJinjaCssParser(htmlTokens);

                HtmlJinjaCssParser.TemplateContext tplCtx = htmlParser.template();
                TemplateNode node = htmlVisitor.visitTemplate(tplCtx);

                // تأكد أن القائمة تحتوي على Template فقط
                if (node instanceof Template) {
                    program.templates.add((Template) node);
                } else {
                    Template tmp = new Template();
                    tmp.nodes.add(node);
                    program.templates.add(tmp);
                }
            } catch (Exception e) {
                System.err.println("Error parsing HTML template:");
                e.printStackTrace();
            }
        }

        return program;
    }

    // ================= Print AST =================
    public void printProgramAST(Program program) {
        System.out.println("Program {");

        // PythonFile
        if (program.pythonFile != null) {
            System.out.println("  PythonFile {");
            for (PythonStatement stmt : program.pythonFile.statements) {
                printPythonStatement(stmt, "    ");
            }
            System.out.println("  }");
        }

        // Templates
        int count = 1;
        for (Template tpl : program.templates) {
            System.out.println("  Template #" + count + " {");
            printTemplateNode(tpl, "    ");
            System.out.println("  }");
            count++;
        }

        System.out.println("}");
    }

    // ================= Print PythonStatement =================
    private void printPythonStatement(PythonStatement stmt, String indent) {
        if (stmt instanceof AssignStatement) {
            AssignStatement assign = (AssignStatement) stmt;
            System.out.println(indent + assign.target + " = " + assign.value);
        } else if (stmt instanceof FunctionDef) {
            FunctionDef func = (FunctionDef) stmt;
            System.out.println(indent + "def " + func.name + "():");
            if (func.body != null) {
                for (PythonStatement s : func.body) {
                    printPythonStatement(s, indent + "  ");
                }
            }
        } else if (stmt instanceof ReturnStatement) {
            ReturnStatement ret = (ReturnStatement) stmt;
            System.out.println(indent + "return " + ret.value);
        } else if (stmt != null) {
            System.out.println(indent + stmt);
        }
    }

    // ================= Print TemplateNode =================
    private void printTemplateNode(TemplateNode node, String indent) {
        if (node instanceof Template) {
            Template template = (Template) node;
            if (template.nodes != null) {
                for (TemplateNode n : template.nodes) {
                    printTemplateNode(n, indent + "  ");
                }
            }
        } else if (node instanceof Element) {
            Element el = (Element) node;
            System.out.println(indent + "<" + el.tagName + ">");
            if (el.children != null) {
                for (TemplateNode child : el.children) {
                    printTemplateNode(child, indent + "  ");
                }
            }
            System.out.println(indent + "</" + el.tagName + ">");
        } else if (node instanceof Text) {
            Text text = (Text) node;
            System.out.println(indent + "Text: \"" + text.content + "\"");
        } else if (node instanceof JinjaExpression) {
            JinjaExpression jinja = (JinjaExpression) node;
            System.out.println(indent + "JinjaExpr: \"" + jinja.expression + "\"");
        } else if (node instanceof JinjaForStatement) {
            JinjaForStatement loop = (JinjaForStatement) node;
            System.out.println(indent + "JinjaFor: " + loop.loopVar + " in " + loop.iterable);
            if (loop.body != null) {
                for (TemplateNode child : loop.body) {
                    printTemplateNode(child, indent + "  ");
                }
            }
        } else if (node != null) {
            System.out.println(indent + "Unknown Node: " + node);
        }
    }
}
