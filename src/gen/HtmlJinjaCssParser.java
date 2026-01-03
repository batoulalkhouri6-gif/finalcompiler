// Generated from C:/Users/lenovo/IdeaProjects/FinalCompiler/src/grammar/HtmlJinjaCssParser.g4 by ANTLR 4.13.2
package gen;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class HtmlJinjaCssParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		STYLE_OPEN=1, JINJA_EXPR_OPEN=2, JINJA_STMT_OPEN=3, TAG_OPEN=4, HTML_TEXT=5, 
		TAG_CLOSE=6, SELF_CLOSE=7, SLASH=8, IDENT=9, EQ=10, STRING=11, TAG_WS=12, 
		JINJA_EXPR_CLOSE=13, JINJA_STMT_CLOSE=14, FOR=15, IN=16, ENDFOR=17, IF=18, 
		ELSE=19, ENDIF=20, PIPE=21, DOT=22, EXPR_ID=23, JINJA_WS=24, STYLE_CLOSE=25, 
		CSS_WS=26, LBRACE=27, RBRACE=28, COLON=29, SEMI=30, CSS_IDENT=31, CSS_NUMBER=32, 
		CSS_UNIT=33;
	public static final int
		RULE_template = 0, RULE_node = 1, RULE_element = 2, RULE_openTag = 3, 
		RULE_closeTag = 4, RULE_selfClosingTag = 5, RULE_attribute = 6, RULE_jinjaExpr = 7, 
		RULE_expression = 8, RULE_jinjaStmt = 9, RULE_cssBlock = 10, RULE_cssRule = 11, 
		RULE_cssProp = 12, RULE_cssValue = 13;
	private static String[] makeRuleNames() {
		return new String[] {
			"template", "node", "element", "openTag", "closeTag", "selfClosingTag", 
			"attribute", "jinjaExpr", "expression", "jinjaStmt", "cssBlock", "cssRule", 
			"cssProp", "cssValue"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'<style>'", "'{{'", "'{%'", "'<'", null, "'>'", "'/>'", "'/'", 
			null, "'='", null, null, "'}}'", "'%}'", "'for'", "'in'", "'endfor'", 
			"'if'", "'else'", "'endif'", "'|'", "'.'", null, null, "'</style>'", 
			null, "'{'", "'}'", "':'", "';'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "STYLE_OPEN", "JINJA_EXPR_OPEN", "JINJA_STMT_OPEN", "TAG_OPEN", 
			"HTML_TEXT", "TAG_CLOSE", "SELF_CLOSE", "SLASH", "IDENT", "EQ", "STRING", 
			"TAG_WS", "JINJA_EXPR_CLOSE", "JINJA_STMT_CLOSE", "FOR", "IN", "ENDFOR", 
			"IF", "ELSE", "ENDIF", "PIPE", "DOT", "EXPR_ID", "JINJA_WS", "STYLE_CLOSE", 
			"CSS_WS", "LBRACE", "RBRACE", "COLON", "SEMI", "CSS_IDENT", "CSS_NUMBER", 
			"CSS_UNIT"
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
	public String getGrammarFileName() { return "HtmlJinjaCssParser.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public HtmlJinjaCssParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TemplateContext extends ParserRuleContext {
		public TerminalNode EOF() { return getToken(HtmlJinjaCssParser.EOF, 0); }
		public List<NodeContext> node() {
			return getRuleContexts(NodeContext.class);
		}
		public NodeContext node(int i) {
			return getRuleContext(NodeContext.class,i);
		}
		public TemplateContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_template; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).enterTemplate(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).exitTemplate(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HtmlJinjaCssParserVisitor ) return ((HtmlJinjaCssParserVisitor<? extends T>)visitor).visitTemplate(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TemplateContext template() throws RecognitionException {
		TemplateContext _localctx = new TemplateContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_template);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(31);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 62L) != 0)) {
				{
				{
				setState(28);
				node();
				}
				}
				setState(33);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(34);
			match(EOF);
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
	public static class NodeContext extends ParserRuleContext {
		public ElementContext element() {
			return getRuleContext(ElementContext.class,0);
		}
		public JinjaExprContext jinjaExpr() {
			return getRuleContext(JinjaExprContext.class,0);
		}
		public JinjaStmtContext jinjaStmt() {
			return getRuleContext(JinjaStmtContext.class,0);
		}
		public TerminalNode HTML_TEXT() { return getToken(HtmlJinjaCssParser.HTML_TEXT, 0); }
		public TerminalNode STYLE_OPEN() { return getToken(HtmlJinjaCssParser.STYLE_OPEN, 0); }
		public CssBlockContext cssBlock() {
			return getRuleContext(CssBlockContext.class,0);
		}
		public NodeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_node; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).enterNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).exitNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HtmlJinjaCssParserVisitor ) return ((HtmlJinjaCssParserVisitor<? extends T>)visitor).visitNode(this);
			else return visitor.visitChildren(this);
		}
	}

	public final NodeContext node() throws RecognitionException {
		NodeContext _localctx = new NodeContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_node);
		try {
			setState(42);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case TAG_OPEN:
				enterOuterAlt(_localctx, 1);
				{
				setState(36);
				element();
				}
				break;
			case JINJA_EXPR_OPEN:
				enterOuterAlt(_localctx, 2);
				{
				setState(37);
				jinjaExpr();
				}
				break;
			case JINJA_STMT_OPEN:
				enterOuterAlt(_localctx, 3);
				{
				setState(38);
				jinjaStmt();
				}
				break;
			case HTML_TEXT:
				enterOuterAlt(_localctx, 4);
				{
				setState(39);
				match(HTML_TEXT);
				}
				break;
			case STYLE_OPEN:
				enterOuterAlt(_localctx, 5);
				{
				setState(40);
				match(STYLE_OPEN);
				setState(41);
				cssBlock();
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
	public static class ElementContext extends ParserRuleContext {
		public OpenTagContext openTag() {
			return getRuleContext(OpenTagContext.class,0);
		}
		public CloseTagContext closeTag() {
			return getRuleContext(CloseTagContext.class,0);
		}
		public List<NodeContext> node() {
			return getRuleContexts(NodeContext.class);
		}
		public NodeContext node(int i) {
			return getRuleContext(NodeContext.class,i);
		}
		public SelfClosingTagContext selfClosingTag() {
			return getRuleContext(SelfClosingTagContext.class,0);
		}
		public ElementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_element; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).enterElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).exitElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HtmlJinjaCssParserVisitor ) return ((HtmlJinjaCssParserVisitor<? extends T>)visitor).visitElement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ElementContext element() throws RecognitionException {
		ElementContext _localctx = new ElementContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_element);
		try {
			int _alt;
			setState(54);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,3,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(44);
				openTag();
				setState(48);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,2,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(45);
						node();
						}
						} 
					}
					setState(50);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,2,_ctx);
				}
				setState(51);
				closeTag();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(53);
				selfClosingTag();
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
	public static class OpenTagContext extends ParserRuleContext {
		public TerminalNode TAG_OPEN() { return getToken(HtmlJinjaCssParser.TAG_OPEN, 0); }
		public TerminalNode IDENT() { return getToken(HtmlJinjaCssParser.IDENT, 0); }
		public TerminalNode TAG_CLOSE() { return getToken(HtmlJinjaCssParser.TAG_CLOSE, 0); }
		public List<TerminalNode> TAG_WS() { return getTokens(HtmlJinjaCssParser.TAG_WS); }
		public TerminalNode TAG_WS(int i) {
			return getToken(HtmlJinjaCssParser.TAG_WS, i);
		}
		public List<AttributeContext> attribute() {
			return getRuleContexts(AttributeContext.class);
		}
		public AttributeContext attribute(int i) {
			return getRuleContext(AttributeContext.class,i);
		}
		public OpenTagContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_openTag; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).enterOpenTag(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).exitOpenTag(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HtmlJinjaCssParserVisitor ) return ((HtmlJinjaCssParserVisitor<? extends T>)visitor).visitOpenTag(this);
			else return visitor.visitChildren(this);
		}
	}

	public final OpenTagContext openTag() throws RecognitionException {
		OpenTagContext _localctx = new OpenTagContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_openTag);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(56);
			match(TAG_OPEN);
			setState(57);
			match(IDENT);
			setState(62);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,4,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(58);
					match(TAG_WS);
					setState(59);
					attribute();
					}
					} 
				}
				setState(64);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,4,_ctx);
			}
			setState(66);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==TAG_WS) {
				{
				setState(65);
				match(TAG_WS);
				}
			}

			setState(68);
			match(TAG_CLOSE);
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
	public static class CloseTagContext extends ParserRuleContext {
		public TerminalNode TAG_OPEN() { return getToken(HtmlJinjaCssParser.TAG_OPEN, 0); }
		public TerminalNode SLASH() { return getToken(HtmlJinjaCssParser.SLASH, 0); }
		public TerminalNode IDENT() { return getToken(HtmlJinjaCssParser.IDENT, 0); }
		public TerminalNode TAG_CLOSE() { return getToken(HtmlJinjaCssParser.TAG_CLOSE, 0); }
		public TerminalNode TAG_WS() { return getToken(HtmlJinjaCssParser.TAG_WS, 0); }
		public CloseTagContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_closeTag; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).enterCloseTag(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).exitCloseTag(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HtmlJinjaCssParserVisitor ) return ((HtmlJinjaCssParserVisitor<? extends T>)visitor).visitCloseTag(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CloseTagContext closeTag() throws RecognitionException {
		CloseTagContext _localctx = new CloseTagContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_closeTag);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(70);
			match(TAG_OPEN);
			setState(71);
			match(SLASH);
			setState(72);
			match(IDENT);
			setState(74);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==TAG_WS) {
				{
				setState(73);
				match(TAG_WS);
				}
			}

			setState(76);
			match(TAG_CLOSE);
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
	public static class SelfClosingTagContext extends ParserRuleContext {
		public TerminalNode TAG_OPEN() { return getToken(HtmlJinjaCssParser.TAG_OPEN, 0); }
		public TerminalNode IDENT() { return getToken(HtmlJinjaCssParser.IDENT, 0); }
		public TerminalNode SELF_CLOSE() { return getToken(HtmlJinjaCssParser.SELF_CLOSE, 0); }
		public List<TerminalNode> TAG_WS() { return getTokens(HtmlJinjaCssParser.TAG_WS); }
		public TerminalNode TAG_WS(int i) {
			return getToken(HtmlJinjaCssParser.TAG_WS, i);
		}
		public List<AttributeContext> attribute() {
			return getRuleContexts(AttributeContext.class);
		}
		public AttributeContext attribute(int i) {
			return getRuleContext(AttributeContext.class,i);
		}
		public SelfClosingTagContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_selfClosingTag; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).enterSelfClosingTag(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).exitSelfClosingTag(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HtmlJinjaCssParserVisitor ) return ((HtmlJinjaCssParserVisitor<? extends T>)visitor).visitSelfClosingTag(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SelfClosingTagContext selfClosingTag() throws RecognitionException {
		SelfClosingTagContext _localctx = new SelfClosingTagContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_selfClosingTag);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(78);
			match(TAG_OPEN);
			setState(79);
			match(IDENT);
			setState(84);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,7,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(80);
					match(TAG_WS);
					setState(81);
					attribute();
					}
					} 
				}
				setState(86);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,7,_ctx);
			}
			setState(88);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==TAG_WS) {
				{
				setState(87);
				match(TAG_WS);
				}
			}

			setState(90);
			match(SELF_CLOSE);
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
		public TerminalNode IDENT() { return getToken(HtmlJinjaCssParser.IDENT, 0); }
		public TerminalNode EQ() { return getToken(HtmlJinjaCssParser.EQ, 0); }
		public TerminalNode STRING() { return getToken(HtmlJinjaCssParser.STRING, 0); }
		public AttributeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_attribute; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).enterAttribute(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).exitAttribute(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HtmlJinjaCssParserVisitor ) return ((HtmlJinjaCssParserVisitor<? extends T>)visitor).visitAttribute(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AttributeContext attribute() throws RecognitionException {
		AttributeContext _localctx = new AttributeContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_attribute);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(92);
			match(IDENT);
			setState(93);
			match(EQ);
			setState(94);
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
	public static class JinjaExprContext extends ParserRuleContext {
		public TerminalNode JINJA_EXPR_OPEN() { return getToken(HtmlJinjaCssParser.JINJA_EXPR_OPEN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode JINJA_EXPR_CLOSE() { return getToken(HtmlJinjaCssParser.JINJA_EXPR_CLOSE, 0); }
		public JinjaExprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_jinjaExpr; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).enterJinjaExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).exitJinjaExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HtmlJinjaCssParserVisitor ) return ((HtmlJinjaCssParserVisitor<? extends T>)visitor).visitJinjaExpr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final JinjaExprContext jinjaExpr() throws RecognitionException {
		JinjaExprContext _localctx = new JinjaExprContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_jinjaExpr);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(96);
			match(JINJA_EXPR_OPEN);
			setState(97);
			expression();
			setState(98);
			match(JINJA_EXPR_CLOSE);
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
		public List<TerminalNode> EXPR_ID() { return getTokens(HtmlJinjaCssParser.EXPR_ID); }
		public TerminalNode EXPR_ID(int i) {
			return getToken(HtmlJinjaCssParser.EXPR_ID, i);
		}
		public List<TerminalNode> DOT() { return getTokens(HtmlJinjaCssParser.DOT); }
		public TerminalNode DOT(int i) {
			return getToken(HtmlJinjaCssParser.DOT, i);
		}
		public List<TerminalNode> PIPE() { return getTokens(HtmlJinjaCssParser.PIPE); }
		public TerminalNode PIPE(int i) {
			return getToken(HtmlJinjaCssParser.PIPE, i);
		}
		public ExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).enterExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).exitExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HtmlJinjaCssParserVisitor ) return ((HtmlJinjaCssParserVisitor<? extends T>)visitor).visitExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExpressionContext expression() throws RecognitionException {
		ExpressionContext _localctx = new ExpressionContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_expression);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(100);
			match(EXPR_ID);
			setState(105);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==DOT) {
				{
				{
				setState(101);
				match(DOT);
				setState(102);
				match(EXPR_ID);
				}
				}
				setState(107);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(112);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==PIPE) {
				{
				{
				setState(108);
				match(PIPE);
				setState(109);
				match(EXPR_ID);
				}
				}
				setState(114);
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
	public static class JinjaStmtContext extends ParserRuleContext {
		public List<TerminalNode> JINJA_STMT_OPEN() { return getTokens(HtmlJinjaCssParser.JINJA_STMT_OPEN); }
		public TerminalNode JINJA_STMT_OPEN(int i) {
			return getToken(HtmlJinjaCssParser.JINJA_STMT_OPEN, i);
		}
		public TerminalNode FOR() { return getToken(HtmlJinjaCssParser.FOR, 0); }
		public List<TerminalNode> EXPR_ID() { return getTokens(HtmlJinjaCssParser.EXPR_ID); }
		public TerminalNode EXPR_ID(int i) {
			return getToken(HtmlJinjaCssParser.EXPR_ID, i);
		}
		public TerminalNode IN() { return getToken(HtmlJinjaCssParser.IN, 0); }
		public List<TerminalNode> JINJA_STMT_CLOSE() { return getTokens(HtmlJinjaCssParser.JINJA_STMT_CLOSE); }
		public TerminalNode JINJA_STMT_CLOSE(int i) {
			return getToken(HtmlJinjaCssParser.JINJA_STMT_CLOSE, i);
		}
		public TerminalNode ENDFOR() { return getToken(HtmlJinjaCssParser.ENDFOR, 0); }
		public List<NodeContext> node() {
			return getRuleContexts(NodeContext.class);
		}
		public NodeContext node(int i) {
			return getRuleContext(NodeContext.class,i);
		}
		public TerminalNode IF() { return getToken(HtmlJinjaCssParser.IF, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode ENDIF() { return getToken(HtmlJinjaCssParser.ENDIF, 0); }
		public TerminalNode ELSE() { return getToken(HtmlJinjaCssParser.ELSE, 0); }
		public JinjaStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_jinjaStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).enterJinjaStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).exitJinjaStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HtmlJinjaCssParserVisitor ) return ((HtmlJinjaCssParserVisitor<? extends T>)visitor).visitJinjaStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final JinjaStmtContext jinjaStmt() throws RecognitionException {
		JinjaStmtContext _localctx = new JinjaStmtContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_jinjaStmt);
		try {
			int _alt;
			setState(155);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,15,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(115);
				match(JINJA_STMT_OPEN);
				setState(116);
				match(FOR);
				setState(117);
				match(EXPR_ID);
				setState(118);
				match(IN);
				setState(119);
				match(EXPR_ID);
				setState(120);
				match(JINJA_STMT_CLOSE);
				setState(124);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,11,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(121);
						node();
						}
						} 
					}
					setState(126);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,11,_ctx);
				}
				setState(127);
				match(JINJA_STMT_OPEN);
				setState(128);
				match(ENDFOR);
				setState(129);
				match(JINJA_STMT_CLOSE);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(130);
				match(JINJA_STMT_OPEN);
				setState(131);
				match(IF);
				setState(132);
				expression();
				setState(133);
				match(JINJA_STMT_CLOSE);
				setState(137);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,12,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(134);
						node();
						}
						} 
					}
					setState(139);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,12,_ctx);
				}
				setState(149);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,14,_ctx) ) {
				case 1:
					{
					setState(140);
					match(JINJA_STMT_OPEN);
					setState(141);
					match(ELSE);
					setState(142);
					match(JINJA_STMT_CLOSE);
					setState(146);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,13,_ctx);
					while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
						if ( _alt==1 ) {
							{
							{
							setState(143);
							node();
							}
							} 
						}
						setState(148);
						_errHandler.sync(this);
						_alt = getInterpreter().adaptivePredict(_input,13,_ctx);
					}
					}
					break;
				}
				setState(151);
				match(JINJA_STMT_OPEN);
				setState(152);
				match(ENDIF);
				setState(153);
				match(JINJA_STMT_CLOSE);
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
	public static class CssBlockContext extends ParserRuleContext {
		public TerminalNode STYLE_CLOSE() { return getToken(HtmlJinjaCssParser.STYLE_CLOSE, 0); }
		public List<CssRuleContext> cssRule() {
			return getRuleContexts(CssRuleContext.class);
		}
		public CssRuleContext cssRule(int i) {
			return getRuleContext(CssRuleContext.class,i);
		}
		public CssBlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_cssBlock; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).enterCssBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).exitCssBlock(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HtmlJinjaCssParserVisitor ) return ((HtmlJinjaCssParserVisitor<? extends T>)visitor).visitCssBlock(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CssBlockContext cssBlock() throws RecognitionException {
		CssBlockContext _localctx = new CssBlockContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_cssBlock);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(160);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==CSS_IDENT) {
				{
				{
				setState(157);
				cssRule();
				}
				}
				setState(162);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(163);
			match(STYLE_CLOSE);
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
	public static class CssRuleContext extends ParserRuleContext {
		public TerminalNode CSS_IDENT() { return getToken(HtmlJinjaCssParser.CSS_IDENT, 0); }
		public TerminalNode LBRACE() { return getToken(HtmlJinjaCssParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(HtmlJinjaCssParser.RBRACE, 0); }
		public List<CssPropContext> cssProp() {
			return getRuleContexts(CssPropContext.class);
		}
		public CssPropContext cssProp(int i) {
			return getRuleContext(CssPropContext.class,i);
		}
		public CssRuleContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_cssRule; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).enterCssRule(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).exitCssRule(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HtmlJinjaCssParserVisitor ) return ((HtmlJinjaCssParserVisitor<? extends T>)visitor).visitCssRule(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CssRuleContext cssRule() throws RecognitionException {
		CssRuleContext _localctx = new CssRuleContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_cssRule);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(165);
			match(CSS_IDENT);
			setState(166);
			match(LBRACE);
			setState(170);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==CSS_IDENT) {
				{
				{
				setState(167);
				cssProp();
				}
				}
				setState(172);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(173);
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
	public static class CssPropContext extends ParserRuleContext {
		public TerminalNode CSS_IDENT() { return getToken(HtmlJinjaCssParser.CSS_IDENT, 0); }
		public TerminalNode COLON() { return getToken(HtmlJinjaCssParser.COLON, 0); }
		public CssValueContext cssValue() {
			return getRuleContext(CssValueContext.class,0);
		}
		public TerminalNode SEMI() { return getToken(HtmlJinjaCssParser.SEMI, 0); }
		public CssPropContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_cssProp; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).enterCssProp(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).exitCssProp(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HtmlJinjaCssParserVisitor ) return ((HtmlJinjaCssParserVisitor<? extends T>)visitor).visitCssProp(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CssPropContext cssProp() throws RecognitionException {
		CssPropContext _localctx = new CssPropContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_cssProp);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(175);
			match(CSS_IDENT);
			setState(176);
			match(COLON);
			setState(177);
			cssValue();
			setState(179);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==SEMI) {
				{
				setState(178);
				match(SEMI);
				}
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
	public static class CssValueContext extends ParserRuleContext {
		public List<TerminalNode> CSS_IDENT() { return getTokens(HtmlJinjaCssParser.CSS_IDENT); }
		public TerminalNode CSS_IDENT(int i) {
			return getToken(HtmlJinjaCssParser.CSS_IDENT, i);
		}
		public List<TerminalNode> CSS_NUMBER() { return getTokens(HtmlJinjaCssParser.CSS_NUMBER); }
		public TerminalNode CSS_NUMBER(int i) {
			return getToken(HtmlJinjaCssParser.CSS_NUMBER, i);
		}
		public List<TerminalNode> CSS_UNIT() { return getTokens(HtmlJinjaCssParser.CSS_UNIT); }
		public TerminalNode CSS_UNIT(int i) {
			return getToken(HtmlJinjaCssParser.CSS_UNIT, i);
		}
		public CssValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_cssValue; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).enterCssValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HtmlJinjaCssParserListener ) ((HtmlJinjaCssParserListener)listener).exitCssValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HtmlJinjaCssParserVisitor ) return ((HtmlJinjaCssParserVisitor<? extends T>)visitor).visitCssValue(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CssValueContext cssValue() throws RecognitionException {
		CssValueContext _localctx = new CssValueContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_cssValue);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(186); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					setState(186);
					_errHandler.sync(this);
					switch (_input.LA(1)) {
					case CSS_IDENT:
						{
						setState(181);
						match(CSS_IDENT);
						}
						break;
					case CSS_NUMBER:
						{
						setState(182);
						match(CSS_NUMBER);
						setState(184);
						_errHandler.sync(this);
						_la = _input.LA(1);
						if (_la==CSS_UNIT) {
							{
							setState(183);
							match(CSS_UNIT);
							}
						}

						}
						break;
					default:
						throw new NoViableAltException(this);
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(188); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,21,_ctx);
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

	public static final String _serializedATN =
		"\u0004\u0001!\u00bf\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0001\u0000\u0005\u0000\u001e\b\u0000\n\u0000"+
		"\f\u0000!\t\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0003\u0001+\b\u0001\u0001"+
		"\u0002\u0001\u0002\u0005\u0002/\b\u0002\n\u0002\f\u00022\t\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0003\u00027\b\u0002\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0005\u0003=\b\u0003\n\u0003\f\u0003@\t"+
		"\u0003\u0001\u0003\u0003\u0003C\b\u0003\u0001\u0003\u0001\u0003\u0001"+
		"\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0003\u0004K\b\u0004\u0001"+
		"\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0005"+
		"\u0005S\b\u0005\n\u0005\f\u0005V\t\u0005\u0001\u0005\u0003\u0005Y\b\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\b\u0001\b\u0001"+
		"\b\u0005\bh\b\b\n\b\f\bk\t\b\u0001\b\u0001\b\u0005\bo\b\b\n\b\f\br\t\b"+
		"\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0005\t{\b\t"+
		"\n\t\f\t~\t\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t"+
		"\u0001\t\u0005\t\u0088\b\t\n\t\f\t\u008b\t\t\u0001\t\u0001\t\u0001\t\u0001"+
		"\t\u0005\t\u0091\b\t\n\t\f\t\u0094\t\t\u0003\t\u0096\b\t\u0001\t\u0001"+
		"\t\u0001\t\u0001\t\u0003\t\u009c\b\t\u0001\n\u0005\n\u009f\b\n\n\n\f\n"+
		"\u00a2\t\n\u0001\n\u0001\n\u0001\u000b\u0001\u000b\u0001\u000b\u0005\u000b"+
		"\u00a9\b\u000b\n\u000b\f\u000b\u00ac\t\u000b\u0001\u000b\u0001\u000b\u0001"+
		"\f\u0001\f\u0001\f\u0001\f\u0003\f\u00b4\b\f\u0001\r\u0001\r\u0001\r\u0003"+
		"\r\u00b9\b\r\u0004\r\u00bb\b\r\u000b\r\f\r\u00bc\u0001\r\u0000\u0000\u000e"+
		"\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a"+
		"\u0000\u0000\u00c9\u0000\u001f\u0001\u0000\u0000\u0000\u0002*\u0001\u0000"+
		"\u0000\u0000\u00046\u0001\u0000\u0000\u0000\u00068\u0001\u0000\u0000\u0000"+
		"\bF\u0001\u0000\u0000\u0000\nN\u0001\u0000\u0000\u0000\f\\\u0001\u0000"+
		"\u0000\u0000\u000e`\u0001\u0000\u0000\u0000\u0010d\u0001\u0000\u0000\u0000"+
		"\u0012\u009b\u0001\u0000\u0000\u0000\u0014\u00a0\u0001\u0000\u0000\u0000"+
		"\u0016\u00a5\u0001\u0000\u0000\u0000\u0018\u00af\u0001\u0000\u0000\u0000"+
		"\u001a\u00ba\u0001\u0000\u0000\u0000\u001c\u001e\u0003\u0002\u0001\u0000"+
		"\u001d\u001c\u0001\u0000\u0000\u0000\u001e!\u0001\u0000\u0000\u0000\u001f"+
		"\u001d\u0001\u0000\u0000\u0000\u001f \u0001\u0000\u0000\u0000 \"\u0001"+
		"\u0000\u0000\u0000!\u001f\u0001\u0000\u0000\u0000\"#\u0005\u0000\u0000"+
		"\u0001#\u0001\u0001\u0000\u0000\u0000$+\u0003\u0004\u0002\u0000%+\u0003"+
		"\u000e\u0007\u0000&+\u0003\u0012\t\u0000\'+\u0005\u0005\u0000\u0000()"+
		"\u0005\u0001\u0000\u0000)+\u0003\u0014\n\u0000*$\u0001\u0000\u0000\u0000"+
		"*%\u0001\u0000\u0000\u0000*&\u0001\u0000\u0000\u0000*\'\u0001\u0000\u0000"+
		"\u0000*(\u0001\u0000\u0000\u0000+\u0003\u0001\u0000\u0000\u0000,0\u0003"+
		"\u0006\u0003\u0000-/\u0003\u0002\u0001\u0000.-\u0001\u0000\u0000\u0000"+
		"/2\u0001\u0000\u0000\u00000.\u0001\u0000\u0000\u000001\u0001\u0000\u0000"+
		"\u000013\u0001\u0000\u0000\u000020\u0001\u0000\u0000\u000034\u0003\b\u0004"+
		"\u000047\u0001\u0000\u0000\u000057\u0003\n\u0005\u00006,\u0001\u0000\u0000"+
		"\u000065\u0001\u0000\u0000\u00007\u0005\u0001\u0000\u0000\u000089\u0005"+
		"\u0004\u0000\u00009>\u0005\t\u0000\u0000:;\u0005\f\u0000\u0000;=\u0003"+
		"\f\u0006\u0000<:\u0001\u0000\u0000\u0000=@\u0001\u0000\u0000\u0000><\u0001"+
		"\u0000\u0000\u0000>?\u0001\u0000\u0000\u0000?B\u0001\u0000\u0000\u0000"+
		"@>\u0001\u0000\u0000\u0000AC\u0005\f\u0000\u0000BA\u0001\u0000\u0000\u0000"+
		"BC\u0001\u0000\u0000\u0000CD\u0001\u0000\u0000\u0000DE\u0005\u0006\u0000"+
		"\u0000E\u0007\u0001\u0000\u0000\u0000FG\u0005\u0004\u0000\u0000GH\u0005"+
		"\b\u0000\u0000HJ\u0005\t\u0000\u0000IK\u0005\f\u0000\u0000JI\u0001\u0000"+
		"\u0000\u0000JK\u0001\u0000\u0000\u0000KL\u0001\u0000\u0000\u0000LM\u0005"+
		"\u0006\u0000\u0000M\t\u0001\u0000\u0000\u0000NO\u0005\u0004\u0000\u0000"+
		"OT\u0005\t\u0000\u0000PQ\u0005\f\u0000\u0000QS\u0003\f\u0006\u0000RP\u0001"+
		"\u0000\u0000\u0000SV\u0001\u0000\u0000\u0000TR\u0001\u0000\u0000\u0000"+
		"TU\u0001\u0000\u0000\u0000UX\u0001\u0000\u0000\u0000VT\u0001\u0000\u0000"+
		"\u0000WY\u0005\f\u0000\u0000XW\u0001\u0000\u0000\u0000XY\u0001\u0000\u0000"+
		"\u0000YZ\u0001\u0000\u0000\u0000Z[\u0005\u0007\u0000\u0000[\u000b\u0001"+
		"\u0000\u0000\u0000\\]\u0005\t\u0000\u0000]^\u0005\n\u0000\u0000^_\u0005"+
		"\u000b\u0000\u0000_\r\u0001\u0000\u0000\u0000`a\u0005\u0002\u0000\u0000"+
		"ab\u0003\u0010\b\u0000bc\u0005\r\u0000\u0000c\u000f\u0001\u0000\u0000"+
		"\u0000di\u0005\u0017\u0000\u0000ef\u0005\u0016\u0000\u0000fh\u0005\u0017"+
		"\u0000\u0000ge\u0001\u0000\u0000\u0000hk\u0001\u0000\u0000\u0000ig\u0001"+
		"\u0000\u0000\u0000ij\u0001\u0000\u0000\u0000jp\u0001\u0000\u0000\u0000"+
		"ki\u0001\u0000\u0000\u0000lm\u0005\u0015\u0000\u0000mo\u0005\u0017\u0000"+
		"\u0000nl\u0001\u0000\u0000\u0000or\u0001\u0000\u0000\u0000pn\u0001\u0000"+
		"\u0000\u0000pq\u0001\u0000\u0000\u0000q\u0011\u0001\u0000\u0000\u0000"+
		"rp\u0001\u0000\u0000\u0000st\u0005\u0003\u0000\u0000tu\u0005\u000f\u0000"+
		"\u0000uv\u0005\u0017\u0000\u0000vw\u0005\u0010\u0000\u0000wx\u0005\u0017"+
		"\u0000\u0000x|\u0005\u000e\u0000\u0000y{\u0003\u0002\u0001\u0000zy\u0001"+
		"\u0000\u0000\u0000{~\u0001\u0000\u0000\u0000|z\u0001\u0000\u0000\u0000"+
		"|}\u0001\u0000\u0000\u0000}\u007f\u0001\u0000\u0000\u0000~|\u0001\u0000"+
		"\u0000\u0000\u007f\u0080\u0005\u0003\u0000\u0000\u0080\u0081\u0005\u0011"+
		"\u0000\u0000\u0081\u009c\u0005\u000e\u0000\u0000\u0082\u0083\u0005\u0003"+
		"\u0000\u0000\u0083\u0084\u0005\u0012\u0000\u0000\u0084\u0085\u0003\u0010"+
		"\b\u0000\u0085\u0089\u0005\u000e\u0000\u0000\u0086\u0088\u0003\u0002\u0001"+
		"\u0000\u0087\u0086\u0001\u0000\u0000\u0000\u0088\u008b\u0001\u0000\u0000"+
		"\u0000\u0089\u0087\u0001\u0000\u0000\u0000\u0089\u008a\u0001\u0000\u0000"+
		"\u0000\u008a\u0095\u0001\u0000\u0000\u0000\u008b\u0089\u0001\u0000\u0000"+
		"\u0000\u008c\u008d\u0005\u0003\u0000\u0000\u008d\u008e\u0005\u0013\u0000"+
		"\u0000\u008e\u0092\u0005\u000e\u0000\u0000\u008f\u0091\u0003\u0002\u0001"+
		"\u0000\u0090\u008f\u0001\u0000\u0000\u0000\u0091\u0094\u0001\u0000\u0000"+
		"\u0000\u0092\u0090\u0001\u0000\u0000\u0000\u0092\u0093\u0001\u0000\u0000"+
		"\u0000\u0093\u0096\u0001\u0000\u0000\u0000\u0094\u0092\u0001\u0000\u0000"+
		"\u0000\u0095\u008c\u0001\u0000\u0000\u0000\u0095\u0096\u0001\u0000\u0000"+
		"\u0000\u0096\u0097\u0001\u0000\u0000\u0000\u0097\u0098\u0005\u0003\u0000"+
		"\u0000\u0098\u0099\u0005\u0014\u0000\u0000\u0099\u009a\u0005\u000e\u0000"+
		"\u0000\u009a\u009c\u0001\u0000\u0000\u0000\u009bs\u0001\u0000\u0000\u0000"+
		"\u009b\u0082\u0001\u0000\u0000\u0000\u009c\u0013\u0001\u0000\u0000\u0000"+
		"\u009d\u009f\u0003\u0016\u000b\u0000\u009e\u009d\u0001\u0000\u0000\u0000"+
		"\u009f\u00a2\u0001\u0000\u0000\u0000\u00a0\u009e\u0001\u0000\u0000\u0000"+
		"\u00a0\u00a1\u0001\u0000\u0000\u0000\u00a1\u00a3\u0001\u0000\u0000\u0000"+
		"\u00a2\u00a0\u0001\u0000\u0000\u0000\u00a3\u00a4\u0005\u0019\u0000\u0000"+
		"\u00a4\u0015\u0001\u0000\u0000\u0000\u00a5\u00a6\u0005\u001f\u0000\u0000"+
		"\u00a6\u00aa\u0005\u001b\u0000\u0000\u00a7\u00a9\u0003\u0018\f\u0000\u00a8"+
		"\u00a7\u0001\u0000\u0000\u0000\u00a9\u00ac\u0001\u0000\u0000\u0000\u00aa"+
		"\u00a8\u0001\u0000\u0000\u0000\u00aa\u00ab\u0001\u0000\u0000\u0000\u00ab"+
		"\u00ad\u0001\u0000\u0000\u0000\u00ac\u00aa\u0001\u0000\u0000\u0000\u00ad"+
		"\u00ae\u0005\u001c\u0000\u0000\u00ae\u0017\u0001\u0000\u0000\u0000\u00af"+
		"\u00b0\u0005\u001f\u0000\u0000\u00b0\u00b1\u0005\u001d\u0000\u0000\u00b1"+
		"\u00b3\u0003\u001a\r\u0000\u00b2\u00b4\u0005\u001e\u0000\u0000\u00b3\u00b2"+
		"\u0001\u0000\u0000\u0000\u00b3\u00b4\u0001\u0000\u0000\u0000\u00b4\u0019"+
		"\u0001\u0000\u0000\u0000\u00b5\u00bb\u0005\u001f\u0000\u0000\u00b6\u00b8"+
		"\u0005 \u0000\u0000\u00b7\u00b9\u0005!\u0000\u0000\u00b8\u00b7\u0001\u0000"+
		"\u0000\u0000\u00b8\u00b9\u0001\u0000\u0000\u0000\u00b9\u00bb\u0001\u0000"+
		"\u0000\u0000\u00ba\u00b5\u0001\u0000\u0000\u0000\u00ba\u00b6\u0001\u0000"+
		"\u0000\u0000\u00bb\u00bc\u0001\u0000\u0000\u0000\u00bc\u00ba\u0001\u0000"+
		"\u0000\u0000\u00bc\u00bd\u0001\u0000\u0000\u0000\u00bd\u001b\u0001\u0000"+
		"\u0000\u0000\u0016\u001f*06>BJTXip|\u0089\u0092\u0095\u009b\u00a0\u00aa"+
		"\u00b3\u00b8\u00ba\u00bc";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}