// Generated from C:/Users/lenovo/IdeaProjects/FinalCompiler/src/grammar/PythonFlaskParser.g4 by ANTLR 4.13.2
package gen;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link PythonFlaskParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface PythonFlaskParserVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#single_input}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSingle_input(PythonFlaskParser.Single_inputContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#file_input}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFile_input(PythonFlaskParser.File_inputContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#eval_input}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEval_input(PythonFlaskParser.Eval_inputContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#decorator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDecorator(PythonFlaskParser.DecoratorContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#decorators}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDecorators(PythonFlaskParser.DecoratorsContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#decorated}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDecorated(PythonFlaskParser.DecoratedContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#async_funcdef}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAsync_funcdef(PythonFlaskParser.Async_funcdefContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#funcdef}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFuncdef(PythonFlaskParser.FuncdefContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#parameters}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParameters(PythonFlaskParser.ParametersContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#typedargslist}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTypedargslist(PythonFlaskParser.TypedargslistContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#tfpdef}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTfpdef(PythonFlaskParser.TfpdefContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#vfpdef}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVfpdef(PythonFlaskParser.VfpdefContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#varargslist}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarargslist(PythonFlaskParser.VarargslistContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#stmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStmt(PythonFlaskParser.StmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#simple_stmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSimple_stmt(PythonFlaskParser.Simple_stmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#small_stmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSmall_stmt(PythonFlaskParser.Small_stmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#expr_stmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpr_stmt(PythonFlaskParser.Expr_stmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#annassign}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAnnassign(PythonFlaskParser.AnnassignContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#testlist_star_expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTestlist_star_expr(PythonFlaskParser.Testlist_star_exprContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#augassign}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAugassign(PythonFlaskParser.AugassignContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#del_stmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDel_stmt(PythonFlaskParser.Del_stmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#pass_stmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPass_stmt(PythonFlaskParser.Pass_stmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#flow_stmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFlow_stmt(PythonFlaskParser.Flow_stmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#break_stmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBreak_stmt(PythonFlaskParser.Break_stmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#continue_stmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitContinue_stmt(PythonFlaskParser.Continue_stmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#return_stmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReturn_stmt(PythonFlaskParser.Return_stmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#yield_stmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitYield_stmt(PythonFlaskParser.Yield_stmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#raise_stmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRaise_stmt(PythonFlaskParser.Raise_stmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#import_stmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImport_stmt(PythonFlaskParser.Import_stmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#import_name}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImport_name(PythonFlaskParser.Import_nameContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#import_from}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImport_from(PythonFlaskParser.Import_fromContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#import_as_name}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImport_as_name(PythonFlaskParser.Import_as_nameContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#dotted_as_name}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDotted_as_name(PythonFlaskParser.Dotted_as_nameContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#dotted_as_names}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDotted_as_names(PythonFlaskParser.Dotted_as_namesContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#import_as_names}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImport_as_names(PythonFlaskParser.Import_as_namesContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#dotted_name}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDotted_name(PythonFlaskParser.Dotted_nameContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#global_stmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGlobal_stmt(PythonFlaskParser.Global_stmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#nonlocal_stmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNonlocal_stmt(PythonFlaskParser.Nonlocal_stmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#assert_stmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssert_stmt(PythonFlaskParser.Assert_stmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#compound_stmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCompound_stmt(PythonFlaskParser.Compound_stmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#async_stmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAsync_stmt(PythonFlaskParser.Async_stmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#if_stmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIf_stmt(PythonFlaskParser.If_stmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#while_stmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWhile_stmt(PythonFlaskParser.While_stmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#for_stmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFor_stmt(PythonFlaskParser.For_stmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#try_stmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTry_stmt(PythonFlaskParser.Try_stmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#with_stmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWith_stmt(PythonFlaskParser.With_stmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#with_item}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWith_item(PythonFlaskParser.With_itemContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#except_clause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExcept_clause(PythonFlaskParser.Except_clauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#suite}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSuite(PythonFlaskParser.SuiteContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#test}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTest(PythonFlaskParser.TestContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#test_nocond}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTest_nocond(PythonFlaskParser.Test_nocondContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#lambdef}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLambdef(PythonFlaskParser.LambdefContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#lambdef_nocond}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLambdef_nocond(PythonFlaskParser.Lambdef_nocondContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#or_test}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOr_test(PythonFlaskParser.Or_testContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#and_test}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAnd_test(PythonFlaskParser.And_testContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#not_test}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNot_test(PythonFlaskParser.Not_testContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#comparison}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComparison(PythonFlaskParser.ComparisonContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#comp_op}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComp_op(PythonFlaskParser.Comp_opContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#star_expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStar_expr(PythonFlaskParser.Star_exprContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpr(PythonFlaskParser.ExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#xor_expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitXor_expr(PythonFlaskParser.Xor_exprContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#and_expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAnd_expr(PythonFlaskParser.And_exprContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#shift_expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitShift_expr(PythonFlaskParser.Shift_exprContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#arith_expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArith_expr(PythonFlaskParser.Arith_exprContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#term}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTerm(PythonFlaskParser.TermContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#factor}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFactor(PythonFlaskParser.FactorContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#power}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPower(PythonFlaskParser.PowerContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#atom_expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAtom_expr(PythonFlaskParser.Atom_exprContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#atom}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAtom(PythonFlaskParser.AtomContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#testlist_comp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTestlist_comp(PythonFlaskParser.Testlist_compContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#trailer}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTrailer(PythonFlaskParser.TrailerContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#subscriptlist}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSubscriptlist(PythonFlaskParser.SubscriptlistContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#subscript}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSubscript(PythonFlaskParser.SubscriptContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#sliceop}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSliceop(PythonFlaskParser.SliceopContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#exprlist}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprlist(PythonFlaskParser.ExprlistContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#testlist}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTestlist(PythonFlaskParser.TestlistContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#dictorsetmaker}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDictorsetmaker(PythonFlaskParser.DictorsetmakerContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#classdef}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassdef(PythonFlaskParser.ClassdefContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#arglist}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArglist(PythonFlaskParser.ArglistContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#argument}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArgument(PythonFlaskParser.ArgumentContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#comp_iter}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComp_iter(PythonFlaskParser.Comp_iterContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#comp_for}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComp_for(PythonFlaskParser.Comp_forContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#comp_if}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComp_if(PythonFlaskParser.Comp_ifContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonFlaskParser#yield_expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitYield_expr(PythonFlaskParser.Yield_exprContext ctx);
}