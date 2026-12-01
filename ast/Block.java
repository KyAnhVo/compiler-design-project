import java.util.List;

/** { Fielddecls Stmts } Optionalsemi */
public class Block extends Stmt {
    private final List<FieldDecl> fields;
    private final List<Stmt> stmts;
    private final boolean semi;

    /** The block's scope, kept after checking. */
    private List<SymbolTable.Entry> scope;

    public Block(List<FieldDecl> fields, List<Stmt> stmts, boolean semi) {
        this.fields = fields;
        this.stmts = stmts;
        this.semi = semi;
    }

    String inline(int t) {
        return braced(fields, stmts, t) + (semi ? ";" : "");
    }

    void check(Context ctx) throws TypeCheckException {
        ctx.table.openScope();
        checkAll(fields, ctx);
        checkAll(stmts, ctx);
        scope = ctx.table.closeScope();
    }

    boolean alwaysReturns() {
        return alwaysReturns(stmts);
    }
}
