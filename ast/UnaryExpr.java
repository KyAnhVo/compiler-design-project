/** ~ Expr | - Expr | + Expr */
public class UnaryExpr extends Expr {
    private final String op;
    private final Expr operand;

    public UnaryExpr(String op, Expr operand) {
        this.op = op;
        this.operand = operand;
    }

    public String toString() {
        return "(" + op + operand + ")";
    }

    /** ~ takes a bool (or int) and gives a bool; + and - keep the int or float type. */
    DataType type(Context ctx) throws TypeCheckException {
        DataType t = operand.type(ctx);
        if (op.equals("~")) {
            if (t.coercibleTo(DataType.BOOL)) {
                return DataType.BOOL;
            }
        } else if (t.isNumeric()) {
            return t;
        }
        throw new TypeCheckException("cannot apply " + op + " to " + t, this);
    }
}
