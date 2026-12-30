grammar Sqlcommand;

@header {
package org.example.antlr;
}

sqlstmt
    : selectstmt
    | insertstmt
    | insertkeyvaluestmt
    | deletestmt
    ;

deletestmt
    : DELETE FROM selector WHERE (where_id_clause)? (where_generic_clause)*
    ;

selectstmt
    : SELECT selector FROM WORD (WHERE (where_id_clause)? (where_generic_clause)*)?
    ;

insertstmt
    : INSERT INTO WORD ('(' alphanumeric (LIST_SEP alphanumeric)* ')')? VALUES '(' value (LIST_SEP value)* ')'
    ;

insertkeyvaluestmt
    : INSERT INTO WORD ('(' KEY_ID LIST_SEP VALUE_ID ')')? VALUES '(' value LIST_SEP value ')'
    ;

selector
    : WORD (LIST_SEP WORD)*
    | SELECT_ALL
    ;

where_generic_clause
    : alphanumeric EQUALS_SIGN SINGLE_QUOTE? alphanumeric SINGLE_QUOTE?
    ;

where_id_clause
    : KEY_ID EQUALS_SIGN SINGLE_QUOTE? alphanumeric SINGLE_QUOTE?
    ;

value
    : NUMBER
    | stringliteral
    ;

stringliteral
    : SINGLE_QUOTE alphanumeric SINGLE_QUOTE
    ;

alphanumeric
    : 
    (WORD|NUMBER)+
    ;



LIST_SEP: [,];
SELECT_ALL: [*];
EQUALS_SIGN: [=];
SELECT: 'SELECT';
FROM: 'FROM';
INSERT: 'INSERT';
INTO: 'INTO';
DELETE: 'DELETE';
VALUES: 'VALUES';
WHERE: 'WHERE';
KEY_ID: '_ID';
VALUE_ID: '_VALUE';
SINGLE_QUOTE: '\'';

WORD
    : [a-zA-Z]+
    ;

NUMBER
    : [1-9]+
    ;

TABULATOR
    : [\t]+ -> skip
    ;

WHITESPACE: ' ' -> skip; // No idea why but space in normal regex is not matched
NEWLINE
    : ('\r' '\n'? | '\n') -> channel (HIDDEN)
    ;
