package io.github.siddheshkotkar.testbed;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.common.io.Files;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.util.List;

/**
 * Writes notes to a temporary JSON file.
 * <p>
 * Guava: {@code Files.createTempDir()} is deprecated since Guava 32.0 and is linked to a
 * security advisory about temp-directory permissions (CVE-2020-8908). The JDK replacement is
 * {@code java.nio.file.Files.createTempDirectory}. Kept on purpose for the usage scanner.
 */
@Service
public class ExportService {

    private final ObjectMapper objectMapper;

    public ExportService(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @SuppressWarnings("deprecation")
    public File export(List<Note> notes) throws IOException {
        File dir = Files.createTempDir();
        File out = new File(dir, "notes.json");
        objectMapper.writeValue(out, notes);
        return out;
    }
}
