
import AST.*;
import Semantierror.SemanticError;
import Semantierror.SemanticErrorReporter;
import SymbolTable.CssPropertySymbolTable;
import SymbolTable.HtmlSymbolTable;
import SymbolTable.SelectorSymbolTable;
import SymbolTable.VariableSymbol;
import Antlr.Fileparser;
import Antlr.FileparserBaseVisitor;
import org.antlr.v4.runtime.tree.TerminalNode;

import java.util.*;

public class Visitor extends FileparserBaseVisitor<AstNode> {

    private final List<String> semanticErrors = new ArrayList<>();
    private final Set<String> usedComponentProperties = new HashSet<>();
    private final SelectorSymbolTable selectorSymbolTable = new SelectorSymbolTable();
    private CssPropertySymbolTable cssPropertySymbolTable = new CssPropertySymbolTable();
    private HtmlSymbolTable htmlSymbolTable = new HtmlSymbolTable();
    private String currentParent = null;

    private Set<String> reportedConflicts = new HashSet<>();
    private List<String> currentSelectors;
    private SemanticErrorReporter errorReporter = new SemanticErrorReporter();
    private SemanticErrorReporter semanticErrorReporter = new SemanticErrorReporter();
    public SemanticErrorReporter getSemanticErrorReporter() {
        return semanticErrorReporter;
    }
    public CssPropertySymbolTable getCssPropertySymbolTable() {
        return cssPropertySymbolTable;
    }

    Map<String, VariableSymbol> symbolTable = new HashMap<>();
    private final Set<String> validInputTypes = Set.of("text", "password", "email", "number", "checkbox", "radio");

    Set<String> identifiers = new HashSet<>();
    public Set<String> getIdentifiers() {
        return identifiers;
    }

    public Visitor(Set<String> identifiers) {
        this.identifiers = identifiers;
    }




    public SelectorSymbolTable getSelectorSymbolTable() {
        return selectorSymbolTable;
    }


    public List<String> getSemanticErrors() {
        return semanticErrors;
    }
    private final Set<String> validImports = Set.of(
            "Component", "OnInit", "ProductService", "ActivatedRoute", "Router", "Product"
    );
    private final Set<String> validModulePaths = Set.of(
            "@angular/core", "@angular/router", "../services/product.service", "../models/product.model"
    );
    private void checkValidModulePath(String path, int lineNumber) {
        if (!validModulePaths.contains(path)) {
            semanticErrorReporter.reportError(
                    "Invalid import path: " + path + " at line " + lineNumber
            );
        }
    }
    private void checkValidImport(String identifier, int lineNumber) {
        if (!validImports.contains(identifier)) {
            semanticErrorReporter.reportError(
                    "Undefined import identifier: " + identifier + " at line " + lineNumber
            );
        }
    }




    @Override
    public AstNode visitProgram(Fileparser.ProgramContext ctx) {
        List<AstNode> items = new ArrayList<>();
        for (var child : ctx.children) {
            AstNode node = child.accept(this);
            if (node != null) {
                items.add(node);
            }
        }
 htmlSymbolTable.printSymbolTable();
        return new Program(items);

    }


    @Override
    public AstNode visitImportStatement(Fileparser.ImportStatementContext ctx) {
        List<String> identifiers = new ArrayList<>();

        for (TerminalNode id : ctx.importItems().IDENTIFIER()) {
            String identifier = id.getText();
            identifiers.add(identifier);
            checkValidImport(identifier, ctx.getStart().getLine());
        }

        String from = ctx.STRING().getText().replace("\"", "").replace("'", "");
        checkValidModulePath(from, ctx.getStart().getLine());
        return new ImportStatement(identifiers, from);
    }
    @Override
    public AstNode visitComponentDeclaration(Fileparser.ComponentDeclarationContext ctx) {
        usedComponentProperties.clear();
        List<ComponentProperty> properties = new ArrayList<>();
        for (var propCtx : ctx.componentProperty()) {
            AstNode node = propCtx.accept(this);
            if (node instanceof ComponentProperty property) {
                properties.add(property);
            }
        }
        return new ComponentDeclaration(properties);
    }


