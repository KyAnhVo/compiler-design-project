import java.util.Collections;
import java.util.List;

/** Root of the AST: Program -> class id { Memberdecls } */
public class Program extends Node {
    private final String id;
    private final List<Node> members;

    /** The class-level scope, kept after checking. */
    private List<SymbolTable.Entry> scope;

    public Program(String id, List<Node> members) {
        this.id = id;
        this.members = members;
    }

    public String toString(int t) {
        return tabs(t) + "class " + id + " " + braced(Collections.<Node>emptyList(), members, t);
    }

    /** Fields and methods are checked in order, so a method can only call itself and earlier methods. */
    public void check(Context ctx) throws TypeCheckException {
        ctx.table.openScope();
        checkAll(members, ctx);
        scope = ctx.table.closeScope();
    }
}
