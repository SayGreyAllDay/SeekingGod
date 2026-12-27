package com.atlasqueue;

public class BaritoneBridge {
    private boolean active = false;
    private String currentDestination = null;

    public void executeCommand(String command) {
        System.out.println("[AtlasQueue/Baritone] Dispatching: " + command);
        if (command.startsWith("#goto")) {
            this.active = true;
            this.currentDestination = command.substring(5).trim();
        } else if (command.startsWith("#stop") || command.startsWith("#cancel")) {
            this.active = false;
            this.currentDestination = null;
        }
    }

    public boolean isActive() {
        return active;
    }

    public String getCurrentDestination() {
        return currentDestination;
    }
}
