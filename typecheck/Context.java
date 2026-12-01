/** State carried through the type check of one program. */
public class Context {
    public final SymbolTable table = new SymbolTable();

    /** Return type of the method being checked, or null outside any method. */
    DataType returnType;
}
