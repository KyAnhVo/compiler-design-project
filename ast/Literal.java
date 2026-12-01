/** intlit | charlit | strlit | floatlit | true | false, kept as the source lexeme. */
public class Literal extends Expr {
    private final String lexeme;
    private final DataType type;

    public Literal(String lexeme, DataType type) {
        this.lexeme = lexeme;
        this.type = type;
    }

    public String toString() {
        return lexeme;
    }

    DataType type(Context ctx) {
        return type;
    }
}