    private void checkDuplicateSelector(String selector) {
        if (usedComponentProperties.contains("selector")) {
            semanticErrors.add("Duplicate selector property found: '" + selector + "'");
        } else {
            usedComponentProperties.add("selector");
        }
    }
    @Override
    public AstNode visitSelectorProperty(Fileparser.SelectorPropertyContext ctx) {
        String selector = ctx.STRING().getText().replace("\"", "").replace("'", "");
        selectorSymbolTable.addSelector(selector);
        checkDuplicateSelector(selector);

        return new SelectorProperty(selector);
    }


    @Override
    public AstNode visitTemplateProperty(Fileparser.TemplatePropertyContext ctx) {

        for (var elCtx : ctx.document().element()) {
            visit(elCtx);
        }

        return new TemplateProperty(new ArrayList<>());
    }


    @Override
    public AstNode visitDiv(Fileparser.DivContext ctx) {
        List<Attribute> attributes = new ArrayList<>();


        for (var attrCtx : ctx.attribute()) {

            if (attrCtx instanceof Fileparser.ClassAttributeContext cac) {
                String className = stripQuotes(cac.STRING().getText());


                Integer prev = htmlSymbolTable.addClassDefinition(className, ctx.getStart().getLine());
                if (prev != null) {
                    semanticErrors.add(
                            "Semantic Error: HTML class '" + className +
                                    "' is already defined in the template (previously defined at line " + prev + ")."
                    );
                }



                attributes.add(new ClassAttribute(className));
            } else {
                Attribute attr = (Attribute) visit(attrCtx);
                if (attr != null) attributes.add(attr);
            }
        }


        List<Element> children = new ArrayList<>();
        for (var elCtx : ctx.element()) {
            AstNode node = visit(elCtx);
            if (node instanceof Element el) children.add(el);
        }

        return new DivElement(attributes, children);
    }




    @Override
    public AstNode visitH2(Fileparser.H2Context ctx) {
        List<H2Content> contents = new ArrayList<>();


        for (var interpCtx : ctx.interpolation()) {
            AstNode exprNode = visit(interpCtx);
            if (exprNode instanceof InterpolationExpression) {
                contents.add(new InterpolationContent((InterpolationExpression) exprNode));
            }
        }


        if (ctx.IDENTIFIER() != null) {
            contents.add(new StringContent(ctx.IDENTIFIER().getText()));
        }

        return new H2Element(contents);
    }

    @Override
    public AstNode visitInterpolation(Fileparser.InterpolationContext ctx) {
        return visit(ctx.interpolationExpression());
    }
    private void checkIdentifierDefined(String name) {
        if (!identifiers.contains(name)) {
            semanticErrors.add("Semantic Error: Undefined variable used: " + name);
        }
    }
    @Override
    public AstNode visitSimpleInterpolation(Fileparser.SimpleInterpolationContext ctx) {
        String base = ctx.IDENTIFIER(0).getText();
        List<String> chain = new ArrayList<>();
        for (int i = 1; i < ctx.IDENTIFIER().size(); i++) {
            chain.add(ctx.IDENTIFIER(i).getText());
        }
        checkIdentifierDefined(base);

        return new InterpolationExpression(base, chain);
    }

    @Override
    public AstNode visitConditionalInterpolation(Fileparser.ConditionalInterpolationContext ctx) {
        String identifier = ctx.IDENTIFIER().getText();
        String trueVal = ctx.STRING(0).getText().replace("\"", "").replace("'", "");
        String falseVal = ctx.STRING(1).getText().replace("\"", "").replace("'", "");
        return new ConditionalInterpolationExpression(identifier, trueVal, falseVal);
    }

    private void checkInputType(String type) {
        if (type != null && !validInputTypes.contains(type)) {
            semanticErrors.add("Semantic Error: Invalid input type: " + type);
        }
    }

    private void checkInputName(String name) {
        if (name != null && !identifiers.contains(name)) {
            semanticErrors.add("Semantic Error: Undefined input name attribute used: " + name);
        }
    }

