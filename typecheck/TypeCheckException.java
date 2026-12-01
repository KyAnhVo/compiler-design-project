/** The first semantic error found. Printed as "Error: <reason> : <offending code>". */
public class TypeCheckException extends Exception {
    public TypeCheckException(String reason, Object where) {
        super("Error: " + reason + " : " + where);
    }
}
