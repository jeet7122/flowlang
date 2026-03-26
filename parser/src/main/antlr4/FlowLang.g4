grammar FlowLang;

@header{
    package com.flowlang.parser;
}

program: statement* EOF;

PRINT: 'print';
RETURN: 'return';
ROUTE: 'route';
EVENT: 'event';

statement
    : printStmt
    | returnStmt
    | routeStmt
    | eventStmt
    ;

printStmt: PRINT STRING;

returnStmt: RETURN STRING;

routeStmt: ROUTE METHOD PATH block;

eventStmt: EVENT IDENTIFIER block;

block: '{' statement* '}';

METHOD: 'GET' | 'POST' | 'PUT' | 'DELETE';

PATH: '/' [a-zA-Z0-9_/]*;

IDENTIFIER: [a-zA-Z_][a-zA-Z0-9_]*;

STRING: '"' (~["\r\n])* '"';

WS: [ \t\r\n]+ -> skip;
