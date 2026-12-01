/** Name = Expr ; */
public class AssignStmt extends Stmt {
    private final Name target;
    private final Expr value;

    public AssignStmt(Name target, Expr value) {
        this.target = target;
        this.value = value;
    }

    String inline(int t) {
        return target + " = " + value + ";";
    }

    void check(Context ctx) throws TypeCheckException {
        SymbolTable.Entry var = target.variable(ctx);
        if (var.isFinal) {
            throw new TypeCheckException("cannot assign to final variable " + var.name, this);
        }
        DataType t = target.type(ctx);
        DataType v = value.type(ctx);
        if (!v.coercibleTo(t)) {
            throw new TypeCheckException("cannot assign " + v + " to " + t, this);
        }
    }
}
