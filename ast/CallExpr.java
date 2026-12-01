import java.util.List;

/** id ( ) | id ( Args ) */
public class CallExpr extends Expr {
    private final String id;
    private final List<Expr> args;

    public CallExpr(String id, List<Expr> args) {
        this.id = id;
        this.args = args;
    }

    public String toString() {
        return id + "(" + Node.commas(args) + ")";
    }

    /** The method's return type, after checking the arguments against its parameters. */
    DataType type(Context ctx) throws TypeCheckException {
        SymbolTable.Entry m = ctx.table.lookup(id);
        if (m == null) {
            throw new TypeCheckException("undeclared method " + id, this);
        }
        if (!m.isMethod()) {
            throw new TypeCheckException(id + " is a variable, not a method", this);
        }
        if (args.size() != m.params.size()) {
            throw new TypeCheckException(id + " takes " + m.params.size() + " argument(s), not " + args.size(), this);
        }
        for (int i = 0; i < args.size(); i++) {
            DataType a = args.get(i).type(ctx);
            DataType p = m.params.get(i);
            if (!a.coercibleTo(p)) {
                throw new TypeCheckException("argument " + (i + 1) + " of " + id + " must be " + p + ", not " + a, this);
            }
        }
        return m.type;
    }
}
