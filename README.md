# About

Sample of a simple implementation of a RDBMS

Uses Antlr to parse and tokenize input against sample SQL-like grammar.

Currently supports 

# Status
* support only for backing key-value db store
* provides handling of SQL-like SELECT and INSERT INTO; see SqlCommandParserTest for details
* data is held in-memory-table and rolling WAL
  * mem-table still needs logic for flushing it
  * WAL serializes key-value as a json object before writing to file
* currently app support only Integer-String type pair; generic support needs further work