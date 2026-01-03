// Generated from C:/Users/lenovo/IdeaProjects/FinalCompiler/src/grammar/HtmlJinjaCssParser.g4 by ANTLR 4.13.2
package gen;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link HtmlJinjaCssParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface HtmlJinjaCssParserVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link HtmlJinjaCssParser#template}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTemplate(HtmlJinjaCssParser.TemplateContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlJinjaCssParser#node}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNode(HtmlJinjaCssParser.NodeContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlJinjaCssParser#element}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitElement(HtmlJinjaCssParser.ElementContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlJinjaCssParser#openTag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOpenTag(HtmlJinjaCssParser.OpenTagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlJinjaCssParser#closeTag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCloseTag(HtmlJinjaCssParser.CloseTagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlJinjaCssParser#selfClosingTag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSelfClosingTag(HtmlJinjaCssParser.SelfClosingTagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlJinjaCssParser#attribute}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAttribute(HtmlJinjaCssParser.AttributeContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlJinjaCssParser#jinjaExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitJinjaExpr(HtmlJinjaCssParser.JinjaExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlJinjaCssParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpression(HtmlJinjaCssParser.ExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlJinjaCssParser#jinjaStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitJinjaStmt(HtmlJinjaCssParser.JinjaStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlJinjaCssParser#cssBlock}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCssBlock(HtmlJinjaCssParser.CssBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlJinjaCssParser#cssRule}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCssRule(HtmlJinjaCssParser.CssRuleContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlJinjaCssParser#cssProp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCssProp(HtmlJinjaCssParser.CssPropContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlJinjaCssParser#cssValue}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCssValue(HtmlJinjaCssParser.CssValueContext ctx);
}