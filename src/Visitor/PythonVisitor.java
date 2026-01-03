package Visitor;

import gen.*;
import AST.*;
import org.antlr.v4.runtime.tree.TerminalNode;

public class PythonVisitor extends PythonFlaskParserBaseVisitor<AstNode> {

    @Override
    public PythonFile visitFile_input(PythonFlaskParser.File_inputContext ctx) {
        PythonFile pyFile = new PythonFile();
        if (ctx.stmt() != null) {
            for (PythonFlaskParser.StmtContext stmtCtx : ctx.stmt()) {
                PythonStatement stmt = (PythonStatement) visit(stmtCtx);
                if (stmt != null) pyFile.statements.add(stmt);
            }
        }
        return pyFile;
    }

    @Override
    public PythonStatement visitStmt(PythonFlaskParser.StmtContext ctx) {
        if (ctx.simple_stmt() != null) {
            for (PythonFlaskParser.Small_stmtContext sCtx : ctx.simple_stmt().small_stmt()) {
                PythonStatement stmt = (PythonStatement) visit(sCtx);
                if (stmt != null) return stmt;
            }
        }
        if (ctx.compound_stmt() != null) return (PythonStatement) visit(ctx.compound_stmt());
        return null;
    }

    @Override
    public PythonStatement visitExpr_stmt(PythonFlaskParser.Expr_stmtContext ctx) {
        if (!ctx.ASSIGN().isEmpty() && ctx.testlist_star_expr().size() >= 2) {
            String target = ctx.testlist_star_expr(0).getText();
            Expression value = (Expression) visit(ctx.testlist_star_expr(1));
            int line = ctx.getStart().getLine();
            return new AssignStatement(target, value, line);
        }
        return null;
    }

    @Override
    public Expression visitTestlist_star_expr(PythonFlaskParser.Testlist_star_exprContext ctx) {
        if (ctx.test() != null && !ctx.test().isEmpty()) {
            if (ctx.test().size() == 1) return (Expression) visit(ctx.test(0));
            StringBuilder sb = new StringBuilder();
            for (PythonFlaskParser.TestContext t : ctx.test()) sb.append(t.getText()).append(", ");
            int line = ctx.getStart().getLine();
            return new Name(sb.toString().replaceAll(", $", ""), line);
        }
        return new Name("undefined", ctx.getStart().getLine());
    }

    @Override
    public Expression visitAtom(PythonFlaskParser.AtomContext ctx) {
        int line = ctx.getStart().getLine();
        if (ctx.NUMBER() != null) return new StringLiteral(ctx.NUMBER().getText(), line);
        if (ctx.STRING_LITERAL() != null)
            return new StringLiteral(ctx.STRING_LITERAL().getText().replaceAll("^\"|\"$", ""), line);
        if (ctx.NAME() != null) return new Name(ctx.NAME().getText(), line);
        return new Name(ctx.getText(), line);
    }

    @Override
    public Expression visitAtom_expr(PythonFlaskParser.Atom_exprContext ctx) {
        if (ctx.atom() != null) return (Expression) visit(ctx.atom());
        return new Name(ctx.getText(), ctx.getStart().getLine());
    }

    @Override
    public Expression visitTrailer(PythonFlaskParser.TrailerContext ctx) {
        if (ctx.OPEN_PAREN() != null) {
            Expression callee = (Expression) visit(ctx.getParent().getChild(0));
            CallExpression call = new CallExpression(callee, ctx.getStart().getLine());
            if (ctx.arglist() != null) {
                for (PythonFlaskParser.ArgumentContext argCtx : ctx.arglist().argument()) {
                    call.args.add((Expression) visit(argCtx));
                }
            }
            return call;
        }
        return new Name(ctx.getText(), ctx.getStart().getLine());
    }

    @Override
    public Expression visitArgument(PythonFlaskParser.ArgumentContext ctx) {
        if (ctx.test() != null && !ctx.test().isEmpty()) return (Expression) visit(ctx.test(0));
        return new Name(ctx.getText(), ctx.getStart().getLine());
    }

    @Override
    public PythonStatement visitImport_stmt(PythonFlaskParser.Import_stmtContext ctx) {
        if (ctx.import_from() != null && ctx.import_from().dotted_name() != null) {
            int line = ctx.getStart().getLine();
            ImportStatement stmt = new ImportStatement(ctx.import_from().dotted_name().getText(), line);
            if (ctx.import_from().import_as_names() != null) {
                for (PythonFlaskParser.Import_as_nameContext nameCtx : ctx.import_from().import_as_names().import_as_name()) {
                    if (nameCtx.NAME() != null) {
                        for (TerminalNode tn : nameCtx.NAME()) stmt.names.add(tn.getText());
                    }
                }
            }
            return stmt;
        }
        return null;
    }

    @Override
    public PythonStatement visitFuncdef(PythonFlaskParser.FuncdefContext ctx) {
        int line = ctx.getStart().getLine();
        FunctionDef func = new FunctionDef(ctx.NAME().getText(), line);
        if (ctx.suite() != null && ctx.suite().stmt() != null) {
            for (PythonFlaskParser.StmtContext sCtx : ctx.suite().stmt()) {
                PythonStatement stmt = (PythonStatement) visit(sCtx);
                if (stmt != null) func.body.add(stmt);
            }
        }
        return func;
    }

    @Override
    public PythonStatement visitReturn_stmt(PythonFlaskParser.Return_stmtContext ctx) {
        int line = ctx.getStart().getLine();
        Expression value = null;
        if (ctx.testlist() != null && ctx.testlist().test() != null && !ctx.testlist().test().isEmpty()) {
            value = (Expression) visit(ctx.testlist().test(0));
        }
        return new ReturnStatement(value, line);
    }

    @Override
    public PythonStatement visitIf_stmt(PythonFlaskParser.If_stmtContext ctx) {
        int line = ctx.getStart().getLine();
        Expression cond = (ctx.test() != null && !ctx.test().isEmpty()) ? (Expression) visit(ctx.test(0)) : new Name("true", line);
        IfStatement ifStmt = new IfStatement(cond, line);

        if (ctx.suite(0) != null && ctx.suite(0).stmt() != null) {
            for (PythonFlaskParser.StmtContext sCtx : ctx.suite(0).stmt()) {
                PythonStatement stmt = (PythonStatement) visit(sCtx);
                if (stmt != null) ifStmt.thenBody.add(stmt);
            }
        }

        if (ctx.ELSE() != null && ctx.suite(ctx.suite().size() - 1) != null) {
            PythonFlaskParser.SuiteContext elseSuite = ctx.suite(ctx.suite().size() - 1);
            if (elseSuite.stmt() != null) {
                for (PythonFlaskParser.StmtContext sCtx : elseSuite.stmt()) {
                    PythonStatement stmt = (PythonStatement) visit(sCtx);
                    if (stmt != null) ifStmt.elseBody.add(stmt);
                }
            }
        }
        return ifStmt;
    }
}
