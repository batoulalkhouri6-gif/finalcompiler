// Generated from C:/Users/lenovo/IdeaProjects/FinalCompiler/src/grammar/PythonFlaskParser.g4 by ANTLR 4.13.2
package gen;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link PythonFlaskParser}.
 */
public interface PythonFlaskParserListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#single_input}.
	 * @param ctx the parse tree
	 */
	void enterSingle_input(PythonFlaskParser.Single_inputContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#single_input}.
	 * @param ctx the parse tree
	 */
	void exitSingle_input(PythonFlaskParser.Single_inputContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#file_input}.
	 * @param ctx the parse tree
	 */
	void enterFile_input(PythonFlaskParser.File_inputContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#file_input}.
	 * @param ctx the parse tree
	 */
	void exitFile_input(PythonFlaskParser.File_inputContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#eval_input}.
	 * @param ctx the parse tree
	 */
	void enterEval_input(PythonFlaskParser.Eval_inputContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#eval_input}.
	 * @param ctx the parse tree
	 */
	void exitEval_input(PythonFlaskParser.Eval_inputContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#decorator}.
	 * @param ctx the parse tree
	 */
	void enterDecorator(PythonFlaskParser.DecoratorContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#decorator}.
	 * @param ctx the parse tree
	 */
	void exitDecorator(PythonFlaskParser.DecoratorContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#decorators}.
	 * @param ctx the parse tree
	 */
	void enterDecorators(PythonFlaskParser.DecoratorsContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#decorators}.
	 * @param ctx the parse tree
	 */
	void exitDecorators(PythonFlaskParser.DecoratorsContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#decorated}.
	 * @param ctx the parse tree
	 */
	void enterDecorated(PythonFlaskParser.DecoratedContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#decorated}.
	 * @param ctx the parse tree
	 */
	void exitDecorated(PythonFlaskParser.DecoratedContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#async_funcdef}.
	 * @param ctx the parse tree
	 */
	void enterAsync_funcdef(PythonFlaskParser.Async_funcdefContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#async_funcdef}.
	 * @param ctx the parse tree
	 */
	void exitAsync_funcdef(PythonFlaskParser.Async_funcdefContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#funcdef}.
	 * @param ctx the parse tree
	 */
	void enterFuncdef(PythonFlaskParser.FuncdefContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#funcdef}.
	 * @param ctx the parse tree
	 */
	void exitFuncdef(PythonFlaskParser.FuncdefContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#parameters}.
	 * @param ctx the parse tree
	 */
	void enterParameters(PythonFlaskParser.ParametersContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#parameters}.
	 * @param ctx the parse tree
	 */
	void exitParameters(PythonFlaskParser.ParametersContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#typedargslist}.
	 * @param ctx the parse tree
	 */
	void enterTypedargslist(PythonFlaskParser.TypedargslistContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#typedargslist}.
	 * @param ctx the parse tree
	 */
	void exitTypedargslist(PythonFlaskParser.TypedargslistContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#tfpdef}.
	 * @param ctx the parse tree
	 */
	void enterTfpdef(PythonFlaskParser.TfpdefContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#tfpdef}.
	 * @param ctx the parse tree
	 */
	void exitTfpdef(PythonFlaskParser.TfpdefContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#vfpdef}.
	 * @param ctx the parse tree
	 */
	void enterVfpdef(PythonFlaskParser.VfpdefContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#vfpdef}.
	 * @param ctx the parse tree
	 */
	void exitVfpdef(PythonFlaskParser.VfpdefContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#varargslist}.
	 * @param ctx the parse tree
	 */
	void enterVarargslist(PythonFlaskParser.VarargslistContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#varargslist}.
	 * @param ctx the parse tree
	 */
	void exitVarargslist(PythonFlaskParser.VarargslistContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#stmt}.
	 * @param ctx the parse tree
	 */
	void enterStmt(PythonFlaskParser.StmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#stmt}.
	 * @param ctx the parse tree
	 */
	void exitStmt(PythonFlaskParser.StmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#simple_stmt}.
	 * @param ctx the parse tree
	 */
	void enterSimple_stmt(PythonFlaskParser.Simple_stmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#simple_stmt}.
	 * @param ctx the parse tree
	 */
	void exitSimple_stmt(PythonFlaskParser.Simple_stmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#small_stmt}.
	 * @param ctx the parse tree
	 */
	void enterSmall_stmt(PythonFlaskParser.Small_stmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#small_stmt}.
	 * @param ctx the parse tree
	 */
	void exitSmall_stmt(PythonFlaskParser.Small_stmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#expr_stmt}.
	 * @param ctx the parse tree
	 */
	void enterExpr_stmt(PythonFlaskParser.Expr_stmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#expr_stmt}.
	 * @param ctx the parse tree
	 */
	void exitExpr_stmt(PythonFlaskParser.Expr_stmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#annassign}.
	 * @param ctx the parse tree
	 */
	void enterAnnassign(PythonFlaskParser.AnnassignContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#annassign}.
	 * @param ctx the parse tree
	 */
	void exitAnnassign(PythonFlaskParser.AnnassignContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#testlist_star_expr}.
	 * @param ctx the parse tree
	 */
	void enterTestlist_star_expr(PythonFlaskParser.Testlist_star_exprContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#testlist_star_expr}.
	 * @param ctx the parse tree
	 */
	void exitTestlist_star_expr(PythonFlaskParser.Testlist_star_exprContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#augassign}.
	 * @param ctx the parse tree
	 */
	void enterAugassign(PythonFlaskParser.AugassignContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#augassign}.
	 * @param ctx the parse tree
	 */
	void exitAugassign(PythonFlaskParser.AugassignContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#del_stmt}.
	 * @param ctx the parse tree
	 */
	void enterDel_stmt(PythonFlaskParser.Del_stmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#del_stmt}.
	 * @param ctx the parse tree
	 */
	void exitDel_stmt(PythonFlaskParser.Del_stmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#pass_stmt}.
	 * @param ctx the parse tree
	 */
	void enterPass_stmt(PythonFlaskParser.Pass_stmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#pass_stmt}.
	 * @param ctx the parse tree
	 */
	void exitPass_stmt(PythonFlaskParser.Pass_stmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#flow_stmt}.
	 * @param ctx the parse tree
	 */
	void enterFlow_stmt(PythonFlaskParser.Flow_stmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#flow_stmt}.
	 * @param ctx the parse tree
	 */
	void exitFlow_stmt(PythonFlaskParser.Flow_stmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#break_stmt}.
	 * @param ctx the parse tree
	 */
	void enterBreak_stmt(PythonFlaskParser.Break_stmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#break_stmt}.
	 * @param ctx the parse tree
	 */
	void exitBreak_stmt(PythonFlaskParser.Break_stmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#continue_stmt}.
	 * @param ctx the parse tree
	 */
	void enterContinue_stmt(PythonFlaskParser.Continue_stmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#continue_stmt}.
	 * @param ctx the parse tree
	 */
	void exitContinue_stmt(PythonFlaskParser.Continue_stmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#return_stmt}.
	 * @param ctx the parse tree
	 */
	void enterReturn_stmt(PythonFlaskParser.Return_stmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#return_stmt}.
	 * @param ctx the parse tree
	 */
	void exitReturn_stmt(PythonFlaskParser.Return_stmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#yield_stmt}.
	 * @param ctx the parse tree
	 */
	void enterYield_stmt(PythonFlaskParser.Yield_stmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#yield_stmt}.
	 * @param ctx the parse tree
	 */
	void exitYield_stmt(PythonFlaskParser.Yield_stmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#raise_stmt}.
	 * @param ctx the parse tree
	 */
	void enterRaise_stmt(PythonFlaskParser.Raise_stmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#raise_stmt}.
	 * @param ctx the parse tree
	 */
	void exitRaise_stmt(PythonFlaskParser.Raise_stmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#import_stmt}.
	 * @param ctx the parse tree
	 */
	void enterImport_stmt(PythonFlaskParser.Import_stmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#import_stmt}.
	 * @param ctx the parse tree
	 */
	void exitImport_stmt(PythonFlaskParser.Import_stmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#import_name}.
	 * @param ctx the parse tree
	 */
	void enterImport_name(PythonFlaskParser.Import_nameContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#import_name}.
	 * @param ctx the parse tree
	 */
	void exitImport_name(PythonFlaskParser.Import_nameContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#import_from}.
	 * @param ctx the parse tree
	 */
	void enterImport_from(PythonFlaskParser.Import_fromContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#import_from}.
	 * @param ctx the parse tree
	 */
	void exitImport_from(PythonFlaskParser.Import_fromContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#import_as_name}.
	 * @param ctx the parse tree
	 */
	void enterImport_as_name(PythonFlaskParser.Import_as_nameContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#import_as_name}.
	 * @param ctx the parse tree
	 */
	void exitImport_as_name(PythonFlaskParser.Import_as_nameContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#dotted_as_name}.
	 * @param ctx the parse tree
	 */
	void enterDotted_as_name(PythonFlaskParser.Dotted_as_nameContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#dotted_as_name}.
	 * @param ctx the parse tree
	 */
	void exitDotted_as_name(PythonFlaskParser.Dotted_as_nameContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#dotted_as_names}.
	 * @param ctx the parse tree
	 */
	void enterDotted_as_names(PythonFlaskParser.Dotted_as_namesContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#dotted_as_names}.
	 * @param ctx the parse tree
	 */
	void exitDotted_as_names(PythonFlaskParser.Dotted_as_namesContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#import_as_names}.
	 * @param ctx the parse tree
	 */
	void enterImport_as_names(PythonFlaskParser.Import_as_namesContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#import_as_names}.
	 * @param ctx the parse tree
	 */
	void exitImport_as_names(PythonFlaskParser.Import_as_namesContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#dotted_name}.
	 * @param ctx the parse tree
	 */
	void enterDotted_name(PythonFlaskParser.Dotted_nameContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#dotted_name}.
	 * @param ctx the parse tree
	 */
	void exitDotted_name(PythonFlaskParser.Dotted_nameContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#global_stmt}.
	 * @param ctx the parse tree
	 */
	void enterGlobal_stmt(PythonFlaskParser.Global_stmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#global_stmt}.
	 * @param ctx the parse tree
	 */
	void exitGlobal_stmt(PythonFlaskParser.Global_stmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#nonlocal_stmt}.
	 * @param ctx the parse tree
	 */
	void enterNonlocal_stmt(PythonFlaskParser.Nonlocal_stmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#nonlocal_stmt}.
	 * @param ctx the parse tree
	 */
	void exitNonlocal_stmt(PythonFlaskParser.Nonlocal_stmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#assert_stmt}.
	 * @param ctx the parse tree
	 */
	void enterAssert_stmt(PythonFlaskParser.Assert_stmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#assert_stmt}.
	 * @param ctx the parse tree
	 */
	void exitAssert_stmt(PythonFlaskParser.Assert_stmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#compound_stmt}.
	 * @param ctx the parse tree
	 */
	void enterCompound_stmt(PythonFlaskParser.Compound_stmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#compound_stmt}.
	 * @param ctx the parse tree
	 */
	void exitCompound_stmt(PythonFlaskParser.Compound_stmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#async_stmt}.
	 * @param ctx the parse tree
	 */
	void enterAsync_stmt(PythonFlaskParser.Async_stmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#async_stmt}.
	 * @param ctx the parse tree
	 */
	void exitAsync_stmt(PythonFlaskParser.Async_stmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#if_stmt}.
	 * @param ctx the parse tree
	 */
	void enterIf_stmt(PythonFlaskParser.If_stmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#if_stmt}.
	 * @param ctx the parse tree
	 */
	void exitIf_stmt(PythonFlaskParser.If_stmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#while_stmt}.
	 * @param ctx the parse tree
	 */
	void enterWhile_stmt(PythonFlaskParser.While_stmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#while_stmt}.
	 * @param ctx the parse tree
	 */
	void exitWhile_stmt(PythonFlaskParser.While_stmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#for_stmt}.
	 * @param ctx the parse tree
	 */
	void enterFor_stmt(PythonFlaskParser.For_stmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#for_stmt}.
	 * @param ctx the parse tree
	 */
	void exitFor_stmt(PythonFlaskParser.For_stmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#try_stmt}.
	 * @param ctx the parse tree
	 */
	void enterTry_stmt(PythonFlaskParser.Try_stmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#try_stmt}.
	 * @param ctx the parse tree
	 */
	void exitTry_stmt(PythonFlaskParser.Try_stmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#with_stmt}.
	 * @param ctx the parse tree
	 */
	void enterWith_stmt(PythonFlaskParser.With_stmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#with_stmt}.
	 * @param ctx the parse tree
	 */
	void exitWith_stmt(PythonFlaskParser.With_stmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#with_item}.
	 * @param ctx the parse tree
	 */
	void enterWith_item(PythonFlaskParser.With_itemContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#with_item}.
	 * @param ctx the parse tree
	 */
	void exitWith_item(PythonFlaskParser.With_itemContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#except_clause}.
	 * @param ctx the parse tree
	 */
	void enterExcept_clause(PythonFlaskParser.Except_clauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#except_clause}.
	 * @param ctx the parse tree
	 */
	void exitExcept_clause(PythonFlaskParser.Except_clauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#suite}.
	 * @param ctx the parse tree
	 */
	void enterSuite(PythonFlaskParser.SuiteContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#suite}.
	 * @param ctx the parse tree
	 */
	void exitSuite(PythonFlaskParser.SuiteContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#test}.
	 * @param ctx the parse tree
	 */
	void enterTest(PythonFlaskParser.TestContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#test}.
	 * @param ctx the parse tree
	 */
	void exitTest(PythonFlaskParser.TestContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#test_nocond}.
	 * @param ctx the parse tree
	 */
	void enterTest_nocond(PythonFlaskParser.Test_nocondContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#test_nocond}.
	 * @param ctx the parse tree
	 */
	void exitTest_nocond(PythonFlaskParser.Test_nocondContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#lambdef}.
	 * @param ctx the parse tree
	 */
	void enterLambdef(PythonFlaskParser.LambdefContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#lambdef}.
	 * @param ctx the parse tree
	 */
	void exitLambdef(PythonFlaskParser.LambdefContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#lambdef_nocond}.
	 * @param ctx the parse tree
	 */
	void enterLambdef_nocond(PythonFlaskParser.Lambdef_nocondContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#lambdef_nocond}.
	 * @param ctx the parse tree
	 */
	void exitLambdef_nocond(PythonFlaskParser.Lambdef_nocondContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#or_test}.
	 * @param ctx the parse tree
	 */
	void enterOr_test(PythonFlaskParser.Or_testContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#or_test}.
	 * @param ctx the parse tree
	 */
	void exitOr_test(PythonFlaskParser.Or_testContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#and_test}.
	 * @param ctx the parse tree
	 */
	void enterAnd_test(PythonFlaskParser.And_testContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#and_test}.
	 * @param ctx the parse tree
	 */
	void exitAnd_test(PythonFlaskParser.And_testContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#not_test}.
	 * @param ctx the parse tree
	 */
	void enterNot_test(PythonFlaskParser.Not_testContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#not_test}.
	 * @param ctx the parse tree
	 */
	void exitNot_test(PythonFlaskParser.Not_testContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#comparison}.
	 * @param ctx the parse tree
	 */
	void enterComparison(PythonFlaskParser.ComparisonContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#comparison}.
	 * @param ctx the parse tree
	 */
	void exitComparison(PythonFlaskParser.ComparisonContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#comp_op}.
	 * @param ctx the parse tree
	 */
	void enterComp_op(PythonFlaskParser.Comp_opContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#comp_op}.
	 * @param ctx the parse tree
	 */
	void exitComp_op(PythonFlaskParser.Comp_opContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#star_expr}.
	 * @param ctx the parse tree
	 */
	void enterStar_expr(PythonFlaskParser.Star_exprContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#star_expr}.
	 * @param ctx the parse tree
	 */
	void exitStar_expr(PythonFlaskParser.Star_exprContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExpr(PythonFlaskParser.ExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExpr(PythonFlaskParser.ExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#xor_expr}.
	 * @param ctx the parse tree
	 */
	void enterXor_expr(PythonFlaskParser.Xor_exprContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#xor_expr}.
	 * @param ctx the parse tree
	 */
	void exitXor_expr(PythonFlaskParser.Xor_exprContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#and_expr}.
	 * @param ctx the parse tree
	 */
	void enterAnd_expr(PythonFlaskParser.And_exprContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#and_expr}.
	 * @param ctx the parse tree
	 */
	void exitAnd_expr(PythonFlaskParser.And_exprContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#shift_expr}.
	 * @param ctx the parse tree
	 */
	void enterShift_expr(PythonFlaskParser.Shift_exprContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#shift_expr}.
	 * @param ctx the parse tree
	 */
	void exitShift_expr(PythonFlaskParser.Shift_exprContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#arith_expr}.
	 * @param ctx the parse tree
	 */
	void enterArith_expr(PythonFlaskParser.Arith_exprContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#arith_expr}.
	 * @param ctx the parse tree
	 */
	void exitArith_expr(PythonFlaskParser.Arith_exprContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#term}.
	 * @param ctx the parse tree
	 */
	void enterTerm(PythonFlaskParser.TermContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#term}.
	 * @param ctx the parse tree
	 */
	void exitTerm(PythonFlaskParser.TermContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#factor}.
	 * @param ctx the parse tree
	 */
	void enterFactor(PythonFlaskParser.FactorContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#factor}.
	 * @param ctx the parse tree
	 */
	void exitFactor(PythonFlaskParser.FactorContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#power}.
	 * @param ctx the parse tree
	 */
	void enterPower(PythonFlaskParser.PowerContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#power}.
	 * @param ctx the parse tree
	 */
	void exitPower(PythonFlaskParser.PowerContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#atom_expr}.
	 * @param ctx the parse tree
	 */
	void enterAtom_expr(PythonFlaskParser.Atom_exprContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#atom_expr}.
	 * @param ctx the parse tree
	 */
	void exitAtom_expr(PythonFlaskParser.Atom_exprContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#atom}.
	 * @param ctx the parse tree
	 */
	void enterAtom(PythonFlaskParser.AtomContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#atom}.
	 * @param ctx the parse tree
	 */
	void exitAtom(PythonFlaskParser.AtomContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#testlist_comp}.
	 * @param ctx the parse tree
	 */
	void enterTestlist_comp(PythonFlaskParser.Testlist_compContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#testlist_comp}.
	 * @param ctx the parse tree
	 */
	void exitTestlist_comp(PythonFlaskParser.Testlist_compContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#trailer}.
	 * @param ctx the parse tree
	 */
	void enterTrailer(PythonFlaskParser.TrailerContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#trailer}.
	 * @param ctx the parse tree
	 */
	void exitTrailer(PythonFlaskParser.TrailerContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#subscriptlist}.
	 * @param ctx the parse tree
	 */
	void enterSubscriptlist(PythonFlaskParser.SubscriptlistContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#subscriptlist}.
	 * @param ctx the parse tree
	 */
	void exitSubscriptlist(PythonFlaskParser.SubscriptlistContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#subscript}.
	 * @param ctx the parse tree
	 */
	void enterSubscript(PythonFlaskParser.SubscriptContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#subscript}.
	 * @param ctx the parse tree
	 */
	void exitSubscript(PythonFlaskParser.SubscriptContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#sliceop}.
	 * @param ctx the parse tree
	 */
	void enterSliceop(PythonFlaskParser.SliceopContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#sliceop}.
	 * @param ctx the parse tree
	 */
	void exitSliceop(PythonFlaskParser.SliceopContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#exprlist}.
	 * @param ctx the parse tree
	 */
	void enterExprlist(PythonFlaskParser.ExprlistContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#exprlist}.
	 * @param ctx the parse tree
	 */
	void exitExprlist(PythonFlaskParser.ExprlistContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#testlist}.
	 * @param ctx the parse tree
	 */
	void enterTestlist(PythonFlaskParser.TestlistContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#testlist}.
	 * @param ctx the parse tree
	 */
	void exitTestlist(PythonFlaskParser.TestlistContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#dictorsetmaker}.
	 * @param ctx the parse tree
	 */
	void enterDictorsetmaker(PythonFlaskParser.DictorsetmakerContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#dictorsetmaker}.
	 * @param ctx the parse tree
	 */
	void exitDictorsetmaker(PythonFlaskParser.DictorsetmakerContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#classdef}.
	 * @param ctx the parse tree
	 */
	void enterClassdef(PythonFlaskParser.ClassdefContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#classdef}.
	 * @param ctx the parse tree
	 */
	void exitClassdef(PythonFlaskParser.ClassdefContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#arglist}.
	 * @param ctx the parse tree
	 */
	void enterArglist(PythonFlaskParser.ArglistContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#arglist}.
	 * @param ctx the parse tree
	 */
	void exitArglist(PythonFlaskParser.ArglistContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#argument}.
	 * @param ctx the parse tree
	 */
	void enterArgument(PythonFlaskParser.ArgumentContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#argument}.
	 * @param ctx the parse tree
	 */
	void exitArgument(PythonFlaskParser.ArgumentContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#comp_iter}.
	 * @param ctx the parse tree
	 */
	void enterComp_iter(PythonFlaskParser.Comp_iterContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#comp_iter}.
	 * @param ctx the parse tree
	 */
	void exitComp_iter(PythonFlaskParser.Comp_iterContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#comp_for}.
	 * @param ctx the parse tree
	 */
	void enterComp_for(PythonFlaskParser.Comp_forContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#comp_for}.
	 * @param ctx the parse tree
	 */
	void exitComp_for(PythonFlaskParser.Comp_forContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#comp_if}.
	 * @param ctx the parse tree
	 */
	void enterComp_if(PythonFlaskParser.Comp_ifContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#comp_if}.
	 * @param ctx the parse tree
	 */
	void exitComp_if(PythonFlaskParser.Comp_ifContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonFlaskParser#yield_expr}.
	 * @param ctx the parse tree
	 */
	void enterYield_expr(PythonFlaskParser.Yield_exprContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonFlaskParser#yield_expr}.
	 * @param ctx the parse tree
	 */
	void exitYield_expr(PythonFlaskParser.Yield_exprContext ctx);
}