    @Override
    public AstNode visitInput(Fileparser.InputContext ctx) {
        String type = null;
        String name = null;
        String ngModelExpr = null;

        for (var attrCtx : ctx.inputAttribute()) {
            if (attrCtx instanceof Fileparser.TypeInputAttributeContext typeCtx) {
                type = typeCtx.STRING().getText().replace("\"", "").replace("'", "");
            } else if (attrCtx instanceof Fileparser.NameInputAttributeContext nameCtx) {
                name = nameCtx.STRING().getText().replace("\"", "").replace("'", "");
            } else if (attrCtx instanceof Fileparser.NgModelInputAttributeContext ngModelCtx) {

                ngModelExpr = ngModelCtx.STRING().getText().replace("\"", "").replace("'", "");
            }
        }

        if (ngModelExpr != null) {

            String base = ngModelExpr.split("\\.")[0];

            if (!identifiers.contains(base)) {
                semanticErrors.add("Semantic Error: Undefined variable used in ngModel: " + base);
            }
        }


        return new InputElement(type, name);
    }


    @Override
    public AstNode visitNgModelInputAttribute(Fileparser.NgModelInputAttributeContext ctx) {
        String val = ctx.STRING().getText().replace("\"", "").replace("'", "");
        return new NgModelInputAttribute(val);
    }

    @Override
    public AstNode visitNameInputAttribute(Fileparser.NameInputAttributeContext ctx) {
        String val = ctx.STRING().getText().replace("\"", "").replace("'", "");
        return new NameInputAttribute(val);
    }

    @Override
    public AstNode visitPlaceholderInputAttribute(Fileparser.PlaceholderInputAttributeContext ctx) {
        String val = ctx.STRING().getText().replace("\"", "").replace("'", "");
        return new PlaceholderInputAttribute(val);
    }

    @Override
    public AstNode visitRequiredInputAttribute(Fileparser.RequiredInputAttributeContext ctx) {
        return new RequiredInputAttribute();
    }

    @Override
    public AstNode visitTypeInputAttribute(Fileparser.TypeInputAttributeContext ctx) {
        String val = ctx.STRING().getText().replace("\"", "").replace("'", "");
        return new TypeInputAttribute(val);
    }



    @Override
    public AstNode visitTextarea(Fileparser.TextareaContext ctx) {
        List<Attribute> attributes = new ArrayList<>();
        for (var attrCtx : ctx.textareaAttribute()) {
            AstNode node = visit(attrCtx);
            if (node instanceof Attribute attr) {
                attributes.add(attr);
            }
        }
        return new TextareaElement(attributes);
    }


    @Override
    public AstNode visitNgModelTextareaAttribute(Fileparser.NgModelTextareaAttributeContext ctx) {
        String val = ctx.STRING().getText().replace("\"", "").replace("'", "");
        return new NgModelTextareaAttribute(val);
    }

    @Override
    public AstNode visitNameTextareaAttribute(Fileparser.NameTextareaAttributeContext ctx) {
        String val = ctx.STRING().getText().replace("\"", "").replace("'", "");
        return new NameTextareaAttribute(val);
    }

    @Override
    public AstNode visitPlaceholderTextareaAttribute(Fileparser.PlaceholderTextareaAttributeContext ctx) {
        String val = ctx.STRING().getText().replace("\"", "").replace("'", "");
        return new PlaceholderTextareaAttribute(val);
    }

    @Override
    public AstNode visitTypeButtonAttribute(Fileparser.TypeButtonAttributeContext ctx) {

        String value = ctx.STRING().getText().replace("\"", "").replace("'", "");
        return new TypeButtonAttribute(value);
    }

    @Override
    public AstNode visitRouterLinkButtonAttribute(Fileparser.RouterLinkButtonAttributeContext ctx) {

        String value = ctx.STRING().getText().replace("\"", "").replace("'", "");
        return new RouterLinkButtonAttribute(value);
    }

    @Override
    public AstNode visitInterpolationButtonAttribute(Fileparser.InterpolationButtonAttributeContext ctx) {

        String identifier = ctx.IDENTIFIER().getText();
        String trueValue = null;
        String falseValue = null;

        if (ctx.QUESTION() != null) {
            trueValue = ctx.STRING(0).getText().replace("\"", "").replace("'", "");
            falseValue = ctx.STRING(1).getText().replace("\"", "").replace("'", "");
        }

        return new InterpolationButtonAttribute(identifier, trueValue, falseValue);
    }

