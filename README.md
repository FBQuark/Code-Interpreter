# AWK Code Interpreter (Java)

## Description

This project is a Java-based AWK-style code interpreter. It takes AWK-like source text, converts it into tokens, parses those tokens into an abstract syntax tree (AST), and then interprets the tree to execute the program logic. In short, this repository is a small compiler/interpreter pipeline focused on AWK language behavior, including tokenizing symbols and keywords, parsing statements and expressions, and evaluating runtime operations.

The goal of this codebase is to provide a complete end-to-end interpreter flow that is easy to inspect and extend. If you are learning language tooling, this project is useful because each stage of execution (lexing, parsing, interpreting) is separated into dedicated classes.

## How the Codebase Works

At a high level, the project runs in three core phases:

1. **Lexing (`Lexer`)**  
   The lexer reads raw AWK source text character-by-character and produces a `LinkedList<Token>`. It recognizes:
   - keywords (`BEGIN`, `END`, `if`, `while`, `function`, etc.)
   - identifiers/words
   - numbers
   - string literals
   - pattern literals
   - single and double-character symbols/operators
   - separators/newline boundaries

2. **Parsing (`Parser`)**  
   The parser consumes the token list and builds AST nodes (`ProgramNode`, `BlockNode`, `IfNode`, `ForNode`, `OperationNode`, etc.). It converts flat tokens into structured program meaning:
   - function definitions
   - action blocks (`BEGIN`, `END`, and main body)
   - statements (loops, branches, assignments, returns, function calls)
   - expressions and operations

3. **Interpretation (`Interpreter`)**  
   The interpreter walks/evaluates AST nodes and executes program behavior. It manages:
   - global variables and local variable maps
   - function registration and invocation
   - expression evaluation (`GetIDT`)
   - line and field handling via `LineManager`

### Main Files and Responsibilities

- `Lexer/src/Lexer.java`: Tokenization logic from raw source input.
- `Lexer/src/Parser.java`: Token-to-AST parsing logic.
- `Lexer/src/Interpreter.java`: Runtime execution and expression evaluation.
- `Lexer/src/*Node.java`: AST node definitions for statements/expressions.
- `Lexer/src/Token.java` and `Lexer/src/TokenManager.java`: Token model and parser token stream handling.
- `tests/`: JUnit scaffold tests for lexer/parser/interpreter behavior.

## Setup and Run

Follow these steps to get the project set up and run AWK code through the interpreter.

### 1) Clone the repository

Clone this repository to your local machine so you have the full source code, project configuration, and test scaffolding available in one place.

```bash
git clone <your-repo-url>
cd Code-Interpreter
```

### 2) Open in your IDE

Open the project folder in your Java IDE (for example, Eclipse, IntelliJ IDEA, or VS Code with Java extensions). Make sure the IDE detects the Java source folders correctly (primarily `Lexer/src`).

### 3) Build the project to compile

Run a project build/compile action in your IDE so Java source files are compiled and type references are validated. This confirms your environment is configured properly and catches setup issues early.

### 4) Run the compiler/interpreter with a path to your AWK code file

Use the project entry point (such as `Awk.java`) and provide the path to an AWK source file as an input argument. This tells the interpreter what script to process.

Example idea (adjust to your IDE run configuration):

- Main class: `Awk`
- Program argument: absolute or relative path to your `.awk` script file

### 5) The compiler/interpreter executes your AWK code

Once launched with a valid AWK script path, the system lexes the input, parses it into AST structures, and then interprets that AST to execute the AWK logic. Any output behavior is driven by the implemented runtime nodes and built-in function handling.

## Notes

- This repository includes parser/lexer/interpreter test scaffolding in `tests/` using JUnit 4 style.
- Depending on your IDE and Java version, you may need to refresh/rebuild once after initial import.
- If a run fails, verify file paths, source root configuration, and that required classes are included in your build path.
