/**
 * A type in the language: one of int, float, char, bool, string or void,
 * possibly an array. Whether a variable is final belongs to its symbol table
 * entry, not to its type.
 */
public final class DataType {
    public static final DataType INT = new DataType("int", false);
    public static final DataType FLOAT = new DataType("float", false);
    public static final DataType CHAR = new DataType("char", false);
    public static final DataType BOOL = new DataType("bool", false);
    public static final DataType STRING = new DataType("string", false);
    public static final DataType VOID = new DataType("void", false);

    private final String base;
    private final boolean array;

    private DataType(String base, boolean array) {
        this.base = base;
        this.array = array;
    }

    /** The scalar type named by a Type or Returntype keyword. */
    public static DataType of(String name) {
        switch (name) {
            case "int": return INT;
            case "float": return FLOAT;
            case "char": return CHAR;
            case "bool": return BOOL;
            case "void": return VOID;
            default: throw new IllegalArgumentException("unknown type " + name);
        }
    }

    public DataType arrayOf() {
        return new DataType(base, true);
    }

    /** The type of one element of this array type. */
    public DataType element() {
        return of(base);
    }

    public boolean isArray() {
        return array;
    }

    public boolean isNumeric() {
        return equals(INT) || equals(FLOAT);
    }

    /** int, float, char or bool, the types a cast may convert between. */
    public boolean isCastable() {
        return isNumeric() || equals(CHAR) || equals(BOOL);
    }

    /**
     * Whether a value of this type may be used where target is expected. The
     * implicit coercions are int -> bool, int -> float, and anything except
     * arrays and void -> string. Arrays only match the exact same array type.
     */
    public boolean coercibleTo(DataType target) {
        if (equals(target)) {
            return true;
        }
        if (array || target.array || equals(VOID)) {
            return false;
        }
        if (target.equals(STRING)) {
            return true;
        }
        return equals(INT) && (target.equals(FLOAT) || target.equals(BOOL));
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof DataType)) {
            return false;
        }
        DataType d = (DataType) o;
        return base.equals(d.base) && array == d.array;
    }

    @Override
    public int hashCode() {
        return base.hashCode() * 2 + (array ? 1 : 0);
    }

    @Override
    public String toString() {
        return base + (array ? "[]" : "");
    }
}
