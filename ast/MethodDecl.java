import java.util.ArrayList;
import java.util.List;

/** Methoddecl -> Returntype id ( Argdecls ) { Fielddecls Stmts } Optionalsemi */
public class MethodDecl extends Node {
    private final String returnType;
    private final String id;
    private final List<ArgDecl> args;
    private final List<FieldDecl> fields;
    private final List<Stmt> stmts;
    private final boolean semi;

    /** The method's scope (parameters and top-level locals), kept after checking. */
    private List<SymbolTable.Entry> scope;

    public MethodDecl(String returnType, String id, List<ArgDecl> args,
                      List<FieldDecl> fields, List<Stmt> stmts, boolean semi) {
        this.returnType = returnType;
        this.id = id;
        this.args = args;
        this.fields = fields;
        this.stmts = stmts;
        this.semi = semi;
    }

    public String toString(int t) {
        return tabs(t) + header() + braced(fields, stmts, t) + (semi ? ";" : "");
    }

    /** Errors quote only the signature, not the whole body. */
    @Override
    public String toString() {
        return header();
    }

    private String header() {
        return returnType + " " + id + "(" + commas(args) + ")";
    }

    /**
     * The method is declared before its body is checked, so it can call itself.
     * Parameters and the body's top-level locals share one scope.
     */
    void check(Context ctx) throws TypeCheckException {
        DataType rt = DataType.of(returnType);
        List<DataType> params = new ArrayList<>();
        for (ArgDecl a : args) {
            params.add(a.dataType());
        }
        if (!ctx.table.declare(SymbolTable.Entry.method(id, rt, params))) {
            throw new TypeCheckException(id + " is already declared in this scope", this);
        }

        ctx.table.openScope();
        for (ArgDecl a : args) {
            if (!ctx.table.declare(SymbolTable.Entry.variable(a.id(), a.dataType(), false))) {
                throw new TypeCheckException("parameter " + a.id() + " is declared twice", this);
            }
        }
        ctx.returnType = rt;
        checkAll(fields, ctx);
        checkAll(stmts, ctx);
        ctx.returnType = null;
        scope = ctx.table.closeScope();

        if (!rt.equals(DataType.VOID) && !Stmt.alwaysReturns(stmts)) {
            throw new TypeCheckException("method " + id + " does not return a value on every path", this);
        }
    }
}
