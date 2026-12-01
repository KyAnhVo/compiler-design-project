Compiler Project 3: Symbol Table and Type Checking
================

Parses a program in the course language, builds an AST, adds every declaration
to a symbol table, and type checks every operation.

Requirements
------------

- JDK 11 or newer (`java` and `javac` on the PATH)
- GNU make
- The JFlex and CUP jars are included, so nothing else needs to be installed.

Building
--------

    make

This generates the lexer (`tokens.jflex`) and parser (`grammar.cup`), then compiles
them together with `ast/`, `typecheck/` and the two drivers into `build/`.
`make run`, `make print` and `make test` build first if needed.

Running the tests
-----------------

    make test

- Type checks every file in `p3tests/*.as` and writes each result to
  `results/<name>-output.txt`. It also prints one line per test, e.g.

      p3tests/badString.as         Error: cannot apply - to string and string : ("test" - "other")
      p3tests/fullValidProgram.as  All good!

- Pretty-prints every Project 2 test in `tests/*.txt` into
  `results/<name>-output.txt`, to show the parser still works.

`fullValidProgram.as` should print `All good!`. Every other file in `p3tests/`
contains exactly one mistake and should print the error its name describes.

Running a single file
---------------------

    make run FILE=p3tests/fullValidProgram.as      # type check
    make print FILE=tests/Phase2_full.txt          # pretty-print the parsed program (Project 2)

The type checker can also be run directly after `make`:

    java -cp build:java-cup-11b.jar TypeCheckingTest <file>

Output format
-------------

Type checking stops at the first error, as in the reference project. It prints exactly one line:

- `All good!` if the program is well typed, or
- `Error: <reason> : <offending code>`, where the offending code is the
  expression, statement, declaration, `if`/`while` header or method signature
  that broke the rule.

A syntax error is reported by the parser (CUP) instead, and nothing is type checked.

Other targets
-------------

- `make submit` runs `clean` and `test`, then packs the sources, tests and results into
  `project03-kxv220016-ky-anh-vo.tar.xz`.
- `make clean` removes `build/` and `results/`.

Project layout
--------------

| Path | Contents |
|---|---|
| `tokens.jflex` | Lexer |
| `grammar.cup` | Parser (Project 2, Phase 2 grammar); actions build the AST |
| `ast/` | One class per grammar construct. Each can print itself (`toString`) and check itself (`check` for declarations and statements, `type` for expressions) |
| `typecheck/SymbolTable.java` | Symbol table: a hash table of stacks. Each entry also links to the previous entry of its scope, so closing a scope pops only that scope's entries |
| `typecheck/DataType.java` | Types and the implicit coercions (int to float, int to bool, anything except arrays and void to string) |
| `typecheck/Context.java` | Symbol table plus the return type of the method being checked |
| `typecheck/TypeCheckException.java` | The error that is printed |
| `TypeCheckingTest.java` | Driver: parse, then type check |
| `ScannerTest.java` | Driver: parse, then pretty-print |
| `p3tests/` | Project 3 tests |
| `tests/` | Project 2 tests |

Rules where the spec was open
-----------------------------

- A non-void method must return a value on every path. An `if` without `else`
  or a `while` does not count as returning.
- A method can call itself and methods declared above it, not ones declared below.
- Casts may convert between int, float, char and bool in any direction.
- `< > <= >= == <>` accept only int and float.
- Variables and methods share one namespace. A method's parameters share a
  scope with its top-level local variables.
- `char` does not convert to int or float.
- Array indexes must be int. Whole-array assignment and array arguments need
  exactly the same array type.
- Both branches of `( c ? a : b )` must have exactly the same type.