    @Override
    public AstNode visitClickButtonAttribute(Fileparser.ClickButtonAttributeContext ctx) {

        String value = ctx.STRING().getText().replace("\"", "").replace("'", "");
        return new ClickButtonAttribute(value);
    }

    @Override
    public AstNode visitIdentifierButtonAttribute(Fileparser.IdentifierButtonAttributeContext ctx) {

        String name = ctx.IDENTIFIER().getText();
        return new IdentifierButtonAttribute(name);
    }

    @Override
    public Attribute visitClassAttribute(Fileparser.ClassAttributeContext ctx) {
        String className = stripQuotes(ctx.STRING().getText());
        int line = ctx.getStart().getLine();


        Integer prev = htmlSymbolTable.addClassDefinition(className, line);
        if (prev != null) {

            semanticErrors.add("Semantic Error: CSS class '" + className +
                    "' redefined at line " + line +
                    " (previously defined at line " + prev + ").");
        }

        return new ClassAttribute(className);
    }


    @Override
    public Attribute visitNgForAttribute(Fileparser.NgForAttributeContext ctx) {
        return new NgForAttribute(stripQuotes(ctx.STRING().getText()));
    }

    @Override
    public Attribute visitNgIfAttribute(Fileparser.NgIfAttributeContext ctx) {
        return new NgIfAttribute(stripQuotes(ctx.STRING().getText()));
    }

    @Override
    public AstNode visitP(Fileparser.PContext ctx) {
        List<PContent> contents = new ArrayList<>();
        for (var pc : ctx.pContent()) {
            AstNode node = visit(pc);
            if (node instanceof PContent content) {
                contents.add(content);
            }
        }
        return new PElement(contents);
    }
    @Override
    public AstNode visitImg(Fileparser.ImgContext ctx) {
        String src = ctx.STRING(0).getText().replace("\"", "").replace("'", "");
        String alt = ctx.STRING(1).getText().replace("\"", "").replace("'", "");
        return new ImgElement(src, alt);
    }
    @Override
    public AstNode visitForm(Fileparser.FormContext ctx) {

        List<FromAttribute> attributes = new ArrayList<>();
        for (var attrCtx : ctx.formAttribute()) {
            String name = attrCtx.NG_SUBMIT().getText();
            String value = stripQuotes(attrCtx.STRING().getText());
            attributes.add(new FromAttribute(name, value));
        }




        List<Element> children = new ArrayList<>();
        for (var childCtx : ctx.input()) {
            var node = visit(childCtx);
            if (node instanceof Element el) children.add(el);
        }
        for (var childCtx : ctx.textarea()) {
            var node = visit(childCtx);
            if (node instanceof Element el) children.add(el);
        }
        for (var childCtx : ctx.button()) {
            var node = visit(childCtx);
            if (node instanceof Element el) children.add(el);
        }

        return new FormElement(children, attributes);
    }
    private String stripQuotes(String text) {
        if (text.startsWith("\"") && text.endsWith("\"")) {
            return text.substring(1, text.length() - 1);
        }
        return text;
    }
    @Override
    public AstNode visitStyleProperty(Fileparser.StylePropertyContext ctx) {
        Stylesheet stylesheet = (Stylesheet) visit(ctx.stylesheet());
        return new StyleProperty(stylesheet);
    }

    @Override
    public AstNode visitStylesheet(Fileparser.StylesheetContext ctx) {
        List<Rule> rules = ctx.getRuleContexts(Fileparser.RuleContext.class).stream()
                .map(ruleCtx -> (Rule) visit(ruleCtx))
                .toList();
        return new Stylesheet(rules);
    }


