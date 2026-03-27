// Generated from FlowLang.g4 by ANTLR 4.13.1

    package com.flowlang.parser;

import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link FlowLangParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface FlowLangVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link FlowLangParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(FlowLangParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowLangParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatement(FlowLangParser.StatementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code stringExpr}
	 * labeled alternative in {@link FlowLangParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStringExpr(FlowLangParser.StringExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code additionExpr}
	 * labeled alternative in {@link FlowLangParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAdditionExpr(FlowLangParser.AdditionExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code numberExpr}
	 * labeled alternative in {@link FlowLangParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNumberExpr(FlowLangParser.NumberExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code identifierExpr}
	 * labeled alternative in {@link FlowLangParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdentifierExpr(FlowLangParser.IdentifierExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowLangParser#assignmentStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignmentStmt(FlowLangParser.AssignmentStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowLangParser#printStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrintStmt(FlowLangParser.PrintStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowLangParser#returnStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReturnStmt(FlowLangParser.ReturnStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowLangParser#routeStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRouteStmt(FlowLangParser.RouteStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowLangParser#eventStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEventStmt(FlowLangParser.EventStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowLangParser#block}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlock(FlowLangParser.BlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowLangParser#letStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLetStmt(FlowLangParser.LetStmtContext ctx);
}