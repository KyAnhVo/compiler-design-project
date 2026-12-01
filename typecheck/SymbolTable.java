import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 * A hash table of stacks. Each bucket is a stack of entries (linked through
 * belowInBucket), newest on top, so a lookup returns the declaration from the
 * innermost scope that has one.
 *
 * The pointer trick: every entry also links to the entry declared just before
 * it in the same scope (prevInScope), and scopes holds the newest entry of each
 * open scope. Closing a scope follows that chain and pops each entry off its
 * bucket, so it touches only the entries of that scope instead of every bucket.
 * An entry of the innermost scope is always on top of its bucket, because
 * everything pushed after it belongs to the same scope and is popped first.
 */
public class SymbolTable {
    public enum Kind { VARIABLE, METHOD }

    public static final class Entry {
        public final String name;
        public final Kind kind;
        /** The variable's type, or the method's return type. */
        public final DataType type;
        public final boolean isFinal;
        /** Parameter types, in order. Null for a variable. */
        public final List<DataType> params;

        private int depth;
        private int bucket;
        private Entry belowInBucket;
        private Entry prevInScope;

        private Entry(String name, Kind kind, DataType type, boolean isFinal, List<DataType> params) {
            this.name = name;
            this.kind = kind;
            this.type = type;
            this.isFinal = isFinal;
            this.params = params;
        }

        public static Entry variable(String name, DataType type, boolean isFinal) {
            return new Entry(name, Kind.VARIABLE, type, isFinal, null);
        }

        public static Entry method(String name, DataType returnType, List<DataType> params) {
            return new Entry(name, Kind.METHOD, returnType, false, params);
        }

        public boolean isMethod() {
            return kind == Kind.METHOD;
        }

        @Override
        public String toString() {
            if (isMethod()) {
                return type + " " + name + "(" + Node.commas(params) + ")";
            }
            return (isFinal ? "final " : "") + type + " " + name;
        }
    }

    /** A prime, so names spread evenly over the buckets. */
    private static final int SIZE = 211;

    private final Entry[] buckets = new Entry[SIZE];

    /** scopes.get(d) is the newest entry declared in open scope d, or null if it has none yet. */
    private final ArrayList<Entry> scopes = new ArrayList<>();

    private static int hash(String name) {
        return Math.floorMod(name.hashCode(), SIZE);
    }

    public void openScope() {
        scopes.add(null);
    }

    /** Closes the innermost scope and returns its entries in declaration order, so the caller can keep them. */
    public List<Entry> closeScope() {
        LinkedList<Entry> closed = new LinkedList<>();
        for (Entry e = scopes.remove(scopes.size() - 1); e != null; e = e.prevInScope) {
            buckets[e.bucket] = e.belowInBucket;
            closed.addFirst(e);
        }
        return closed;
    }

    /**
     * Adds e to the innermost scope. Returns false, adding nothing, if that
     * scope already declares the same name. Variables and methods share names.
     */
    public boolean declare(Entry e) {
        int depth = scopes.size() - 1;
        int h = hash(e.name);
        // Bucket entries are in non-increasing depth order, so the innermost scope's entries come first.
        for (Entry x = buckets[h]; x != null && x.depth == depth; x = x.belowInBucket) {
            if (x.name.equals(e.name)) {
                return false;
            }
        }
        e.depth = depth;
        e.bucket = h;
        e.belowInBucket = buckets[h];
        buckets[h] = e;
        e.prevInScope = scopes.get(depth);
        scopes.set(depth, e);
        return true;
    }

    /** The declaration of name in the innermost scope that has one, or null. */
    public Entry lookup(String name) {
        for (Entry e = buckets[hash(name)]; e != null; e = e.belowInBucket) {
            if (e.name.equals(name)) {
                return e;
            }
        }
        return null;
    }
}