    @Override
    public AstNode visitRule(Fileparser.RuleContext ctx) {

        currentSelectors = ctx.selector().complexSelector().stream()
                .map(complex -> complex.getText())
                .toList();


        List<Declaration> declarations = ctx.declaration().stream()
                .map(declCtx -> (Declaration) visit(declCtx))
                .toList();



        return new Rule(currentSelectors, declarations);
    }
    @Override
    public AstNode visitDeclaration(Fileparser.DeclarationContext ctx) {
        String property = ctx.IDENTIFIER().getText();

        String value = ctx.expr().term().stream()
                .map(termCtx -> visit(termCtx).toString().trim())
                .reduce((a, b) -> a + b)
                .orElse("");


        if (currentSelectors != null) {
            for (String selector : currentSelectors) {
                boolean conflict = cssPropertySymbolTable.addProperty(selector, property, value);
                if (conflict) {
                    String conflictKey = selector + "|" + property;
                    if (!reportedConflicts.contains(conflictKey)) {
                        semanticErrorReporter.reportError(
                                "Duplicate selector property found: '" + selector + "' property '" + property + "' with conflicting values.");
                        reportedConflicts.add(conflictKey);
                    }
                }

            }
        }

        List<Term> terms = ctx.expr().term().stream()
                .map(termCtx -> (Term) visit(termCtx))
                .toList();




        return new Declaration(property, terms);

    }


    @Override
    public AstNode visitTerm(Fileparser.TermContext ctx) {
        if (ctx.functionCall() != null) {
            return visit(ctx.functionCall());
        } else if (ctx.NUMBER() != null) {
            String unit = null;
            if (ctx.UNIT() != null) {
                unit = ctx.UNIT().getText();
            } else if (ctx.PERCENT_SYMBOL() != null) {
                unit = ctx.PERCENT_SYMBOL().getText();
            }
            return new TermNumber(ctx.NUMBER().getText(), unit);
        } else if (ctx.COLOR() != null) {
            return new TermColor(ctx.COLOR().getText());
        } else if (ctx.STRING() != null) {

            String str = ctx.STRING().getText();
            return new TermString(str.substring(1, str.length() - 1));
        } else if (ctx.IDENTIFIER() != null) {
            return new TermIdentifier(ctx.IDENTIFIER().getText());
        } else {

            throw new RuntimeException("Unknown term type: " + ctx.getText());
        }
    }

    @Override
    public AstNode visitFunctionCall(Fileparser.FunctionCallContext ctx) {
        String name = ctx.IDENTIFIER().getText();
        List<Term> args = List.of();
        if (ctx.argument() != null) {
            args = ctx.argument().expr().stream()
                    .map(exprCtx -> (Term) visit(exprCtx.term(0)))
                    .toList();
        }

        return new FunctionCall(name, args);
    }


    @Override
    public AstNode visitExportClass(Fileparser.ExportClassContext ctx) {
        String className = ctx.IDENTIFIER().getText();


        String implementedInterface = null;
        if (ctx.implementsClause() != null) {
            implementedInterface = ctx.implementsClause().IDENTIFIER().getText();
        }


        List<AstNode> body = new ArrayList<>();
        for (var memberCtx : ctx.classBody().children) {
            AstNode node = visit(memberCtx);
            if (node != null) {
                body.add(node);
            }
        }

        return new ExportedClass(className, implementedInterface, body);
    }

    @Override
    public AstNode visitImplementsClause(Fileparser.ImplementsClauseContext ctx) {
        String interfaceName = ctx.IDENTIFIER().getText();
        return new ImplementsClause(interfaceName);
    }

    @Override
    public AstNode visitClassBody(Fileparser.ClassBodyContext ctx) {
        List<AstNode> members = new ArrayList<>();
        for (var memberCtx : ctx.propertyDeclaration()) {
            members.add(visit(memberCtx));
        }
        for (var ctorCtx : ctx.constructorDeclaration()) {
            members.add(visit(ctorCtx));
        }
        for (var methodCtx : ctx.methodDeclaration()) {
            members.add(visit(methodCtx));
        }
        return new ClassBody(members);
    }

    @Override
    public AstNode visitPropertyWithObject(Fileparser.PropertyWithObjectContext ctx) {
        String name = ctx.IDENTIFIER(0).getText();
        String type = ctx.IDENTIFIER(1).getText();
        ObjectLiteral objLiteral = (ObjectLiteral) visit(ctx.objectLiteral());
        return new PropertyWithObject(name, type, objLiteral.pairs);
    }


    @Override
    public AstNode visitPropertyAssign(Fileparser.PropertyAssignContext ctx) {
        String name = ctx.IDENTIFIER().getText();
        AstNode expr = visit(ctx.expression());
        return new PropertyAssign(name, expr);
    }

