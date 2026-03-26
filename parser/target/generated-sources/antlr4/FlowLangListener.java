// Generated from FlowLang.g4 by ANTLR 4.13.1

    package com.flowlang.parser;

import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link FlowLangParser}.
 */
public interface FlowLangListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link FlowLangParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(FlowLangParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowLangParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(FlowLangParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowLangParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatement(FlowLangParser.StatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowLangParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatement(FlowLangParser.StatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowLangParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpression(FlowLangParser.ExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowLangParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpression(FlowLangParser.ExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowLangParser#printStmt}.
	 * @param ctx the parse tree
	 */
	void enterPrintStmt(FlowLangParser.PrintStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowLangParser#printStmt}.
	 * @param ctx the parse tree
	 */
	void exitPrintStmt(FlowLangParser.PrintStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowLangParser#returnStmt}.
	 * @param ctx the parse tree
	 */
	void enterReturnStmt(FlowLangParser.ReturnStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowLangParser#returnStmt}.
	 * @param ctx the parse tree
	 */
	void exitReturnStmt(FlowLangParser.ReturnStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowLangParser#routeStmt}.
	 * @param ctx the parse tree
	 */
	void enterRouteStmt(FlowLangParser.RouteStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowLangParser#routeStmt}.
	 * @param ctx the parse tree
	 */
	void exitRouteStmt(FlowLangParser.RouteStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowLangParser#eventStmt}.
	 * @param ctx the parse tree
	 */
	void enterEventStmt(FlowLangParser.EventStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowLangParser#eventStmt}.
	 * @param ctx the parse tree
	 */
	void exitEventStmt(FlowLangParser.EventStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowLangParser#block}.
	 * @param ctx the parse tree
	 */
	void enterBlock(FlowLangParser.BlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowLangParser#block}.
	 * @param ctx the parse tree
	 */
	void exitBlock(FlowLangParser.BlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowLangParser#letStmt}.
	 * @param ctx the parse tree
	 */
	void enterLetStmt(FlowLangParser.LetStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowLangParser#letStmt}.
	 * @param ctx the parse tree
	 */
	void exitLetStmt(FlowLangParser.LetStmtContext ctx);
}