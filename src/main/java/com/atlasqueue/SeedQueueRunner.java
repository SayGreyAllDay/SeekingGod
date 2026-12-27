package com.atlasqueue;

import java.util.ArrayList;
import java.util.List;

public class SeedQueueRunner {
    public static class QueueEntry {
        public final int order;
        public final String label;
        public final String structureType;
        public final int x, y, z;
        public final int netherX, netherZ;
        public final double evPerHour;

        public QueueEntry(int order, String label, String structureType, int x, int y, int z, int netherX, int netherZ, double evPerHour) {
            this.order = order;
            this.label = label;
            this.structureType = structureType;
            this.x = x;
            this.y = y;
            this.z = z;
            this.netherX = netherX;
            this.netherZ = netherZ;
            this.evPerHour = evPerHour;
        }
    }

    private final List<QueueEntry> queue = new ArrayList<>();
    private int currentIndex = 0;
    private boolean running = false;

    public void addTarget(QueueEntry entry) {
        queue.add(entry);
    }

    public void start(BaritoneBridge bridge) {
        this.running = true;
        dispatchCurrent(bridge);
    }

    public void advance(BaritoneBridge bridge) {
        if (currentIndex + 1 < queue.size()) {
            currentIndex++;
            dispatchCurrent(bridge);
        } else {
            running = false;
            System.out.println("[AtlasQueue] Queue complete! All targets visited.");
        }
    }

    private void dispatchCurrent(BaritoneBridge bridge) {
        if (currentIndex < queue.size() && bridge != null) {
            QueueEntry target = queue.get(currentIndex);
            System.out.printf("[AtlasQueue] Routing to target #%d: %s at (%d, %d, %d)%n",
                    target.order, target.label, target.x, target.y, target.z);
            bridge.executeCommand(String.format("#goto %d 120 %d", target.netherX, target.netherZ));
        }
    }

    public int getQueueSize() {
        return queue.size();
    }

    public boolean isRunning() {
        return running;
    }
}
