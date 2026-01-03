package Visitor;

import gen.*;
import AST.*;
import org.antlr.v4.runtime.tree.TerminalNode;

public class HtmlVisitor extends HtmlJinjaCssParserBaseVisitor<TemplateNode> {

    // ================= ROOT =================
    @Override
    public TemplateNode visitTemplate(HtmlJinjaCssParser.TemplateContext ctx) {
        Template template = new Template(ctx.getStart().getLine(), "Template");
        for (HtmlJinjaCssParser.NodeContext nodeCtx : ctx.node()) {
            TemplateNode node = visitNode(nodeCtx);
            if (node != null) template.nodes.add(node);
        }
        return template;
    }

    // ================= NODES =================
    @Override
    public TemplateNode visitNode(HtmlJinjaCssParser.NodeContext ctx) {
        if (ctx.element() != null) return visitElement(ctx.element());
        if (ctx.jinjaExpr() != null) return visitJinjaExpr(ctx.jinjaExpr());
        if (ctx.jinjaStmt() != null) return visitJinjaStmt(ctx.jinjaStmt());
        if (ctx.HTML_TEXT() != null)
            return new Text(ctx.HTML_TEXT().getText(), ctx.getStart().getLine(), "Text");
        if (ctx.STYLE_OPEN() != null && ctx.cssBlock() != null) {
            return new Text(ctx.getText(), ctx.getStart().getLine(), "StyleText");
        }
        return null;
    }

    // ================= HTML =================
    @Override
    public Element visitElement(HtmlJinjaCssParser.ElementContext ctx) {
        Element el;
        if (ctx.openTag() != null) {
            el = new Element(ctx.openTag().IDENT().getText(), ctx.getStart().getLine());
            // Attributes
            for (HtmlJinjaCssParser.AttributeContext attrCtx : ctx.openTag().attribute()) {
                String name = attrCtx.IDENT().getText();
                String value = attrCtx.STRING().getText().replaceAll("^\"|\"$", "");
                el.attributes.add(new Attribute(name, value, attrCtx.getStart().getLine()));
            }
            // Children
            for (HtmlJinjaCssParser.NodeContext childCtx : ctx.node()) {
                TemplateNode child = visitNode(childCtx);
                if (child != null) el.children.add(child);
            }
        } else {
            el = new Element(ctx.selfClosingTag().IDENT().getText(), ctx.getStart().getLine());
            for (HtmlJinjaCssParser.AttributeContext attrCtx : ctx.selfClosingTag().attribute()) {
                String name = attrCtx.IDENT().getText();
                String value = attrCtx.STRING().getText().replaceAll("^\"|\"$", "");
                el.attributes.add(new Attribute(name, value, attrCtx.getStart().getLine()));
            }
        }
        return el;
    }

    // ================= JINJA EXPRESSIONS =================
    @Override
    public JinjaExpression visitJinjaExpr(HtmlJinjaCssParser.JinjaExprContext ctx) {
        return new JinjaExpression(ctx.expression().getText(), ctx.getStart().getLine(), "JinjaExpr");
    }

    // ================= JINJA STATEMENTS =================
    @Override
    public TemplateNode visitJinjaStmt(HtmlJinjaCssParser.JinjaStmtContext ctx) {
        if (ctx.FOR() != null) {
            String loopVar = ctx.EXPR_ID(0).getText();
            String iterable = ctx.EXPR_ID(1).getText();
            JinjaForStatement stmt = new JinjaForStatement(loopVar, iterable, ctx.getStart().getLine());

            for (HtmlJinjaCssParser.NodeContext nCtx : ctx.node()) {
                TemplateNode child = visitNode(nCtx);
                if (child != null) stmt.body.add(child);
            }
            return stmt;
        } else if (ctx.IF() != null) {

        }
        return null;
    }
}
