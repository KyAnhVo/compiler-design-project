/** Name -> id | id [ Expr ] */
public class Name extends Expr {
    private final String id;
    private final Expr index;

    /** index is null for a plain id. */
    public Name(String id, Expr index) {
        this.id = id;
        this.index = index;
    }

    public String toString() {
        return index == null ? id : id + "[" + index + "]";
    }

    /** The variable this name refers to. */
    SymbolTable.Entry variable(Context ctx) throws TypeCheckException {
        SymbolTable.Entry e = ctx.table.lookup(id);
        if (e == null) {
            throw new TypeCheckException("undeclared variable " + id, this);
        }
        if (e.isMethod()) {
            throw new TypeCheckException(id + " is a method, not a variable", this);
        }
        return e;
    }

    /** The variable's type, or its element type when indexed. */
    DataType type(Context ctx) throws TypeCheckException {
        DataType t = variable(ctx).type;
        if (index == null) {
            return t;
        }
        if (!t.isArray()) {
            throw new TypeCheckException(id + " is not an array", this);
        }
        DataType i = index.type(ctx);
        if (!i.equals(DataType.INT)) {
            throw new TypeCheckException("array index must be int, not " + i, this);
        }
        return t.element();
    }
}
