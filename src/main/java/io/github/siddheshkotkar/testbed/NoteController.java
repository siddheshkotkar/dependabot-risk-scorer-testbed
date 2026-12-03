package io.github.siddheshkotkar.testbed;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@RestController
@RequestMapping("/notes")
public class NoteController {

    public record CreateNoteRequest(String title, String body, String tags) {
    }

    private final NoteService noteService;
    private final List<Note> notes = new CopyOnWriteArrayList<>();

    public NoteController(NoteService noteService) {
        this.noteService = noteService;
    }

    @PostMapping
    public Note create(@RequestBody CreateNoteRequest request) {
        Note note = noteService.create(request.title(), request.body(), request.tags());
        notes.add(note);
        return note;
    }

    @GetMapping
    public List<Note> search(@RequestParam(required = false) String q) {
        if (q == null) {
            return List.copyOf(notes);
        }
        return notes.stream().filter(n -> noteService.matches(n, q)).toList();
    }
}
