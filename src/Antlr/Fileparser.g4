parser grammar Fileparser;
options { tokenVocab = Filelexer; }

program
    : (importStatement | componentDeclaration | exportClass | methodDeclaration )* ;

importStatement
    : IMPORT importItems FROM STRING SEMICOLON ;

importItems
    : LBRACE IDENTIFIER (COMMA IDENTIFIER)* RBRACE ;

componentDeclaration
    : COMPONENT LPAREN LBRACE componentProperty (COMMA componentProperty)* RBRACE RPAREN ;

componentProperty
    : SELECTOR COLON STRING                                   # SelectorProperty
    | TEMPLATE COLON document                                 # TemplateProperty
    | STYLE COLON stylesheet                                  # StyleProperty
    ;
document
    : element* ;

element
    : div                                                    # DivElement
    | form                                                   # FormElement
    | h2                                                     # H2Element
    | button                                                 # ButtonElement
    | input                                                  # InputElement
    | textarea                                               # TextareaElement
    | img                                                    # ImgElement
    | p                                                      # PElement
    ;
div
    : DIV_OPEN attribute* GT element* DIV_CLOSE ;

p
    : P_OPEN pContent* P_CLOSE ;

pContent
    : INTERPOLATION_START interpolationExpression INTERPOLATION_END # InterpolationContent
    | STRING                                                        # StringContent
    | IDENTIFIER                                                    # IdentifierContent
    | COLON                                                         # ColonContent
    | DOLLAR                                                        # DollarContent
    ;

img
    : IMG_TAG_START SRC ASSIGN STRING ALT ASSIGN STRING GT ;

form
    : FORM_OPEN formAttribute* GT (input | textarea | button)* FORM_CLOSE ;

input
    : INPUT_TAG inputAttribute* GT ;

textarea
    : TEXTAREA_OPEN textareaAttribute* GT TEXTAREA_CLOSE ;

button
    : BUTTON_OPEN buttonAttribute* GT buttonAttribute BUTTON_CLOSE
    ;

buttonAttribute
    : TYPE ASSIGN STRING                  # TypeButtonAttribute
    | ROUTERLINK ASSIGN STRING           # RouterLinkButtonAttribute
    | INTERPOLATION_START IDENTIFIER (QUESTION STRING COLON STRING)? INTERPOLATION_END # InterpolationButtonAttribute
    | CLICK ASSIGN STRING                 # ClickButtonAttribute
    | IDENTIFIER                        # IdentifierButtonAttribute
    ;

h2
    : H2_OPEN interpolation* IDENTIFIER? H2_CLOSE ;

interpolation
    : INTERPOLATION_START interpolationExpression INTERPOLATION_END ;

interpolationExpression
    : IDENTIFIER (DOT IDENTIFIER)*                                    # SimpleInterpolation
    | IDENTIFIER QUESTION STRING COLON STRING                         # ConditionalInterpolation
    ;

attribute
    : CLASS ASSIGN STRING         # ClassAttribute
    | NGFOR ASSIGN STRING         # NgForAttribute
    | NGIF ASSIGN STRING          # NgIfAttribute
    ;

formAttribute
    : NG_SUBMIT ASSIGN STRING ;

inputAttribute
    : NG_MODEL ASSIGN STRING      # NgModelInputAttribute
    | NAME ASSIGN STRING          # NameInputAttribute
    | PLACEHOLDER ASSIGN STRING   # PlaceholderInputAttribute
    | REQUIRED                    # RequiredInputAttribute
    | TYPE ASSIGN STRING          # TypeInputAttribute
    ;

textareaAttribute
    : NG_MODEL ASSIGN STRING      # NgModelTextareaAttribute
    | NAME ASSIGN STRING          # NameTextareaAttribute
    | PLACEHOLDER ASSIGN STRING   # PlaceholderTextareaAttribute
    ;


stylesheet : rule* ;
rule : selector LBRACE declaration* RBRACE ;
selector : complexSelector (COMMA complexSelector)* ;
complexSelector : selectorSequence (selectorSequence)* ;
selectorSequence : simpleSelector+ ;
simpleSelector
    : elementName
    | classSelector
    | idSelector
    | pseudoClassSelector ;

