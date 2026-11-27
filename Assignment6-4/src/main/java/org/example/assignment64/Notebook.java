package org.example.assignment64;

import java.util.ArrayList;
import java.util.List;

public class Notebook {

    private final List<Note> notes = new ArrayList<>();

    public void addNote(Note note) {
        notes.add(note);
    }

    public List<Note> getNotes() {
        return notes;
    }

    public void deleteNote(Note note) {
        notes.remove(note);
    }
}