package com.atlasqueue;

import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class FailureCache {
    private final Set<String> blacklistedChunkHashes = ConcurrentHashMap.newKeySet();
    private final Set<String> blacklistedChunkKeys = ConcurrentHashMap.newKeySet();

    public void addFailure(String chunkKey, String chunkHash, String reason) {
        if (chunkKey != null && !chunkKey.isBlank()) {
            blacklistedChunkKeys.add(chunkKey);
        }
        if (chunkHash != null && !chunkHash.isBlank()) {
            blacklistedChunkHashes.add(chunkHash);
        }
        System.out.printf("[AtlasQueue] Blacklisted chunk %s (hash=%s) reason=%s%n", chunkKey, chunkHash, reason);
    }

    public boolean isBlacklisted(String chunkKey, String chunkHash) {
        return (chunkKey != null && blacklistedChunkKeys.contains(chunkKey)) ||
               (chunkHash != null && blacklistedChunkHashes.contains(chunkHash));
    }

    public int size() {
        return blacklistedChunkKeys.size();
    }

    public Set<String> getBlacklistedKeys() {
        return Collections.unmodifiableSet(blacklistedChunkKeys);
    }
}
