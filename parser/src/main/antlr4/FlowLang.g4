grammar FlowLang;

@header{
    package com.flowlang.parser;
}

program: statement* EOF;

PRINT: 'print';
RETURN: 'return';
ROUTE: 'route';
EVENT: 'event';
LET: 'let';

statement
    : printStmt
    | returnStmt
    | routeStmt
    | eventStmt
    | letStmt
    | assignmentStmt
    ;


expression
    : expression '+' expression   # additionExpr
    | STRING                      # stringExpr
    | NUMBER                      # numberExpr
    | IDENTIFIER                  # identifierExpr
    ;

assignmentStmt: IDENTIFIER '=' expression;

printStmt: PRINT expression;

returnStmt: RETURN expression;

routeStmt: ROUTE METHOD PATH block;

eventStmt: EVENT IDENTIFIER block;

block: '{' statement* '}';

letStmt: LET IDENTIFIER '=' expression;

METHOD: 'GET' | 'POST' | 'PUT' | 'DELETE';

PATH: '/' [a-zA-Z0-9_/]*;

IDENTIFIER: [a-zA-Z_][a-zA-Z0-9_]*;

STRING: '"' (~["\r\n])* '"';

WS: [ \t\r\n]+ -> skip;

NUMBER: [0-9]+;