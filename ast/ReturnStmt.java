/** return ; | return Expr ; */
public class ReturnStmt extends Stmt {
    private final Expr value;

    /** value is null for a bare return. */
    public ReturnStmt(Expr value) {
        this.value = value;
    }

    String inline(int t) {
        return value == null ? "return;" : "return " + value + ";";
    }

    void check(Context ctx) throws TypeCheckException {
        DataType rt = ctx.returnType;
        if (value == null) {
            if (!rt.equals(DataType.VOID)) {
                throw new TypeCheckException("missing return value in " + rt + " method", this);
            }
            return;
        }
        DataType v = value.type(ctx);
        if (rt.equals(DataType.VOID)) {
            throw new TypeCheckException("void method cannot return a value", this);
        }
        if (!v.coercibleTo(rt)) {
            throw new TypeCheckException("cannot return " + v + " from " + rt + " method", this);
        }
    }

    boolean alwaysReturns() {
        return true;
    }
}
