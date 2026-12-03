package io.github.siddheshkotkar.testbed;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class NoteServiceTest {

    private final NoteService service = new NoteService();

    @Test
    void createsNoteWithCapitalisedTitleAndParsedTags() {
        Note note = service.create("  hello world ", " body ", "java, spring,, ");

        assertThat(note.title()).isEqualTo("Hello World");
        assertThat(note.body()).isEqualTo("body");
        assertThat(note.tags()).containsExactly("java", "spring");
    }

    @Test
    void rejectsBlankTitle() {
        assertThatThrownBy(() -> service.create(" ", "body", null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void matchesOnTitleBodyOrTag() {
        Note note = service.create("Release notes", "Upgrade Jackson soon", "deps");

        assertThat(service.matches(note, "Release Notes")).isTrue();
        assertThat(service.matches(note, "jackson")).isTrue();
        assertThat(service.matches(note, "DEPS")).isTrue();
        assertThat(service.matches(note, "guava")).isFalse();
    }

    @Test
    void rendersTemplateFromMapOnly() {
        Note note = service.create("title", "body", "a,b");

        assertThat(service.render(note, "${title}: ${body} [${tags}]")).isEqualTo("Title: body [a, b]");
    }
}
