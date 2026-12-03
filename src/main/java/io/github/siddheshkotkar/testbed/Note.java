package io.github.siddheshkotkar.testbed;

import java.util.List;

/** A simple note with a title, a body and some tags. */
public record Note(String title, String body, List<String> tags) {
}
