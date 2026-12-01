/** Name ++ ; | Name -- ; */
public class IncDecStmt extends Stmt {
    private final Name target;
    private final String op;

    public IncDecStmt(Name target, String op) {
        this.target = target;
        this.op = op;
    }

    String inline(int t) {
        return target + op + ";";
    }

    void check(Context ctx) throws TypeCheckException {
        SymbolTable.Entry var = target.variable(ctx);
        if (var.isFinal) {
            throw new TypeCheckException("cannot apply " + op + " to final variable " + var.name, this);
        }
        DataType t = target.type(ctx);
        if (!t.isNumeric()) {
            throw new TypeCheckException("cannot apply " + op + " to " + t, this);
        }
    }
}
