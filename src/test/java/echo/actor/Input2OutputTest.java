package echo.actor;


import actor.Writer;
import inout.ScriptReader;
import inout.ScriptWriter;
import list.List;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public  class Input2OutputTest {

	@ParameterizedTest
	@CsvSource({"'Hallo'",
							"'HalloHallo'"})
	public void test(String s) throws InterruptedException {
		ScriptReader scriptReader = new ScriptReader(s);
		ScriptWriter scriptWriter = new ScriptWriter();
        Writer writer = new Writer("writer", scriptReader, scriptWriter);

		writer.start();

		Thread.sleep(500);

		assertEquals(List.list(s), scriptWriter.toList());

    }
}
