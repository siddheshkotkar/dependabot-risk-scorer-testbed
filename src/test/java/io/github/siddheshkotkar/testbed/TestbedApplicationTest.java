package io.github.siddheshkotkar.testbed;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.File;
import java.nio.file.Files;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/** Starts the full Spring context, so a breaking upgrade that kills startup fails CI. */
@SpringBootTest
class TestbedApplicationTest {

    @Autowired
    private NoteService noteService;

    @Autowired
    private ExportService exportService;

    @Test
    void contextLoadsAndExportsJson() throws Exception {
        File out = exportService.export(List.of(noteService.create("a note", "text", "x")));

        assertThat(Files.readString(out.toPath())).contains("\"title\":\"A Note\"");
    }
}
