package org.example.testingassignment;

public class Pen {

    public enum Color {
        RED("red"), GREEN("green"), BLUE("blue");

        private final String color;

        Color(String color) {
            this.color = color;
        }

        @Override
        public String toString() {
            return color;
        }
    }

    private Color color;
    private boolean capped;

    public Pen() {
        color = Color.RED;
        capped = true;
    }

    public Pen(Color color) {
        this.color = color;
        capped = true;
    }

    public void capOff() {
        capped = false;
    }

    public void capOn() {
        capped = true;
    }

    public void changeColor(Color color) {
        this.color = color;
    }

    public String draw() {
        if (capped) {
            return "";
        }
        return "Drawing " + color;
    }
}