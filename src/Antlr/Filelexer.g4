lexer grammar Filelexer;


IMPORT         : 'import' ;
FROM           : 'from' ;
CLASS          : 'class' ;
EXTENDS        : 'extends' ;
EXPORT         : 'export' ;
INTERFACE      : 'interface' ;
IMPLEMENTS     : 'implements' ;
PRIVATE        : 'private' ;
CONSTRUCTOR    : 'constructor' ;
NAVIGATE       : 'navigate' ;
TEMPLATE       : 'template' ;
SELECTOR       : 'selector' ;
IF             : 'if' ;
CONST          : 'const' ;
NULL           : 'null' ;
THIS           : 'this' ;
BOOLEAN        : 'true' | 'false' ;
NEW            : 'new' ;
FUNCTION       : 'function' ;
RETURN         : 'return' ;
ALERT          : 'alert' ;
STYLE          : 'Styles' ;
ELSE           : 'else';

COMPONENT      : '@Component' ;
AT             : '@' ;


LBRACE         : '{' ;
RBRACE         : '}' ;
LPAREN         : '(' ;
RPAREN         : ')' ;
LBRACKET       : '[' ;
RBRACKET       : ']' ;
COLON          : ':' ;
COMMA          : ',' ;
SEMICOLON      : ';' ;
ASSIGN         : '=' ;
DOT            : '.' ;
ARROW          : '=>' ;
QUESTION       : '?' ;
LT             : '<' ;
GT             : '>' ;
SPREAD         : '...' ;
ELLIPSIS       : '...';
PLUS           : '+' ;
MINUS          : '-' ;
NOT            : '!' ;
OR             : '|' ;
SINGLE_QUOTE   : '\'' ;
ARRAY          : '[]' ;
HASH           : '#' ;
DOLLAR         : '$' ;
PERCENT_SYMBOL : '%' ;


INTERPOLATION_START : '{{' ;
INTERPOLATION_END   : '}}' ;
BINDING_START       : '[(' ;
BINDING_END         : ')]' ;
EVENT_START         : '(' ;
EVENT_END           : ')' ;


NGFOR          : '*ngFor' ;
NGIF           : '*ngIf' ;
SRC            : '[src]' ;
ALT            : 'alt' ;
CLICK          : '(click)' ;
NG_MODEL       : '[(ngModel)]' ;
NG_SUBMIT      : '(ngSubmit)' ;
PLACEHOLDER    : 'placeholder' ;
REQUIRED       : 'required' ;
TYPE           : 'type' ;
ROUTERLINK     : 'routerLink' ;


CLASS_ATTR     : 'class' ;
NAME           : 'name' ;

// ===== HTML Tags =====
DOCTYPE_HTML   : '<!DOCTYPE html>' ;
HTML_OPEN      : '<html' ;
HTML_CLOSE     : '</html>' ;
HEAD_OPEN      : '<head>' ;
HEAD_CLOSE     : '</head>' ;
META_OPEN      : '<meta' ;
TITLE_OPEN     : '<title>' ;
TITLE_CLOSE    : '</title>' ;
STYLE_OPEN     : '<style>' ;
STYLE_CLOSE    : '</style>' ;
BODY_OPEN      : '<body>' ;
BODY_CLOSE     : '</body>' ;
DIV_OPEN       : '<div' ;
DIV_CLOSE      : '</div>' ;
IMG_TAG_START  : '<img' ;
H1_OPEN        : '<h1>' ;
H1_CLOSE       : '</h1>' ;
H2_OPEN        : '<h2>' ;
H2_CLOSE       : '</h2>' ;
P_OPEN         : '<p>' ;
P_CLOSE        : '</p>' ;
BUTTON_OPEN    : '<button' ;
BUTTON_CLOSE   : '</button>' ;
FORM_OPEN      : '<form' ;
FORM_CLOSE     : '</form>' ;
INPUT_TAG      : '<input' ;
TEXTAREA_OPEN  : '<textarea' ;
TEXTAREA_CLOSE : '</textarea>' ;


UNIT : ('px' | '%' | 'em' | 'rem' | 'vm' | 'vh' | 'pt' | 'cm' | 'mm' | 'in' | 's');
COLOR: '#' [0-9a-fA-F]{3,6};


STRING
  : '\'' (~['\\\r\n])* '\''
  | '"'  (~["\\\r\n])* '"'
  ;
NUMBER : [0-9]+ ('.' [0-9]+)? ;
INT    : [0-9]+ ;


IDENTIFIER : [a-zA-Z_$] [a-zA-Z0-9_$-]* ;


LINE_COMMENT  : '//' ~[\r\n]* -> skip ;
BLOCK_COMMENT : '/*' .*? '*/' -> skip ;
WS            : [ \t\r\n]+ -> skip ;
