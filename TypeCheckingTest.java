import java.io.*;

/**
 * Driver for Project 3: parses the file named by the first argument (or
 * standard input) and type checks it. Prints "All good!" if the program is
 * well typed, otherwise the first error found.
 */
public class TypeCheckingTest {

    public static void main(String[] args) throws IOException {
        Reader reader;
        if (args.length == 1) {
            reader = new FileReader(args[0]);
        } else {
            reader = new InputStreamReader(System.in);
        }
        Program program;
        try {
            program = (Program) new parser(new Lexer(reader)).parse().value;
        } catch (Exception e) {
            e.printStackTrace();
            return;
        }
        try {
            program.check(new Context());
            System.out.println("All good!");
        } catch (TypeCheckException e) {
            System.out.println(e.getMessage());
        }
    }
}