    @Override
    public AstNode visitOptionalProperty(Fileparser.OptionalPropertyContext ctx) {
        String name = ctx.IDENTIFIER(0).getText();
        String type = ctx.IDENTIFIER(1).getText();
        return new OptionalProperty(name, type);
    }

    @Override
    public AstNode visitObjectLiteral(Fileparser.ObjectLiteralContext ctx) {
        List<AstNode> elements = new ArrayList<>();
        List<ObjectPair> pairs = new ArrayList<>();

        for (var el : ctx.objectElementOrPair()) {
            AstNode node = visit(el);
            if (node != null) {
                elements.add(node);
                if (node instanceof ObjectPair pair) {
                    pairs.add(pair);
                }
            }
        }

        return new ObjectLiteral(elements, pairs);
    }


    @Override
    public AstNode visitObjectPair(Fileparser.ObjectPairContext ctx) {
        String key = ctx.IDENTIFIER().getText();
        AstNode value = visit(ctx.value());
        return new ObjectPair(key, value);
    }

    @Override
    public AstNode visitSpreadObjectElement(Fileparser.SpreadObjectElementContext ctx) {
        String identifier = ctx.IDENTIFIER().getText();
        return new SpreadObjectElement(identifier);
    }

    @Override
    public AstNode visitKeyValueObjectElement(Fileparser.KeyValueObjectElementContext ctx) {
        String key = ctx.IDENTIFIER().getText();
        AstNode value = visit(ctx.expression());
        return new ObjectPair(key, value);
    }
    @Override
    public AstNode visitConstructorDeclaration(Fileparser.ConstructorDeclarationContext ctx) {
        List<ConstructorParam> params = new ArrayList<>();

        if (ctx.constructorParams() != null) {
            for (var paramCtx : ctx.constructorParams().constructorParam()) {
                String name = paramCtx.IDENTIFIER(0).getText();
                String type = paramCtx.IDENTIFIER(1).getText();
                params.add(new ConstructorParam(name, type));
            }
        }

        return new ConstructorDeclaration(params);
    }
    @Override
    public AstNode visitNormalMethod(Fileparser.NormalMethodContext ctx) {
        String methodName = ctx.IDENTIFIER().getText();
        List<MethodParam> params = new ArrayList<>();

        if (ctx.methodParams() != null) {
            for (var paramCtx : ctx.methodParams().methodParam()) {
                MethodParam param = (MethodParam) visit(paramCtx);
                params.add(param);
            }
        }

        AstNode body = visit(ctx.block());
        return new MethodDeclaration(methodName, params, body);
    }

    @Override
    public AstNode visitMethodNoParams(Fileparser.MethodNoParamsContext ctx) {
        String methodName = ctx.IDENTIFIER().getText();
        AstNode body = visit(ctx.block());
        return new MethodDeclaration(methodName, new ArrayList<>(), body);
    }

    @Override
    public AstNode visitMethodParam(Fileparser.MethodParamContext ctx) {
        String paramName = ctx.IDENTIFIER(0).getText();
        String paramType = ctx.IDENTIFIER(1).getText();
        return new MethodParam(paramName, paramType);
    }


    @Override
    public AstNode visitBlock(Fileparser.BlockContext ctx) {
        List<AstNode> statements = new ArrayList<>();
        for (var stmtCtx : ctx.statement()) {
            AstNode node = visit(stmtCtx);
            if (node != null) statements.add(node);
        }
        return new Block(statements);
    }

    @Override
    public AstNode visitConstDeclaration(Fileparser.ConstDeclarationContext ctx) {
        String name = ctx.IDENTIFIER().getText();
        identifiers.add(name);  // حفظ الاسم
        AstNode expr = visit(ctx.expression());
        return new ConstDeclaration(name, expr);
    }

    @Override
    public AstNode visitAssignStatement(Fileparser.AssignStatementContext ctx) {
        String name = ctx.IDENTIFIER().getText();


        if (!identifiers.contains(name)) {
            identifiers.add(name);
        }

        AstNode expr = visit(ctx.expression());
        return new AssignStatement(name, expr);
    }

