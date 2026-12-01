import java.util.List;

public abstract class Stmt extends Node {
    /** The statement without the indentation of its first line. t still applies to any later lines. */
    abstract String inline(int t);

    public String toString(int t) {
        return tabs(t) + inline(t);
    }

    /** The body of an if/else/while headed at depth t: a block stays on the header line, anything else is indented below it. */
    static String body(Stmt s, int t) {
        return s instanceof Block ? " " + s.inline(t) : "\n" + s.toString(t + 1);
    }

    /** Whether every path through this statement ends in a return. */
    boolean alwaysReturns() {
        return false;
    }

    /** A statement list always returns if any of its statements does; anything after that is unreachable. */
    static boolean alwaysReturns(List<Stmt> stmts) {
        for (Stmt s : stmts) {
            if (s.alwaysReturns()) {
                return true;
            }
        }
        return false;
    }

    /** if, while and blocks use bool conditions; int is coerced. */
    static void checkCondition(String what, Expr cond, Context ctx, Object where) throws TypeCheckException {
        DataType c = cond.type(ctx);
        if (!c.coercibleTo(DataType.BOOL)) {
            throw new TypeCheckException(what + " condition must be bool, not " + c, where);
        }
    }
}
