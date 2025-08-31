// Generated from G:/untitled6/src/Antlr/Fileparser.g4 by ANTLR 4.13.1
package Antlr;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue"})
public class Fileparser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		IMPORT=1, FROM=2, CLASS=3, EXTENDS=4, EXPORT=5, INTERFACE=6, IMPLEMENTS=7, 
		PRIVATE=8, CONSTRUCTOR=9, NAVIGATE=10, TEMPLATE=11, SELECTOR=12, IF=13, 
		CONST=14, NULL=15, THIS=16, BOOLEAN=17, NEW=18, FUNCTION=19, RETURN=20, 
		ALERT=21, STYLE=22, COMPONENT=23, AT=24, LBRACE=25, RBRACE=26, LPAREN=27, 
		RPAREN=28, LBRACKET=29, RBRACKET=30, COLON=31, COMMA=32, SEMICOLON=33, 
		ASSIGN=34, DOT=35, ARROW=36, QUESTION=37, LT=38, GT=39, SPREAD=40, ELLIPSIS=41, 
		PLUS=42, MINUS=43, NOT=44, OR=45, SINGLE_QUOTE=46, ARRAY=47, HASH=48, 
		DOLLAR=49, PERCENT_SYMBOL=50, INTERPOLATION_START=51, INTERPOLATION_END=52, 
		BINDING_START=53, BINDING_END=54, EVENT_START=55, EVENT_END=56, NGFOR=57, 
		NGIF=58, SRC=59, ALT=60, CLICK=61, NG_MODEL=62, NG_SUBMIT=63, PLACEHOLDER=64, 
		REQUIRED=65, TYPE=66, ROUTERLINK=67, CLASS_ATTR=68, NAME=69, DOCTYPE_HTML=70, 
		HTML_OPEN=71, HTML_CLOSE=72, HEAD_OPEN=73, HEAD_CLOSE=74, META_OPEN=75, 
		TITLE_OPEN=76, TITLE_CLOSE=77, STYLE_OPEN=78, STYLE_CLOSE=79, BODY_OPEN=80, 
		BODY_CLOSE=81, DIV_OPEN=82, DIV_CLOSE=83, IMG_TAG_START=84, H1_OPEN=85, 
		H1_CLOSE=86, H2_OPEN=87, H2_CLOSE=88, P_OPEN=89, P_CLOSE=90, BUTTON_OPEN=91, 
		BUTTON_CLOSE=92, FORM_OPEN=93, FORM_CLOSE=94, INPUT_TAG=95, TEXTAREA_OPEN=96, 
		TEXTAREA_CLOSE=97, UNIT=98, COLOR=99, STRING=100, NUMBER=101, INT=102, 
		IDENTIFIER=103, LINE_COMMENT=104, BLOCK_COMMENT=105, WS=106, ELSE=107;
	public static final int
		RULE_program = 0, RULE_importStatement = 1, RULE_importItems = 2, RULE_componentDeclaration = 3, 
		RULE_componentProperty = 4, RULE_document = 5, RULE_element = 6, RULE_div = 7, 
		RULE_p = 8, RULE_pContent = 9, RULE_img = 10, RULE_form = 11, RULE_input = 12, 
		RULE_textarea = 13, RULE_button = 14, RULE_buttonAttribute = 15, RULE_h2 = 16, 
		RULE_interpolation = 17, RULE_interpolationExpression = 18, RULE_attribute = 19, 
		RULE_formAttribute = 20, RULE_inputAttribute = 21, RULE_textareaAttribute = 22, 
		RULE_stylesheet = 23, RULE_rule = 24, RULE_selector = 25, RULE_complexSelector = 26, 
		RULE_selectorSequence = 27, RULE_simpleSelector = 28, RULE_elementName = 29, 
		RULE_classSelector = 30, RULE_idSelector = 31, RULE_pseudoClassSelector = 32, 
		RULE_declaration = 33, RULE_expr = 34, RULE_term = 35, RULE_functionCall = 36, 
		RULE_argument = 37, RULE_exportClass = 38, RULE_implementsClause = 39, 
		RULE_classBody = 40, RULE_propertyDeclaration = 41, RULE_objectLiteral = 42, 
		RULE_objectElementOrPair = 43, RULE_objectPair = 44, RULE_value = 45, 
		RULE_constructorDeclaration = 46, RULE_constructorParams = 47, RULE_constructorParam = 48, 
		RULE_methodDeclaration = 49, RULE_methodParams = 50, RULE_methodParam = 51, 
		RULE_block = 52, RULE_statement = 53, RULE_expressionStatement = 54, RULE_expression = 55, 
		RULE_arrayLiteral = 56, RULE_argList = 57, RULE_objectElement = 58;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "importStatement", "importItems", "componentDeclaration", 
			"componentProperty", "document", "element", "div", "p", "pContent", "img", 
			"form", "input", "textarea", "button", "buttonAttribute", "h2", "interpolation", 
			"interpolationExpression", "attribute", "formAttribute", "inputAttribute", 
			"textareaAttribute", "stylesheet", "rule", "selector", "complexSelector", 
			"selectorSequence", "simpleSelector", "elementName", "classSelector", 
			"idSelector", "pseudoClassSelector", "declaration", "expr", "term", "functionCall", 
			"argument", "exportClass", "implementsClause", "classBody", "propertyDeclaration", 
			"objectLiteral", "objectElementOrPair", "objectPair", "value", "constructorDeclaration", 
			"constructorParams", "constructorParam", "methodDeclaration", "methodParams", 
			"methodParam", "block", "statement", "expressionStatement", "expression", 
			"arrayLiteral", "argList", "objectElement"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'import'", "'from'", null, "'extends'", "'export'", "'interface'", 
			"'implements'", "'private'", "'constructor'", "'navigate'", "'template'", 
			"'selector'", "'if'", "'const'", "'null'", "'this'", null, "'new'", "'function'", 
			"'return'", "'alert'", "'Styles'", "'@Component'", "'@'", "'{'", "'}'", 
			null, null, "'['", "']'", "':'", "','", "';'", "'='", "'.'", "'=>'", 
			"'?'", "'<'", "'>'", null, null, "'+'", "'-'", "'!'", "'|'", "'''", "'[]'", 
			"'#'", "'$'", "'%'", "'{{'", "'}}'", "'[('", "')]'", null, null, "'*ngFor'", 
			"'*ngIf'", "'[src]'", "'alt'", "'(click)'", "'[(ngModel)]'", "'(ngSubmit)'", 
			"'placeholder'", "'required'", "'type'", "'routerLink'", null, "'name'", 
			"'<!DOCTYPE html>'", "'<html'", "'</html>'", "'<head>'", "'</head>'", 
			"'<meta'", "'<title>'", "'</title>'", "'<style>'", "'</style>'", "'<body>'", 
			"'</body>'", "'<div'", "'</div>'", "'<img'", "'<h1>'", "'</h1>'", "'<h2>'", 
			"'</h2>'", "'<p>'", "'</p>'", "'<button'", "'</button>'", "'<form'", 
			"'</form>'", "'<input'", "'<textarea'", "'</textarea>'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "IMPORT", "FROM", "CLASS", "EXTENDS", "EXPORT", "INTERFACE", "IMPLEMENTS", 
			"PRIVATE", "CONSTRUCTOR", "NAVIGATE", "TEMPLATE", "SELECTOR", "IF", "CONST", 
			"NULL", "THIS", "BOOLEAN", "NEW", "FUNCTION", "RETURN", "ALERT", "STYLE", 
			"COMPONENT", "AT", "LBRACE", "RBRACE", "LPAREN", "RPAREN", "LBRACKET", 
			"RBRACKET", "COLON", "COMMA", "SEMICOLON", "ASSIGN", "DOT", "ARROW", 
			"QUESTION", "LT", "GT", "SPREAD", "ELLIPSIS", "PLUS", "MINUS", "NOT", 
			"OR", "SINGLE_QUOTE", "ARRAY", "HASH", "DOLLAR", "PERCENT_SYMBOL", "INTERPOLATION_START", 
			"INTERPOLATION_END", "BINDING_START", "BINDING_END", "EVENT_START", "EVENT_END", 
			"NGFOR", "NGIF", "SRC", "ALT", "CLICK", "NG_MODEL", "NG_SUBMIT", "PLACEHOLDER", 
			"REQUIRED", "TYPE", "ROUTERLINK", "CLASS_ATTR", "NAME", "DOCTYPE_HTML", 
			"HTML_OPEN", "HTML_CLOSE", "HEAD_OPEN", "HEAD_CLOSE", "META_OPEN", "TITLE_OPEN", 
			"TITLE_CLOSE", "STYLE_OPEN", "STYLE_CLOSE", "BODY_OPEN", "BODY_CLOSE", 
			"DIV_OPEN", "DIV_CLOSE", "IMG_TAG_START", "H1_OPEN", "H1_CLOSE", "H2_OPEN", 
			"H2_CLOSE", "P_OPEN", "P_CLOSE", "BUTTON_OPEN", "BUTTON_CLOSE", "FORM_OPEN", 
			"FORM_CLOSE", "INPUT_TAG", "TEXTAREA_OPEN", "TEXTAREA_CLOSE", "UNIT", 
			"COLOR", "STRING", "NUMBER", "INT", "IDENTIFIER", "LINE_COMMENT", "BLOCK_COMMENT", 
			"WS", "ELSE"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "Fileparser.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public Fileparser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ParserRuleContext {
		public List<ImportStatementContext> importStatement() {
			return getRuleContexts(ImportStatementContext.class);
		}
		public ImportStatementContext importStatement(int i) {
			return getRuleContext(ImportStatementContext.class,i);
		}
		public List<ComponentDeclarationContext> componentDeclaration() {
			return getRuleContexts(ComponentDeclarationContext.class);
		}
		public ComponentDeclarationContext componentDeclaration(int i) {
			return getRuleContext(ComponentDeclarationContext.class,i);
		}
		public List<ExportClassContext> exportClass() {
			return getRuleContexts(ExportClassContext.class);
		}
		public ExportClassContext exportClass(int i) {
			return getRuleContext(ExportClassContext.class,i);
		}
		public List<MethodDeclarationContext> methodDeclaration() {
			return getRuleContexts(MethodDeclarationContext.class);
		}
		public MethodDeclarationContext methodDeclaration(int i) {
			return getRuleContext(MethodDeclarationContext.class,i);
		}
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterProgram(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitProgram(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitProgram(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProgramContext program() throws RecognitionException {
		ProgramContext _localctx = new ProgramContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_program);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(124);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 8388642L) != 0) || _la==IDENTIFIER) {
				{
				setState(122);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case IMPORT:
					{
					setState(118);
					importStatement();
					}
					break;
				case COMPONENT:
					{
					setState(119);
					componentDeclaration();
					}
					break;
				case EXPORT:
					{
					setState(120);
					exportClass();
					}
					break;
				case IDENTIFIER:
					{
					setState(121);
					methodDeclaration();
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				setState(126);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ImportStatementContext extends ParserRuleContext {
		public TerminalNode IMPORT() { return getToken(Fileparser.IMPORT, 0); }
		public ImportItemsContext importItems() {
			return getRuleContext(ImportItemsContext.class,0);
		}
		public TerminalNode FROM() { return getToken(Fileparser.FROM, 0); }
		public TerminalNode STRING() { return getToken(Fileparser.STRING, 0); }
		public TerminalNode SEMICOLON() { return getToken(Fileparser.SEMICOLON, 0); }
		public ImportStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_importStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterImportStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitImportStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitImportStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ImportStatementContext importStatement() throws RecognitionException {
		ImportStatementContext _localctx = new ImportStatementContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_importStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(127);
			match(IMPORT);
			setState(128);
			importItems();
			setState(129);
			match(FROM);
			setState(130);
			match(STRING);
			setState(131);
			match(SEMICOLON);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ImportItemsContext extends ParserRuleContext {
		public TerminalNode LBRACE() { return getToken(Fileparser.LBRACE, 0); }
		public List<TerminalNode> IDENTIFIER() { return getTokens(Fileparser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(Fileparser.IDENTIFIER, i);
		}
		public TerminalNode RBRACE() { return getToken(Fileparser.RBRACE, 0); }
		public List<TerminalNode> COMMA() { return getTokens(Fileparser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(Fileparser.COMMA, i);
		}
		public ImportItemsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_importItems; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterImportItems(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitImportItems(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitImportItems(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ImportItemsContext importItems() throws RecognitionException {
		ImportItemsContext _localctx = new ImportItemsContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_importItems);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(133);
			match(LBRACE);
			setState(134);
			match(IDENTIFIER);
			setState(139);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(135);
				match(COMMA);
				setState(136);
				match(IDENTIFIER);
				}
				}
				setState(141);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(142);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ComponentDeclarationContext extends ParserRuleContext {
		public TerminalNode COMPONENT() { return getToken(Fileparser.COMPONENT, 0); }
		public TerminalNode LPAREN() { return getToken(Fileparser.LPAREN, 0); }
		public TerminalNode LBRACE() { return getToken(Fileparser.LBRACE, 0); }
		public List<ComponentPropertyContext> componentProperty() {
			return getRuleContexts(ComponentPropertyContext.class);
		}
		public ComponentPropertyContext componentProperty(int i) {
			return getRuleContext(ComponentPropertyContext.class,i);
		}
		public TerminalNode RBRACE() { return getToken(Fileparser.RBRACE, 0); }
		public TerminalNode RPAREN() { return getToken(Fileparser.RPAREN, 0); }
		public List<TerminalNode> COMMA() { return getTokens(Fileparser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(Fileparser.COMMA, i);
		}
		public ComponentDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_componentDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterComponentDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitComponentDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitComponentDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ComponentDeclarationContext componentDeclaration() throws RecognitionException {
		ComponentDeclarationContext _localctx = new ComponentDeclarationContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_componentDeclaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(144);
			match(COMPONENT);
			setState(145);
			match(LPAREN);
			setState(146);
			match(LBRACE);
			setState(147);
			componentProperty();
			setState(152);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(148);
				match(COMMA);
				setState(149);
				componentProperty();
				}
				}
				setState(154);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(155);
			match(RBRACE);
			setState(156);
			match(RPAREN);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ComponentPropertyContext extends ParserRuleContext {
		public ComponentPropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_componentProperty; }
	 
		public ComponentPropertyContext() { }
		public void copyFrom(ComponentPropertyContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class StylePropertyContext extends ComponentPropertyContext {
		public TerminalNode STYLE() { return getToken(Fileparser.STYLE, 0); }
		public TerminalNode COLON() { return getToken(Fileparser.COLON, 0); }
		public StylesheetContext stylesheet() {
			return getRuleContext(StylesheetContext.class,0);
		}
		public StylePropertyContext(ComponentPropertyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterStyleProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitStyleProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitStyleProperty(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TemplatePropertyContext extends ComponentPropertyContext {
		public TerminalNode TEMPLATE() { return getToken(Fileparser.TEMPLATE, 0); }
		public TerminalNode COLON() { return getToken(Fileparser.COLON, 0); }
		public DocumentContext document() {
			return getRuleContext(DocumentContext.class,0);
		}
		public TemplatePropertyContext(ComponentPropertyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterTemplateProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitTemplateProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitTemplateProperty(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SelectorPropertyContext extends ComponentPropertyContext {
		public TerminalNode SELECTOR() { return getToken(Fileparser.SELECTOR, 0); }
		public TerminalNode COLON() { return getToken(Fileparser.COLON, 0); }
		public TerminalNode STRING() { return getToken(Fileparser.STRING, 0); }
		public SelectorPropertyContext(ComponentPropertyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterSelectorProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitSelectorProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitSelectorProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ComponentPropertyContext componentProperty() throws RecognitionException {
		ComponentPropertyContext _localctx = new ComponentPropertyContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_componentProperty);
		try {
			setState(167);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case SELECTOR:
				_localctx = new SelectorPropertyContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(158);
				match(SELECTOR);
				setState(159);
				match(COLON);
				setState(160);
				match(STRING);
				}
				break;
			case TEMPLATE:
				_localctx = new TemplatePropertyContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(161);
				match(TEMPLATE);
				setState(162);
				match(COLON);
				setState(163);
				document();
				}
				break;
			case STYLE:
				_localctx = new StylePropertyContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(164);
				match(STYLE);
				setState(165);
				match(COLON);
				setState(166);
				stylesheet();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DocumentContext extends ParserRuleContext {
		public List<ElementContext> element() {
			return getRuleContexts(ElementContext.class);
		}
		public ElementContext element(int i) {
			return getRuleContext(ElementContext.class,i);
		}
		public DocumentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_document; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterDocument(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitDocument(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitDocument(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DocumentContext document() throws RecognitionException {
		DocumentContext _localctx = new DocumentContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_document);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(172);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (((((_la - 82)) & ~0x3f) == 0 && ((1L << (_la - 82)) & 27301L) != 0)) {
				{
				{
				setState(169);
				element();
				}
				}
				setState(174);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ElementContext extends ParserRuleContext {
		public ElementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_element; }
	 
		public ElementContext() { }
		public void copyFrom(ElementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ImgElementContext extends ElementContext {
		public ImgContext img() {
			return getRuleContext(ImgContext.class,0);
		}
		public ImgElementContext(ElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterImgElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitImgElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitImgElement(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TextareaElementContext extends ElementContext {
		public TextareaContext textarea() {
			return getRuleContext(TextareaContext.class,0);
		}
		public TextareaElementContext(ElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterTextareaElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitTextareaElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitTextareaElement(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class DivElementContext extends ElementContext {
		public DivContext div() {
			return getRuleContext(DivContext.class,0);
		}
		public DivElementContext(ElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterDivElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitDivElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitDivElement(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ButtonElementContext extends ElementContext {
		public ButtonContext button() {
			return getRuleContext(ButtonContext.class,0);
		}
		public ButtonElementContext(ElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterButtonElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitButtonElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitButtonElement(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PElementContext extends ElementContext {
		public PContext p() {
			return getRuleContext(PContext.class,0);
		}
		public PElementContext(ElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterPElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitPElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitPElement(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class H2ElementContext extends ElementContext {
		public H2Context h2() {
			return getRuleContext(H2Context.class,0);
		}
		public H2ElementContext(ElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterH2Element(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitH2Element(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitH2Element(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class InputElementContext extends ElementContext {
		public InputContext input() {
			return getRuleContext(InputContext.class,0);
		}
		public InputElementContext(ElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterInputElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitInputElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitInputElement(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class FormElementContext extends ElementContext {
		public FormContext form() {
			return getRuleContext(FormContext.class,0);
		}
		public FormElementContext(ElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterFormElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitFormElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitFormElement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ElementContext element() throws RecognitionException {
		ElementContext _localctx = new ElementContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_element);
		try {
			setState(183);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case DIV_OPEN:
				_localctx = new DivElementContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(175);
				div();
				}
				break;
			case FORM_OPEN:
				_localctx = new FormElementContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(176);
				form();
				}
				break;
			case H2_OPEN:
				_localctx = new H2ElementContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(177);
				h2();
				}
				break;
			case BUTTON_OPEN:
				_localctx = new ButtonElementContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(178);
				button();
				}
				break;
			case INPUT_TAG:
				_localctx = new InputElementContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(179);
				input();
				}
				break;
			case TEXTAREA_OPEN:
				_localctx = new TextareaElementContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(180);
				textarea();
				}
				break;
			case IMG_TAG_START:
				_localctx = new ImgElementContext(_localctx);
				enterOuterAlt(_localctx, 7);
				{
				setState(181);
				img();
				}
				break;
			case P_OPEN:
				_localctx = new PElementContext(_localctx);
				enterOuterAlt(_localctx, 8);
				{
				setState(182);
				p();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DivContext extends ParserRuleContext {
		public TerminalNode DIV_OPEN() { return getToken(Fileparser.DIV_OPEN, 0); }
		public TerminalNode GT() { return getToken(Fileparser.GT, 0); }
		public TerminalNode DIV_CLOSE() { return getToken(Fileparser.DIV_CLOSE, 0); }
		public List<AttributeContext> attribute() {
			return getRuleContexts(AttributeContext.class);
		}
		public AttributeContext attribute(int i) {
			return getRuleContext(AttributeContext.class,i);
		}
		public List<ElementContext> element() {
			return getRuleContexts(ElementContext.class);
		}
		public ElementContext element(int i) {
			return getRuleContext(ElementContext.class,i);
		}
		public DivContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_div; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterDiv(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitDiv(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitDiv(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DivContext div() throws RecognitionException {
		DivContext _localctx = new DivContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_div);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(185);
			match(DIV_OPEN);
			setState(189);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 432345564227567624L) != 0)) {
				{
				{
				setState(186);
				attribute();
				}
				}
				setState(191);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(192);
			match(GT);
			setState(196);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (((((_la - 82)) & ~0x3f) == 0 && ((1L << (_la - 82)) & 27301L) != 0)) {
				{
				{
				setState(193);
				element();
				}
				}
				setState(198);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(199);
			match(DIV_CLOSE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PContext extends ParserRuleContext {
		public TerminalNode P_OPEN() { return getToken(Fileparser.P_OPEN, 0); }
		public TerminalNode P_CLOSE() { return getToken(Fileparser.P_CLOSE, 0); }
		public List<PContentContext> pContent() {
			return getRuleContexts(PContentContext.class);
		}
		public PContentContext pContent(int i) {
			return getRuleContext(PContentContext.class,i);
		}
		public PContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_p; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterP(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitP(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitP(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PContext p() throws RecognitionException {
		PContext _localctx = new PContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_p);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(201);
			match(P_OPEN);
			setState(205);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 2814751914590208L) != 0) || _la==STRING || _la==IDENTIFIER) {
				{
				{
				setState(202);
				pContent();
				}
				}
				setState(207);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(208);
			match(P_CLOSE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PContentContext extends ParserRuleContext {
		public PContentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_pContent; }
	 
		public PContentContext() { }
		public void copyFrom(PContentContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class DollarContentContext extends PContentContext {
		public TerminalNode DOLLAR() { return getToken(Fileparser.DOLLAR, 0); }
		public DollarContentContext(PContentContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterDollarContent(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitDollarContent(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitDollarContent(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IdentifierContentContext extends PContentContext {
		public TerminalNode IDENTIFIER() { return getToken(Fileparser.IDENTIFIER, 0); }
		public IdentifierContentContext(PContentContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterIdentifierContent(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitIdentifierContent(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitIdentifierContent(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class InterpolationContentContext extends PContentContext {
		public TerminalNode INTERPOLATION_START() { return getToken(Fileparser.INTERPOLATION_START, 0); }
		public InterpolationExpressionContext interpolationExpression() {
			return getRuleContext(InterpolationExpressionContext.class,0);
		}
		public TerminalNode INTERPOLATION_END() { return getToken(Fileparser.INTERPOLATION_END, 0); }
		public InterpolationContentContext(PContentContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterInterpolationContent(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitInterpolationContent(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitInterpolationContent(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class StringContentContext extends PContentContext {
		public TerminalNode STRING() { return getToken(Fileparser.STRING, 0); }
		public StringContentContext(PContentContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterStringContent(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitStringContent(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitStringContent(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ColonContentContext extends PContentContext {
		public TerminalNode COLON() { return getToken(Fileparser.COLON, 0); }
		public ColonContentContext(PContentContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterColonContent(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitColonContent(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitColonContent(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PContentContext pContent() throws RecognitionException {
		PContentContext _localctx = new PContentContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_pContent);
		try {
			setState(218);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case INTERPOLATION_START:
				_localctx = new InterpolationContentContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(210);
				match(INTERPOLATION_START);
				setState(211);
				interpolationExpression();
				setState(212);
				match(INTERPOLATION_END);
				}
				break;
			case STRING:
				_localctx = new StringContentContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(214);
				match(STRING);
				}
				break;
			case IDENTIFIER:
				_localctx = new IdentifierContentContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(215);
				match(IDENTIFIER);
				}
				break;
			case COLON:
				_localctx = new ColonContentContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(216);
				match(COLON);
				}
				break;
			case DOLLAR:
				_localctx = new DollarContentContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(217);
				match(DOLLAR);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ImgContext extends ParserRuleContext {
		public TerminalNode IMG_TAG_START() { return getToken(Fileparser.IMG_TAG_START, 0); }
		public TerminalNode SRC() { return getToken(Fileparser.SRC, 0); }
		public List<TerminalNode> ASSIGN() { return getTokens(Fileparser.ASSIGN); }
		public TerminalNode ASSIGN(int i) {
			return getToken(Fileparser.ASSIGN, i);
		}
		public List<TerminalNode> STRING() { return getTokens(Fileparser.STRING); }
		public TerminalNode STRING(int i) {
			return getToken(Fileparser.STRING, i);
		}
		public TerminalNode ALT() { return getToken(Fileparser.ALT, 0); }
		public TerminalNode GT() { return getToken(Fileparser.GT, 0); }
		public ImgContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_img; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterImg(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitImg(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitImg(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ImgContext img() throws RecognitionException {
		ImgContext _localctx = new ImgContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_img);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(220);
			match(IMG_TAG_START);
			setState(221);
			match(SRC);
			setState(222);
			match(ASSIGN);
			setState(223);
			match(STRING);
			setState(224);
			match(ALT);
			setState(225);
			match(ASSIGN);
			setState(226);
			match(STRING);
			setState(227);
			match(GT);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FormContext extends ParserRuleContext {
		public TerminalNode FORM_OPEN() { return getToken(Fileparser.FORM_OPEN, 0); }
		public TerminalNode GT() { return getToken(Fileparser.GT, 0); }
		public TerminalNode FORM_CLOSE() { return getToken(Fileparser.FORM_CLOSE, 0); }
		public List<FormAttributeContext> formAttribute() {
			return getRuleContexts(FormAttributeContext.class);
		}
		public FormAttributeContext formAttribute(int i) {
			return getRuleContext(FormAttributeContext.class,i);
		}
		public List<InputContext> input() {
			return getRuleContexts(InputContext.class);
		}
		public InputContext input(int i) {
			return getRuleContext(InputContext.class,i);
		}
		public List<TextareaContext> textarea() {
			return getRuleContexts(TextareaContext.class);
		}
		public TextareaContext textarea(int i) {
			return getRuleContext(TextareaContext.class,i);
		}
		public List<ButtonContext> button() {
			return getRuleContexts(ButtonContext.class);
		}
		public ButtonContext button(int i) {
			return getRuleContext(ButtonContext.class,i);
		}
		public FormContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_form; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterForm(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitForm(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitForm(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FormContext form() throws RecognitionException {
		FormContext _localctx = new FormContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_form);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(229);
			match(FORM_OPEN);
			setState(233);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NG_SUBMIT) {
				{
				{
				setState(230);
				formAttribute();
				}
				}
				setState(235);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(236);
			match(GT);
			setState(242);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (((((_la - 91)) & ~0x3f) == 0 && ((1L << (_la - 91)) & 49L) != 0)) {
				{
				setState(240);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case INPUT_TAG:
					{
					setState(237);
					input();
					}
					break;
				case TEXTAREA_OPEN:
					{
					setState(238);
					textarea();
					}
					break;
				case BUTTON_OPEN:
					{
					setState(239);
					button();
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				setState(244);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(245);
			match(FORM_CLOSE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InputContext extends ParserRuleContext {
		public TerminalNode INPUT_TAG() { return getToken(Fileparser.INPUT_TAG, 0); }
		public TerminalNode GT() { return getToken(Fileparser.GT, 0); }
		public List<InputAttributeContext> inputAttribute() {
			return getRuleContexts(InputAttributeContext.class);
		}
		public InputAttributeContext inputAttribute(int i) {
			return getRuleContext(InputAttributeContext.class,i);
		}
		public InputContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_input; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterInput(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitInput(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitInput(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InputContext input() throws RecognitionException {
		InputContext _localctx = new InputContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_input);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(247);
			match(INPUT_TAG);
			setState(251);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (((((_la - 62)) & ~0x3f) == 0 && ((1L << (_la - 62)) & 157L) != 0)) {
				{
				{
				setState(248);
				inputAttribute();
				}
				}
				setState(253);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(254);
			match(GT);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TextareaContext extends ParserRuleContext {
		public TerminalNode TEXTAREA_OPEN() { return getToken(Fileparser.TEXTAREA_OPEN, 0); }
		public TerminalNode GT() { return getToken(Fileparser.GT, 0); }
		public TerminalNode TEXTAREA_CLOSE() { return getToken(Fileparser.TEXTAREA_CLOSE, 0); }
		public List<TextareaAttributeContext> textareaAttribute() {
			return getRuleContexts(TextareaAttributeContext.class);
		}
		public TextareaAttributeContext textareaAttribute(int i) {
			return getRuleContext(TextareaAttributeContext.class,i);
		}
		public TextareaContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_textarea; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterTextarea(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitTextarea(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitTextarea(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TextareaContext textarea() throws RecognitionException {
		TextareaContext _localctx = new TextareaContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_textarea);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(256);
			match(TEXTAREA_OPEN);
			setState(260);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (((((_la - 62)) & ~0x3f) == 0 && ((1L << (_la - 62)) & 133L) != 0)) {
				{
				{
				setState(257);
				textareaAttribute();
				}
				}
				setState(262);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(263);
			match(GT);
			setState(264);
			match(TEXTAREA_CLOSE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ButtonContext extends ParserRuleContext {
		public TerminalNode BUTTON_OPEN() { return getToken(Fileparser.BUTTON_OPEN, 0); }
		public TerminalNode GT() { return getToken(Fileparser.GT, 0); }
		public List<ButtonAttributeContext> buttonAttribute() {
			return getRuleContexts(ButtonAttributeContext.class);
		}
		public ButtonAttributeContext buttonAttribute(int i) {
			return getRuleContext(ButtonAttributeContext.class,i);
		}
		public TerminalNode BUTTON_CLOSE() { return getToken(Fileparser.BUTTON_CLOSE, 0); }
		public ButtonContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_button; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterButton(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitButton(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitButton(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ButtonContext button() throws RecognitionException {
		ButtonContext _localctx = new ButtonContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_button);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(266);
			match(BUTTON_OPEN);
			setState(270);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (((((_la - 51)) & ~0x3f) == 0 && ((1L << (_la - 51)) & 4503599627469825L) != 0)) {
				{
				{
				setState(267);
				buttonAttribute();
				}
				}
				setState(272);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(273);
			match(GT);
			setState(274);
			buttonAttribute();
			setState(275);
			match(BUTTON_CLOSE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ButtonAttributeContext extends ParserRuleContext {
		public ButtonAttributeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_buttonAttribute; }
	 
		public ButtonAttributeContext() { }
		public void copyFrom(ButtonAttributeContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class RouterLinkButtonAttributeContext extends ButtonAttributeContext {
		public TerminalNode ROUTERLINK() { return getToken(Fileparser.ROUTERLINK, 0); }
		public TerminalNode ASSIGN() { return getToken(Fileparser.ASSIGN, 0); }
		public TerminalNode STRING() { return getToken(Fileparser.STRING, 0); }
		public RouterLinkButtonAttributeContext(ButtonAttributeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterRouterLinkButtonAttribute(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitRouterLinkButtonAttribute(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitRouterLinkButtonAttribute(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TypeButtonAttributeContext extends ButtonAttributeContext {
		public TerminalNode TYPE() { return getToken(Fileparser.TYPE, 0); }
		public TerminalNode ASSIGN() { return getToken(Fileparser.ASSIGN, 0); }
		public TerminalNode STRING() { return getToken(Fileparser.STRING, 0); }
		public TypeButtonAttributeContext(ButtonAttributeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterTypeButtonAttribute(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitTypeButtonAttribute(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitTypeButtonAttribute(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IdentifierButtonAttributeContext extends ButtonAttributeContext {
		public TerminalNode IDENTIFIER() { return getToken(Fileparser.IDENTIFIER, 0); }
		public IdentifierButtonAttributeContext(ButtonAttributeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterIdentifierButtonAttribute(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitIdentifierButtonAttribute(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitIdentifierButtonAttribute(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class InterpolationButtonAttributeContext extends ButtonAttributeContext {
		public TerminalNode INTERPOLATION_START() { return getToken(Fileparser.INTERPOLATION_START, 0); }
		public TerminalNode IDENTIFIER() { return getToken(Fileparser.IDENTIFIER, 0); }
		public TerminalNode INTERPOLATION_END() { return getToken(Fileparser.INTERPOLATION_END, 0); }
		public TerminalNode QUESTION() { return getToken(Fileparser.QUESTION, 0); }
		public List<TerminalNode> STRING() { return getTokens(Fileparser.STRING); }
		public TerminalNode STRING(int i) {
			return getToken(Fileparser.STRING, i);
		}
		public TerminalNode COLON() { return getToken(Fileparser.COLON, 0); }
		public InterpolationButtonAttributeContext(ButtonAttributeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterInterpolationButtonAttribute(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitInterpolationButtonAttribute(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitInterpolationButtonAttribute(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ClickButtonAttributeContext extends ButtonAttributeContext {
		public TerminalNode CLICK() { return getToken(Fileparser.CLICK, 0); }
		public TerminalNode ASSIGN() { return getToken(Fileparser.ASSIGN, 0); }
		public TerminalNode STRING() { return getToken(Fileparser.STRING, 0); }
		public ClickButtonAttributeContext(ButtonAttributeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterClickButtonAttribute(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitClickButtonAttribute(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitClickButtonAttribute(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ButtonAttributeContext buttonAttribute() throws RecognitionException {
		ButtonAttributeContext _localctx = new ButtonAttributeContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_buttonAttribute);
		int _la;
		try {
			setState(296);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case TYPE:
				_localctx = new TypeButtonAttributeContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(277);
				match(TYPE);
				setState(278);
				match(ASSIGN);
				setState(279);
				match(STRING);
				}
				break;
			case ROUTERLINK:
				_localctx = new RouterLinkButtonAttributeContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(280);
				match(ROUTERLINK);
				setState(281);
				match(ASSIGN);
				setState(282);
				match(STRING);
				}
				break;
			case INTERPOLATION_START:
				_localctx = new InterpolationButtonAttributeContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(283);
				match(INTERPOLATION_START);
				setState(284);
				match(IDENTIFIER);
				setState(289);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==QUESTION) {
					{
					setState(285);
					match(QUESTION);
					setState(286);
					match(STRING);
					setState(287);
					match(COLON);
					setState(288);
					match(STRING);
					}
				}

				setState(291);
				match(INTERPOLATION_END);
				}
				break;
			case CLICK:
				_localctx = new ClickButtonAttributeContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(292);
				match(CLICK);
				setState(293);
				match(ASSIGN);
				setState(294);
				match(STRING);
				}
				break;
			case IDENTIFIER:
				_localctx = new IdentifierButtonAttributeContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(295);
				match(IDENTIFIER);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class H2Context extends ParserRuleContext {
		public TerminalNode H2_OPEN() { return getToken(Fileparser.H2_OPEN, 0); }
		public TerminalNode H2_CLOSE() { return getToken(Fileparser.H2_CLOSE, 0); }
		public List<InterpolationContext> interpolation() {
			return getRuleContexts(InterpolationContext.class);
		}
		public InterpolationContext interpolation(int i) {
			return getRuleContext(InterpolationContext.class,i);
		}
		public TerminalNode IDENTIFIER() { return getToken(Fileparser.IDENTIFIER, 0); }
		public H2Context(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_h2; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterH2(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitH2(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitH2(this);
			else return visitor.visitChildren(this);
		}
	}

	public final H2Context h2() throws RecognitionException {
		H2Context _localctx = new H2Context(_ctx, getState());
		enterRule(_localctx, 32, RULE_h2);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(298);
			match(H2_OPEN);
			setState(302);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==INTERPOLATION_START) {
				{
				{
				setState(299);
				interpolation();
				}
				}
				setState(304);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(306);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==IDENTIFIER) {
				{
				setState(305);
				match(IDENTIFIER);
				}
			}

			setState(308);
			match(H2_CLOSE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InterpolationContext extends ParserRuleContext {
		public TerminalNode INTERPOLATION_START() { return getToken(Fileparser.INTERPOLATION_START, 0); }
		public InterpolationExpressionContext interpolationExpression() {
			return getRuleContext(InterpolationExpressionContext.class,0);
		}
		public TerminalNode INTERPOLATION_END() { return getToken(Fileparser.INTERPOLATION_END, 0); }
		public InterpolationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_interpolation; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterInterpolation(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitInterpolation(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitInterpolation(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InterpolationContext interpolation() throws RecognitionException {
		InterpolationContext _localctx = new InterpolationContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_interpolation);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(310);
			match(INTERPOLATION_START);
			setState(311);
			interpolationExpression();
			setState(312);
			match(INTERPOLATION_END);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InterpolationExpressionContext extends ParserRuleContext {
		public InterpolationExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_interpolationExpression; }
	 
		public InterpolationExpressionContext() { }
		public void copyFrom(InterpolationExpressionContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ConditionalInterpolationContext extends InterpolationExpressionContext {
		public TerminalNode IDENTIFIER() { return getToken(Fileparser.IDENTIFIER, 0); }
		public TerminalNode QUESTION() { return getToken(Fileparser.QUESTION, 0); }
		public List<TerminalNode> STRING() { return getTokens(Fileparser.STRING); }
		public TerminalNode STRING(int i) {
			return getToken(Fileparser.STRING, i);
		}
		public TerminalNode COLON() { return getToken(Fileparser.COLON, 0); }
		public ConditionalInterpolationContext(InterpolationExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterConditionalInterpolation(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitConditionalInterpolation(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitConditionalInterpolation(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SimpleInterpolationContext extends InterpolationExpressionContext {
		public List<TerminalNode> IDENTIFIER() { return getTokens(Fileparser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(Fileparser.IDENTIFIER, i);
		}
		public List<TerminalNode> DOT() { return getTokens(Fileparser.DOT); }
		public TerminalNode DOT(int i) {
			return getToken(Fileparser.DOT, i);
		}
		public SimpleInterpolationContext(InterpolationExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterSimpleInterpolation(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitSimpleInterpolation(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitSimpleInterpolation(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InterpolationExpressionContext interpolationExpression() throws RecognitionException {
		InterpolationExpressionContext _localctx = new InterpolationExpressionContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_interpolationExpression);
		int _la;
		try {
			setState(327);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,22,_ctx) ) {
			case 1:
				_localctx = new SimpleInterpolationContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(314);
				match(IDENTIFIER);
				setState(319);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==DOT) {
					{
					{
					setState(315);
					match(DOT);
					setState(316);
					match(IDENTIFIER);
					}
					}
					setState(321);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
				break;
			case 2:
				_localctx = new ConditionalInterpolationContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(322);
				match(IDENTIFIER);
				setState(323);
				match(QUESTION);
				setState(324);
				match(STRING);
				setState(325);
				match(COLON);
				setState(326);
				match(STRING);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AttributeContext extends ParserRuleContext {
		public AttributeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_attribute; }
	 
		public AttributeContext() { }
		public void copyFrom(AttributeContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ClassAttributeContext extends AttributeContext {
		public TerminalNode CLASS() { return getToken(Fileparser.CLASS, 0); }
		public TerminalNode ASSIGN() { return getToken(Fileparser.ASSIGN, 0); }
		public TerminalNode STRING() { return getToken(Fileparser.STRING, 0); }
		public ClassAttributeContext(AttributeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterClassAttribute(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitClassAttribute(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitClassAttribute(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NgForAttributeContext extends AttributeContext {
		public TerminalNode NGFOR() { return getToken(Fileparser.NGFOR, 0); }
		public TerminalNode ASSIGN() { return getToken(Fileparser.ASSIGN, 0); }
		public TerminalNode STRING() { return getToken(Fileparser.STRING, 0); }
		public NgForAttributeContext(AttributeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterNgForAttribute(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitNgForAttribute(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitNgForAttribute(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NgIfAttributeContext extends AttributeContext {
		public TerminalNode NGIF() { return getToken(Fileparser.NGIF, 0); }
		public TerminalNode ASSIGN() { return getToken(Fileparser.ASSIGN, 0); }
		public TerminalNode STRING() { return getToken(Fileparser.STRING, 0); }
		public NgIfAttributeContext(AttributeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterNgIfAttribute(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitNgIfAttribute(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitNgIfAttribute(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AttributeContext attribute() throws RecognitionException {
		AttributeContext _localctx = new AttributeContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_attribute);
		try {
			setState(338);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case CLASS:
				_localctx = new ClassAttributeContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(329);
				match(CLASS);
				setState(330);
				match(ASSIGN);
				setState(331);
				match(STRING);
				}
				break;
			case NGFOR:
				_localctx = new NgForAttributeContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(332);
				match(NGFOR);
				setState(333);
				match(ASSIGN);
				setState(334);
				match(STRING);
				}
				break;
			case NGIF:
				_localctx = new NgIfAttributeContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(335);
				match(NGIF);
				setState(336);
				match(ASSIGN);
				setState(337);
				match(STRING);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FormAttributeContext extends ParserRuleContext {
		public TerminalNode NG_SUBMIT() { return getToken(Fileparser.NG_SUBMIT, 0); }
		public TerminalNode ASSIGN() { return getToken(Fileparser.ASSIGN, 0); }
		public TerminalNode STRING() { return getToken(Fileparser.STRING, 0); }
		public FormAttributeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_formAttribute; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterFormAttribute(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitFormAttribute(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitFormAttribute(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FormAttributeContext formAttribute() throws RecognitionException {
		FormAttributeContext _localctx = new FormAttributeContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_formAttribute);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(340);
			match(NG_SUBMIT);
			setState(341);
			match(ASSIGN);
			setState(342);
			match(STRING);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InputAttributeContext extends ParserRuleContext {
		public InputAttributeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_inputAttribute; }
	 
		public InputAttributeContext() { }
		public void copyFrom(InputAttributeContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class RequiredInputAttributeContext extends InputAttributeContext {
		public TerminalNode REQUIRED() { return getToken(Fileparser.REQUIRED, 0); }
		public RequiredInputAttributeContext(InputAttributeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterRequiredInputAttribute(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitRequiredInputAttribute(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitRequiredInputAttribute(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NgModelInputAttributeContext extends InputAttributeContext {
		public TerminalNode NG_MODEL() { return getToken(Fileparser.NG_MODEL, 0); }
		public TerminalNode ASSIGN() { return getToken(Fileparser.ASSIGN, 0); }
		public TerminalNode STRING() { return getToken(Fileparser.STRING, 0); }
		public NgModelInputAttributeContext(InputAttributeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterNgModelInputAttribute(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitNgModelInputAttribute(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitNgModelInputAttribute(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PlaceholderInputAttributeContext extends InputAttributeContext {
		public TerminalNode PLACEHOLDER() { return getToken(Fileparser.PLACEHOLDER, 0); }
		public TerminalNode ASSIGN() { return getToken(Fileparser.ASSIGN, 0); }
		public TerminalNode STRING() { return getToken(Fileparser.STRING, 0); }
		public PlaceholderInputAttributeContext(InputAttributeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterPlaceholderInputAttribute(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitPlaceholderInputAttribute(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitPlaceholderInputAttribute(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TypeInputAttributeContext extends InputAttributeContext {
		public TerminalNode TYPE() { return getToken(Fileparser.TYPE, 0); }
		public TerminalNode ASSIGN() { return getToken(Fileparser.ASSIGN, 0); }
		public TerminalNode STRING() { return getToken(Fileparser.STRING, 0); }
		public TypeInputAttributeContext(InputAttributeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterTypeInputAttribute(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitTypeInputAttribute(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitTypeInputAttribute(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NameInputAttributeContext extends InputAttributeContext {
		public TerminalNode NAME() { return getToken(Fileparser.NAME, 0); }
		public TerminalNode ASSIGN() { return getToken(Fileparser.ASSIGN, 0); }
		public TerminalNode STRING() { return getToken(Fileparser.STRING, 0); }
		public NameInputAttributeContext(InputAttributeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterNameInputAttribute(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitNameInputAttribute(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitNameInputAttribute(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InputAttributeContext inputAttribute() throws RecognitionException {
		InputAttributeContext _localctx = new InputAttributeContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_inputAttribute);
		try {
			setState(357);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NG_MODEL:
				_localctx = new NgModelInputAttributeContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(344);
				match(NG_MODEL);
				setState(345);
				match(ASSIGN);
				setState(346);
				match(STRING);
				}
				break;
			case NAME:
				_localctx = new NameInputAttributeContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(347);
				match(NAME);
				setState(348);
				match(ASSIGN);
				setState(349);
				match(STRING);
				}
				break;
			case PLACEHOLDER:
				_localctx = new PlaceholderInputAttributeContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(350);
				match(PLACEHOLDER);
				setState(351);
				match(ASSIGN);
				setState(352);
				match(STRING);
				}
				break;
			case REQUIRED:
				_localctx = new RequiredInputAttributeContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(353);
				match(REQUIRED);
				}
				break;
			case TYPE:
				_localctx = new TypeInputAttributeContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(354);
				match(TYPE);
				setState(355);
				match(ASSIGN);
				setState(356);
				match(STRING);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TextareaAttributeContext extends ParserRuleContext {
		public TextareaAttributeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_textareaAttribute; }
	 
		public TextareaAttributeContext() { }
		public void copyFrom(TextareaAttributeContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NgModelTextareaAttributeContext extends TextareaAttributeContext {
		public TerminalNode NG_MODEL() { return getToken(Fileparser.NG_MODEL, 0); }
		public TerminalNode ASSIGN() { return getToken(Fileparser.ASSIGN, 0); }
		public TerminalNode STRING() { return getToken(Fileparser.STRING, 0); }
		public NgModelTextareaAttributeContext(TextareaAttributeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterNgModelTextareaAttribute(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitNgModelTextareaAttribute(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitNgModelTextareaAttribute(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NameTextareaAttributeContext extends TextareaAttributeContext {
		public TerminalNode NAME() { return getToken(Fileparser.NAME, 0); }
		public TerminalNode ASSIGN() { return getToken(Fileparser.ASSIGN, 0); }
		public TerminalNode STRING() { return getToken(Fileparser.STRING, 0); }
		public NameTextareaAttributeContext(TextareaAttributeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterNameTextareaAttribute(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitNameTextareaAttribute(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitNameTextareaAttribute(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PlaceholderTextareaAttributeContext extends TextareaAttributeContext {
		public TerminalNode PLACEHOLDER() { return getToken(Fileparser.PLACEHOLDER, 0); }
		public TerminalNode ASSIGN() { return getToken(Fileparser.ASSIGN, 0); }
		public TerminalNode STRING() { return getToken(Fileparser.STRING, 0); }
		public PlaceholderTextareaAttributeContext(TextareaAttributeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterPlaceholderTextareaAttribute(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitPlaceholderTextareaAttribute(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitPlaceholderTextareaAttribute(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TextareaAttributeContext textareaAttribute() throws RecognitionException {
		TextareaAttributeContext _localctx = new TextareaAttributeContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_textareaAttribute);
		try {
			setState(368);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NG_MODEL:
				_localctx = new NgModelTextareaAttributeContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(359);
				match(NG_MODEL);
				setState(360);
				match(ASSIGN);
				setState(361);
				match(STRING);
				}
				break;
			case NAME:
				_localctx = new NameTextareaAttributeContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(362);
				match(NAME);
				setState(363);
				match(ASSIGN);
				setState(364);
				match(STRING);
				}
				break;
			case PLACEHOLDER:
				_localctx = new PlaceholderTextareaAttributeContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(365);
				match(PLACEHOLDER);
				setState(366);
				match(ASSIGN);
				setState(367);
				match(STRING);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StylesheetContext extends ParserRuleContext {
		public List<RuleContext> rule_() {
			return getRuleContexts(RuleContext.class);
		}
		public RuleContext rule_(int i) {
			return getRuleContext(RuleContext.class,i);
		}
		public StylesheetContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_stylesheet; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterStylesheet(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitStylesheet(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitStylesheet(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StylesheetContext stylesheet() throws RecognitionException {
		StylesheetContext _localctx = new StylesheetContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_stylesheet);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(373);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 281511483932672L) != 0) || _la==IDENTIFIER) {
				{
				{
				setState(370);
				rule_();
				}
				}
				setState(375);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class RuleContext extends ParserRuleContext {
		public SelectorContext selector() {
			return getRuleContext(SelectorContext.class,0);
		}
		public TerminalNode LBRACE() { return getToken(Fileparser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(Fileparser.RBRACE, 0); }
		public List<DeclarationContext> declaration() {
			return getRuleContexts(DeclarationContext.class);
		}
		public DeclarationContext declaration(int i) {
			return getRuleContext(DeclarationContext.class,i);
		}
		public RuleContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_rule; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterRule(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitRule(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitRule(this);
			else return visitor.visitChildren(this);
		}
	}

	public final RuleContext rule_() throws RecognitionException {
		RuleContext _localctx = new RuleContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_rule);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(376);
			selector();
			setState(377);
			match(LBRACE);
			setState(381);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==IDENTIFIER) {
				{
				{
				setState(378);
				declaration();
				}
				}
				setState(383);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(384);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SelectorContext extends ParserRuleContext {
		public List<ComplexSelectorContext> complexSelector() {
			return getRuleContexts(ComplexSelectorContext.class);
		}
		public ComplexSelectorContext complexSelector(int i) {
			return getRuleContext(ComplexSelectorContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(Fileparser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(Fileparser.COMMA, i);
		}
		public SelectorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_selector; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterSelector(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitSelector(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitSelector(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SelectorContext selector() throws RecognitionException {
		SelectorContext _localctx = new SelectorContext(_ctx, getState());
		enterRule(_localctx, 50, RULE_selector);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(386);
			complexSelector();
			setState(391);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(387);
				match(COMMA);
				setState(388);
				complexSelector();
				}
				}
				setState(393);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ComplexSelectorContext extends ParserRuleContext {
		public List<SelectorSequenceContext> selectorSequence() {
			return getRuleContexts(SelectorSequenceContext.class);
		}
		public SelectorSequenceContext selectorSequence(int i) {
			return getRuleContext(SelectorSequenceContext.class,i);
		}
		public ComplexSelectorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_complexSelector; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterComplexSelector(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitComplexSelector(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitComplexSelector(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ComplexSelectorContext complexSelector() throws RecognitionException {
		ComplexSelectorContext _localctx = new ComplexSelectorContext(_ctx, getState());
		enterRule(_localctx, 52, RULE_complexSelector);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(394);
			selectorSequence();
			setState(398);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 281511483932672L) != 0) || _la==IDENTIFIER) {
				{
				{
				setState(395);
				selectorSequence();
				}
				}
				setState(400);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SelectorSequenceContext extends ParserRuleContext {
		public List<SimpleSelectorContext> simpleSelector() {
			return getRuleContexts(SimpleSelectorContext.class);
		}
		public SimpleSelectorContext simpleSelector(int i) {
			return getRuleContext(SimpleSelectorContext.class,i);
		}
		public SelectorSequenceContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_selectorSequence; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterSelectorSequence(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitSelectorSequence(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitSelectorSequence(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SelectorSequenceContext selectorSequence() throws RecognitionException {
		SelectorSequenceContext _localctx = new SelectorSequenceContext(_ctx, getState());
		enterRule(_localctx, 54, RULE_selectorSequence);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(402); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					{
					setState(401);
					simpleSelector();
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(404); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,30,_ctx);
			} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SimpleSelectorContext extends ParserRuleContext {
		public ElementNameContext elementName() {
			return getRuleContext(ElementNameContext.class,0);
		}
		public ClassSelectorContext classSelector() {
			return getRuleContext(ClassSelectorContext.class,0);
		}
		public IdSelectorContext idSelector() {
			return getRuleContext(IdSelectorContext.class,0);
		}
		public PseudoClassSelectorContext pseudoClassSelector() {
			return getRuleContext(PseudoClassSelectorContext.class,0);
		}
		public SimpleSelectorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_simpleSelector; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterSimpleSelector(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitSimpleSelector(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitSimpleSelector(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SimpleSelectorContext simpleSelector() throws RecognitionException {
		SimpleSelectorContext _localctx = new SimpleSelectorContext(_ctx, getState());
		enterRule(_localctx, 56, RULE_simpleSelector);
		try {
			setState(410);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case IDENTIFIER:
				enterOuterAlt(_localctx, 1);
				{
				setState(406);
				elementName();
				}
				break;
			case DOT:
				enterOuterAlt(_localctx, 2);
				{
				setState(407);
				classSelector();
				}
				break;
			case HASH:
				enterOuterAlt(_localctx, 3);
				{
				setState(408);
				idSelector();
				}
				break;
			case COLON:
				enterOuterAlt(_localctx, 4);
				{
				setState(409);
				pseudoClassSelector();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ElementNameContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(Fileparser.IDENTIFIER, 0); }
		public ElementNameContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_elementName; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterElementName(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitElementName(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitElementName(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ElementNameContext elementName() throws RecognitionException {
		ElementNameContext _localctx = new ElementNameContext(_ctx, getState());
		enterRule(_localctx, 58, RULE_elementName);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(412);
			match(IDENTIFIER);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ClassSelectorContext extends ParserRuleContext {
		public TerminalNode DOT() { return getToken(Fileparser.DOT, 0); }
		public TerminalNode IDENTIFIER() { return getToken(Fileparser.IDENTIFIER, 0); }
		public ClassSelectorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_classSelector; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterClassSelector(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitClassSelector(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitClassSelector(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClassSelectorContext classSelector() throws RecognitionException {
		ClassSelectorContext _localctx = new ClassSelectorContext(_ctx, getState());
		enterRule(_localctx, 60, RULE_classSelector);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(414);
			match(DOT);
			setState(415);
			match(IDENTIFIER);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IdSelectorContext extends ParserRuleContext {
		public TerminalNode HASH() { return getToken(Fileparser.HASH, 0); }
		public TerminalNode IDENTIFIER() { return getToken(Fileparser.IDENTIFIER, 0); }
		public IdSelectorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_idSelector; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterIdSelector(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitIdSelector(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitIdSelector(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IdSelectorContext idSelector() throws RecognitionException {
		IdSelectorContext _localctx = new IdSelectorContext(_ctx, getState());
		enterRule(_localctx, 62, RULE_idSelector);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(417);
			match(HASH);
			setState(418);
			match(IDENTIFIER);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PseudoClassSelectorContext extends ParserRuleContext {
		public TerminalNode COLON() { return getToken(Fileparser.COLON, 0); }
		public TerminalNode IDENTIFIER() { return getToken(Fileparser.IDENTIFIER, 0); }
		public PseudoClassSelectorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_pseudoClassSelector; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterPseudoClassSelector(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitPseudoClassSelector(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitPseudoClassSelector(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PseudoClassSelectorContext pseudoClassSelector() throws RecognitionException {
		PseudoClassSelectorContext _localctx = new PseudoClassSelectorContext(_ctx, getState());
		enterRule(_localctx, 64, RULE_pseudoClassSelector);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(420);
			match(COLON);
			setState(421);
			match(IDENTIFIER);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DeclarationContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(Fileparser.IDENTIFIER, 0); }
		public TerminalNode COLON() { return getToken(Fileparser.COLON, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(Fileparser.SEMICOLON, 0); }
		public DeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclarationContext declaration() throws RecognitionException {
		DeclarationContext _localctx = new DeclarationContext(_ctx, getState());
		enterRule(_localctx, 66, RULE_declaration);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(423);
			match(IDENTIFIER);
			setState(424);
			match(COLON);
			setState(425);
			expr();
			setState(426);
			match(SEMICOLON);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExprContext extends ParserRuleContext {
		public List<TermContext> term() {
			return getRuleContexts(TermContext.class);
		}
		public TermContext term(int i) {
			return getRuleContext(TermContext.class,i);
		}
		public ExprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expr; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitExpr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExprContext expr() throws RecognitionException {
		ExprContext _localctx = new ExprContext(_ctx, getState());
		enterRule(_localctx, 68, RULE_expr);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(428);
			term();
			setState(432);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (((((_la - 99)) & ~0x3f) == 0 && ((1L << (_la - 99)) & 23L) != 0)) {
				{
				{
				setState(429);
				term();
				}
				}
				setState(434);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TermContext extends ParserRuleContext {
		public FunctionCallContext functionCall() {
			return getRuleContext(FunctionCallContext.class,0);
		}
		public TerminalNode NUMBER() { return getToken(Fileparser.NUMBER, 0); }
		public TerminalNode UNIT() { return getToken(Fileparser.UNIT, 0); }
		public TerminalNode PERCENT_SYMBOL() { return getToken(Fileparser.PERCENT_SYMBOL, 0); }
		public TerminalNode COLOR() { return getToken(Fileparser.COLOR, 0); }
		public TerminalNode STRING() { return getToken(Fileparser.STRING, 0); }
		public TerminalNode IDENTIFIER() { return getToken(Fileparser.IDENTIFIER, 0); }
		public TermContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_term; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterTerm(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitTerm(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitTerm(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TermContext term() throws RecognitionException {
		TermContext _localctx = new TermContext(_ctx, getState());
		enterRule(_localctx, 70, RULE_term);
		int _la;
		try {
			setState(443);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,34,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(435);
				functionCall();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(436);
				match(NUMBER);
				setState(438);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==PERCENT_SYMBOL || _la==UNIT) {
					{
					setState(437);
					_la = _input.LA(1);
					if ( !(_la==PERCENT_SYMBOL || _la==UNIT) ) {
					_errHandler.recoverInline(this);
					}
					else {
						if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
						_errHandler.reportMatch(this);
						consume();
					}
					}
				}

				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(440);
				match(COLOR);
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(441);
				match(STRING);
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(442);
				match(IDENTIFIER);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FunctionCallContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(Fileparser.IDENTIFIER, 0); }
		public TerminalNode LPAREN() { return getToken(Fileparser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(Fileparser.RPAREN, 0); }
		public ArgumentContext argument() {
			return getRuleContext(ArgumentContext.class,0);
		}
		public FunctionCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_functionCall; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterFunctionCall(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitFunctionCall(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitFunctionCall(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FunctionCallContext functionCall() throws RecognitionException {
		FunctionCallContext _localctx = new FunctionCallContext(_ctx, getState());
		enterRule(_localctx, 72, RULE_functionCall);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(445);
			match(IDENTIFIER);
			setState(446);
			match(LPAREN);
			setState(448);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (((((_la - 99)) & ~0x3f) == 0 && ((1L << (_la - 99)) & 23L) != 0)) {
				{
				setState(447);
				argument();
				}
			}

			setState(450);
			match(RPAREN);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArgumentContext extends ParserRuleContext {
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(Fileparser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(Fileparser.COMMA, i);
		}
		public ArgumentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_argument; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterArgument(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitArgument(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitArgument(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArgumentContext argument() throws RecognitionException {
		ArgumentContext _localctx = new ArgumentContext(_ctx, getState());
		enterRule(_localctx, 74, RULE_argument);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(452);
			expr();
			setState(457);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(453);
				match(COMMA);
				setState(454);
				expr();
				}
				}
				setState(459);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExportClassContext extends ParserRuleContext {
		public TerminalNode EXPORT() { return getToken(Fileparser.EXPORT, 0); }
		public TerminalNode CLASS() { return getToken(Fileparser.CLASS, 0); }
		public TerminalNode IDENTIFIER() { return getToken(Fileparser.IDENTIFIER, 0); }
		public TerminalNode LBRACE() { return getToken(Fileparser.LBRACE, 0); }
		public ClassBodyContext classBody() {
			return getRuleContext(ClassBodyContext.class,0);
		}
		public TerminalNode RBRACE() { return getToken(Fileparser.RBRACE, 0); }
		public ImplementsClauseContext implementsClause() {
			return getRuleContext(ImplementsClauseContext.class,0);
		}
		public ExportClassContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_exportClass; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterExportClass(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitExportClass(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitExportClass(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExportClassContext exportClass() throws RecognitionException {
		ExportClassContext _localctx = new ExportClassContext(_ctx, getState());
		enterRule(_localctx, 76, RULE_exportClass);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(460);
			match(EXPORT);
			setState(461);
			match(CLASS);
			setState(462);
			match(IDENTIFIER);
			setState(464);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==IMPLEMENTS) {
				{
				setState(463);
				implementsClause();
				}
			}

			setState(466);
			match(LBRACE);
			setState(467);
			classBody();
			setState(468);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ImplementsClauseContext extends ParserRuleContext {
		public TerminalNode IMPLEMENTS() { return getToken(Fileparser.IMPLEMENTS, 0); }
		public TerminalNode IDENTIFIER() { return getToken(Fileparser.IDENTIFIER, 0); }
		public ImplementsClauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_implementsClause; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterImplementsClause(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitImplementsClause(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitImplementsClause(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ImplementsClauseContext implementsClause() throws RecognitionException {
		ImplementsClauseContext _localctx = new ImplementsClauseContext(_ctx, getState());
		enterRule(_localctx, 78, RULE_implementsClause);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(470);
			match(IMPLEMENTS);
			setState(471);
			match(IDENTIFIER);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ClassBodyContext extends ParserRuleContext {
		public List<PropertyDeclarationContext> propertyDeclaration() {
			return getRuleContexts(PropertyDeclarationContext.class);
		}
		public PropertyDeclarationContext propertyDeclaration(int i) {
			return getRuleContext(PropertyDeclarationContext.class,i);
		}
		public List<ConstructorDeclarationContext> constructorDeclaration() {
			return getRuleContexts(ConstructorDeclarationContext.class);
		}
		public ConstructorDeclarationContext constructorDeclaration(int i) {
			return getRuleContext(ConstructorDeclarationContext.class,i);
		}
		public List<MethodDeclarationContext> methodDeclaration() {
			return getRuleContexts(MethodDeclarationContext.class);
		}
		public MethodDeclarationContext methodDeclaration(int i) {
			return getRuleContext(MethodDeclarationContext.class,i);
		}
		public ClassBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_classBody; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterClassBody(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitClassBody(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitClassBody(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClassBodyContext classBody() throws RecognitionException {
		ClassBodyContext _localctx = new ClassBodyContext(_ctx, getState());
		enterRule(_localctx, 80, RULE_classBody);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(478);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==CONSTRUCTOR || _la==IDENTIFIER) {
				{
				setState(476);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,38,_ctx) ) {
				case 1:
					{
					setState(473);
					propertyDeclaration();
					}
					break;
				case 2:
					{
					setState(474);
					constructorDeclaration();
					}
					break;
				case 3:
					{
					setState(475);
					methodDeclaration();
					}
					break;
				}
				}
				setState(480);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PropertyDeclarationContext extends ParserRuleContext {
		public PropertyDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_propertyDeclaration; }
	 
		public PropertyDeclarationContext() { }
		public void copyFrom(PropertyDeclarationContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class OptionalPropertyContext extends PropertyDeclarationContext {
		public List<TerminalNode> IDENTIFIER() { return getTokens(Fileparser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(Fileparser.IDENTIFIER, i);
		}
		public TerminalNode QUESTION() { return getToken(Fileparser.QUESTION, 0); }
		public TerminalNode COLON() { return getToken(Fileparser.COLON, 0); }
		public TerminalNode SEMICOLON() { return getToken(Fileparser.SEMICOLON, 0); }
		public OptionalPropertyContext(PropertyDeclarationContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterOptionalProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitOptionalProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitOptionalProperty(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PropertyAssignContext extends PropertyDeclarationContext {
		public TerminalNode IDENTIFIER() { return getToken(Fileparser.IDENTIFIER, 0); }
		public TerminalNode ASSIGN() { return getToken(Fileparser.ASSIGN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(Fileparser.SEMICOLON, 0); }
		public PropertyAssignContext(PropertyDeclarationContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterPropertyAssign(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitPropertyAssign(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitPropertyAssign(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PropertyWithObjectContext extends PropertyDeclarationContext {
		public List<TerminalNode> IDENTIFIER() { return getTokens(Fileparser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(Fileparser.IDENTIFIER, i);
		}
		public TerminalNode COLON() { return getToken(Fileparser.COLON, 0); }
		public TerminalNode ASSIGN() { return getToken(Fileparser.ASSIGN, 0); }
		public ObjectLiteralContext objectLiteral() {
			return getRuleContext(ObjectLiteralContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(Fileparser.SEMICOLON, 0); }
		public PropertyWithObjectContext(PropertyDeclarationContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterPropertyWithObject(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitPropertyWithObject(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitPropertyWithObject(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PropertyDeclarationContext propertyDeclaration() throws RecognitionException {
		PropertyDeclarationContext _localctx = new PropertyDeclarationContext(_ctx, getState());
		enterRule(_localctx, 82, RULE_propertyDeclaration);
		try {
			setState(498);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,40,_ctx) ) {
			case 1:
				_localctx = new PropertyWithObjectContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(481);
				match(IDENTIFIER);
				setState(482);
				match(COLON);
				setState(483);
				match(IDENTIFIER);
				setState(484);
				match(ASSIGN);
				setState(485);
				objectLiteral();
				setState(486);
				match(SEMICOLON);
				}
				break;
			case 2:
				_localctx = new PropertyAssignContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(488);
				match(IDENTIFIER);
				setState(489);
				match(ASSIGN);
				setState(490);
				expression();
				setState(491);
				match(SEMICOLON);
				}
				break;
			case 3:
				_localctx = new OptionalPropertyContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(493);
				match(IDENTIFIER);
				setState(494);
				match(QUESTION);
				setState(495);
				match(COLON);
				setState(496);
				match(IDENTIFIER);
				setState(497);
				match(SEMICOLON);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ObjectLiteralContext extends ParserRuleContext {
		public TerminalNode LBRACE() { return getToken(Fileparser.LBRACE, 0); }
		public List<ObjectElementOrPairContext> objectElementOrPair() {
			return getRuleContexts(ObjectElementOrPairContext.class);
		}
		public ObjectElementOrPairContext objectElementOrPair(int i) {
			return getRuleContext(ObjectElementOrPairContext.class,i);
		}
		public TerminalNode RBRACE() { return getToken(Fileparser.RBRACE, 0); }
		public List<TerminalNode> COMMA() { return getTokens(Fileparser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(Fileparser.COMMA, i);
		}
		public ObjectLiteralContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_objectLiteral; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterObjectLiteral(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitObjectLiteral(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitObjectLiteral(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ObjectLiteralContext objectLiteral() throws RecognitionException {
		ObjectLiteralContext _localctx = new ObjectLiteralContext(_ctx, getState());
		enterRule(_localctx, 84, RULE_objectLiteral);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(500);
			match(LBRACE);
			setState(501);
			objectElementOrPair();
			setState(506);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(502);
				match(COMMA);
				setState(503);
				objectElementOrPair();
				}
				}
				setState(508);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(509);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ObjectElementOrPairContext extends ParserRuleContext {
		public ObjectElementContext objectElement() {
			return getRuleContext(ObjectElementContext.class,0);
		}
		public ObjectPairContext objectPair() {
			return getRuleContext(ObjectPairContext.class,0);
		}
		public ObjectElementOrPairContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_objectElementOrPair; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterObjectElementOrPair(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitObjectElementOrPair(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitObjectElementOrPair(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ObjectElementOrPairContext objectElementOrPair() throws RecognitionException {
		ObjectElementOrPairContext _localctx = new ObjectElementOrPairContext(_ctx, getState());
		enterRule(_localctx, 86, RULE_objectElementOrPair);
		try {
			setState(513);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,42,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(511);
				objectElement();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(512);
				objectPair();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ObjectPairContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(Fileparser.IDENTIFIER, 0); }
		public TerminalNode COLON() { return getToken(Fileparser.COLON, 0); }
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public ObjectPairContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_objectPair; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterObjectPair(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitObjectPair(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitObjectPair(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ObjectPairContext objectPair() throws RecognitionException {
		ObjectPairContext _localctx = new ObjectPairContext(_ctx, getState());
		enterRule(_localctx, 88, RULE_objectPair);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(515);
			match(IDENTIFIER);
			setState(516);
			match(COLON);
			setState(517);
			value();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ValueContext extends ParserRuleContext {
		public TerminalNode STRING() { return getToken(Fileparser.STRING, 0); }
		public TerminalNode NUMBER() { return getToken(Fileparser.NUMBER, 0); }
		public TerminalNode BOOLEAN() { return getToken(Fileparser.BOOLEAN, 0); }
		public TerminalNode NULL() { return getToken(Fileparser.NULL, 0); }
		public ValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_value; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitValue(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ValueContext value() throws RecognitionException {
		ValueContext _localctx = new ValueContext(_ctx, getState());
		enterRule(_localctx, 90, RULE_value);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(519);
			_la = _input.LA(1);
			if ( !(_la==NULL || _la==BOOLEAN || _la==STRING || _la==NUMBER) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ConstructorDeclarationContext extends ParserRuleContext {
		public TerminalNode CONSTRUCTOR() { return getToken(Fileparser.CONSTRUCTOR, 0); }
		public TerminalNode LPAREN() { return getToken(Fileparser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(Fileparser.RPAREN, 0); }
		public TerminalNode LBRACE() { return getToken(Fileparser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(Fileparser.RBRACE, 0); }
		public ConstructorParamsContext constructorParams() {
			return getRuleContext(ConstructorParamsContext.class,0);
		}
		public ConstructorDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_constructorDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterConstructorDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitConstructorDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitConstructorDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ConstructorDeclarationContext constructorDeclaration() throws RecognitionException {
		ConstructorDeclarationContext _localctx = new ConstructorDeclarationContext(_ctx, getState());
		enterRule(_localctx, 92, RULE_constructorDeclaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(521);
			match(CONSTRUCTOR);
			setState(522);
			match(LPAREN);
			setState(524);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==PRIVATE) {
				{
				setState(523);
				constructorParams();
				}
			}

			setState(526);
			match(RPAREN);
			setState(527);
			match(LBRACE);
			setState(528);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ConstructorParamsContext extends ParserRuleContext {
		public List<ConstructorParamContext> constructorParam() {
			return getRuleContexts(ConstructorParamContext.class);
		}
		public ConstructorParamContext constructorParam(int i) {
			return getRuleContext(ConstructorParamContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(Fileparser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(Fileparser.COMMA, i);
		}
		public ConstructorParamsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_constructorParams; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterConstructorParams(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitConstructorParams(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitConstructorParams(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ConstructorParamsContext constructorParams() throws RecognitionException {
		ConstructorParamsContext _localctx = new ConstructorParamsContext(_ctx, getState());
		enterRule(_localctx, 94, RULE_constructorParams);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(530);
			constructorParam();
			setState(535);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(531);
				match(COMMA);
				setState(532);
				constructorParam();
				}
				}
				setState(537);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ConstructorParamContext extends ParserRuleContext {
		public TerminalNode PRIVATE() { return getToken(Fileparser.PRIVATE, 0); }
		public List<TerminalNode> IDENTIFIER() { return getTokens(Fileparser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(Fileparser.IDENTIFIER, i);
		}
		public TerminalNode COLON() { return getToken(Fileparser.COLON, 0); }
		public ConstructorParamContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_constructorParam; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterConstructorParam(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitConstructorParam(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitConstructorParam(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ConstructorParamContext constructorParam() throws RecognitionException {
		ConstructorParamContext _localctx = new ConstructorParamContext(_ctx, getState());
		enterRule(_localctx, 96, RULE_constructorParam);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(538);
			match(PRIVATE);
			setState(539);
			match(IDENTIFIER);
			setState(540);
			match(COLON);
			setState(541);
			match(IDENTIFIER);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MethodDeclarationContext extends ParserRuleContext {
		public MethodDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_methodDeclaration; }
	 
		public MethodDeclarationContext() { }
		public void copyFrom(MethodDeclarationContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NormalMethodContext extends MethodDeclarationContext {
		public TerminalNode IDENTIFIER() { return getToken(Fileparser.IDENTIFIER, 0); }
		public TerminalNode LPAREN() { return getToken(Fileparser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(Fileparser.RPAREN, 0); }
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public MethodParamsContext methodParams() {
			return getRuleContext(MethodParamsContext.class,0);
		}
		public NormalMethodContext(MethodDeclarationContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterNormalMethod(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitNormalMethod(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitNormalMethod(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class MethodNoParamsContext extends MethodDeclarationContext {
		public TerminalNode IDENTIFIER() { return getToken(Fileparser.IDENTIFIER, 0); }
		public TerminalNode LPAREN() { return getToken(Fileparser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(Fileparser.RPAREN, 0); }
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public MethodNoParamsContext(MethodDeclarationContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterMethodNoParams(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitMethodNoParams(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitMethodNoParams(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MethodDeclarationContext methodDeclaration() throws RecognitionException {
		MethodDeclarationContext _localctx = new MethodDeclarationContext(_ctx, getState());
		enterRule(_localctx, 98, RULE_methodDeclaration);
		int _la;
		try {
			setState(554);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,46,_ctx) ) {
			case 1:
				_localctx = new NormalMethodContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(543);
				match(IDENTIFIER);
				setState(544);
				match(LPAREN);
				setState(546);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==IDENTIFIER) {
					{
					setState(545);
					methodParams();
					}
				}

				setState(548);
				match(RPAREN);
				setState(549);
				block();
				}
				break;
			case 2:
				_localctx = new MethodNoParamsContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(550);
				match(IDENTIFIER);
				setState(551);
				match(LPAREN);
				setState(552);
				match(RPAREN);
				setState(553);
				block();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MethodParamsContext extends ParserRuleContext {
		public List<MethodParamContext> methodParam() {
			return getRuleContexts(MethodParamContext.class);
		}
		public MethodParamContext methodParam(int i) {
			return getRuleContext(MethodParamContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(Fileparser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(Fileparser.COMMA, i);
		}
		public MethodParamsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_methodParams; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterMethodParams(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitMethodParams(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitMethodParams(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MethodParamsContext methodParams() throws RecognitionException {
		MethodParamsContext _localctx = new MethodParamsContext(_ctx, getState());
		enterRule(_localctx, 100, RULE_methodParams);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(556);
			methodParam();
			setState(561);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(557);
				match(COMMA);
				setState(558);
				methodParam();
				}
				}
				setState(563);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MethodParamContext extends ParserRuleContext {
		public List<TerminalNode> IDENTIFIER() { return getTokens(Fileparser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(Fileparser.IDENTIFIER, i);
		}
		public TerminalNode COLON() { return getToken(Fileparser.COLON, 0); }
		public MethodParamContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_methodParam; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterMethodParam(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitMethodParam(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitMethodParam(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MethodParamContext methodParam() throws RecognitionException {
		MethodParamContext _localctx = new MethodParamContext(_ctx, getState());
		enterRule(_localctx, 102, RULE_methodParam);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(564);
			match(IDENTIFIER);
			setState(565);
			match(COLON);
			setState(566);
			match(IDENTIFIER);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BlockContext extends ParserRuleContext {
		public TerminalNode LBRACE() { return getToken(Fileparser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(Fileparser.RBRACE, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public BlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_block; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitBlock(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitBlock(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BlockContext block() throws RecognitionException {
		BlockContext _localctx = new BlockContext(_ctx, getState());
		enterRule(_localctx, 104, RULE_block);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(568);
			match(LBRACE);
			setState(572);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 13194844430336L) != 0) || ((((_la - 100)) & ~0x3f) == 0 && ((1L << (_la - 100)) & 11L) != 0)) {
				{
				{
				setState(569);
				statement();
				}
				}
				setState(574);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(575);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StatementContext extends ParserRuleContext {
		public StatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statement; }
	 
		public StatementContext() { }
		public void copyFrom(StatementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ThisMethodCallStatementContext extends StatementContext {
		public TerminalNode THIS() { return getToken(Fileparser.THIS, 0); }
		public List<TerminalNode> DOT() { return getTokens(Fileparser.DOT); }
		public TerminalNode DOT(int i) {
			return getToken(Fileparser.DOT, i);
		}
		public List<TerminalNode> IDENTIFIER() { return getTokens(Fileparser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(Fileparser.IDENTIFIER, i);
		}
		public TerminalNode LPAREN() { return getToken(Fileparser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(Fileparser.RPAREN, 0); }
		public TerminalNode SEMICOLON() { return getToken(Fileparser.SEMICOLON, 0); }
		public ArgListContext argList() {
			return getRuleContext(ArgListContext.class,0);
		}
		public ThisMethodCallStatementContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterThisMethodCallStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitThisMethodCallStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitThisMethodCallStatement(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IfStatementContext extends StatementContext {
		public TerminalNode IF() { return getToken(Fileparser.IF, 0); }
		public TerminalNode LPAREN() { return getToken(Fileparser.LPAREN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(Fileparser.RPAREN, 0); }
		public List<BlockContext> block() {
			return getRuleContexts(BlockContext.class);
		}
		public BlockContext block(int i) {
			return getRuleContext(BlockContext.class,i);
		}
		public TerminalNode ELSE() { return getToken(Fileparser.ELSE, 0); }
		public IfStatementContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterIfStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitIfStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitIfStatement(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprStmtContext extends StatementContext {
		public ExpressionStatementContext expressionStatement() {
			return getRuleContext(ExpressionStatementContext.class,0);
		}
		public ExprStmtContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterExprStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitExprStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitExprStmt(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ThisAssignStatementContext extends StatementContext {
		public TerminalNode THIS() { return getToken(Fileparser.THIS, 0); }
		public TerminalNode DOT() { return getToken(Fileparser.DOT, 0); }
		public TerminalNode IDENTIFIER() { return getToken(Fileparser.IDENTIFIER, 0); }
		public TerminalNode ASSIGN() { return getToken(Fileparser.ASSIGN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(Fileparser.SEMICOLON, 0); }
		public ThisAssignStatementContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterThisAssignStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitThisAssignStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitThisAssignStatement(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AssignStatementContext extends StatementContext {
		public TerminalNode IDENTIFIER() { return getToken(Fileparser.IDENTIFIER, 0); }
		public TerminalNode ASSIGN() { return getToken(Fileparser.ASSIGN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(Fileparser.SEMICOLON, 0); }
		public AssignStatementContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterAssignStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitAssignStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitAssignStatement(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ConstDeclarationContext extends StatementContext {
		public TerminalNode CONST() { return getToken(Fileparser.CONST, 0); }
		public TerminalNode IDENTIFIER() { return getToken(Fileparser.IDENTIFIER, 0); }
		public TerminalNode ASSIGN() { return getToken(Fileparser.ASSIGN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(Fileparser.SEMICOLON, 0); }
		public ConstDeclarationContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterConstDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitConstDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitConstDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StatementContext statement() throws RecognitionException {
		StatementContext _localctx = new StatementContext(_ctx, getState());
		enterRule(_localctx, 106, RULE_statement);
		int _la;
		try {
			setState(616);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,51,_ctx) ) {
			case 1:
				_localctx = new ConstDeclarationContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(577);
				match(CONST);
				setState(578);
				match(IDENTIFIER);
				setState(579);
				match(ASSIGN);
				setState(580);
				expression();
				setState(581);
				match(SEMICOLON);
				}
				break;
			case 2:
				_localctx = new AssignStatementContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(583);
				match(IDENTIFIER);
				setState(584);
				match(ASSIGN);
				setState(585);
				expression();
				setState(586);
				match(SEMICOLON);
				}
				break;
			case 3:
				_localctx = new ThisAssignStatementContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(588);
				match(THIS);
				setState(589);
				match(DOT);
				setState(590);
				match(IDENTIFIER);
				setState(591);
				match(ASSIGN);
				setState(592);
				expression();
				setState(593);
				match(SEMICOLON);
				}
				break;
			case 4:
				_localctx = new ThisMethodCallStatementContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(595);
				match(THIS);
				setState(596);
				match(DOT);
				setState(597);
				match(IDENTIFIER);
				setState(598);
				match(DOT);
				setState(599);
				match(IDENTIFIER);
				setState(600);
				match(LPAREN);
				setState(602);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 13194844405760L) != 0) || ((((_la - 100)) & ~0x3f) == 0 && ((1L << (_la - 100)) & 11L) != 0)) {
					{
					setState(601);
					argList();
					}
				}

				setState(604);
				match(RPAREN);
				setState(605);
				match(SEMICOLON);
				}
				break;
			case 5:
				_localctx = new ExprStmtContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(606);
				expressionStatement();
				}
				break;
			case 6:
				_localctx = new IfStatementContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(607);
				match(IF);
				setState(608);
				match(LPAREN);
				setState(609);
				expression();
				setState(610);
				match(RPAREN);
				setState(611);
				block();
				setState(614);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==ELSE) {
					{
					setState(612);
					match(ELSE);
					setState(613);
					block();
					}
				}

				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionStatementContext extends ParserRuleContext {
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(Fileparser.SEMICOLON, 0); }
		public ExpressionStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expressionStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterExpressionStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitExpressionStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitExpressionStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExpressionStatementContext expressionStatement() throws RecognitionException {
		ExpressionStatementContext _localctx = new ExpressionStatementContext(_ctx, getState());
		enterRule(_localctx, 108, RULE_expressionStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(618);
			expression();
			setState(619);
			match(SEMICOLON);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionContext extends ParserRuleContext {
		public ExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expression; }
	 
		public ExpressionContext() { }
		public void copyFrom(ExpressionContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ParenthesizedExpressionContext extends ExpressionContext {
		public TerminalNode LPAREN() { return getToken(Fileparser.LPAREN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(Fileparser.RPAREN, 0); }
		public ParenthesizedExpressionContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterParenthesizedExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitParenthesizedExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitParenthesizedExpression(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ThisExpressionContext extends ExpressionContext {
		public TerminalNode THIS() { return getToken(Fileparser.THIS, 0); }
		public List<TerminalNode> DOT() { return getTokens(Fileparser.DOT); }
		public TerminalNode DOT(int i) {
			return getToken(Fileparser.DOT, i);
		}
		public List<TerminalNode> IDENTIFIER() { return getTokens(Fileparser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(Fileparser.IDENTIFIER, i);
		}
		public List<TerminalNode> LBRACKET() { return getTokens(Fileparser.LBRACKET); }
		public TerminalNode LBRACKET(int i) {
			return getToken(Fileparser.LBRACKET, i);
		}
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public List<TerminalNode> RBRACKET() { return getTokens(Fileparser.RBRACKET); }
		public TerminalNode RBRACKET(int i) {
			return getToken(Fileparser.RBRACKET, i);
		}
		public TerminalNode LPAREN() { return getToken(Fileparser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(Fileparser.RPAREN, 0); }
		public ArgListContext argList() {
			return getRuleContext(ArgListContext.class,0);
		}
		public ThisExpressionContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterThisExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitThisExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitThisExpression(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BooleanExpressionContext extends ExpressionContext {
		public TerminalNode BOOLEAN() { return getToken(Fileparser.BOOLEAN, 0); }
		public BooleanExpressionContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterBooleanExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitBooleanExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitBooleanExpression(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class UnaryMinusExpressionContext extends ExpressionContext {
		public TerminalNode MINUS() { return getToken(Fileparser.MINUS, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public UnaryMinusExpressionContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterUnaryMinusExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitUnaryMinusExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitUnaryMinusExpression(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ObjectLiteralExpressionContext extends ExpressionContext {
		public ObjectLiteralContext objectLiteral() {
			return getRuleContext(ObjectLiteralContext.class,0);
		}
		public ObjectLiteralExpressionContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterObjectLiteralExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitObjectLiteralExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitObjectLiteralExpression(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class StringExpressionContext extends ExpressionContext {
		public TerminalNode STRING() { return getToken(Fileparser.STRING, 0); }
		public StringExpressionContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterStringExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitStringExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitStringExpression(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ArrayLiteralExpressionContext extends ExpressionContext {
		public ArrayLiteralContext arrayLiteral() {
			return getRuleContext(ArrayLiteralContext.class,0);
		}
		public ArrayLiteralExpressionContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterArrayLiteralExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitArrayLiteralExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitArrayLiteralExpression(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class UnaryPlusExpressionContext extends ExpressionContext {
		public TerminalNode PLUS() { return getToken(Fileparser.PLUS, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public UnaryPlusExpressionContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterUnaryPlusExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitUnaryPlusExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitUnaryPlusExpression(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NumberExpressionContext extends ExpressionContext {
		public TerminalNode NUMBER() { return getToken(Fileparser.NUMBER, 0); }
		public NumberExpressionContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterNumberExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitNumberExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitNumberExpression(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IdentifierExpressionContext extends ExpressionContext {
		public List<TerminalNode> IDENTIFIER() { return getTokens(Fileparser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(Fileparser.IDENTIFIER, i);
		}
		public List<TerminalNode> DOT() { return getTokens(Fileparser.DOT); }
		public TerminalNode DOT(int i) {
			return getToken(Fileparser.DOT, i);
		}
		public List<TerminalNode> LBRACKET() { return getTokens(Fileparser.LBRACKET); }
		public TerminalNode LBRACKET(int i) {
			return getToken(Fileparser.LBRACKET, i);
		}
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public List<TerminalNode> RBRACKET() { return getTokens(Fileparser.RBRACKET); }
		public TerminalNode RBRACKET(int i) {
			return getToken(Fileparser.RBRACKET, i);
		}
		public TerminalNode LPAREN() { return getToken(Fileparser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(Fileparser.RPAREN, 0); }
		public ArgListContext argList() {
			return getRuleContext(ArgListContext.class,0);
		}
		public IdentifierExpressionContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterIdentifierExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitIdentifierExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitIdentifierExpression(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NullExpressionContext extends ExpressionContext {
		public TerminalNode NULL() { return getToken(Fileparser.NULL, 0); }
		public NullExpressionContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterNullExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitNullExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitNullExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExpressionContext expression() throws RecognitionException {
		ExpressionContext _localctx = new ExpressionContext(_ctx, getState());
		enterRule(_localctx, 110, RULE_expression);
		int _la;
		try {
			setState(683);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case PLUS:
				_localctx = new UnaryPlusExpressionContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(621);
				match(PLUS);
				setState(622);
				expression();
				}
				break;
			case MINUS:
				_localctx = new UnaryMinusExpressionContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(623);
				match(MINUS);
				setState(624);
				expression();
				}
				break;
			case LPAREN:
				_localctx = new ParenthesizedExpressionContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(625);
				match(LPAREN);
				setState(626);
				expression();
				setState(627);
				match(RPAREN);
				}
				break;
			case THIS:
				_localctx = new ThisExpressionContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(629);
				match(THIS);
				setState(634);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==DOT) {
					{
					{
					setState(630);
					match(DOT);
					setState(631);
					match(IDENTIFIER);
					}
					}
					setState(636);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(643);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==LBRACKET) {
					{
					{
					setState(637);
					match(LBRACKET);
					setState(638);
					expression();
					setState(639);
					match(RBRACKET);
					}
					}
					setState(645);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(651);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==LPAREN) {
					{
					setState(646);
					match(LPAREN);
					setState(648);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 13194844405760L) != 0) || ((((_la - 100)) & ~0x3f) == 0 && ((1L << (_la - 100)) & 11L) != 0)) {
						{
						setState(647);
						argList();
						}
					}

					setState(650);
					match(RPAREN);
					}
				}

				}
				break;
			case IDENTIFIER:
				_localctx = new IdentifierExpressionContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(653);
				match(IDENTIFIER);
				setState(658);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==DOT) {
					{
					{
					setState(654);
					match(DOT);
					setState(655);
					match(IDENTIFIER);
					}
					}
					setState(660);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(667);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==LBRACKET) {
					{
					{
					setState(661);
					match(LBRACKET);
					setState(662);
					expression();
					setState(663);
					match(RBRACKET);
					}
					}
					setState(669);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(675);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==LPAREN) {
					{
					setState(670);
					match(LPAREN);
					setState(672);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 13194844405760L) != 0) || ((((_la - 100)) & ~0x3f) == 0 && ((1L << (_la - 100)) & 11L) != 0)) {
						{
						setState(671);
						argList();
						}
					}

					setState(674);
					match(RPAREN);
					}
				}

				}
				break;
			case LBRACKET:
				_localctx = new ArrayLiteralExpressionContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(677);
				arrayLiteral();
				}
				break;
			case LBRACE:
				_localctx = new ObjectLiteralExpressionContext(_localctx);
				enterOuterAlt(_localctx, 7);
				{
				setState(678);
				objectLiteral();
				}
				break;
			case STRING:
				_localctx = new StringExpressionContext(_localctx);
				enterOuterAlt(_localctx, 8);
				{
				setState(679);
				match(STRING);
				}
				break;
			case NUMBER:
				_localctx = new NumberExpressionContext(_localctx);
				enterOuterAlt(_localctx, 9);
				{
				setState(680);
				match(NUMBER);
				}
				break;
			case BOOLEAN:
				_localctx = new BooleanExpressionContext(_localctx);
				enterOuterAlt(_localctx, 10);
				{
				setState(681);
				match(BOOLEAN);
				}
				break;
			case NULL:
				_localctx = new NullExpressionContext(_localctx);
				enterOuterAlt(_localctx, 11);
				{
				setState(682);
				match(NULL);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArrayLiteralContext extends ParserRuleContext {
		public TerminalNode LBRACKET() { return getToken(Fileparser.LBRACKET, 0); }
		public TerminalNode RBRACKET() { return getToken(Fileparser.RBRACKET, 0); }
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(Fileparser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(Fileparser.COMMA, i);
		}
		public ArrayLiteralContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arrayLiteral; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterArrayLiteral(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitArrayLiteral(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitArrayLiteral(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArrayLiteralContext arrayLiteral() throws RecognitionException {
		ArrayLiteralContext _localctx = new ArrayLiteralContext(_ctx, getState());
		enterRule(_localctx, 112, RULE_arrayLiteral);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(685);
			match(LBRACKET);
			setState(694);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 13194844405760L) != 0) || ((((_la - 100)) & ~0x3f) == 0 && ((1L << (_la - 100)) & 11L) != 0)) {
				{
				setState(686);
				expression();
				setState(691);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==COMMA) {
					{
					{
					setState(687);
					match(COMMA);
					setState(688);
					expression();
					}
					}
					setState(693);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			setState(696);
			match(RBRACKET);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArgListContext extends ParserRuleContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(Fileparser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(Fileparser.COMMA, i);
		}
		public ArgListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_argList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterArgList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitArgList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitArgList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArgListContext argList() throws RecognitionException {
		ArgListContext _localctx = new ArgListContext(_ctx, getState());
		enterRule(_localctx, 114, RULE_argList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(698);
			expression();
			setState(703);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(699);
				match(COMMA);
				setState(700);
				expression();
				}
				}
				setState(705);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ObjectElementContext extends ParserRuleContext {
		public ObjectElementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_objectElement; }
	 
		public ObjectElementContext() { }
		public void copyFrom(ObjectElementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class KeyValueObjectElementContext extends ObjectElementContext {
		public TerminalNode IDENTIFIER() { return getToken(Fileparser.IDENTIFIER, 0); }
		public TerminalNode COLON() { return getToken(Fileparser.COLON, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public KeyValueObjectElementContext(ObjectElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterKeyValueObjectElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitKeyValueObjectElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitKeyValueObjectElement(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SpreadObjectElementContext extends ObjectElementContext {
		public TerminalNode ELLIPSIS() { return getToken(Fileparser.ELLIPSIS, 0); }
		public TerminalNode IDENTIFIER() { return getToken(Fileparser.IDENTIFIER, 0); }
		public SpreadObjectElementContext(ObjectElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).enterSpreadObjectElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FileparserListener ) ((FileparserListener)listener).exitSpreadObjectElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FileparserVisitor ) return ((FileparserVisitor<? extends T>)visitor).visitSpreadObjectElement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ObjectElementContext objectElement() throws RecognitionException {
		ObjectElementContext _localctx = new ObjectElementContext(_ctx, getState());
		enterRule(_localctx, 116, RULE_objectElement);
		try {
			setState(711);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ELLIPSIS:
				_localctx = new SpreadObjectElementContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(706);
				match(ELLIPSIS);
				setState(707);
				match(IDENTIFIER);
				}
				break;
			case IDENTIFIER:
				_localctx = new KeyValueObjectElementContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(708);
				match(IDENTIFIER);
				setState(709);
				match(COLON);
				setState(710);
				expression();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static final String _serializedATN =
		"\u0004\u0001k\u02ca\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007\u0012"+
		"\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007\u0015"+
		"\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017\u0002\u0018\u0007\u0018"+
		"\u0002\u0019\u0007\u0019\u0002\u001a\u0007\u001a\u0002\u001b\u0007\u001b"+
		"\u0002\u001c\u0007\u001c\u0002\u001d\u0007\u001d\u0002\u001e\u0007\u001e"+
		"\u0002\u001f\u0007\u001f\u0002 \u0007 \u0002!\u0007!\u0002\"\u0007\"\u0002"+
		"#\u0007#\u0002$\u0007$\u0002%\u0007%\u0002&\u0007&\u0002\'\u0007\'\u0002"+
		"(\u0007(\u0002)\u0007)\u0002*\u0007*\u0002+\u0007+\u0002,\u0007,\u0002"+
		"-\u0007-\u0002.\u0007.\u0002/\u0007/\u00020\u00070\u00021\u00071\u0002"+
		"2\u00072\u00023\u00073\u00024\u00074\u00025\u00075\u00026\u00076\u0002"+
		"7\u00077\u00028\u00078\u00029\u00079\u0002:\u0007:\u0001\u0000\u0001\u0000"+
		"\u0001\u0000\u0001\u0000\u0005\u0000{\b\u0000\n\u0000\f\u0000~\t\u0000"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0005\u0002\u008a\b\u0002"+
		"\n\u0002\f\u0002\u008d\t\u0002\u0001\u0002\u0001\u0002\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0005\u0003\u0097"+
		"\b\u0003\n\u0003\f\u0003\u009a\t\u0003\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0003\u0004\u00a8\b\u0004\u0001\u0005"+
		"\u0005\u0005\u00ab\b\u0005\n\u0005\f\u0005\u00ae\t\u0005\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0003\u0006\u00b8\b\u0006\u0001\u0007\u0001\u0007\u0005\u0007\u00bc"+
		"\b\u0007\n\u0007\f\u0007\u00bf\t\u0007\u0001\u0007\u0001\u0007\u0005\u0007"+
		"\u00c3\b\u0007\n\u0007\f\u0007\u00c6\t\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\b\u0001\b\u0005\b\u00cc\b\b\n\b\f\b\u00cf\t\b\u0001\b\u0001\b\u0001\t"+
		"\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0003\t\u00db"+
		"\b\t\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001"+
		"\n\u0001\u000b\u0001\u000b\u0005\u000b\u00e8\b\u000b\n\u000b\f\u000b\u00eb"+
		"\t\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0005\u000b\u00f1"+
		"\b\u000b\n\u000b\f\u000b\u00f4\t\u000b\u0001\u000b\u0001\u000b\u0001\f"+
		"\u0001\f\u0005\f\u00fa\b\f\n\f\f\f\u00fd\t\f\u0001\f\u0001\f\u0001\r\u0001"+
		"\r\u0005\r\u0103\b\r\n\r\f\r\u0106\t\r\u0001\r\u0001\r\u0001\r\u0001\u000e"+
		"\u0001\u000e\u0005\u000e\u010d\b\u000e\n\u000e\f\u000e\u0110\t\u000e\u0001"+
		"\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000f\u0001\u000f\u0001"+
		"\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001"+
		"\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0003\u000f\u0122\b\u000f\u0001"+
		"\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0003\u000f\u0129"+
		"\b\u000f\u0001\u0010\u0001\u0010\u0005\u0010\u012d\b\u0010\n\u0010\f\u0010"+
		"\u0130\t\u0010\u0001\u0010\u0003\u0010\u0133\b\u0010\u0001\u0010\u0001"+
		"\u0010\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0012\u0001"+
		"\u0012\u0001\u0012\u0005\u0012\u013e\b\u0012\n\u0012\f\u0012\u0141\t\u0012"+
		"\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0003\u0012"+
		"\u0148\b\u0012\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013"+
		"\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0003\u0013\u0153\b\u0013"+
		"\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0015\u0001\u0015"+
		"\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015"+
		"\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0003\u0015"+
		"\u0166\b\u0015\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016"+
		"\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0003\u0016\u0171\b\u0016"+
		"\u0001\u0017\u0005\u0017\u0174\b\u0017\n\u0017\f\u0017\u0177\t\u0017\u0001"+
		"\u0018\u0001\u0018\u0001\u0018\u0005\u0018\u017c\b\u0018\n\u0018\f\u0018"+
		"\u017f\t\u0018\u0001\u0018\u0001\u0018\u0001\u0019\u0001\u0019\u0001\u0019"+
		"\u0005\u0019\u0186\b\u0019\n\u0019\f\u0019\u0189\t\u0019\u0001\u001a\u0001"+
		"\u001a\u0005\u001a\u018d\b\u001a\n\u001a\f\u001a\u0190\t\u001a\u0001\u001b"+
		"\u0004\u001b\u0193\b\u001b\u000b\u001b\f\u001b\u0194\u0001\u001c\u0001"+
		"\u001c\u0001\u001c\u0001\u001c\u0003\u001c\u019b\b\u001c\u0001\u001d\u0001"+
		"\u001d\u0001\u001e\u0001\u001e\u0001\u001e\u0001\u001f\u0001\u001f\u0001"+
		"\u001f\u0001 \u0001 \u0001 \u0001!\u0001!\u0001!\u0001!\u0001!\u0001\""+
		"\u0001\"\u0005\"\u01af\b\"\n\"\f\"\u01b2\t\"\u0001#\u0001#\u0001#\u0003"+
		"#\u01b7\b#\u0001#\u0001#\u0001#\u0003#\u01bc\b#\u0001$\u0001$\u0001$\u0003"+
		"$\u01c1\b$\u0001$\u0001$\u0001%\u0001%\u0001%\u0005%\u01c8\b%\n%\f%\u01cb"+
		"\t%\u0001&\u0001&\u0001&\u0001&\u0003&\u01d1\b&\u0001&\u0001&\u0001&\u0001"+
		"&\u0001\'\u0001\'\u0001\'\u0001(\u0001(\u0001(\u0005(\u01dd\b(\n(\f(\u01e0"+
		"\t(\u0001)\u0001)\u0001)\u0001)\u0001)\u0001)\u0001)\u0001)\u0001)\u0001"+
		")\u0001)\u0001)\u0001)\u0001)\u0001)\u0001)\u0001)\u0003)\u01f3\b)\u0001"+
		"*\u0001*\u0001*\u0001*\u0005*\u01f9\b*\n*\f*\u01fc\t*\u0001*\u0001*\u0001"+
		"+\u0001+\u0003+\u0202\b+\u0001,\u0001,\u0001,\u0001,\u0001-\u0001-\u0001"+
		".\u0001.\u0001.\u0003.\u020d\b.\u0001.\u0001.\u0001.\u0001.\u0001/\u0001"+
		"/\u0001/\u0005/\u0216\b/\n/\f/\u0219\t/\u00010\u00010\u00010\u00010\u0001"+
		"0\u00011\u00011\u00011\u00031\u0223\b1\u00011\u00011\u00011\u00011\u0001"+
		"1\u00011\u00031\u022b\b1\u00012\u00012\u00012\u00052\u0230\b2\n2\f2\u0233"+
		"\t2\u00013\u00013\u00013\u00013\u00014\u00014\u00054\u023b\b4\n4\f4\u023e"+
		"\t4\u00014\u00014\u00015\u00015\u00015\u00015\u00015\u00015\u00015\u0001"+
		"5\u00015\u00015\u00015\u00015\u00015\u00015\u00015\u00015\u00015\u0001"+
		"5\u00015\u00015\u00015\u00015\u00015\u00015\u00015\u00035\u025b\b5\u0001"+
		"5\u00015\u00015\u00015\u00015\u00015\u00015\u00015\u00015\u00015\u0003"+
		"5\u0267\b5\u00035\u0269\b5\u00016\u00016\u00016\u00017\u00017\u00017\u0001"+
		"7\u00017\u00017\u00017\u00017\u00017\u00017\u00017\u00057\u0279\b7\n7"+
		"\f7\u027c\t7\u00017\u00017\u00017\u00017\u00057\u0282\b7\n7\f7\u0285\t"+
		"7\u00017\u00017\u00037\u0289\b7\u00017\u00037\u028c\b7\u00017\u00017\u0001"+
		"7\u00057\u0291\b7\n7\f7\u0294\t7\u00017\u00017\u00017\u00017\u00057\u029a"+
		"\b7\n7\f7\u029d\t7\u00017\u00017\u00037\u02a1\b7\u00017\u00037\u02a4\b"+
		"7\u00017\u00017\u00017\u00017\u00017\u00017\u00037\u02ac\b7\u00018\u0001"+
		"8\u00018\u00018\u00058\u02b2\b8\n8\f8\u02b5\t8\u00038\u02b7\b8\u00018"+
		"\u00018\u00019\u00019\u00019\u00059\u02be\b9\n9\f9\u02c1\t9\u0001:\u0001"+
		":\u0001:\u0001:\u0001:\u0003:\u02c8\b:\u0001:\u0000\u0000;\u0000\u0002"+
		"\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a\u001c\u001e"+
		" \"$&(*,.02468:<>@BDFHJLNPRTVXZ\\^`bdfhjlnprt\u0000\u0002\u0002\u0000"+
		"22bb\u0003\u0000\u000f\u000f\u0011\u0011de\u02f8\u0000|\u0001\u0000\u0000"+
		"\u0000\u0002\u007f\u0001\u0000\u0000\u0000\u0004\u0085\u0001\u0000\u0000"+
		"\u0000\u0006\u0090\u0001\u0000\u0000\u0000\b\u00a7\u0001\u0000\u0000\u0000"+
		"\n\u00ac\u0001\u0000\u0000\u0000\f\u00b7\u0001\u0000\u0000\u0000\u000e"+
		"\u00b9\u0001\u0000\u0000\u0000\u0010\u00c9\u0001\u0000\u0000\u0000\u0012"+
		"\u00da\u0001\u0000\u0000\u0000\u0014\u00dc\u0001\u0000\u0000\u0000\u0016"+
		"\u00e5\u0001\u0000\u0000\u0000\u0018\u00f7\u0001\u0000\u0000\u0000\u001a"+
		"\u0100\u0001\u0000\u0000\u0000\u001c\u010a\u0001\u0000\u0000\u0000\u001e"+
		"\u0128\u0001\u0000\u0000\u0000 \u012a\u0001\u0000\u0000\u0000\"\u0136"+
		"\u0001\u0000\u0000\u0000$\u0147\u0001\u0000\u0000\u0000&\u0152\u0001\u0000"+
		"\u0000\u0000(\u0154\u0001\u0000\u0000\u0000*\u0165\u0001\u0000\u0000\u0000"+
		",\u0170\u0001\u0000\u0000\u0000.\u0175\u0001\u0000\u0000\u00000\u0178"+
		"\u0001\u0000\u0000\u00002\u0182\u0001\u0000\u0000\u00004\u018a\u0001\u0000"+
		"\u0000\u00006\u0192\u0001\u0000\u0000\u00008\u019a\u0001\u0000\u0000\u0000"+
		":\u019c\u0001\u0000\u0000\u0000<\u019e\u0001\u0000\u0000\u0000>\u01a1"+
		"\u0001\u0000\u0000\u0000@\u01a4\u0001\u0000\u0000\u0000B\u01a7\u0001\u0000"+
		"\u0000\u0000D\u01ac\u0001\u0000\u0000\u0000F\u01bb\u0001\u0000\u0000\u0000"+
		"H\u01bd\u0001\u0000\u0000\u0000J\u01c4\u0001\u0000\u0000\u0000L\u01cc"+
		"\u0001\u0000\u0000\u0000N\u01d6\u0001\u0000\u0000\u0000P\u01de\u0001\u0000"+
		"\u0000\u0000R\u01f2\u0001\u0000\u0000\u0000T\u01f4\u0001\u0000\u0000\u0000"+
		"V\u0201\u0001\u0000\u0000\u0000X\u0203\u0001\u0000\u0000\u0000Z\u0207"+
		"\u0001\u0000\u0000\u0000\\\u0209\u0001\u0000\u0000\u0000^\u0212\u0001"+
		"\u0000\u0000\u0000`\u021a\u0001\u0000\u0000\u0000b\u022a\u0001\u0000\u0000"+
		"\u0000d\u022c\u0001\u0000\u0000\u0000f\u0234\u0001\u0000\u0000\u0000h"+
		"\u0238\u0001\u0000\u0000\u0000j\u0268\u0001\u0000\u0000\u0000l\u026a\u0001"+
		"\u0000\u0000\u0000n\u02ab\u0001\u0000\u0000\u0000p\u02ad\u0001\u0000\u0000"+
		"\u0000r\u02ba\u0001\u0000\u0000\u0000t\u02c7\u0001\u0000\u0000\u0000v"+
		"{\u0003\u0002\u0001\u0000w{\u0003\u0006\u0003\u0000x{\u0003L&\u0000y{"+
		"\u0003b1\u0000zv\u0001\u0000\u0000\u0000zw\u0001\u0000\u0000\u0000zx\u0001"+
		"\u0000\u0000\u0000zy\u0001\u0000\u0000\u0000{~\u0001\u0000\u0000\u0000"+
		"|z\u0001\u0000\u0000\u0000|}\u0001\u0000\u0000\u0000}\u0001\u0001\u0000"+
		"\u0000\u0000~|\u0001\u0000\u0000\u0000\u007f\u0080\u0005\u0001\u0000\u0000"+
		"\u0080\u0081\u0003\u0004\u0002\u0000\u0081\u0082\u0005\u0002\u0000\u0000"+
		"\u0082\u0083\u0005d\u0000\u0000\u0083\u0084\u0005!\u0000\u0000\u0084\u0003"+
		"\u0001\u0000\u0000\u0000\u0085\u0086\u0005\u0019\u0000\u0000\u0086\u008b"+
		"\u0005g\u0000\u0000\u0087\u0088\u0005 \u0000\u0000\u0088\u008a\u0005g"+
		"\u0000\u0000\u0089\u0087\u0001\u0000\u0000\u0000\u008a\u008d\u0001\u0000"+
		"\u0000\u0000\u008b\u0089\u0001\u0000\u0000\u0000\u008b\u008c\u0001\u0000"+
		"\u0000\u0000\u008c\u008e\u0001\u0000\u0000\u0000\u008d\u008b\u0001\u0000"+
		"\u0000\u0000\u008e\u008f\u0005\u001a\u0000\u0000\u008f\u0005\u0001\u0000"+
		"\u0000\u0000\u0090\u0091\u0005\u0017\u0000\u0000\u0091\u0092\u0005\u001b"+
		"\u0000\u0000\u0092\u0093\u0005\u0019\u0000\u0000\u0093\u0098\u0003\b\u0004"+
		"\u0000\u0094\u0095\u0005 \u0000\u0000\u0095\u0097\u0003\b\u0004\u0000"+
		"\u0096\u0094\u0001\u0000\u0000\u0000\u0097\u009a\u0001\u0000\u0000\u0000"+
		"\u0098\u0096\u0001\u0000\u0000\u0000\u0098\u0099\u0001\u0000\u0000\u0000"+
		"\u0099\u009b\u0001\u0000\u0000\u0000\u009a\u0098\u0001\u0000\u0000\u0000"+
		"\u009b\u009c\u0005\u001a\u0000\u0000\u009c\u009d\u0005\u001c\u0000\u0000"+
		"\u009d\u0007\u0001\u0000\u0000\u0000\u009e\u009f\u0005\f\u0000\u0000\u009f"+
		"\u00a0\u0005\u001f\u0000\u0000\u00a0\u00a8\u0005d\u0000\u0000\u00a1\u00a2"+
		"\u0005\u000b\u0000\u0000\u00a2\u00a3\u0005\u001f\u0000\u0000\u00a3\u00a8"+
		"\u0003\n\u0005\u0000\u00a4\u00a5\u0005\u0016\u0000\u0000\u00a5\u00a6\u0005"+
		"\u001f\u0000\u0000\u00a6\u00a8\u0003.\u0017\u0000\u00a7\u009e\u0001\u0000"+
		"\u0000\u0000\u00a7\u00a1\u0001\u0000\u0000\u0000\u00a7\u00a4\u0001\u0000"+
		"\u0000\u0000\u00a8\t\u0001\u0000\u0000\u0000\u00a9\u00ab\u0003\f\u0006"+
		"\u0000\u00aa\u00a9\u0001\u0000\u0000\u0000\u00ab\u00ae\u0001\u0000\u0000"+
		"\u0000\u00ac\u00aa\u0001\u0000\u0000\u0000\u00ac\u00ad\u0001\u0000\u0000"+
		"\u0000\u00ad\u000b\u0001\u0000\u0000\u0000\u00ae\u00ac\u0001\u0000\u0000"+
		"\u0000\u00af\u00b8\u0003\u000e\u0007\u0000\u00b0\u00b8\u0003\u0016\u000b"+
		"\u0000\u00b1\u00b8\u0003 \u0010\u0000\u00b2\u00b8\u0003\u001c\u000e\u0000"+
		"\u00b3\u00b8\u0003\u0018\f\u0000\u00b4\u00b8\u0003\u001a\r\u0000\u00b5"+
		"\u00b8\u0003\u0014\n\u0000\u00b6\u00b8\u0003\u0010\b\u0000\u00b7\u00af"+
		"\u0001\u0000\u0000\u0000\u00b7\u00b0\u0001\u0000\u0000\u0000\u00b7\u00b1"+
		"\u0001\u0000\u0000\u0000\u00b7\u00b2\u0001\u0000\u0000\u0000\u00b7\u00b3"+
		"\u0001\u0000\u0000\u0000\u00b7\u00b4\u0001\u0000\u0000\u0000\u00b7\u00b5"+
		"\u0001\u0000\u0000\u0000\u00b7\u00b6\u0001\u0000\u0000\u0000\u00b8\r\u0001"+
		"\u0000\u0000\u0000\u00b9\u00bd\u0005R\u0000\u0000\u00ba\u00bc\u0003&\u0013"+
		"\u0000\u00bb\u00ba\u0001\u0000\u0000\u0000\u00bc\u00bf\u0001\u0000\u0000"+
		"\u0000\u00bd\u00bb\u0001\u0000\u0000\u0000\u00bd\u00be\u0001\u0000\u0000"+
		"\u0000\u00be\u00c0\u0001\u0000\u0000\u0000\u00bf\u00bd\u0001\u0000\u0000"+
		"\u0000\u00c0\u00c4\u0005\'\u0000\u0000\u00c1\u00c3\u0003\f\u0006\u0000"+
		"\u00c2\u00c1\u0001\u0000\u0000\u0000\u00c3\u00c6\u0001\u0000\u0000\u0000"+
		"\u00c4\u00c2\u0001\u0000\u0000\u0000\u00c4\u00c5\u0001\u0000\u0000\u0000"+
		"\u00c5\u00c7\u0001\u0000\u0000\u0000\u00c6\u00c4\u0001\u0000\u0000\u0000"+
		"\u00c7\u00c8\u0005S\u0000\u0000\u00c8\u000f\u0001\u0000\u0000\u0000\u00c9"+
		"\u00cd\u0005Y\u0000\u0000\u00ca\u00cc\u0003\u0012\t\u0000\u00cb\u00ca"+
		"\u0001\u0000\u0000\u0000\u00cc\u00cf\u0001\u0000\u0000\u0000\u00cd\u00cb"+
		"\u0001\u0000\u0000\u0000\u00cd\u00ce\u0001\u0000\u0000\u0000\u00ce\u00d0"+
		"\u0001\u0000\u0000\u0000\u00cf\u00cd\u0001\u0000\u0000\u0000\u00d0\u00d1"+
		"\u0005Z\u0000\u0000\u00d1\u0011\u0001\u0000\u0000\u0000\u00d2\u00d3\u0005"+
		"3\u0000\u0000\u00d3\u00d4\u0003$\u0012\u0000\u00d4\u00d5\u00054\u0000"+
		"\u0000\u00d5\u00db\u0001\u0000\u0000\u0000\u00d6\u00db\u0005d\u0000\u0000"+
		"\u00d7\u00db\u0005g\u0000\u0000\u00d8\u00db\u0005\u001f\u0000\u0000\u00d9"+
		"\u00db\u00051\u0000\u0000\u00da\u00d2\u0001\u0000\u0000\u0000\u00da\u00d6"+
		"\u0001\u0000\u0000\u0000\u00da\u00d7\u0001\u0000\u0000\u0000\u00da\u00d8"+
		"\u0001\u0000\u0000\u0000\u00da\u00d9\u0001\u0000\u0000\u0000\u00db\u0013"+
		"\u0001\u0000\u0000\u0000\u00dc\u00dd\u0005T\u0000\u0000\u00dd\u00de\u0005"+
		";\u0000\u0000\u00de\u00df\u0005\"\u0000\u0000\u00df\u00e0\u0005d\u0000"+
		"\u0000\u00e0\u00e1\u0005<\u0000\u0000\u00e1\u00e2\u0005\"\u0000\u0000"+
		"\u00e2\u00e3\u0005d\u0000\u0000\u00e3\u00e4\u0005\'\u0000\u0000\u00e4"+
		"\u0015\u0001\u0000\u0000\u0000\u00e5\u00e9\u0005]\u0000\u0000\u00e6\u00e8"+
		"\u0003(\u0014\u0000\u00e7\u00e6\u0001\u0000\u0000\u0000\u00e8\u00eb\u0001"+
		"\u0000\u0000\u0000\u00e9\u00e7\u0001\u0000\u0000\u0000\u00e9\u00ea\u0001"+
		"\u0000\u0000\u0000\u00ea\u00ec\u0001\u0000\u0000\u0000\u00eb\u00e9\u0001"+
		"\u0000\u0000\u0000\u00ec\u00f2\u0005\'\u0000\u0000\u00ed\u00f1\u0003\u0018"+
		"\f\u0000\u00ee\u00f1\u0003\u001a\r\u0000\u00ef\u00f1\u0003\u001c\u000e"+
		"\u0000\u00f0\u00ed\u0001\u0000\u0000\u0000\u00f0\u00ee\u0001\u0000\u0000"+
		"\u0000\u00f0\u00ef\u0001\u0000\u0000\u0000\u00f1\u00f4\u0001\u0000\u0000"+
		"\u0000\u00f2\u00f0\u0001\u0000\u0000\u0000\u00f2\u00f3\u0001\u0000\u0000"+
		"\u0000\u00f3\u00f5\u0001\u0000\u0000\u0000\u00f4\u00f2\u0001\u0000\u0000"+
		"\u0000\u00f5\u00f6\u0005^\u0000\u0000\u00f6\u0017\u0001\u0000\u0000\u0000"+
		"\u00f7\u00fb\u0005_\u0000\u0000\u00f8\u00fa\u0003*\u0015\u0000\u00f9\u00f8"+
		"\u0001\u0000\u0000\u0000\u00fa\u00fd\u0001\u0000\u0000\u0000\u00fb\u00f9"+
		"\u0001\u0000\u0000\u0000\u00fb\u00fc\u0001\u0000\u0000\u0000\u00fc\u00fe"+
		"\u0001\u0000\u0000\u0000\u00fd\u00fb\u0001\u0000\u0000\u0000\u00fe\u00ff"+
		"\u0005\'\u0000\u0000\u00ff\u0019\u0001\u0000\u0000\u0000\u0100\u0104\u0005"+
		"`\u0000\u0000\u0101\u0103\u0003,\u0016\u0000\u0102\u0101\u0001\u0000\u0000"+
		"\u0000\u0103\u0106\u0001\u0000\u0000\u0000\u0104\u0102\u0001\u0000\u0000"+
		"\u0000\u0104\u0105\u0001\u0000\u0000\u0000\u0105\u0107\u0001\u0000\u0000"+
		"\u0000\u0106\u0104\u0001\u0000\u0000\u0000\u0107\u0108\u0005\'\u0000\u0000"+
		"\u0108\u0109\u0005a\u0000\u0000\u0109\u001b\u0001\u0000\u0000\u0000\u010a"+
		"\u010e\u0005[\u0000\u0000\u010b\u010d\u0003\u001e\u000f\u0000\u010c\u010b"+
		"\u0001\u0000\u0000\u0000\u010d\u0110\u0001\u0000\u0000\u0000\u010e\u010c"+
		"\u0001\u0000\u0000\u0000\u010e\u010f\u0001\u0000\u0000\u0000\u010f\u0111"+
		"\u0001\u0000\u0000\u0000\u0110\u010e\u0001\u0000\u0000\u0000\u0111\u0112"+
		"\u0005\'\u0000\u0000\u0112\u0113\u0003\u001e\u000f\u0000\u0113\u0114\u0005"+
		"\\\u0000\u0000\u0114\u001d\u0001\u0000\u0000\u0000\u0115\u0116\u0005B"+
		"\u0000\u0000\u0116\u0117\u0005\"\u0000\u0000\u0117\u0129\u0005d\u0000"+
		"\u0000\u0118\u0119\u0005C\u0000\u0000\u0119\u011a\u0005\"\u0000\u0000"+
		"\u011a\u0129\u0005d\u0000\u0000\u011b\u011c\u00053\u0000\u0000\u011c\u0121"+
		"\u0005g\u0000\u0000\u011d\u011e\u0005%\u0000\u0000\u011e\u011f\u0005d"+
		"\u0000\u0000\u011f\u0120\u0005\u001f\u0000\u0000\u0120\u0122\u0005d\u0000"+
		"\u0000\u0121\u011d\u0001\u0000\u0000\u0000\u0121\u0122\u0001\u0000\u0000"+
		"\u0000\u0122\u0123\u0001\u0000\u0000\u0000\u0123\u0129\u00054\u0000\u0000"+
		"\u0124\u0125\u0005=\u0000\u0000\u0125\u0126\u0005\"\u0000\u0000\u0126"+
		"\u0129\u0005d\u0000\u0000\u0127\u0129\u0005g\u0000\u0000\u0128\u0115\u0001"+
		"\u0000\u0000\u0000\u0128\u0118\u0001\u0000\u0000\u0000\u0128\u011b\u0001"+
		"\u0000\u0000\u0000\u0128\u0124\u0001\u0000\u0000\u0000\u0128\u0127\u0001"+
		"\u0000\u0000\u0000\u0129\u001f\u0001\u0000\u0000\u0000\u012a\u012e\u0005"+
		"W\u0000\u0000\u012b\u012d\u0003\"\u0011\u0000\u012c\u012b\u0001\u0000"+
		"\u0000\u0000\u012d\u0130\u0001\u0000\u0000\u0000\u012e\u012c\u0001\u0000"+
		"\u0000\u0000\u012e\u012f\u0001\u0000\u0000\u0000\u012f\u0132\u0001\u0000"+
		"\u0000\u0000\u0130\u012e\u0001\u0000\u0000\u0000\u0131\u0133\u0005g\u0000"+
		"\u0000\u0132\u0131\u0001\u0000\u0000\u0000\u0132\u0133\u0001\u0000\u0000"+
		"\u0000\u0133\u0134\u0001\u0000\u0000\u0000\u0134\u0135\u0005X\u0000\u0000"+
		"\u0135!\u0001\u0000\u0000\u0000\u0136\u0137\u00053\u0000\u0000\u0137\u0138"+
		"\u0003$\u0012\u0000\u0138\u0139\u00054\u0000\u0000\u0139#\u0001\u0000"+
		"\u0000\u0000\u013a\u013f\u0005g\u0000\u0000\u013b\u013c\u0005#\u0000\u0000"+
		"\u013c\u013e\u0005g\u0000\u0000\u013d\u013b\u0001\u0000\u0000\u0000\u013e"+
		"\u0141\u0001\u0000\u0000\u0000\u013f\u013d\u0001\u0000\u0000\u0000\u013f"+
		"\u0140\u0001\u0000\u0000\u0000\u0140\u0148\u0001\u0000\u0000\u0000\u0141"+
		"\u013f\u0001\u0000\u0000\u0000\u0142\u0143\u0005g\u0000\u0000\u0143\u0144"+
		"\u0005%\u0000\u0000\u0144\u0145\u0005d\u0000\u0000\u0145\u0146\u0005\u001f"+
		"\u0000\u0000\u0146\u0148\u0005d\u0000\u0000\u0147\u013a\u0001\u0000\u0000"+
		"\u0000\u0147\u0142\u0001\u0000\u0000\u0000\u0148%\u0001\u0000\u0000\u0000"+
		"\u0149\u014a\u0005\u0003\u0000\u0000\u014a\u014b\u0005\"\u0000\u0000\u014b"+
		"\u0153\u0005d\u0000\u0000\u014c\u014d\u00059\u0000\u0000\u014d\u014e\u0005"+
		"\"\u0000\u0000\u014e\u0153\u0005d\u0000\u0000\u014f\u0150\u0005:\u0000"+
		"\u0000\u0150\u0151\u0005\"\u0000\u0000\u0151\u0153\u0005d\u0000\u0000"+
		"\u0152\u0149\u0001\u0000\u0000\u0000\u0152\u014c\u0001\u0000\u0000\u0000"+
		"\u0152\u014f\u0001\u0000\u0000\u0000\u0153\'\u0001\u0000\u0000\u0000\u0154"+
		"\u0155\u0005?\u0000\u0000\u0155\u0156\u0005\"\u0000\u0000\u0156\u0157"+
		"\u0005d\u0000\u0000\u0157)\u0001\u0000\u0000\u0000\u0158\u0159\u0005>"+
		"\u0000\u0000\u0159\u015a\u0005\"\u0000\u0000\u015a\u0166\u0005d\u0000"+
		"\u0000\u015b\u015c\u0005E\u0000\u0000\u015c\u015d\u0005\"\u0000\u0000"+
		"\u015d\u0166\u0005d\u0000\u0000\u015e\u015f\u0005@\u0000\u0000\u015f\u0160"+
		"\u0005\"\u0000\u0000\u0160\u0166\u0005d\u0000\u0000\u0161\u0166\u0005"+
		"A\u0000\u0000\u0162\u0163\u0005B\u0000\u0000\u0163\u0164\u0005\"\u0000"+
		"\u0000\u0164\u0166\u0005d\u0000\u0000\u0165\u0158\u0001\u0000\u0000\u0000"+
		"\u0165\u015b\u0001\u0000\u0000\u0000\u0165\u015e\u0001\u0000\u0000\u0000"+
		"\u0165\u0161\u0001\u0000\u0000\u0000\u0165\u0162\u0001\u0000\u0000\u0000"+
		"\u0166+\u0001\u0000\u0000\u0000\u0167\u0168\u0005>\u0000\u0000\u0168\u0169"+
		"\u0005\"\u0000\u0000\u0169\u0171\u0005d\u0000\u0000\u016a\u016b\u0005"+
		"E\u0000\u0000\u016b\u016c\u0005\"\u0000\u0000\u016c\u0171\u0005d\u0000"+
		"\u0000\u016d\u016e\u0005@\u0000\u0000\u016e\u016f\u0005\"\u0000\u0000"+
		"\u016f\u0171\u0005d\u0000\u0000\u0170\u0167\u0001\u0000\u0000\u0000\u0170"+
		"\u016a\u0001\u0000\u0000\u0000\u0170\u016d\u0001\u0000\u0000\u0000\u0171"+
		"-\u0001\u0000\u0000\u0000\u0172\u0174\u00030\u0018\u0000\u0173\u0172\u0001"+
		"\u0000\u0000\u0000\u0174\u0177\u0001\u0000\u0000\u0000\u0175\u0173\u0001"+
		"\u0000\u0000\u0000\u0175\u0176\u0001\u0000\u0000\u0000\u0176/\u0001\u0000"+
		"\u0000\u0000\u0177\u0175\u0001\u0000\u0000\u0000\u0178\u0179\u00032\u0019"+
		"\u0000\u0179\u017d\u0005\u0019\u0000\u0000\u017a\u017c\u0003B!\u0000\u017b"+
		"\u017a\u0001\u0000\u0000\u0000\u017c\u017f\u0001\u0000\u0000\u0000\u017d"+
		"\u017b\u0001\u0000\u0000\u0000\u017d\u017e\u0001\u0000\u0000\u0000\u017e"+
		"\u0180\u0001\u0000\u0000\u0000\u017f\u017d\u0001\u0000\u0000\u0000\u0180"+
		"\u0181\u0005\u001a\u0000\u0000\u01811\u0001\u0000\u0000\u0000\u0182\u0187"+
		"\u00034\u001a\u0000\u0183\u0184\u0005 \u0000\u0000\u0184\u0186\u00034"+
		"\u001a\u0000\u0185\u0183\u0001\u0000\u0000\u0000\u0186\u0189\u0001\u0000"+
		"\u0000\u0000\u0187\u0185\u0001\u0000\u0000\u0000\u0187\u0188\u0001\u0000"+
		"\u0000\u0000\u01883\u0001\u0000\u0000\u0000\u0189\u0187\u0001\u0000\u0000"+
		"\u0000\u018a\u018e\u00036\u001b\u0000\u018b\u018d\u00036\u001b\u0000\u018c"+
		"\u018b\u0001\u0000\u0000\u0000\u018d\u0190\u0001\u0000\u0000\u0000\u018e"+
		"\u018c\u0001\u0000\u0000\u0000\u018e\u018f\u0001\u0000\u0000\u0000\u018f"+
		"5\u0001\u0000\u0000\u0000\u0190\u018e\u0001\u0000\u0000\u0000\u0191\u0193"+
		"\u00038\u001c\u0000\u0192\u0191\u0001\u0000\u0000\u0000\u0193\u0194\u0001"+
		"\u0000\u0000\u0000\u0194\u0192\u0001\u0000\u0000\u0000\u0194\u0195\u0001"+
		"\u0000\u0000\u0000\u01957\u0001\u0000\u0000\u0000\u0196\u019b\u0003:\u001d"+
		"\u0000\u0197\u019b\u0003<\u001e\u0000\u0198\u019b\u0003>\u001f\u0000\u0199"+
		"\u019b\u0003@ \u0000\u019a\u0196\u0001\u0000\u0000\u0000\u019a\u0197\u0001"+
		"\u0000\u0000\u0000\u019a\u0198\u0001\u0000\u0000\u0000\u019a\u0199\u0001"+
		"\u0000\u0000\u0000\u019b9\u0001\u0000\u0000\u0000\u019c\u019d\u0005g\u0000"+
		"\u0000\u019d;\u0001\u0000\u0000\u0000\u019e\u019f\u0005#\u0000\u0000\u019f"+
		"\u01a0\u0005g\u0000\u0000\u01a0=\u0001\u0000\u0000\u0000\u01a1\u01a2\u0005"+
		"0\u0000\u0000\u01a2\u01a3\u0005g\u0000\u0000\u01a3?\u0001\u0000\u0000"+
		"\u0000\u01a4\u01a5\u0005\u001f\u0000\u0000\u01a5\u01a6\u0005g\u0000\u0000"+
		"\u01a6A\u0001\u0000\u0000\u0000\u01a7\u01a8\u0005g\u0000\u0000\u01a8\u01a9"+
		"\u0005\u001f\u0000\u0000\u01a9\u01aa\u0003D\"\u0000\u01aa\u01ab\u0005"+
		"!\u0000\u0000\u01abC\u0001\u0000\u0000\u0000\u01ac\u01b0\u0003F#\u0000"+
		"\u01ad\u01af\u0003F#\u0000\u01ae\u01ad\u0001\u0000\u0000\u0000\u01af\u01b2"+
		"\u0001\u0000\u0000\u0000\u01b0\u01ae\u0001\u0000\u0000\u0000\u01b0\u01b1"+
		"\u0001\u0000\u0000\u0000\u01b1E\u0001\u0000\u0000\u0000\u01b2\u01b0\u0001"+
		"\u0000\u0000\u0000\u01b3\u01bc\u0003H$\u0000\u01b4\u01b6\u0005e\u0000"+
		"\u0000\u01b5\u01b7\u0007\u0000\u0000\u0000\u01b6\u01b5\u0001\u0000\u0000"+
		"\u0000\u01b6\u01b7\u0001\u0000\u0000\u0000\u01b7\u01bc\u0001\u0000\u0000"+
		"\u0000\u01b8\u01bc\u0005c\u0000\u0000\u01b9\u01bc\u0005d\u0000\u0000\u01ba"+
		"\u01bc\u0005g\u0000\u0000\u01bb\u01b3\u0001\u0000\u0000\u0000\u01bb\u01b4"+
		"\u0001\u0000\u0000\u0000\u01bb\u01b8\u0001\u0000\u0000\u0000\u01bb\u01b9"+
		"\u0001\u0000\u0000\u0000\u01bb\u01ba\u0001\u0000\u0000\u0000\u01bcG\u0001"+
		"\u0000\u0000\u0000\u01bd\u01be\u0005g\u0000\u0000\u01be\u01c0\u0005\u001b"+
		"\u0000\u0000\u01bf\u01c1\u0003J%\u0000\u01c0\u01bf\u0001\u0000\u0000\u0000"+
		"\u01c0\u01c1\u0001\u0000\u0000\u0000\u01c1\u01c2\u0001\u0000\u0000\u0000"+
		"\u01c2\u01c3\u0005\u001c\u0000\u0000\u01c3I\u0001\u0000\u0000\u0000\u01c4"+
		"\u01c9\u0003D\"\u0000\u01c5\u01c6\u0005 \u0000\u0000\u01c6\u01c8\u0003"+
		"D\"\u0000\u01c7\u01c5\u0001\u0000\u0000\u0000\u01c8\u01cb\u0001\u0000"+
		"\u0000\u0000\u01c9\u01c7\u0001\u0000\u0000\u0000\u01c9\u01ca\u0001\u0000"+
		"\u0000\u0000\u01caK\u0001\u0000\u0000\u0000\u01cb\u01c9\u0001\u0000\u0000"+
		"\u0000\u01cc\u01cd\u0005\u0005\u0000\u0000\u01cd\u01ce\u0005\u0003\u0000"+
		"\u0000\u01ce\u01d0\u0005g\u0000\u0000\u01cf\u01d1\u0003N\'\u0000\u01d0"+
		"\u01cf\u0001\u0000\u0000\u0000\u01d0\u01d1\u0001\u0000\u0000\u0000\u01d1"+
		"\u01d2\u0001\u0000\u0000\u0000\u01d2\u01d3\u0005\u0019\u0000\u0000\u01d3"+
		"\u01d4\u0003P(\u0000\u01d4\u01d5\u0005\u001a\u0000\u0000\u01d5M\u0001"+
		"\u0000\u0000\u0000\u01d6\u01d7\u0005\u0007\u0000\u0000\u01d7\u01d8\u0005"+
		"g\u0000\u0000\u01d8O\u0001\u0000\u0000\u0000\u01d9\u01dd\u0003R)\u0000"+
		"\u01da\u01dd\u0003\\.\u0000\u01db\u01dd\u0003b1\u0000\u01dc\u01d9\u0001"+
		"\u0000\u0000\u0000\u01dc\u01da\u0001\u0000\u0000\u0000\u01dc\u01db\u0001"+
		"\u0000\u0000\u0000\u01dd\u01e0\u0001\u0000\u0000\u0000\u01de\u01dc\u0001"+
		"\u0000\u0000\u0000\u01de\u01df\u0001\u0000\u0000\u0000\u01dfQ\u0001\u0000"+
		"\u0000\u0000\u01e0\u01de\u0001\u0000\u0000\u0000\u01e1\u01e2\u0005g\u0000"+
		"\u0000\u01e2\u01e3\u0005\u001f\u0000\u0000\u01e3\u01e4\u0005g\u0000\u0000"+
		"\u01e4\u01e5\u0005\"\u0000\u0000\u01e5\u01e6\u0003T*\u0000\u01e6\u01e7"+
		"\u0005!\u0000\u0000\u01e7\u01f3\u0001\u0000\u0000\u0000\u01e8\u01e9\u0005"+
		"g\u0000\u0000\u01e9\u01ea\u0005\"\u0000\u0000\u01ea\u01eb\u0003n7\u0000"+
		"\u01eb\u01ec\u0005!\u0000\u0000\u01ec\u01f3\u0001\u0000\u0000\u0000\u01ed"+
		"\u01ee\u0005g\u0000\u0000\u01ee\u01ef\u0005%\u0000\u0000\u01ef\u01f0\u0005"+
		"\u001f\u0000\u0000\u01f0\u01f1\u0005g\u0000\u0000\u01f1\u01f3\u0005!\u0000"+
		"\u0000\u01f2\u01e1\u0001\u0000\u0000\u0000\u01f2\u01e8\u0001\u0000\u0000"+
		"\u0000\u01f2\u01ed\u0001\u0000\u0000\u0000\u01f3S\u0001\u0000\u0000\u0000"+
		"\u01f4\u01f5\u0005\u0019\u0000\u0000\u01f5\u01fa\u0003V+\u0000\u01f6\u01f7"+
		"\u0005 \u0000\u0000\u01f7\u01f9\u0003V+\u0000\u01f8\u01f6\u0001\u0000"+
		"\u0000\u0000\u01f9\u01fc\u0001\u0000\u0000\u0000\u01fa\u01f8\u0001\u0000"+
		"\u0000\u0000\u01fa\u01fb\u0001\u0000\u0000\u0000\u01fb\u01fd\u0001\u0000"+
		"\u0000\u0000\u01fc\u01fa\u0001\u0000\u0000\u0000\u01fd\u01fe\u0005\u001a"+
		"\u0000\u0000\u01feU\u0001\u0000\u0000\u0000\u01ff\u0202\u0003t:\u0000"+
		"\u0200\u0202\u0003X,\u0000\u0201\u01ff\u0001\u0000\u0000\u0000\u0201\u0200"+
		"\u0001\u0000\u0000\u0000\u0202W\u0001\u0000\u0000\u0000\u0203\u0204\u0005"+
		"g\u0000\u0000\u0204\u0205\u0005\u001f\u0000\u0000\u0205\u0206\u0003Z-"+
		"\u0000\u0206Y\u0001\u0000\u0000\u0000\u0207\u0208\u0007\u0001\u0000\u0000"+
		"\u0208[\u0001\u0000\u0000\u0000\u0209\u020a\u0005\t\u0000\u0000\u020a"+
		"\u020c\u0005\u001b\u0000\u0000\u020b\u020d\u0003^/\u0000\u020c\u020b\u0001"+
		"\u0000\u0000\u0000\u020c\u020d\u0001\u0000\u0000\u0000\u020d\u020e\u0001"+
		"\u0000\u0000\u0000\u020e\u020f\u0005\u001c\u0000\u0000\u020f\u0210\u0005"+
		"\u0019\u0000\u0000\u0210\u0211\u0005\u001a\u0000\u0000\u0211]\u0001\u0000"+
		"\u0000\u0000\u0212\u0217\u0003`0\u0000\u0213\u0214\u0005 \u0000\u0000"+
		"\u0214\u0216\u0003`0\u0000\u0215\u0213\u0001\u0000\u0000\u0000\u0216\u0219"+
		"\u0001\u0000\u0000\u0000\u0217\u0215\u0001\u0000\u0000\u0000\u0217\u0218"+
		"\u0001\u0000\u0000\u0000\u0218_\u0001\u0000\u0000\u0000\u0219\u0217\u0001"+
		"\u0000\u0000\u0000\u021a\u021b\u0005\b\u0000\u0000\u021b\u021c\u0005g"+
		"\u0000\u0000\u021c\u021d\u0005\u001f\u0000\u0000\u021d\u021e\u0005g\u0000"+
		"\u0000\u021ea\u0001\u0000\u0000\u0000\u021f\u0220\u0005g\u0000\u0000\u0220"+
		"\u0222\u0005\u001b\u0000\u0000\u0221\u0223\u0003d2\u0000\u0222\u0221\u0001"+
		"\u0000\u0000\u0000\u0222\u0223\u0001\u0000\u0000\u0000\u0223\u0224\u0001"+
		"\u0000\u0000\u0000\u0224\u0225\u0005\u001c\u0000\u0000\u0225\u022b\u0003"+
		"h4\u0000\u0226\u0227\u0005g\u0000\u0000\u0227\u0228\u0005\u001b\u0000"+
		"\u0000\u0228\u0229\u0005\u001c\u0000\u0000\u0229\u022b\u0003h4\u0000\u022a"+
		"\u021f\u0001\u0000\u0000\u0000\u022a\u0226\u0001\u0000\u0000\u0000\u022b"+
		"c\u0001\u0000\u0000\u0000\u022c\u0231\u0003f3\u0000\u022d\u022e\u0005"+
		" \u0000\u0000\u022e\u0230\u0003f3\u0000\u022f\u022d\u0001\u0000\u0000"+
		"\u0000\u0230\u0233\u0001\u0000\u0000\u0000\u0231\u022f\u0001\u0000\u0000"+
		"\u0000\u0231\u0232\u0001\u0000\u0000\u0000\u0232e\u0001\u0000\u0000\u0000"+
		"\u0233\u0231\u0001\u0000\u0000\u0000\u0234\u0235\u0005g\u0000\u0000\u0235"+
		"\u0236\u0005\u001f\u0000\u0000\u0236\u0237\u0005g\u0000\u0000\u0237g\u0001"+
		"\u0000\u0000\u0000\u0238\u023c\u0005\u0019\u0000\u0000\u0239\u023b\u0003"+
		"j5\u0000\u023a\u0239\u0001\u0000\u0000\u0000\u023b\u023e\u0001\u0000\u0000"+
		"\u0000\u023c\u023a\u0001\u0000\u0000\u0000\u023c\u023d\u0001\u0000\u0000"+
		"\u0000\u023d\u023f\u0001\u0000\u0000\u0000\u023e\u023c\u0001\u0000\u0000"+
		"\u0000\u023f\u0240\u0005\u001a\u0000\u0000\u0240i\u0001\u0000\u0000\u0000"+
		"\u0241\u0242\u0005\u000e\u0000\u0000\u0242\u0243\u0005g\u0000\u0000\u0243"+
		"\u0244\u0005\"\u0000\u0000\u0244\u0245\u0003n7\u0000\u0245\u0246\u0005"+
		"!\u0000\u0000\u0246\u0269\u0001\u0000\u0000\u0000\u0247\u0248\u0005g\u0000"+
		"\u0000\u0248\u0249\u0005\"\u0000\u0000\u0249\u024a\u0003n7\u0000\u024a"+
		"\u024b\u0005!\u0000\u0000\u024b\u0269\u0001\u0000\u0000\u0000\u024c\u024d"+
		"\u0005\u0010\u0000\u0000\u024d\u024e\u0005#\u0000\u0000\u024e\u024f\u0005"+
		"g\u0000\u0000\u024f\u0250\u0005\"\u0000\u0000\u0250\u0251\u0003n7\u0000"+
		"\u0251\u0252\u0005!\u0000\u0000\u0252\u0269\u0001\u0000\u0000\u0000\u0253"+
		"\u0254\u0005\u0010\u0000\u0000\u0254\u0255\u0005#\u0000\u0000\u0255\u0256"+
		"\u0005g\u0000\u0000\u0256\u0257\u0005#\u0000\u0000\u0257\u0258\u0005g"+
		"\u0000\u0000\u0258\u025a\u0005\u001b\u0000\u0000\u0259\u025b\u0003r9\u0000"+
		"\u025a\u0259\u0001\u0000\u0000\u0000\u025a\u025b\u0001\u0000\u0000\u0000"+
		"\u025b\u025c\u0001\u0000\u0000\u0000\u025c\u025d\u0005\u001c\u0000\u0000"+
		"\u025d\u0269\u0005!\u0000\u0000\u025e\u0269\u0003l6\u0000\u025f\u0260"+
		"\u0005\r\u0000\u0000\u0260\u0261\u0005\u001b\u0000\u0000\u0261\u0262\u0003"+
		"n7\u0000\u0262\u0263\u0005\u001c\u0000\u0000\u0263\u0266\u0003h4\u0000"+
		"\u0264\u0265\u0005k\u0000\u0000\u0265\u0267\u0003h4\u0000\u0266\u0264"+
		"\u0001\u0000\u0000\u0000\u0266\u0267\u0001\u0000\u0000\u0000\u0267\u0269"+
		"\u0001\u0000\u0000\u0000\u0268\u0241\u0001\u0000\u0000\u0000\u0268\u0247"+
		"\u0001\u0000\u0000\u0000\u0268\u024c\u0001\u0000\u0000\u0000\u0268\u0253"+
		"\u0001\u0000\u0000\u0000\u0268\u025e\u0001\u0000\u0000\u0000\u0268\u025f"+
		"\u0001\u0000\u0000\u0000\u0269k\u0001\u0000\u0000\u0000\u026a\u026b\u0003"+
		"n7\u0000\u026b\u026c\u0005!\u0000\u0000\u026cm\u0001\u0000\u0000\u0000"+
		"\u026d\u026e\u0005*\u0000\u0000\u026e\u02ac\u0003n7\u0000\u026f\u0270"+
		"\u0005+\u0000\u0000\u0270\u02ac\u0003n7\u0000\u0271\u0272\u0005\u001b"+
		"\u0000\u0000\u0272\u0273\u0003n7\u0000\u0273\u0274\u0005\u001c\u0000\u0000"+
		"\u0274\u02ac\u0001\u0000\u0000\u0000\u0275\u027a\u0005\u0010\u0000\u0000"+
		"\u0276\u0277\u0005#\u0000\u0000\u0277\u0279\u0005g\u0000\u0000\u0278\u0276"+
		"\u0001\u0000\u0000\u0000\u0279\u027c\u0001\u0000\u0000\u0000\u027a\u0278"+
		"\u0001\u0000\u0000\u0000\u027a\u027b\u0001\u0000\u0000\u0000\u027b\u0283"+
		"\u0001\u0000\u0000\u0000\u027c\u027a\u0001\u0000\u0000\u0000\u027d\u027e"+
		"\u0005\u001d\u0000\u0000\u027e\u027f\u0003n7\u0000\u027f\u0280\u0005\u001e"+
		"\u0000\u0000\u0280\u0282\u0001\u0000\u0000\u0000\u0281\u027d\u0001\u0000"+
		"\u0000\u0000\u0282\u0285\u0001\u0000\u0000\u0000\u0283\u0281\u0001\u0000"+
		"\u0000\u0000\u0283\u0284\u0001\u0000\u0000\u0000\u0284\u028b\u0001\u0000"+
		"\u0000\u0000\u0285\u0283\u0001\u0000\u0000\u0000\u0286\u0288\u0005\u001b"+
		"\u0000\u0000\u0287\u0289\u0003r9\u0000\u0288\u0287\u0001\u0000\u0000\u0000"+
		"\u0288\u0289\u0001\u0000\u0000\u0000\u0289\u028a\u0001\u0000\u0000\u0000"+
		"\u028a\u028c\u0005\u001c\u0000\u0000\u028b\u0286\u0001\u0000\u0000\u0000"+
		"\u028b\u028c\u0001\u0000\u0000\u0000\u028c\u02ac\u0001\u0000\u0000\u0000"+
		"\u028d\u0292\u0005g\u0000\u0000\u028e\u028f\u0005#\u0000\u0000\u028f\u0291"+
		"\u0005g\u0000\u0000\u0290\u028e\u0001\u0000\u0000\u0000\u0291\u0294\u0001"+
		"\u0000\u0000\u0000\u0292\u0290\u0001\u0000\u0000\u0000\u0292\u0293\u0001"+
		"\u0000\u0000\u0000\u0293\u029b\u0001\u0000\u0000\u0000\u0294\u0292\u0001"+
		"\u0000\u0000\u0000\u0295\u0296\u0005\u001d\u0000\u0000\u0296\u0297\u0003"+
		"n7\u0000\u0297\u0298\u0005\u001e\u0000\u0000\u0298\u029a\u0001\u0000\u0000"+
		"\u0000\u0299\u0295\u0001\u0000\u0000\u0000\u029a\u029d\u0001\u0000\u0000"+
		"\u0000\u029b\u0299\u0001\u0000\u0000\u0000\u029b\u029c\u0001\u0000\u0000"+
		"\u0000\u029c\u02a3\u0001\u0000\u0000\u0000\u029d\u029b\u0001\u0000\u0000"+
		"\u0000\u029e\u02a0\u0005\u001b\u0000\u0000\u029f\u02a1\u0003r9\u0000\u02a0"+
		"\u029f\u0001\u0000\u0000\u0000\u02a0\u02a1\u0001\u0000\u0000\u0000\u02a1"+
		"\u02a2\u0001\u0000\u0000\u0000\u02a2\u02a4\u0005\u001c\u0000\u0000\u02a3"+
		"\u029e\u0001\u0000\u0000\u0000\u02a3\u02a4\u0001\u0000\u0000\u0000\u02a4"+
		"\u02ac\u0001\u0000\u0000\u0000\u02a5\u02ac\u0003p8\u0000\u02a6\u02ac\u0003"+
		"T*\u0000\u02a7\u02ac\u0005d\u0000\u0000\u02a8\u02ac\u0005e\u0000\u0000"+
		"\u02a9\u02ac\u0005\u0011\u0000\u0000\u02aa\u02ac\u0005\u000f\u0000\u0000"+
		"\u02ab\u026d\u0001\u0000\u0000\u0000\u02ab\u026f\u0001\u0000\u0000\u0000"+
		"\u02ab\u0271\u0001\u0000\u0000\u0000\u02ab\u0275\u0001\u0000\u0000\u0000"+
		"\u02ab\u028d\u0001\u0000\u0000\u0000\u02ab\u02a5\u0001\u0000\u0000\u0000"+
		"\u02ab\u02a6\u0001\u0000\u0000\u0000\u02ab\u02a7\u0001\u0000\u0000\u0000"+
		"\u02ab\u02a8\u0001\u0000\u0000\u0000\u02ab\u02a9\u0001\u0000\u0000\u0000"+
		"\u02ab\u02aa\u0001\u0000\u0000\u0000\u02aco\u0001\u0000\u0000\u0000\u02ad"+
		"\u02b6\u0005\u001d\u0000\u0000\u02ae\u02b3\u0003n7\u0000\u02af\u02b0\u0005"+
		" \u0000\u0000\u02b0\u02b2\u0003n7\u0000\u02b1\u02af\u0001\u0000\u0000"+
		"\u0000\u02b2\u02b5\u0001\u0000\u0000\u0000\u02b3\u02b1\u0001\u0000\u0000"+
		"\u0000\u02b3\u02b4\u0001\u0000\u0000\u0000\u02b4\u02b7\u0001\u0000\u0000"+
		"\u0000\u02b5\u02b3\u0001\u0000\u0000\u0000\u02b6\u02ae\u0001\u0000\u0000"+
		"\u0000\u02b6\u02b7\u0001\u0000\u0000\u0000\u02b7\u02b8\u0001\u0000\u0000"+
		"\u0000\u02b8\u02b9\u0005\u001e\u0000\u0000\u02b9q\u0001\u0000\u0000\u0000"+
		"\u02ba\u02bf\u0003n7\u0000\u02bb\u02bc\u0005 \u0000\u0000\u02bc\u02be"+
		"\u0003n7\u0000\u02bd\u02bb\u0001\u0000\u0000\u0000\u02be\u02c1\u0001\u0000"+
		"\u0000\u0000\u02bf\u02bd\u0001\u0000\u0000\u0000\u02bf\u02c0\u0001\u0000"+
		"\u0000\u0000\u02c0s\u0001\u0000\u0000\u0000\u02c1\u02bf\u0001\u0000\u0000"+
		"\u0000\u02c2\u02c3\u0005)\u0000\u0000\u02c3\u02c8\u0005g\u0000\u0000\u02c4"+
		"\u02c5\u0005g\u0000\u0000\u02c5\u02c6\u0005\u001f\u0000\u0000\u02c6\u02c8"+
		"\u0003n7\u0000\u02c7\u02c2\u0001\u0000\u0000\u0000\u02c7\u02c4\u0001\u0000"+
		"\u0000\u0000\u02c8u\u0001\u0000\u0000\u0000Az|\u008b\u0098\u00a7\u00ac"+
		"\u00b7\u00bd\u00c4\u00cd\u00da\u00e9\u00f0\u00f2\u00fb\u0104\u010e\u0121"+
		"\u0128\u012e\u0132\u013f\u0147\u0152\u0165\u0170\u0175\u017d\u0187\u018e"+
		"\u0194\u019a\u01b0\u01b6\u01bb\u01c0\u01c9\u01d0\u01dc\u01de\u01f2\u01fa"+
		"\u0201\u020c\u0217\u0222\u022a\u0231\u023c\u025a\u0266\u0268\u027a\u0283"+
		"\u0288\u028b\u0292\u029b\u02a0\u02a3\u02ab\u02b3\u02b6\u02bf\u02c7";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}