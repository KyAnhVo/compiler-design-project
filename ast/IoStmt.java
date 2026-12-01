import java.util.List;

/** read ( Readlist ) ; | print ( Printlist ) ; | printline ( Printlinelist ) ; */
public class IoStmt extends Stmt {
    private final String keyword;
    private final List<? extends Expr> items;

    public IoStmt(String keyword, List<? extends Expr> items) {
        this.keyword = keyword;
        this.items = items;
    }

    String inline(int t) {
        return keyword + "(" + commas(items) + ");";
    }

    void check(Context ctx) throws TypeCheckException {
        for (Expr item : items) {
            if (keyword.equals("read")) {
                // The grammar only lets a Name into a Readlist, so this cannot be a call.
                Name n = (Name) item;
                SymbolTable.Entry var = n.variable(ctx);
                if (var.isFinal) {
                    throw new TypeCheckException("cannot read into final variable " + var.name, this);
                }
                if (n.type(ctx).isArray()) {
                    throw new TypeCheckException("cannot read into array " + var.name, this);
                }
            } else {
                DataType t = item.type(ctx);
                if (t.isArray()) {
                    throw new TypeCheckException("cannot print an array", this);
                }
                if (t.equals(DataType.VOID)) {
                    throw new TypeCheckException("cannot print a void value", this);
                }
            }
        }
    }
}