    @Override
    public AstNode visitThisAssignStatement(Fileparser.ThisAssignStatementContext ctx) {
        String name = ctx.IDENTIFIER().getText();
        identifiers.add(name);
        AstNode expr = visit(ctx.expression());
        return new ThisAssignStatement(name, expr);
    }

    @Override
    public AstNode visitThisMethodCallStatement(Fileparser.ThisMethodCallStatementContext ctx) {
        String object = ctx.IDENTIFIER(0).getText();
        String method = ctx.IDENTIFIER(1).getText();
        List<AstNode> args = new ArrayList<>();
        if (ctx.argList() != null) {
            for (var arg : ctx.argList().expression()) {
                args.add(visit(arg));
            }
        }
        return new ThisMethodCallStatement(object, method, args);
    }
    @Override
    public AstNode visitIfStatement(Fileparser.IfStatementContext ctx) {
        AstNode condition = visit(ctx.expression());
        AstNode thenBlock = visit(ctx.block(0));

        AstNode elseBlock = null;
        if (ctx.ELSE() != null && ctx.block().size() > 1) {
            elseBlock = visit(ctx.block(1));
        }

        return new IfStatement(condition, thenBlock, elseBlock);
    }


    @Override
    public AstNode visitExprStmt(Fileparser.ExprStmtContext ctx) {
        return new ExpressionStatement(visit(ctx.getChild(0)));
    }


    @Override
    public AstNode visitUnaryPlusExpression(Fileparser.UnaryPlusExpressionContext ctx) {
        return new UnaryPlusExpression(visit(ctx.expression()));
    }

    @Override
    public AstNode visitParenthesizedExpression(Fileparser.ParenthesizedExpressionContext ctx) {
        return new ParenthesizedExpression(visit(ctx.expression()));
    }

    @Override
    public AstNode visitThisExpression(Fileparser.ThisExpressionContext ctx) {
        List<String> identifiers = new ArrayList<>();
        List<AstNode> indexAccesses = new ArrayList<>();
        List<List<AstNode>> arguments = new ArrayList<>();

        for (var dotId : ctx.IDENTIFIER()) {
            identifiers.add(dotId.getText());
        }

        for (var bracket : ctx.expression()) {
            indexAccesses.add(visit(bracket));
        }


        if (ctx.argList() != null) {
            List<AstNode> args = new ArrayList<>();
            for (var arg : ctx.argList().expression()) {
                args.add(visit(arg));
            }
            arguments.add(args);
        }

        return new ThisExpression(identifiers, indexAccesses, arguments);
    }

    @Override
    public AstNode visitIdentifierExpression(Fileparser.IdentifierExpressionContext ctx) {
        String base = ctx.IDENTIFIER(0).getText();
        List<String> chain = new ArrayList<>();
        for (int i = 1; i < ctx.IDENTIFIER().size(); i++) {
            chain.add(ctx.IDENTIFIER(i).getText());
        }
        return new IdentifierExpression(base, chain);
    }

    @Override
    public AstNode visitArrayLiteralExpression(Fileparser.ArrayLiteralExpressionContext ctx) {
        List<AstNode> elements = new ArrayList<>();
        if (ctx.arrayLiteral().expression() != null) {
            for (var expr : ctx.arrayLiteral().expression()) {
                elements.add(visit(expr));
            }
        }
        return new ArrayLiteral(elements);
    }

    @Override
    public AstNode visitObjectLiteralExpression(Fileparser.ObjectLiteralExpressionContext ctx) {
        return visit(ctx.objectLiteral());
    }


    @Override
    public AstNode visitStringExpression(Fileparser.StringExpressionContext ctx) {
        String val = ctx.STRING().getText().replace("\"", "").replace("'", "");
        return new StringExpression(val);
    }

    @Override
    public AstNode visitNumberExpression(Fileparser.NumberExpressionContext ctx) {
        return new NumberExpression(ctx.NUMBER().getText());
    }

    @Override
    public AstNode visitBooleanExpression(Fileparser.BooleanExpressionContext ctx) {
        return new BooleanExpression(Boolean.parseBoolean(ctx.BOOLEAN().getText()));
    }

    @Override
    public AstNode visitNullExpression(Fileparser.NullExpressionContext ctx) {
        return new NullExpression();
    }




}