public class Tokenizer {
    private final String s;
    private final OperationRegistry registry;
    private int i = 0;

    public Tokenizer(String s, OperationRegistry registry) {
        this.s = s;
        this.registry = registry;
    }

    private boolean eof() { return i >= s.length(); }
    private char ch() { return s.charAt(i); }
    private void skipWs() {
        while (!eof() && Character.isWhitespace(ch())) i++;
    }

    public Token next() {
        skipWs();
        if (eof()) return Token.eof();
        char c = ch();

        // números
        if (Character.isDigit(c) || (c == '.' && i + 1 < s.length() && Character.isDigit(s.charAt(i+1)))) {
            int start = i;
            i++;
            while (!eof() && (Character.isDigit(ch()) || ch() == '.')) i++;
            double val = Double.parseDouble(s.substring(start, i));
            return Token.number(val);
        }

        // identificadores (funções: sqrt)
        if (Character.isLetter(c)) {
            int start = i;
            i++;
            while (!eof() && (Character.isLetterOrDigit(ch()) || ch() == '_')) i++;
            String ident = s.substring(start, i);
            return Token.ident(ident);
        }

        // parênteses
        if (c == '(') { i++; return Token.lp(); }
        if (c == ')') { i++; return Token.rp(); }

        // operadores de 1 char
        if ("+-*/^%!".indexOf(c) >= 0) {
            i++;
            return Token.op(Character.toString(c));
        }

        throw new IllegalArgumentException("Caractere inválido: '" + c + "'");
    }
}
