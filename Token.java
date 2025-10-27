public class Token {
    public final TokenType type;
    public final String text;
    public final Double number;

    public Token(TokenType type, String text, Double number) {
        this.type = type;
        this.text = text;
        this.number = number;
    }

    public static Token number(double v) { return new Token(TokenType.NUMBER, Double.toString(v), v); }
    public static Token ident(String s) { return new Token(TokenType.IDENT, s, null); }
    public static Token op(String s) { return new Token(TokenType.OP, s, null); }
    public static Token lp() { return new Token(TokenType.LPAREN, "(", null); }
    public static Token rp() { return new Token(TokenType.RPAREN, ")", null); }
    public static Token eof() { return new Token(TokenType.EOF, "", null); }
}
