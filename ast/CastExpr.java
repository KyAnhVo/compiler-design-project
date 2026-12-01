/** ( Type ) Expr */
public class CastExpr extends Expr {
    private final String type;
    private final Expr operand;

    public CastExpr(String type, Expr operand) {
        this.type = type;
        this.operand = operand;
    }

    public String toString() {
        return "((" + type + ") " + operand + ")";
    }

    /** Any of int, float, char and bool can be cast to any other. Arrays, strings and void cannot. */
    DataType type(Context ctx) throws TypeCheckException {
        DataType t = operand.type(ctx);
        if (!t.isCastable()) {
            throw new TypeCheckException("cannot cast " + t + " to " + type, this);
        }
        return DataType.of(type);
    }
}
