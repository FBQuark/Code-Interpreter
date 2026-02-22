import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import org.junit.Assert;
import org.junit.Ignore;
import org.junit.Test;

@Ignore("Scaffold test file for future expansion")
public class InterpreterLineManagerTest {

    @Test
    public void splitAndAssignReturnsTrueForAvailableInput() throws IOException {
        ProgramNode program = new ProgramNode();
        Path input = Files.createTempFile("awk-lines", ".txt");
        Files.write(input, List.of("a b c", "d e f"));
        Interpreter interpreter = new Interpreter(program, input);

        boolean result = interpreter.lM.SplitAndAssign();

        Assert.assertTrue(result);
    }

    @Test
    public void splitAndAssignReturnsFalseForNullInputReader() throws IOException {
        ProgramNode program = new ProgramNode();
        Path input = Files.createTempFile("awk-lines", ".txt");
        Files.write(input, List.of("single line"));
        Interpreter interpreter = new Interpreter(program, input);

        Interpreter.LineManager detached = interpreter.new LineManager(null);
        boolean result = detached.SplitAndAssign();

        Assert.assertFalse(result);
    }
}
