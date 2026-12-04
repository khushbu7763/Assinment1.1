package controller;

import model.Pet;

public class Controller {

    private Pet pet;
    private double targetX;
    private double targetY;
    private boolean moving = false;

    private static final double SPEED = 2.0;

    public Controller() {
        pet = new Pet(200, 200);
    }

    public void setTarget(double x, double y) {
        targetX = x;
        targetY = y;
        moving = true;
    }

    public void stopMoving() {
        moving = false;
    }

    public Pet getPet() {
        return pet;
    }

    public void updatePosition() {

        if (!moving) {
            return;
        }

        double dx = targetX - pet.getX();
        double dy = targetY - pet.getY();

        double distance = Math.sqrt(dx * dx + dy * dy);

        if (distance <= SPEED) {
            pet.setPosition(targetX, targetY);
            moving = false;
        } else {
            double newX = pet.getX() + SPEED * dx / distance;
            double newY = pet.getY() + SPEED * dy / distance;

            pet.setPosition(newX, newY);
        }
    }
}