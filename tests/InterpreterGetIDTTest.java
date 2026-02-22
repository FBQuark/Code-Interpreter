import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Optional;

import org.junit.Assert;
import org.junit.Ignore;
import org.junit.Test;

@Ignore("Scaffold test file for future expansion")
public class InterpreterGetIDTTest {

    @Test
    public void evaluatesConstantNode() throws IOException {
        ProgramNode program = new ProgramNode();
        Path input = Files.createTempFile("awk-input", ".txt");
        Files.writeString(input, "one two three");
        Interpreter interpreter = new Interpreter(program, input);

        InterpreterDataType value = interpreter.GetIDT(new ConstantNode("123"), new HashMap<String, InterpreterDataType>());

        Assert.assertNotNull(value);
        Assert.assertEquals("123", value.toString());
    }

    @Test
    public void evaluatesAdditionOperationNode() throws IOException {
        ProgramNode program = new ProgramNode();
        Path input = Files.createTempFile("awk-input", ".txt");
        Files.writeString(input, "x y z");
        Interpreter interpreter = new Interpreter(program, input);

        OperationNode addNode = new OperationNode(
                new ConstantNode("2"),
                Optional.of(new ConstantNode("3")),
                OperationNode.Operations.ADD);

        InterpreterDataType value = interpreter.GetIDT(addNode, new HashMap<String, InterpreterDataType>());

        Assert.assertNotNull(value);
        Assert.assertEquals("5.0", value.toString());
    }
}
