package org.example.assignment64;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.TextArea;
import javafx.scene.control.ListView;

public class NoteController {

    @FXML
    private TextField titleField;

    @FXML
    private TextArea contentArea;

    @FXML
    private ListView<Note> notesList;

    private final Notebook notebook = new Notebook();

    @FXML
    private void initialize() {
        notesList.getSelectionModel()
                .selectedItemProperty()
                .addListener((obs, oldNote, newNote) -> {
                    if (newNote != null) {
                        titleField.setText(newNote.getTitle());
                        contentArea.setText(newNote.getContent());
                    }
                });
    }

    @FXML
    private void addNote() {
        String title = titleField.getText();
        String content = contentArea.getText();

        if (title.isBlank() || content.isBlank()) {
            return;
        }

        Note note = new Note(title, content);
        notebook.addNote(note);
        refreshNotes();
        clearFields();
    }

    @FXML
    private void editNote() {
        Note selected = notesList.getSelectionModel()
                .getSelectedItem();

        if (selected != null
                && !titleField.getText().isBlank()
                && !contentArea.getText().isBlank()) {
            selected.setTitle(titleField.getText());
            selected.setContent(contentArea.getText());

            notesList.refresh();
            clearFields();
        }
    }

    @FXML
    private void deleteNote() {
        Note selected = notesList.getSelectionModel()
                .getSelectedItem();

        if (selected != null) {
            notebook.deleteNote(selected);
            refreshNotes();
            clearFields();
        }
    }

    private void refreshNotes() {
        notesList.getItems().setAll(notebook.getNotes());
    }

    private void clearFields() {
        notesList.getSelectionModel().clearSelection();
        titleField.clear();
        contentArea.clear();
    }
}