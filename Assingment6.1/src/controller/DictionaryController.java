package controller;

import model.Dictionary;

public class DictionaryController {

    private Dictionary dictionary = new Dictionary();

    public DictionaryController() {
        dictionary.addWord("apple", "A type of fruit.");
        dictionary.addWord("java", "A programming language.");
        dictionary.addWord("dog", "A domestic animal.");
        dictionary.addWord("book", "A collection of written pages.");
        dictionary.addWord("computer", "An electronic device.");
    }

    public String search(String word) {

        if (word.trim().isEmpty()) {
            return "Please enter a word.";
        }

        String meaning = dictionary.searchWord(word.trim());

        if (meaning == null) {
            return "Word not found.";
        }

        return meaning;
    }
}