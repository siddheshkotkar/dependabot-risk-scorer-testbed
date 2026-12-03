package io.github.siddheshkotkar.testbed;

import com.google.common.base.Preconditions;
import com.google.common.base.Splitter;
import com.google.common.collect.ImmutableList;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.text.StringSubstitutor;
import org.apache.commons.text.WordUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * Business logic that deliberately touches Guava, Commons Lang3 and Commons Text APIs.
 */
@Service
public class NoteService {

    private static final Splitter TAG_SPLITTER = Splitter.on(',').trimResults().omitEmptyStrings();

    /** Guava: Preconditions + Splitter + ImmutableList. Commons Text: WordUtils. */
    public Note create(String title, String body, String commaSeparatedTags) {
        Preconditions.checkArgument(StringUtils.isNotBlank(title), "title must not be blank");
        List<String> tags = ImmutableList.copyOf(TAG_SPLITTER.split(StringUtils.defaultString(commaSeparatedTags)));
        return new Note(WordUtils.capitalizeFully(title.trim()), StringUtils.trimToEmpty(body), tags);
    }

    /**
     * Commons Lang3: {@code StringUtils.equals} and {@code StringUtils.containsIgnoreCase}
     * are deprecated in 3.18.0 (replaced by {@code Strings.CS} / {@code Strings.CI}).
     */
    public boolean matches(Note note, String query) {
        if (StringUtils.equals(note.title(), query)) {
            return true;
        }
        return StringUtils.containsIgnoreCase(note.body(), query)
                || note.tags().stream().anyMatch(tag -> StringUtils.equalsIgnoreCase(tag, query));
    }

    /**
     * Commons Text: StringSubstitutor with a plain Map only (the SAFE usage).
     * Commons Text 1.9 is affected by CVE-2022-42889 ("Text4Shell"), but only through the
     * default interpolator lookups, which this code does not use. Urgent to update, low actual risk.
     */
    public String render(Note note, String template) {
        Map<String, String> values = Map.of(
                "title", note.title(),
                "body", note.body(),
                "tags", String.join(", ", note.tags()));
        return new StringSubstitutor(values).replace(template);
    }
}
