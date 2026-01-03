// Generated from C:/Users/lenovo/IdeaProjects/FinalCompiler/src/grammar/HtmlJinjaCssParser.g4 by ANTLR 4.13.2
package gen;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link HtmlJinjaCssParser}.
 */
public interface HtmlJinjaCssParserListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link HtmlJinjaCssParser#template}.
	 * @param ctx the parse tree
	 */
	void enterTemplate(HtmlJinjaCssParser.TemplateContext ctx);
	/**
	 * Exit a parse tree produced by {@link HtmlJinjaCssParser#template}.
	 * @param ctx the parse tree
	 */
	void exitTemplate(HtmlJinjaCssParser.TemplateContext ctx);
	/**
	 * Enter a parse tree produced by {@link HtmlJinjaCssParser#node}.
	 * @param ctx the parse tree
	 */
	void enterNode(HtmlJinjaCssParser.NodeContext ctx);
	/**
	 * Exit a parse tree produced by {@link HtmlJinjaCssParser#node}.
	 * @param ctx the parse tree
	 */
	void exitNode(HtmlJinjaCssParser.NodeContext ctx);
	/**
	 * Enter a parse tree produced by {@link HtmlJinjaCssParser#element}.
	 * @param ctx the parse tree
	 */
	void enterElement(HtmlJinjaCssParser.ElementContext ctx);
	/**
	 * Exit a parse tree produced by {@link HtmlJinjaCssParser#element}.
	 * @param ctx the parse tree
	 */
	void exitElement(HtmlJinjaCssParser.ElementContext ctx);
	/**
	 * Enter a parse tree produced by {@link HtmlJinjaCssParser#openTag}.
	 * @param ctx the parse tree
	 */
	void enterOpenTag(HtmlJinjaCssParser.OpenTagContext ctx);
	/**
	 * Exit a parse tree produced by {@link HtmlJinjaCssParser#openTag}.
	 * @param ctx the parse tree
	 */
	void exitOpenTag(HtmlJinjaCssParser.OpenTagContext ctx);
	/**
	 * Enter a parse tree produced by {@link HtmlJinjaCssParser#closeTag}.
	 * @param ctx the parse tree
	 */
	void enterCloseTag(HtmlJinjaCssParser.CloseTagContext ctx);
	/**
	 * Exit a parse tree produced by {@link HtmlJinjaCssParser#closeTag}.
	 * @param ctx the parse tree
	 */
	void exitCloseTag(HtmlJinjaCssParser.CloseTagContext ctx);
	/**
	 * Enter a parse tree produced by {@link HtmlJinjaCssParser#selfClosingTag}.
	 * @param ctx the parse tree
	 */
	void enterSelfClosingTag(HtmlJinjaCssParser.SelfClosingTagContext ctx);
	/**
	 * Exit a parse tree produced by {@link HtmlJinjaCssParser#selfClosingTag}.
	 * @param ctx the parse tree
	 */
	void exitSelfClosingTag(HtmlJinjaCssParser.SelfClosingTagContext ctx);
	/**
	 * Enter a parse tree produced by {@link HtmlJinjaCssParser#attribute}.
	 * @param ctx the parse tree
	 */
	void enterAttribute(HtmlJinjaCssParser.AttributeContext ctx);
	/**
	 * Exit a parse tree produced by {@link HtmlJinjaCssParser#attribute}.
	 * @param ctx the parse tree
	 */
	void exitAttribute(HtmlJinjaCssParser.AttributeContext ctx);
	/**
	 * Enter a parse tree produced by {@link HtmlJinjaCssParser#jinjaExpr}.
	 * @param ctx the parse tree
	 */
	void enterJinjaExpr(HtmlJinjaCssParser.JinjaExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link HtmlJinjaCssParser#jinjaExpr}.
	 * @param ctx the parse tree
	 */
	void exitJinjaExpr(HtmlJinjaCssParser.JinjaExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link HtmlJinjaCssParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpression(HtmlJinjaCssParser.ExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link HtmlJinjaCssParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpression(HtmlJinjaCssParser.ExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link HtmlJinjaCssParser#jinjaStmt}.
	 * @param ctx the parse tree
	 */
	void enterJinjaStmt(HtmlJinjaCssParser.JinjaStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link HtmlJinjaCssParser#jinjaStmt}.
	 * @param ctx the parse tree
	 */
	void exitJinjaStmt(HtmlJinjaCssParser.JinjaStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link HtmlJinjaCssParser#cssBlock}.
	 * @param ctx the parse tree
	 */
	void enterCssBlock(HtmlJinjaCssParser.CssBlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link HtmlJinjaCssParser#cssBlock}.
	 * @param ctx the parse tree
	 */
	void exitCssBlock(HtmlJinjaCssParser.CssBlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link HtmlJinjaCssParser#cssRule}.
	 * @param ctx the parse tree
	 */
	void enterCssRule(HtmlJinjaCssParser.CssRuleContext ctx);
	/**
	 * Exit a parse tree produced by {@link HtmlJinjaCssParser#cssRule}.
	 * @param ctx the parse tree
	 */
	void exitCssRule(HtmlJinjaCssParser.CssRuleContext ctx);
	/**
	 * Enter a parse tree produced by {@link HtmlJinjaCssParser#cssProp}.
	 * @param ctx the parse tree
	 */
	void enterCssProp(HtmlJinjaCssParser.CssPropContext ctx);
	/**
	 * Exit a parse tree produced by {@link HtmlJinjaCssParser#cssProp}.
	 * @param ctx the parse tree
	 */
	void exitCssProp(HtmlJinjaCssParser.CssPropContext ctx);
	/**
	 * Enter a parse tree produced by {@link HtmlJinjaCssParser#cssValue}.
	 * @param ctx the parse tree
	 */
	void enterCssValue(HtmlJinjaCssParser.CssValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link HtmlJinjaCssParser#cssValue}.
	 * @param ctx the parse tree
	 */
	void exitCssValue(HtmlJinjaCssParser.CssValueContext ctx);
}