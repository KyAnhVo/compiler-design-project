/** ( Expr ? Expr : Expr ) */
public class TernaryExpr extends Expr {
    private final Expr cond;
    private final Expr ifTrue;
    private final Expr ifFalse;

    public TernaryExpr(Expr cond, Expr ifTrue, Expr ifFalse) {
        this.cond = cond;
        this.ifTrue = ifTrue;
        this.ifFalse = ifFalse;
    }

    public String toString() {
        return "(" + cond + " ? " + ifTrue + " : " + ifFalse + ")";
    }

    /** The condition must be bool (or int); both branches must have exactly the same type. */
    DataType type(Context ctx) throws TypeCheckException {
        DataType c = cond.type(ctx);
        if (!c.coercibleTo(DataType.BOOL)) {
            throw new TypeCheckException("ternary condition must be bool, not " + c, this);
        }
        DataType a = ifTrue.type(ctx);
        DataType b = ifFalse.type(ctx);
        if (!a.equals(b)) {
            throw new TypeCheckException("ternary branches have different types " + a + " and " + b, this);
        }
        return a;
    }
}
