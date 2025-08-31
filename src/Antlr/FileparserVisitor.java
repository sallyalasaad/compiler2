// Generated from G:/untitled6/src/Antlr/Fileparser.g4 by ANTLR 4.13.1
package Antlr;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link Fileparser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface FileparserVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link Fileparser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(Fileparser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link Fileparser#importStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportStatement(Fileparser.ImportStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link Fileparser#importItems}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportItems(Fileparser.ImportItemsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Fileparser#componentDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComponentDeclaration(Fileparser.ComponentDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by the {@code SelectorProperty}
	 * labeled alternative in {@link Fileparser#componentProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSelectorProperty(Fileparser.SelectorPropertyContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TemplateProperty}
	 * labeled alternative in {@link Fileparser#componentProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTemplateProperty(Fileparser.TemplatePropertyContext ctx);
	/**
	 * Visit a parse tree produced by the {@code StyleProperty}
	 * labeled alternative in {@link Fileparser#componentProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStyleProperty(Fileparser.StylePropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link Fileparser#document}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDocument(Fileparser.DocumentContext ctx);
	/**
	 * Visit a parse tree produced by the {@code DivElement}
	 * labeled alternative in {@link Fileparser#element}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDivElement(Fileparser.DivElementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code FormElement}
	 * labeled alternative in {@link Fileparser#element}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFormElement(Fileparser.FormElementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code H2Element}
	 * labeled alternative in {@link Fileparser#element}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitH2Element(Fileparser.H2ElementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ButtonElement}
	 * labeled alternative in {@link Fileparser#element}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitButtonElement(Fileparser.ButtonElementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code InputElement}
	 * labeled alternative in {@link Fileparser#element}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInputElement(Fileparser.InputElementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TextareaElement}
	 * labeled alternative in {@link Fileparser#element}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTextareaElement(Fileparser.TextareaElementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ImgElement}
	 * labeled alternative in {@link Fileparser#element}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImgElement(Fileparser.ImgElementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PElement}
	 * labeled alternative in {@link Fileparser#element}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPElement(Fileparser.PElementContext ctx);
	/**
	 * Visit a parse tree produced by {@link Fileparser#div}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDiv(Fileparser.DivContext ctx);
	/**
	 * Visit a parse tree produced by {@link Fileparser#p}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitP(Fileparser.PContext ctx);
	/**
	 * Visit a parse tree produced by the {@code InterpolationContent}
	 * labeled alternative in {@link Fileparser#pContent}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInterpolationContent(Fileparser.InterpolationContentContext ctx);
	/**
	 * Visit a parse tree produced by the {@code StringContent}
	 * labeled alternative in {@link Fileparser#pContent}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStringContent(Fileparser.StringContentContext ctx);
	/**
	 * Visit a parse tree produced by the {@code IdentifierContent}
	 * labeled alternative in {@link Fileparser#pContent}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdentifierContent(Fileparser.IdentifierContentContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ColonContent}
	 * labeled alternative in {@link Fileparser#pContent}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitColonContent(Fileparser.ColonContentContext ctx);
	/**
	 * Visit a parse tree produced by the {@code DollarContent}
	 * labeled alternative in {@link Fileparser#pContent}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDollarContent(Fileparser.DollarContentContext ctx);
	/**
	 * Visit a parse tree produced by {@link Fileparser#img}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImg(Fileparser.ImgContext ctx);
	/**
	 * Visit a parse tree produced by {@link Fileparser#form}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForm(Fileparser.FormContext ctx);
	/**
	 * Visit a parse tree produced by {@link Fileparser#input}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInput(Fileparser.InputContext ctx);
	/**
	 * Visit a parse tree produced by {@link Fileparser#textarea}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTextarea(Fileparser.TextareaContext ctx);
	/**
	 * Visit a parse tree produced by {@link Fileparser#button}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitButton(Fileparser.ButtonContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TypeButtonAttribute}
	 * labeled alternative in {@link Fileparser#buttonAttribute}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTypeButtonAttribute(Fileparser.TypeButtonAttributeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code RouterLinkButtonAttribute}
	 * labeled alternative in {@link Fileparser#buttonAttribute}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRouterLinkButtonAttribute(Fileparser.RouterLinkButtonAttributeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code InterpolationButtonAttribute}
	 * labeled alternative in {@link Fileparser#buttonAttribute}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInterpolationButtonAttribute(Fileparser.InterpolationButtonAttributeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ClickButtonAttribute}
	 * labeled alternative in {@link Fileparser#buttonAttribute}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClickButtonAttribute(Fileparser.ClickButtonAttributeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code IdentifierButtonAttribute}
	 * labeled alternative in {@link Fileparser#buttonAttribute}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdentifierButtonAttribute(Fileparser.IdentifierButtonAttributeContext ctx);
	/**
	 * Visit a parse tree produced by {@link Fileparser#h2}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitH2(Fileparser.H2Context ctx);
	/**
	 * Visit a parse tree produced by {@link Fileparser#interpolation}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInterpolation(Fileparser.InterpolationContext ctx);
	/**
	 * Visit a parse tree produced by the {@code SimpleInterpolation}
	 * labeled alternative in {@link Fileparser#interpolationExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSimpleInterpolation(Fileparser.SimpleInterpolationContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ConditionalInterpolation}
	 * labeled alternative in {@link Fileparser#interpolationExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConditionalInterpolation(Fileparser.ConditionalInterpolationContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ClassAttribute}
	 * labeled alternative in {@link Fileparser#attribute}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassAttribute(Fileparser.ClassAttributeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NgForAttribute}
	 * labeled alternative in {@link Fileparser#attribute}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNgForAttribute(Fileparser.NgForAttributeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NgIfAttribute}
	 * labeled alternative in {@link Fileparser#attribute}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNgIfAttribute(Fileparser.NgIfAttributeContext ctx);
	/**
	 * Visit a parse tree produced by {@link Fileparser#formAttribute}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFormAttribute(Fileparser.FormAttributeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NgModelInputAttribute}
	 * labeled alternative in {@link Fileparser#inputAttribute}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNgModelInputAttribute(Fileparser.NgModelInputAttributeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameInputAttribute}
	 * labeled alternative in {@link Fileparser#inputAttribute}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameInputAttribute(Fileparser.NameInputAttributeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PlaceholderInputAttribute}
	 * labeled alternative in {@link Fileparser#inputAttribute}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPlaceholderInputAttribute(Fileparser.PlaceholderInputAttributeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code RequiredInputAttribute}
	 * labeled alternative in {@link Fileparser#inputAttribute}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRequiredInputAttribute(Fileparser.RequiredInputAttributeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TypeInputAttribute}
	 * labeled alternative in {@link Fileparser#inputAttribute}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTypeInputAttribute(Fileparser.TypeInputAttributeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NgModelTextareaAttribute}
	 * labeled alternative in {@link Fileparser#textareaAttribute}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNgModelTextareaAttribute(Fileparser.NgModelTextareaAttributeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NameTextareaAttribute}
	 * labeled alternative in {@link Fileparser#textareaAttribute}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameTextareaAttribute(Fileparser.NameTextareaAttributeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PlaceholderTextareaAttribute}
	 * labeled alternative in {@link Fileparser#textareaAttribute}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPlaceholderTextareaAttribute(Fileparser.PlaceholderTextareaAttributeContext ctx);
	/**
	 * Visit a parse tree produced by {@link Fileparser#stylesheet}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStylesheet(Fileparser.StylesheetContext ctx);
	/**
	 * Visit a parse tree produced by {@link Fileparser#rule}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRule(Fileparser.RuleContext ctx);
	/**
	 * Visit a parse tree produced by {@link Fileparser#selector}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSelector(Fileparser.SelectorContext ctx);
	/**
	 * Visit a parse tree produced by {@link Fileparser#complexSelector}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComplexSelector(Fileparser.ComplexSelectorContext ctx);
	/**
	 * Visit a parse tree produced by {@link Fileparser#selectorSequence}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSelectorSequence(Fileparser.SelectorSequenceContext ctx);
	/**
	 * Visit a parse tree produced by {@link Fileparser#simpleSelector}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSimpleSelector(Fileparser.SimpleSelectorContext ctx);
	/**
	 * Visit a parse tree produced by {@link Fileparser#elementName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitElementName(Fileparser.ElementNameContext ctx);
	/**
	 * Visit a parse tree produced by {@link Fileparser#classSelector}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassSelector(Fileparser.ClassSelectorContext ctx);
	/**
	 * Visit a parse tree produced by {@link Fileparser#idSelector}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdSelector(Fileparser.IdSelectorContext ctx);
	/**
	 * Visit a parse tree produced by {@link Fileparser#pseudoClassSelector}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPseudoClassSelector(Fileparser.PseudoClassSelectorContext ctx);
	/**
	 * Visit a parse tree produced by {@link Fileparser#declaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaration(Fileparser.DeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Fileparser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpr(Fileparser.ExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link Fileparser#term}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTerm(Fileparser.TermContext ctx);
	/**
	 * Visit a parse tree produced by {@link Fileparser#functionCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionCall(Fileparser.FunctionCallContext ctx);
	/**
	 * Visit a parse tree produced by {@link Fileparser#argument}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArgument(Fileparser.ArgumentContext ctx);
	/**
	 * Visit a parse tree produced by {@link Fileparser#exportClass}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExportClass(Fileparser.ExportClassContext ctx);
	/**
	 * Visit a parse tree produced by {@link Fileparser#implementsClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImplementsClause(Fileparser.ImplementsClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link Fileparser#classBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassBody(Fileparser.ClassBodyContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PropertyWithObject}
	 * labeled alternative in {@link Fileparser#propertyDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPropertyWithObject(Fileparser.PropertyWithObjectContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PropertyAssign}
	 * labeled alternative in {@link Fileparser#propertyDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPropertyAssign(Fileparser.PropertyAssignContext ctx);
	/**
	 * Visit a parse tree produced by the {@code OptionalProperty}
	 * labeled alternative in {@link Fileparser#propertyDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOptionalProperty(Fileparser.OptionalPropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link Fileparser#objectLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectLiteral(Fileparser.ObjectLiteralContext ctx);
	/**
	 * Visit a parse tree produced by {@link Fileparser#objectElementOrPair}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectElementOrPair(Fileparser.ObjectElementOrPairContext ctx);
	/**
	 * Visit a parse tree produced by {@link Fileparser#objectPair}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectPair(Fileparser.ObjectPairContext ctx);
	/**
	 * Visit a parse tree produced by {@link Fileparser#value}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValue(Fileparser.ValueContext ctx);
	/**
	 * Visit a parse tree produced by {@link Fileparser#constructorDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConstructorDeclaration(Fileparser.ConstructorDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Fileparser#constructorParams}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConstructorParams(Fileparser.ConstructorParamsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Fileparser#constructorParam}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConstructorParam(Fileparser.ConstructorParamContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NormalMethod}
	 * labeled alternative in {@link Fileparser#methodDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNormalMethod(Fileparser.NormalMethodContext ctx);
	/**
	 * Visit a parse tree produced by the {@code MethodNoParams}
	 * labeled alternative in {@link Fileparser#methodDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodNoParams(Fileparser.MethodNoParamsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Fileparser#methodParams}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodParams(Fileparser.MethodParamsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Fileparser#methodParam}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodParam(Fileparser.MethodParamContext ctx);
	/**
	 * Visit a parse tree produced by {@link Fileparser#block}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlock(Fileparser.BlockContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ConstDeclaration}
	 * labeled alternative in {@link Fileparser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConstDeclaration(Fileparser.ConstDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by the {@code AssignStatement}
	 * labeled alternative in {@link Fileparser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignStatement(Fileparser.AssignStatementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ThisAssignStatement}
	 * labeled alternative in {@link Fileparser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitThisAssignStatement(Fileparser.ThisAssignStatementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ThisMethodCallStatement}
	 * labeled alternative in {@link Fileparser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitThisMethodCallStatement(Fileparser.ThisMethodCallStatementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprStmt}
	 * labeled alternative in {@link Fileparser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprStmt(Fileparser.ExprStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code IfStatement}
	 * labeled alternative in {@link Fileparser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfStatement(Fileparser.IfStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link Fileparser#expressionStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionStatement(Fileparser.ExpressionStatementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code UnaryPlusExpression}
	 * labeled alternative in {@link Fileparser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnaryPlusExpression(Fileparser.UnaryPlusExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code UnaryMinusExpression}
	 * labeled alternative in {@link Fileparser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnaryMinusExpression(Fileparser.UnaryMinusExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ParenthesizedExpression}
	 * labeled alternative in {@link Fileparser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParenthesizedExpression(Fileparser.ParenthesizedExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ThisExpression}
	 * labeled alternative in {@link Fileparser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitThisExpression(Fileparser.ThisExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code IdentifierExpression}
	 * labeled alternative in {@link Fileparser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdentifierExpression(Fileparser.IdentifierExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ArrayLiteralExpression}
	 * labeled alternative in {@link Fileparser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrayLiteralExpression(Fileparser.ArrayLiteralExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ObjectLiteralExpression}
	 * labeled alternative in {@link Fileparser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectLiteralExpression(Fileparser.ObjectLiteralExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code StringExpression}
	 * labeled alternative in {@link Fileparser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStringExpression(Fileparser.StringExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NumberExpression}
	 * labeled alternative in {@link Fileparser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNumberExpression(Fileparser.NumberExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code BooleanExpression}
	 * labeled alternative in {@link Fileparser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBooleanExpression(Fileparser.BooleanExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NullExpression}
	 * labeled alternative in {@link Fileparser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNullExpression(Fileparser.NullExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Fileparser#arrayLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrayLiteral(Fileparser.ArrayLiteralContext ctx);
	/**
	 * Visit a parse tree produced by {@link Fileparser#argList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArgList(Fileparser.ArgListContext ctx);
	/**
	 * Visit a parse tree produced by the {@code SpreadObjectElement}
	 * labeled alternative in {@link Fileparser#objectElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSpreadObjectElement(Fileparser.SpreadObjectElementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code KeyValueObjectElement}
	 * labeled alternative in {@link Fileparser#objectElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitKeyValueObjectElement(Fileparser.KeyValueObjectElementContext ctx);
}