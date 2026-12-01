/** id ( ) ; | id ( Args ) ; */
public class CallStmt extends Stmt {
    private final CallExpr call;

    public CallStmt(CallExpr call) {
        this.call = call;
    }

    String inline(int t) {
        return call + ";";
    }

    /** The return value is ignored, so a void method is fine here. */
    void check(Context ctx) throws TypeCheckException {
        call.type(ctx);
    }
}
