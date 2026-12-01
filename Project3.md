CS 4386.001, Compiler Design, Fall 2026
Project Assignment #3
Due: 11:59pm, November 22, 2026
Submission: *.tar.xz (or *.zip) via elearning
Maximum points: 100
The submitted file should be named by the assignment, your net id, and your first-last name, e.g.,
project03-xxx123456-jon-bell.zip
I Introduction
For project 3, we will be adding our declarations to a symbol table, and type checking in our
operations.
II Example
Project 3 is built on top of the solution of Project 2. Project 2 sample solution will be provided,
but you are expected to work from your own solution.
The example project is here:
https://github.com/pattersonzUTD/UTDLang--/releases/tag/Part3_Release
The project 3 tutorial will help you get a good understanding of this project assignment.
III Symbol Table
The symbol table can be implemented in a few ways. While the faster way would be to create a
hash table, a simple list will be fine for our language. Every variable and method defined needs
to appear in the symbol tables and should be taken from the most relevant scope.
Variables:
l Each variable should be stored with its name and type (type includes not only float, int,
char, etc. but also if it is an array and if it is final)
l If a variable is redeclared, an error must be thrown
l Different variables with the same name can exist in different scopes
 Consider:
int x;
int main()
{
int x;
}
char foo()
{
int x;
}
\\this is valid code
l Variables can be accessed from a parent’s scope
 Consider:
int x;
int main()
{
x++;
}
\\this is valid code
l New scopes are defined by entering a method, and entering a compound statement
“{...}”
Methods:
l Each method should store its return type, its name, and a name and type for each of its
parameters if it has any.
l If a method is being redeclared, an error should be thrown.
l It isn’t necessary to identify all methods before parsing, methods may only call
previously defined methods, not the ones that may be defined later.
l Functions need to be called recursively
int main()
{
foo();
}
void foo()
{
}
\\This does not need to be considered.
Other Notes:
l Keeping scopes around and pairing them with relevant method definitions or compound
statements may be useful for the final part of this project.
l Make sure parent scopes can be accessed.
l When comparing Strings in Java, do not use the == operator, use the “equals” method.
 String str; str.equals(“x”)
IV Type Checking
Type checking revolves around three major concepts
1. Operations may only occur on permitted types.
2. Defined coercion must be automatically applied.
3. If a type can’t be automatically coerced to a necessary type, an error will output.
Implicit Coercion
l int
 int -> bool (0 -> false, !0 -> true)
 int -> float
l String
 All types can be coerced to string except for arrays
Operators
l = (assignment)
 Left hand side type MUST equal Right hand side type (requires expr eval)
(coercion is allowed)
l X() (function)
 The type of the function when used in an expression is its return type
 Number of arguments used in call must match number used in definition
■ Each argument in call must have type corresponding to the type in the
method definition (coercion is allowed)
l if()
 Condition must be a bool(or coercible to bool)
l while()
 Condition must be a bool(or coercible to bool)
l ++
 Variable must be int or float (can’t be final)
l --
 Variable must be int or float (can’t be final)
l X[Y] (array access)
 Y must be an int
l +
 May be used on int or float, produces int or float respectively
l -
 May be used on int or float, produces int or float respectively
l ~
 Used on bool (or coercible to bool), produces bool
l + - * /
 Int X int
■ Produces int
 Int X float (float X int)
■ Produces float
 Float X float
■ Produces float
l “String lit” + “String lit”
 + can concatenate 2 strings
l < > <= >= == <>
 Compare a combination of int, float
 Produces a bool
l || &&
 Compare two bools (or coercible to bool)
 Produces bool
l X ? Y : Z
 X must be a bool or coercible to bool
 Type of Y must equal type of Z
l Read
 Does not work on final
 Does not work on an array(non-dereferenced)
 Does not work on a function
l Print
 Does not work on an array(non-dereferenced)
 Does not work on any void type
Others
l Attempting to assign a value to a final variable is an error
l A function call as a statement ignores the return value
l Functions of type void can not return a type other than void
l Functions other than void must return a type equal(or coercible) to the specified return
type
l All variables return the type of their specified type unless they are dereferenced (such as
a[0])
l intlit, charlit, strlit, floatlit, true, false are of type int, char, string, float, bool and
bool respectively
V Submission
Test files have been given in the assignment. Run each of the test files, upload your source
code along with a working Makefile, and the results of the test files. Refer to the example input
and output to see the format your program output is expected to follow.
