// Generated from G:/untitled6/src/Antlr/Fileparser.g4 by ANTLR 4.13.1
package Antlr;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link Fileparser}.
 */
public interface FileparserListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link Fileparser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(Fileparser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link Fileparser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(Fileparser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link Fileparser#importStatement}.
	 * @param ctx the parse tree
	 */
	void enterImportStatement(Fileparser.ImportStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link Fileparser#importStatement}.
	 * @param ctx the parse tree
	 */
	void exitImportStatement(Fileparser.ImportStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link Fileparser#importItems}.
	 * @param ctx the parse tree
	 */
	void enterImportItems(Fileparser.ImportItemsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Fileparser#importItems}.
	 * @param ctx the parse tree
	 */
	void exitImportItems(Fileparser.ImportItemsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Fileparser#componentDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterComponentDeclaration(Fileparser.ComponentDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Fileparser#componentDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitComponentDeclaration(Fileparser.ComponentDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by the {@code SelectorProperty}
	 * labeled alternative in {@link Fileparser#componentProperty}.
	 * @param ctx the parse tree
	 */
	void enterSelectorProperty(Fileparser.SelectorPropertyContext ctx);
	/**
	 * Exit a parse tree produced by the {@code SelectorProperty}
	 * labeled alternative in {@link Fileparser#componentProperty}.
	 * @param ctx the parse tree
	 */
	void exitSelectorProperty(Fileparser.SelectorPropertyContext ctx);
	/**
	 * Enter a parse tree produced by the {@code TemplateProperty}
	 * labeled alternative in {@link Fileparser#componentProperty}.
	 * @param ctx the parse tree
	 */
	void enterTemplateProperty(Fileparser.TemplatePropertyContext ctx);
	/**
	 * Exit a parse tree produced by the {@code TemplateProperty}
	 * labeled alternative in {@link Fileparser#componentProperty}.
	 * @param ctx the parse tree
	 */
	void exitTemplateProperty(Fileparser.TemplatePropertyContext ctx);
	/**
	 * Enter a parse tree produced by the {@code StyleProperty}
	 * labeled alternative in {@link Fileparser#componentProperty}.
	 * @param ctx the parse tree
	 */
	void enterStyleProperty(Fileparser.StylePropertyContext ctx);
	/**
	 * Exit a parse tree produced by the {@code StyleProperty}
	 * labeled alternative in {@link Fileparser#componentProperty}.
	 * @param ctx the parse tree
	 */
	void exitStyleProperty(Fileparser.StylePropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link Fileparser#document}.
	 * @param ctx the parse tree
	 */
	void enterDocument(Fileparser.DocumentContext ctx);
	/**
	 * Exit a parse tree produced by {@link Fileparser#document}.
	 * @param ctx the parse tree
	 */
	void exitDocument(Fileparser.DocumentContext ctx);
	/**
	 * Enter a parse tree produced by the {@code DivElement}
	 * labeled alternative in {@link Fileparser#element}.
	 * @param ctx the parse tree
	 */
	void enterDivElement(Fileparser.DivElementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code DivElement}
	 * labeled alternative in {@link Fileparser#element}.
	 * @param ctx the parse tree
	 */
	void exitDivElement(Fileparser.DivElementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code FormElement}
	 * labeled alternative in {@link Fileparser#element}.
	 * @param ctx the parse tree
	 */
	void enterFormElement(Fileparser.FormElementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code FormElement}
	 * labeled alternative in {@link Fileparser#element}.
	 * @param ctx the parse tree
	 */
	void exitFormElement(Fileparser.FormElementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code H2Element}
	 * labeled alternative in {@link Fileparser#element}.
	 * @param ctx the parse tree
	 */
	void enterH2Element(Fileparser.H2ElementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code H2Element}
	 * labeled alternative in {@link Fileparser#element}.
	 * @param ctx the parse tree
	 */
	void exitH2Element(Fileparser.H2ElementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ButtonElement}
	 * labeled alternative in {@link Fileparser#element}.
	 * @param ctx the parse tree
	 */
	void enterButtonElement(Fileparser.ButtonElementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ButtonElement}
	 * labeled alternative in {@link Fileparser#element}.
	 * @param ctx the parse tree
	 */
	void exitButtonElement(Fileparser.ButtonElementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code InputElement}
	 * labeled alternative in {@link Fileparser#element}.
	 * @param ctx the parse tree
	 */
	void enterInputElement(Fileparser.InputElementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code InputElement}
	 * labeled alternative in {@link Fileparser#element}.
	 * @param ctx the parse tree
	 */
	void exitInputElement(Fileparser.InputElementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code TextareaElement}
	 * labeled alternative in {@link Fileparser#element}.
	 * @param ctx the parse tree
	 */
	void enterTextareaElement(Fileparser.TextareaElementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code TextareaElement}
	 * labeled alternative in {@link Fileparser#element}.
	 * @param ctx the parse tree
	 */
	void exitTextareaElement(Fileparser.TextareaElementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ImgElement}
	 * labeled alternative in {@link Fileparser#element}.
	 * @param ctx the parse tree
	 */
	void enterImgElement(Fileparser.ImgElementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ImgElement}
	 * labeled alternative in {@link Fileparser#element}.
	 * @param ctx the parse tree
	 */
	void exitImgElement(Fileparser.ImgElementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PElement}
	 * labeled alternative in {@link Fileparser#element}.
	 * @param ctx the parse tree
	 */
	void enterPElement(Fileparser.PElementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PElement}
	 * labeled alternative in {@link Fileparser#element}.
	 * @param ctx the parse tree
	 */
	void exitPElement(Fileparser.PElementContext ctx);
	/**
	 * Enter a parse tree produced by {@link Fileparser#div}.
	 * @param ctx the parse tree
	 */
	void enterDiv(Fileparser.DivContext ctx);
	/**
	 * Exit a parse tree produced by {@link Fileparser#div}.
	 * @param ctx the parse tree
	 */
	void exitDiv(Fileparser.DivContext ctx);
	/**
	 * Enter a parse tree produced by {@link Fileparser#p}.
	 * @param ctx the parse tree
	 */
	void enterP(Fileparser.PContext ctx);
	/**
	 * Exit a parse tree produced by {@link Fileparser#p}.
	 * @param ctx the parse tree
	 */
	void exitP(Fileparser.PContext ctx);
	/**
	 * Enter a parse tree produced by the {@code InterpolationContent}
	 * labeled alternative in {@link Fileparser#pContent}.
	 * @param ctx the parse tree
	 */
	void enterInterpolationContent(Fileparser.InterpolationContentContext ctx);
	/**
	 * Exit a parse tree produced by the {@code InterpolationContent}
	 * labeled alternative in {@link Fileparser#pContent}.
	 * @param ctx the parse tree
	 */
	void exitInterpolationContent(Fileparser.InterpolationContentContext ctx);
	/**
	 * Enter a parse tree produced by the {@code StringContent}
	 * labeled alternative in {@link Fileparser#pContent}.
	 * @param ctx the parse tree
	 */
	void enterStringContent(Fileparser.StringContentContext ctx);
	/**
	 * Exit a parse tree produced by the {@code StringContent}
	 * labeled alternative in {@link Fileparser#pContent}.
	 * @param ctx the parse tree
	 */
	void exitStringContent(Fileparser.StringContentContext ctx);
	/**
	 * Enter a parse tree produced by the {@code IdentifierContent}
	 * labeled alternative in {@link Fileparser#pContent}.
	 * @param ctx the parse tree
	 */
	void enterIdentifierContent(Fileparser.IdentifierContentContext ctx);
	/**
	 * Exit a parse tree produced by the {@code IdentifierContent}
	 * labeled alternative in {@link Fileparser#pContent}.
	 * @param ctx the parse tree
	 */
	void exitIdentifierContent(Fileparser.IdentifierContentContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ColonContent}
	 * labeled alternative in {@link Fileparser#pContent}.
	 * @param ctx the parse tree
	 */
	void enterColonContent(Fileparser.ColonContentContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ColonContent}
	 * labeled alternative in {@link Fileparser#pContent}.
	 * @param ctx the parse tree
	 */
	void exitColonContent(Fileparser.ColonContentContext ctx);
	/**
	 * Enter a parse tree produced by the {@code DollarContent}
	 * labeled alternative in {@link Fileparser#pContent}.
	 * @param ctx the parse tree
	 */
	void enterDollarContent(Fileparser.DollarContentContext ctx);
	/**
	 * Exit a parse tree produced by the {@code DollarContent}
	 * labeled alternative in {@link Fileparser#pContent}.
	 * @param ctx the parse tree
	 */
	void exitDollarContent(Fileparser.DollarContentContext ctx);
	/**
	 * Enter a parse tree produced by {@link Fileparser#img}.
	 * @param ctx the parse tree
	 */
	void enterImg(Fileparser.ImgContext ctx);
	/**
	 * Exit a parse tree produced by {@link Fileparser#img}.
	 * @param ctx the parse tree
	 */
	void exitImg(Fileparser.ImgContext ctx);
	/**
	 * Enter a parse tree produced by {@link Fileparser#form}.
	 * @param ctx the parse tree
	 */
	void enterForm(Fileparser.FormContext ctx);
	/**
	 * Exit a parse tree produced by {@link Fileparser#form}.
	 * @param ctx the parse tree
	 */
	void exitForm(Fileparser.FormContext ctx);
	/**
	 * Enter a parse tree produced by {@link Fileparser#input}.
	 * @param ctx the parse tree
	 */
	void enterInput(Fileparser.InputContext ctx);
	/**
	 * Exit a parse tree produced by {@link Fileparser#input}.
	 * @param ctx the parse tree
	 */
	void exitInput(Fileparser.InputContext ctx);
	/**
	 * Enter a parse tree produced by {@link Fileparser#textarea}.
	 * @param ctx the parse tree
	 */
	void enterTextarea(Fileparser.TextareaContext ctx);
	/**
	 * Exit a parse tree produced by {@link Fileparser#textarea}.
	 * @param ctx the parse tree
	 */
	void exitTextarea(Fileparser.TextareaContext ctx);
	/**
	 * Enter a parse tree produced by {@link Fileparser#button}.
	 * @param ctx the parse tree
	 */
	void enterButton(Fileparser.ButtonContext ctx);
	/**
	 * Exit a parse tree produced by {@link Fileparser#button}.
	 * @param ctx the parse tree
	 */
	void exitButton(Fileparser.ButtonContext ctx);
	/**
	 * Enter a parse tree produced by the {@code TypeButtonAttribute}
	 * labeled alternative in {@link Fileparser#buttonAttribute}.
	 * @param ctx the parse tree
	 */
	void enterTypeButtonAttribute(Fileparser.TypeButtonAttributeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code TypeButtonAttribute}
	 * labeled alternative in {@link Fileparser#buttonAttribute}.
	 * @param ctx the parse tree
	 */
	void exitTypeButtonAttribute(Fileparser.TypeButtonAttributeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code RouterLinkButtonAttribute}
	 * labeled alternative in {@link Fileparser#buttonAttribute}.
	 * @param ctx the parse tree
	 */
	void enterRouterLinkButtonAttribute(Fileparser.RouterLinkButtonAttributeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code RouterLinkButtonAttribute}
	 * labeled alternative in {@link Fileparser#buttonAttribute}.
	 * @param ctx the parse tree
	 */
	void exitRouterLinkButtonAttribute(Fileparser.RouterLinkButtonAttributeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code InterpolationButtonAttribute}
	 * labeled alternative in {@link Fileparser#buttonAttribute}.
	 * @param ctx the parse tree
	 */
	void enterInterpolationButtonAttribute(Fileparser.InterpolationButtonAttributeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code InterpolationButtonAttribute}
	 * labeled alternative in {@link Fileparser#buttonAttribute}.
	 * @param ctx the parse tree
	 */
	void exitInterpolationButtonAttribute(Fileparser.InterpolationButtonAttributeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ClickButtonAttribute}
	 * labeled alternative in {@link Fileparser#buttonAttribute}.
	 * @param ctx the parse tree
	 */
	void enterClickButtonAttribute(Fileparser.ClickButtonAttributeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ClickButtonAttribute}
	 * labeled alternative in {@link Fileparser#buttonAttribute}.
	 * @param ctx the parse tree
	 */
	void exitClickButtonAttribute(Fileparser.ClickButtonAttributeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code IdentifierButtonAttribute}
	 * labeled alternative in {@link Fileparser#buttonAttribute}.
	 * @param ctx the parse tree
	 */
	void enterIdentifierButtonAttribute(Fileparser.IdentifierButtonAttributeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code IdentifierButtonAttribute}
	 * labeled alternative in {@link Fileparser#buttonAttribute}.
	 * @param ctx the parse tree
	 */
	void exitIdentifierButtonAttribute(Fileparser.IdentifierButtonAttributeContext ctx);
	/**
	 * Enter a parse tree produced by {@link Fileparser#h2}.
	 * @param ctx the parse tree
	 */
	void enterH2(Fileparser.H2Context ctx);
	/**
	 * Exit a parse tree produced by {@link Fileparser#h2}.
	 * @param ctx the parse tree
	 */
	void exitH2(Fileparser.H2Context ctx);
	/**
	 * Enter a parse tree produced by {@link Fileparser#interpolation}.
	 * @param ctx the parse tree
	 */
	void enterInterpolation(Fileparser.InterpolationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Fileparser#interpolation}.
	 * @param ctx the parse tree
	 */
	void exitInterpolation(Fileparser.InterpolationContext ctx);
	/**
	 * Enter a parse tree produced by the {@code SimpleInterpolation}
	 * labeled alternative in {@link Fileparser#interpolationExpression}.
	 * @param ctx the parse tree
	 */
	void enterSimpleInterpolation(Fileparser.SimpleInterpolationContext ctx);
	/**
	 * Exit a parse tree produced by the {@code SimpleInterpolation}
	 * labeled alternative in {@link Fileparser#interpolationExpression}.
	 * @param ctx the parse tree
	 */
	void exitSimpleInterpolation(Fileparser.SimpleInterpolationContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ConditionalInterpolation}
	 * labeled alternative in {@link Fileparser#interpolationExpression}.
	 * @param ctx the parse tree
	 */
	void enterConditionalInterpolation(Fileparser.ConditionalInterpolationContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ConditionalInterpolation}
	 * labeled alternative in {@link Fileparser#interpolationExpression}.
	 * @param ctx the parse tree
	 */
	void exitConditionalInterpolation(Fileparser.ConditionalInterpolationContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ClassAttribute}
	 * labeled alternative in {@link Fileparser#attribute}.
	 * @param ctx the parse tree
	 */
	void enterClassAttribute(Fileparser.ClassAttributeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ClassAttribute}
	 * labeled alternative in {@link Fileparser#attribute}.
	 * @param ctx the parse tree
	 */
	void exitClassAttribute(Fileparser.ClassAttributeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NgForAttribute}
	 * labeled alternative in {@link Fileparser#attribute}.
	 * @param ctx the parse tree
	 */
	void enterNgForAttribute(Fileparser.NgForAttributeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NgForAttribute}
	 * labeled alternative in {@link Fileparser#attribute}.
	 * @param ctx the parse tree
	 */
	void exitNgForAttribute(Fileparser.NgForAttributeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NgIfAttribute}
	 * labeled alternative in {@link Fileparser#attribute}.
	 * @param ctx the parse tree
	 */
	void enterNgIfAttribute(Fileparser.NgIfAttributeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NgIfAttribute}
	 * labeled alternative in {@link Fileparser#attribute}.
	 * @param ctx the parse tree
	 */
	void exitNgIfAttribute(Fileparser.NgIfAttributeContext ctx);
	/**
	 * Enter a parse tree produced by {@link Fileparser#formAttribute}.
	 * @param ctx the parse tree
	 */
	void enterFormAttribute(Fileparser.FormAttributeContext ctx);
	/**
	 * Exit a parse tree produced by {@link Fileparser#formAttribute}.
	 * @param ctx the parse tree
	 */
	void exitFormAttribute(Fileparser.FormAttributeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NgModelInputAttribute}
	 * labeled alternative in {@link Fileparser#inputAttribute}.
	 * @param ctx the parse tree
	 */
	void enterNgModelInputAttribute(Fileparser.NgModelInputAttributeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NgModelInputAttribute}
	 * labeled alternative in {@link Fileparser#inputAttribute}.
	 * @param ctx the parse tree
	 */
	void exitNgModelInputAttribute(Fileparser.NgModelInputAttributeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameInputAttribute}
	 * labeled alternative in {@link Fileparser#inputAttribute}.
	 * @param ctx the parse tree
	 */
	void enterNameInputAttribute(Fileparser.NameInputAttributeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameInputAttribute}
	 * labeled alternative in {@link Fileparser#inputAttribute}.
	 * @param ctx the parse tree
	 */
	void exitNameInputAttribute(Fileparser.NameInputAttributeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PlaceholderInputAttribute}
	 * labeled alternative in {@link Fileparser#inputAttribute}.
	 * @param ctx the parse tree
	 */
	void enterPlaceholderInputAttribute(Fileparser.PlaceholderInputAttributeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PlaceholderInputAttribute}
	 * labeled alternative in {@link Fileparser#inputAttribute}.
	 * @param ctx the parse tree
	 */
	void exitPlaceholderInputAttribute(Fileparser.PlaceholderInputAttributeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code RequiredInputAttribute}
	 * labeled alternative in {@link Fileparser#inputAttribute}.
	 * @param ctx the parse tree
	 */
	void enterRequiredInputAttribute(Fileparser.RequiredInputAttributeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code RequiredInputAttribute}
	 * labeled alternative in {@link Fileparser#inputAttribute}.
	 * @param ctx the parse tree
	 */
	void exitRequiredInputAttribute(Fileparser.RequiredInputAttributeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code TypeInputAttribute}
	 * labeled alternative in {@link Fileparser#inputAttribute}.
	 * @param ctx the parse tree
	 */
	void enterTypeInputAttribute(Fileparser.TypeInputAttributeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code TypeInputAttribute}
	 * labeled alternative in {@link Fileparser#inputAttribute}.
	 * @param ctx the parse tree
	 */
	void exitTypeInputAttribute(Fileparser.TypeInputAttributeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NgModelTextareaAttribute}
	 * labeled alternative in {@link Fileparser#textareaAttribute}.
	 * @param ctx the parse tree
	 */
	void enterNgModelTextareaAttribute(Fileparser.NgModelTextareaAttributeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NgModelTextareaAttribute}
	 * labeled alternative in {@link Fileparser#textareaAttribute}.
	 * @param ctx the parse tree
	 */
	void exitNgModelTextareaAttribute(Fileparser.NgModelTextareaAttributeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NameTextareaAttribute}
	 * labeled alternative in {@link Fileparser#textareaAttribute}.
	 * @param ctx the parse tree
	 */
	void enterNameTextareaAttribute(Fileparser.NameTextareaAttributeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NameTextareaAttribute}
	 * labeled alternative in {@link Fileparser#textareaAttribute}.
	 * @param ctx the parse tree
	 */
	void exitNameTextareaAttribute(Fileparser.NameTextareaAttributeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PlaceholderTextareaAttribute}
	 * labeled alternative in {@link Fileparser#textareaAttribute}.
	 * @param ctx the parse tree
	 */
	void enterPlaceholderTextareaAttribute(Fileparser.PlaceholderTextareaAttributeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PlaceholderTextareaAttribute}
	 * labeled alternative in {@link Fileparser#textareaAttribute}.
	 * @param ctx the parse tree
	 */
	void exitPlaceholderTextareaAttribute(Fileparser.PlaceholderTextareaAttributeContext ctx);
	/**
	 * Enter a parse tree produced by {@link Fileparser#stylesheet}.
	 * @param ctx the parse tree
	 */
	void enterStylesheet(Fileparser.StylesheetContext ctx);
	/**
	 * Exit a parse tree produced by {@link Fileparser#stylesheet}.
	 * @param ctx the parse tree
	 */
	void exitStylesheet(Fileparser.StylesheetContext ctx);
	/**
	 * Enter a parse tree produced by {@link Fileparser#rule}.
	 * @param ctx the parse tree
	 */
	void enterRule(Fileparser.RuleContext ctx);
	/**
	 * Exit a parse tree produced by {@link Fileparser#rule}.
	 * @param ctx the parse tree
	 */
	void exitRule(Fileparser.RuleContext ctx);
	/**
	 * Enter a parse tree produced by {@link Fileparser#selector}.
	 * @param ctx the parse tree
	 */
	void enterSelector(Fileparser.SelectorContext ctx);
	/**
	 * Exit a parse tree produced by {@link Fileparser#selector}.
	 * @param ctx the parse tree
	 */
	void exitSelector(Fileparser.SelectorContext ctx);
	/**
	 * Enter a parse tree produced by {@link Fileparser#complexSelector}.
	 * @param ctx the parse tree
	 */
	void enterComplexSelector(Fileparser.ComplexSelectorContext ctx);
	/**
	 * Exit a parse tree produced by {@link Fileparser#complexSelector}.
	 * @param ctx the parse tree
	 */
	void exitComplexSelector(Fileparser.ComplexSelectorContext ctx);
	/**
	 * Enter a parse tree produced by {@link Fileparser#selectorSequence}.
	 * @param ctx the parse tree
	 */
	void enterSelectorSequence(Fileparser.SelectorSequenceContext ctx);
	/**
	 * Exit a parse tree produced by {@link Fileparser#selectorSequence}.
	 * @param ctx the parse tree
	 */
	void exitSelectorSequence(Fileparser.SelectorSequenceContext ctx);
	/**
	 * Enter a parse tree produced by {@link Fileparser#simpleSelector}.
	 * @param ctx the parse tree
	 */
	void enterSimpleSelector(Fileparser.SimpleSelectorContext ctx);
	/**
	 * Exit a parse tree produced by {@link Fileparser#simpleSelector}.
	 * @param ctx the parse tree
	 */
	void exitSimpleSelector(Fileparser.SimpleSelectorContext ctx);
	/**
	 * Enter a parse tree produced by {@link Fileparser#elementName}.
	 * @param ctx the parse tree
	 */
	void enterElementName(Fileparser.ElementNameContext ctx);
	/**
	 * Exit a parse tree produced by {@link Fileparser#elementName}.
	 * @param ctx the parse tree
	 */
	void exitElementName(Fileparser.ElementNameContext ctx);
	/**
	 * Enter a parse tree produced by {@link Fileparser#classSelector}.
	 * @param ctx the parse tree
	 */
	void enterClassSelector(Fileparser.ClassSelectorContext ctx);
	/**
	 * Exit a parse tree produced by {@link Fileparser#classSelector}.
	 * @param ctx the parse tree
	 */
	void exitClassSelector(Fileparser.ClassSelectorContext ctx);
	/**
	 * Enter a parse tree produced by {@link Fileparser#idSelector}.
	 * @param ctx the parse tree
	 */
	void enterIdSelector(Fileparser.IdSelectorContext ctx);
	/**
	 * Exit a parse tree produced by {@link Fileparser#idSelector}.
	 * @param ctx the parse tree
	 */
	void exitIdSelector(Fileparser.IdSelectorContext ctx);
	/**
	 * Enter a parse tree produced by {@link Fileparser#pseudoClassSelector}.
	 * @param ctx the parse tree
	 */
	void enterPseudoClassSelector(Fileparser.PseudoClassSelectorContext ctx);
	/**
	 * Exit a parse tree produced by {@link Fileparser#pseudoClassSelector}.
	 * @param ctx the parse tree
	 */
	void exitPseudoClassSelector(Fileparser.PseudoClassSelectorContext ctx);
	/**
	 * Enter a parse tree produced by {@link Fileparser#declaration}.
	 * @param ctx the parse tree
	 */
	void enterDeclaration(Fileparser.DeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Fileparser#declaration}.
	 * @param ctx the parse tree
	 */
	void exitDeclaration(Fileparser.DeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Fileparser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExpr(Fileparser.ExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link Fileparser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExpr(Fileparser.ExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link Fileparser#term}.
	 * @param ctx the parse tree
	 */
	void enterTerm(Fileparser.TermContext ctx);
	/**
	 * Exit a parse tree produced by {@link Fileparser#term}.
	 * @param ctx the parse tree
	 */
	void exitTerm(Fileparser.TermContext ctx);
	/**
	 * Enter a parse tree produced by {@link Fileparser#functionCall}.
	 * @param ctx the parse tree
	 */
	void enterFunctionCall(Fileparser.FunctionCallContext ctx);
	/**
	 * Exit a parse tree produced by {@link Fileparser#functionCall}.
	 * @param ctx the parse tree
	 */
	void exitFunctionCall(Fileparser.FunctionCallContext ctx);
	/**
	 * Enter a parse tree produced by {@link Fileparser#argument}.
	 * @param ctx the parse tree
	 */
	void enterArgument(Fileparser.ArgumentContext ctx);
	/**
	 * Exit a parse tree produced by {@link Fileparser#argument}.
	 * @param ctx the parse tree
	 */
	void exitArgument(Fileparser.ArgumentContext ctx);
	/**
	 * Enter a parse tree produced by {@link Fileparser#exportClass}.
	 * @param ctx the parse tree
	 */
	void enterExportClass(Fileparser.ExportClassContext ctx);
	/**
	 * Exit a parse tree produced by {@link Fileparser#exportClass}.
	 * @param ctx the parse tree
	 */
	void exitExportClass(Fileparser.ExportClassContext ctx);
	/**
	 * Enter a parse tree produced by {@link Fileparser#implementsClause}.
	 * @param ctx the parse tree
	 */
	void enterImplementsClause(Fileparser.ImplementsClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link Fileparser#implementsClause}.
	 * @param ctx the parse tree
	 */
	void exitImplementsClause(Fileparser.ImplementsClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link Fileparser#classBody}.
	 * @param ctx the parse tree
	 */
	void enterClassBody(Fileparser.ClassBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link Fileparser#classBody}.
	 * @param ctx the parse tree
	 */
	void exitClassBody(Fileparser.ClassBodyContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PropertyWithObject}
	 * labeled alternative in {@link Fileparser#propertyDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterPropertyWithObject(Fileparser.PropertyWithObjectContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PropertyWithObject}
	 * labeled alternative in {@link Fileparser#propertyDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitPropertyWithObject(Fileparser.PropertyWithObjectContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PropertyAssign}
	 * labeled alternative in {@link Fileparser#propertyDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterPropertyAssign(Fileparser.PropertyAssignContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PropertyAssign}
	 * labeled alternative in {@link Fileparser#propertyDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitPropertyAssign(Fileparser.PropertyAssignContext ctx);
	/**
	 * Enter a parse tree produced by the {@code OptionalProperty}
	 * labeled alternative in {@link Fileparser#propertyDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterOptionalProperty(Fileparser.OptionalPropertyContext ctx);
	/**
	 * Exit a parse tree produced by the {@code OptionalProperty}
	 * labeled alternative in {@link Fileparser#propertyDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitOptionalProperty(Fileparser.OptionalPropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link Fileparser#objectLiteral}.
	 * @param ctx the parse tree
	 */
	void enterObjectLiteral(Fileparser.ObjectLiteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link Fileparser#objectLiteral}.
	 * @param ctx the parse tree
	 */
	void exitObjectLiteral(Fileparser.ObjectLiteralContext ctx);
	/**
	 * Enter a parse tree produced by {@link Fileparser#objectElementOrPair}.
	 * @param ctx the parse tree
	 */
	void enterObjectElementOrPair(Fileparser.ObjectElementOrPairContext ctx);
	/**
	 * Exit a parse tree produced by {@link Fileparser#objectElementOrPair}.
	 * @param ctx the parse tree
	 */
	void exitObjectElementOrPair(Fileparser.ObjectElementOrPairContext ctx);
	/**
	 * Enter a parse tree produced by {@link Fileparser#objectPair}.
	 * @param ctx the parse tree
	 */
	void enterObjectPair(Fileparser.ObjectPairContext ctx);
	/**
	 * Exit a parse tree produced by {@link Fileparser#objectPair}.
	 * @param ctx the parse tree
	 */
	void exitObjectPair(Fileparser.ObjectPairContext ctx);
	/**
	 * Enter a parse tree produced by {@link Fileparser#value}.
	 * @param ctx the parse tree
	 */
	void enterValue(Fileparser.ValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link Fileparser#value}.
	 * @param ctx the parse tree
	 */
	void exitValue(Fileparser.ValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link Fileparser#constructorDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterConstructorDeclaration(Fileparser.ConstructorDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Fileparser#constructorDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitConstructorDeclaration(Fileparser.ConstructorDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Fileparser#constructorParams}.
	 * @param ctx the parse tree
	 */
	void enterConstructorParams(Fileparser.ConstructorParamsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Fileparser#constructorParams}.
	 * @param ctx the parse tree
	 */
	void exitConstructorParams(Fileparser.ConstructorParamsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Fileparser#constructorParam}.
	 * @param ctx the parse tree
	 */
	void enterConstructorParam(Fileparser.ConstructorParamContext ctx);
	/**
	 * Exit a parse tree produced by {@link Fileparser#constructorParam}.
	 * @param ctx the parse tree
	 */
	void exitConstructorParam(Fileparser.ConstructorParamContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NormalMethod}
	 * labeled alternative in {@link Fileparser#methodDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterNormalMethod(Fileparser.NormalMethodContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NormalMethod}
	 * labeled alternative in {@link Fileparser#methodDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitNormalMethod(Fileparser.NormalMethodContext ctx);
	/**
	 * Enter a parse tree produced by the {@code MethodNoParams}
	 * labeled alternative in {@link Fileparser#methodDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterMethodNoParams(Fileparser.MethodNoParamsContext ctx);
	/**
	 * Exit a parse tree produced by the {@code MethodNoParams}
	 * labeled alternative in {@link Fileparser#methodDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitMethodNoParams(Fileparser.MethodNoParamsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Fileparser#methodParams}.
	 * @param ctx the parse tree
	 */
	void enterMethodParams(Fileparser.MethodParamsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Fileparser#methodParams}.
	 * @param ctx the parse tree
	 */
	void exitMethodParams(Fileparser.MethodParamsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Fileparser#methodParam}.
	 * @param ctx the parse tree
	 */
	void enterMethodParam(Fileparser.MethodParamContext ctx);
	/**
	 * Exit a parse tree produced by {@link Fileparser#methodParam}.
	 * @param ctx the parse tree
	 */
	void exitMethodParam(Fileparser.MethodParamContext ctx);
	/**
	 * Enter a parse tree produced by {@link Fileparser#block}.
	 * @param ctx the parse tree
	 */
	void enterBlock(Fileparser.BlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link Fileparser#block}.
	 * @param ctx the parse tree
	 */
	void exitBlock(Fileparser.BlockContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ConstDeclaration}
	 * labeled alternative in {@link Fileparser#statement}.
	 * @param ctx the parse tree
	 */
	void enterConstDeclaration(Fileparser.ConstDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ConstDeclaration}
	 * labeled alternative in {@link Fileparser#statement}.
	 * @param ctx the parse tree
	 */
	void exitConstDeclaration(Fileparser.ConstDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by the {@code AssignStatement}
	 * labeled alternative in {@link Fileparser#statement}.
	 * @param ctx the parse tree
	 */
	void enterAssignStatement(Fileparser.AssignStatementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code AssignStatement}
	 * labeled alternative in {@link Fileparser#statement}.
	 * @param ctx the parse tree
	 */
	void exitAssignStatement(Fileparser.AssignStatementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ThisAssignStatement}
	 * labeled alternative in {@link Fileparser#statement}.
	 * @param ctx the parse tree
	 */
	void enterThisAssignStatement(Fileparser.ThisAssignStatementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ThisAssignStatement}
	 * labeled alternative in {@link Fileparser#statement}.
	 * @param ctx the parse tree
	 */
	void exitThisAssignStatement(Fileparser.ThisAssignStatementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ThisMethodCallStatement}
	 * labeled alternative in {@link Fileparser#statement}.
	 * @param ctx the parse tree
	 */
	void enterThisMethodCallStatement(Fileparser.ThisMethodCallStatementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ThisMethodCallStatement}
	 * labeled alternative in {@link Fileparser#statement}.
	 * @param ctx the parse tree
	 */
	void exitThisMethodCallStatement(Fileparser.ThisMethodCallStatementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprStmt}
	 * labeled alternative in {@link Fileparser#statement}.
	 * @param ctx the parse tree
	 */
	void enterExprStmt(Fileparser.ExprStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprStmt}
	 * labeled alternative in {@link Fileparser#statement}.
	 * @param ctx the parse tree
	 */
	void exitExprStmt(Fileparser.ExprStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code IfStatement}
	 * labeled alternative in {@link Fileparser#statement}.
	 * @param ctx the parse tree
	 */
	void enterIfStatement(Fileparser.IfStatementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code IfStatement}
	 * labeled alternative in {@link Fileparser#statement}.
	 * @param ctx the parse tree
	 */
	void exitIfStatement(Fileparser.IfStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link Fileparser#expressionStatement}.
	 * @param ctx the parse tree
	 */
	void enterExpressionStatement(Fileparser.ExpressionStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link Fileparser#expressionStatement}.
	 * @param ctx the parse tree
	 */
	void exitExpressionStatement(Fileparser.ExpressionStatementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code UnaryPlusExpression}
	 * labeled alternative in {@link Fileparser#expression}.
	 * @param ctx the parse tree
	 */
	void enterUnaryPlusExpression(Fileparser.UnaryPlusExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code UnaryPlusExpression}
	 * labeled alternative in {@link Fileparser#expression}.
	 * @param ctx the parse tree
	 */
	void exitUnaryPlusExpression(Fileparser.UnaryPlusExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code UnaryMinusExpression}
	 * labeled alternative in {@link Fileparser#expression}.
	 * @param ctx the parse tree
	 */
	void enterUnaryMinusExpression(Fileparser.UnaryMinusExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code UnaryMinusExpression}
	 * labeled alternative in {@link Fileparser#expression}.
	 * @param ctx the parse tree
	 */
	void exitUnaryMinusExpression(Fileparser.UnaryMinusExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ParenthesizedExpression}
	 * labeled alternative in {@link Fileparser#expression}.
	 * @param ctx the parse tree
	 */
	void enterParenthesizedExpression(Fileparser.ParenthesizedExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ParenthesizedExpression}
	 * labeled alternative in {@link Fileparser#expression}.
	 * @param ctx the parse tree
	 */
	void exitParenthesizedExpression(Fileparser.ParenthesizedExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ThisExpression}
	 * labeled alternative in {@link Fileparser#expression}.
	 * @param ctx the parse tree
	 */
	void enterThisExpression(Fileparser.ThisExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ThisExpression}
	 * labeled alternative in {@link Fileparser#expression}.
	 * @param ctx the parse tree
	 */
	void exitThisExpression(Fileparser.ThisExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code IdentifierExpression}
	 * labeled alternative in {@link Fileparser#expression}.
	 * @param ctx the parse tree
	 */
	void enterIdentifierExpression(Fileparser.IdentifierExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code IdentifierExpression}
	 * labeled alternative in {@link Fileparser#expression}.
	 * @param ctx the parse tree
	 */
	void exitIdentifierExpression(Fileparser.IdentifierExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ArrayLiteralExpression}
	 * labeled alternative in {@link Fileparser#expression}.
	 * @param ctx the parse tree
	 */
	void enterArrayLiteralExpression(Fileparser.ArrayLiteralExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ArrayLiteralExpression}
	 * labeled alternative in {@link Fileparser#expression}.
	 * @param ctx the parse tree
	 */
	void exitArrayLiteralExpression(Fileparser.ArrayLiteralExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ObjectLiteralExpression}
	 * labeled alternative in {@link Fileparser#expression}.
	 * @param ctx the parse tree
	 */
	void enterObjectLiteralExpression(Fileparser.ObjectLiteralExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ObjectLiteralExpression}
	 * labeled alternative in {@link Fileparser#expression}.
	 * @param ctx the parse tree
	 */
	void exitObjectLiteralExpression(Fileparser.ObjectLiteralExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code StringExpression}
	 * labeled alternative in {@link Fileparser#expression}.
	 * @param ctx the parse tree
	 */
	void enterStringExpression(Fileparser.StringExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code StringExpression}
	 * labeled alternative in {@link Fileparser#expression}.
	 * @param ctx the parse tree
	 */
	void exitStringExpression(Fileparser.StringExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NumberExpression}
	 * labeled alternative in {@link Fileparser#expression}.
	 * @param ctx the parse tree
	 */
	void enterNumberExpression(Fileparser.NumberExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NumberExpression}
	 * labeled alternative in {@link Fileparser#expression}.
	 * @param ctx the parse tree
	 */
	void exitNumberExpression(Fileparser.NumberExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code BooleanExpression}
	 * labeled alternative in {@link Fileparser#expression}.
	 * @param ctx the parse tree
	 */
	void enterBooleanExpression(Fileparser.BooleanExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code BooleanExpression}
	 * labeled alternative in {@link Fileparser#expression}.
	 * @param ctx the parse tree
	 */
	void exitBooleanExpression(Fileparser.BooleanExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NullExpression}
	 * labeled alternative in {@link Fileparser#expression}.
	 * @param ctx the parse tree
	 */
	void enterNullExpression(Fileparser.NullExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NullExpression}
	 * labeled alternative in {@link Fileparser#expression}.
	 * @param ctx the parse tree
	 */
	void exitNullExpression(Fileparser.NullExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Fileparser#arrayLiteral}.
	 * @param ctx the parse tree
	 */
	void enterArrayLiteral(Fileparser.ArrayLiteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link Fileparser#arrayLiteral}.
	 * @param ctx the parse tree
	 */
	void exitArrayLiteral(Fileparser.ArrayLiteralContext ctx);
	/**
	 * Enter a parse tree produced by {@link Fileparser#argList}.
	 * @param ctx the parse tree
	 */
	void enterArgList(Fileparser.ArgListContext ctx);
	/**
	 * Exit a parse tree produced by {@link Fileparser#argList}.
	 * @param ctx the parse tree
	 */
	void exitArgList(Fileparser.ArgListContext ctx);
	/**
	 * Enter a parse tree produced by the {@code SpreadObjectElement}
	 * labeled alternative in {@link Fileparser#objectElement}.
	 * @param ctx the parse tree
	 */
	void enterSpreadObjectElement(Fileparser.SpreadObjectElementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code SpreadObjectElement}
	 * labeled alternative in {@link Fileparser#objectElement}.
	 * @param ctx the parse tree
	 */
	void exitSpreadObjectElement(Fileparser.SpreadObjectElementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code KeyValueObjectElement}
	 * labeled alternative in {@link Fileparser#objectElement}.
	 * @param ctx the parse tree
	 */
	void enterKeyValueObjectElement(Fileparser.KeyValueObjectElementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code KeyValueObjectElement}
	 * labeled alternative in {@link Fileparser#objectElement}.
	 * @param ctx the parse tree
	 */
	void exitKeyValueObjectElement(Fileparser.KeyValueObjectElementContext ctx);
}