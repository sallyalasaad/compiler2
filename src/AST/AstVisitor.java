package AST;

public interface AstVisitor<T> {

    T visitProgram(Program program);
    T visitImportStatement(ImportStatement stmt);
    T visitComponentDeclaration(ComponentDeclaration decl);
    T visitSelectorProperty(SelectorProperty prop);
    T visitTemplateProperty(TemplateProperty prop);
    T visitStyleProperty(StyleProperty prop);


    T visitConstructorParam(ConstructorParam param);
    T visitConstructorParams(ConstructorParams params);



    T visitDivElement(DivElement div);
    T visitPElement(PElement p);
    T visitFormElement(FormElement form);
    T visitH2Element(H2Element h2);
    T visitButtonElement(ButtonElement button);
    T visitInputElement(InputElement input);
    T visitTextareaElement(TextareaElement textarea);
    T visitImgElement(ImgElement img);


    T visitStringContent(StringContent content);
    T visitInterpolationContent(InterpolationContent content);


    T visitIdentifierExpression(IdentifierExpression expr);
    T visitConditionalInterpolationExpression(ConditionalInterpolationExpression expr);


    T visitStylesheet(Stylesheet stylesheet);
    T visitRule(Rule rule);
    T visitDeclaration(Declaration declaration);
    T visitTermIdentifier(TermIdentifier termIdentifier);
    T visitTermNumber(TermNumber termNumber);
    T visitTermString(TermString termString);
    T visitTermColor(TermColor termColor);
    T visitFunctionCall(FunctionCall functionCall);


    T visitIdentifierContent(IdentifierContent content);
    T visitColonContent(ColonContent content);
    T visitDollarContent(DollarContent content);


    T visitClassAttribute(ClassAttribute attr);
    T visitNgForAttribute(NgForAttribute attr);
    T visitNgIfAttribute(NgIfAttribute attr);


    T visitNgModelInputAttribute(NgModelInputAttribute attr);
    T visitNameInputAttribute(NameInputAttribute attr);
    T visitPlaceholderInputAttribute(PlaceholderInputAttribute attr);
    T visitRequiredInputAttribute(RequiredInputAttribute attr);
    T visitTypeInputAttribute(TypeInputAttribute attr);


    T visitNgModelTextareaAttribute(NgModelTextareaAttribute attr);
    T visitNameTextareaAttribute(NameTextareaAttribute attr);
    T visitPlaceholderTextareaAttribute(PlaceholderTextareaAttribute attr);


    T visitTypeButtonAttribute(TypeButtonAttribute attr);
    T visitRouterLinkButtonAttribute(RouterLinkButtonAttribute attr);
    T visitClickButtonAttribute(ClickButtonAttribute attr);
    T visitInterpolationButtonAttribute(InterpolationButtonAttribute attr);
    T visitIdentifierButtonAttribute(IdentifierButtonAttribute attr);


    T visitExportedClass(ExportedClass exportedClass);
    T visitImplementsClause(ImplementsClause implementsClause);
    T visitClassBody(ClassBody classBody);


    T visitPropertyWithObject(PropertyWithObject propertyWithObject);
    T visitPropertyAssign(PropertyAssign propertyAssign);
    T visitOptionalProperty(OptionalProperty optionalProperty);


    T visitObjectLiteral(ObjectLiteral objectLiteral);
    T visitObjectPair(ObjectPair objectPair);
    T visitSpreadObjectElement(SpreadObjectElement spreadElement);


    T visitConstructorDeclaration(ConstructorDeclaration constructorDeclaration);
   T visitMethodDeclaration(MethodDeclaration methodDeclaration);
    T visitBlock(Block block);
    T visitConstDeclaration(ConstDeclaration decl);
    T visitAssignStatement(AssignStatement assign);
    T visitThisAssignStatement(ThisAssignStatement assign);
    T visitThisMethodCallStatement(ThisMethodCallStatement call);
    T visitExpressionStatement(ExpressionStatement stmt);


    T visitUnaryPlusExpression(UnaryPlusExpression expr);
    T visitParenthesizedExpression(ParenthesizedExpression expr);
    T visitThisExpression(ThisExpression expr);

    T visitArrayLiteral(ArrayLiteral arrayLiteral);

    T visitKeyValueObjectElement(KeyValueObjectElement keyValue);
    T visitStringExpression(StringExpression stringExpr);
    T visitNumberExpression(NumberExpression numberExpr);
    T visitBooleanExpression(BooleanExpression booleanExpr);
    T visitNullExpression(NullExpression nullExpr);

    T visitIfStatement(IfStatement ifStatement);
    T visitMethodParam(MethodParam methodParam);



}
