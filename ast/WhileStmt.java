/** while ( Expr ) Stmt */
public class WhileStmt extends Stmt {
    private final Expr cond;
    private final Stmt body;

    public WhileStmt(Expr cond, Stmt body) {
        this.cond = cond;
        this.body = body;
    }

    String inline(int t) {
        return "while (" + cond + ")" + body(body, t);
    }

    @Override
    public String toString() {
        return "while (" + cond + ")";
    }

    /** A while never counts as returning: its body may run zero times. */
    void check(Context ctx) throws TypeCheckException {
        checkCondition("while", cond, ctx, this);
        body.check(ctx);
    }
}
