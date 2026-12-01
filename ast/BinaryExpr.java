/** Expr Binaryop Expr */
public class BinaryExpr extends Expr {
    private final Expr left;
    private final String op;
    private final Expr right;

    public BinaryExpr(Expr left, String op, Expr right) {
        this.left = left;
        this.op = op;
        this.right = right;
    }

    public String toString() {
        return "(" + left + " " + op + " " + right + ")";
    }

    DataType type(Context ctx) throws TypeCheckException {
        DataType l = left.type(ctx);
        DataType r = right.type(ctx);
        DataType result = result(l, r);
        if (result == null) {
            throw new TypeCheckException("cannot apply " + op + " to " + l + " and " + r, this);
        }
        return result;
    }

    /** The result type of op on l and r, or null if op does not accept them. */
    private DataType result(DataType l, DataType r) {
        switch (op) {
            case "+":
                // With a string on either side, + concatenates and the other side is coerced to string.
                if (l.equals(DataType.STRING) || r.equals(DataType.STRING)) {
                    return l.coercibleTo(DataType.STRING) && r.coercibleTo(DataType.STRING) ? DataType.STRING : null;
                }
                return arithmetic(l, r);
            case "-":
            case "*":
            case "/":
                return arithmetic(l, r);
            case "<":
            case ">":
            case "<=":
            case ">=":
            case "==":
            case "<>":
                return l.isNumeric() && r.isNumeric() ? DataType.BOOL : null;
            case "||":
            case "&&":
                return l.coercibleTo(DataType.BOOL) && r.coercibleTo(DataType.BOOL) ? DataType.BOOL : null;
            default:
                throw new IllegalStateException("unknown operator " + op);
        }
    }

    /** int op int is int; float on either side makes it float. */
    private static DataType arithmetic(DataType l, DataType r) {
        if (!l.isNumeric() || !r.isNumeric()) {
            return null;
        }
        return l.equals(DataType.FLOAT) || r.equals(DataType.FLOAT) ? DataType.FLOAT : DataType.INT;
    }
}