elementName : IDENTIFIER ;
classSelector : DOT IDENTIFIER ;
idSelector    : HASH IDENTIFIER ;

pseudoClassSelector : COLON IDENTIFIER ;

declaration : IDENTIFIER COLON expr SEMICOLON ;
expr        : term (term)* ;
term
    : functionCall
    | NUMBER (UNIT | PERCENT_SYMBOL)?
    | COLOR
    | STRING
    | IDENTIFIER ;

functionCall : IDENTIFIER LPAREN argument? RPAREN ;
argument     : expr (COMMA expr)* ;


exportClass
    : EXPORT CLASS IDENTIFIER implementsClause? LBRACE classBody RBRACE ;

implementsClause : IMPLEMENTS IDENTIFIER ;

classBody
    : (propertyDeclaration | constructorDeclaration | methodDeclaration)* ;

propertyDeclaration
    : IDENTIFIER COLON IDENTIFIER ASSIGN objectLiteral SEMICOLON           # PropertyWithObject
    | IDENTIFIER ASSIGN expression SEMICOLON                              # PropertyAssign
    | IDENTIFIER QUESTION COLON IDENTIFIER SEMICOLON                      # OptionalProperty
    ;

objectLiteral
    : LBRACE objectElementOrPair (COMMA objectElementOrPair)* RBRACE ;

objectElementOrPair
    : objectElement
    | objectPair ;

objectPair : IDENTIFIER COLON value ;

value
    : STRING
    | NUMBER
    | BOOLEAN
    | NULL ;

constructorDeclaration
    : CONSTRUCTOR LPAREN constructorParams? RPAREN LBRACE RBRACE ;

constructorParams
    : constructorParam (COMMA constructorParam)* ;

constructorParam
    : PRIVATE IDENTIFIER COLON IDENTIFIER ;

// method with params like view(id: number)
methodDeclaration
    : IDENTIFIER LPAREN methodParams? RPAREN block  # NormalMethod
    | IDENTIFIER LPAREN RPAREN block               # MethodNoParams
    ;

methodParams
    : methodParam (COMMA methodParam)* ;

methodParam
    : IDENTIFIER COLON IDENTIFIER ;

block
    : LBRACE statement* RBRACE ;


statement
    : CONST IDENTIFIER ASSIGN expression SEMICOLON           # ConstDeclaration
    | IDENTIFIER  ASSIGN expression SEMICOLON                  # AssignStatement
    | THIS DOT IDENTIFIER ASSIGN expression SEMICOLON         # ThisAssignStatement
    | THIS DOT IDENTIFIER DOT IDENTIFIER LPAREN argList? RPAREN SEMICOLON  # ThisMethodCallStatement
    | expressionStatement                                       # ExprStmt
    | IF LPAREN expression RPAREN block (ELSE block)?               # IfStatement
    ;




expressionStatement : expression SEMICOLON ;


expression
    : PLUS expression                                                               # UnaryPlusExpression
    | MINUS expression                                                              # UnaryMinusExpression
    | LPAREN expression RPAREN                                                      # ParenthesizedExpression
    | THIS (DOT IDENTIFIER)* (LBRACKET expression RBRACKET)* (LPAREN argList? RPAREN)?  # ThisExpression
    | IDENTIFIER (DOT IDENTIFIER)* (LBRACKET expression RBRACKET)* (LPAREN argList? RPAREN)? # IdentifierExpression
    | arrayLiteral                                                                   # ArrayLiteralExpression
    | objectLiteral                                                                  # ObjectLiteralExpression
    | STRING                                                                         # StringExpression
    | NUMBER                                                                         # NumberExpression
    | BOOLEAN                                                                        # BooleanExpression
    | NULL                                                                           # NullExpression
    ;


arrayLiteral : LBRACKET (expression (COMMA expression)*)? RBRACKET ;

argList : expression (COMMA expression)* ;


objectElement
    : ELLIPSIS IDENTIFIER                                                            # SpreadObjectElement
    | IDENTIFIER COLON expression                                                    # KeyValueObjectElement
    ;
