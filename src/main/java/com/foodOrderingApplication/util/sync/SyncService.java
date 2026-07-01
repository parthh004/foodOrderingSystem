package com.foodOrderingApplication.util.sync;

import com.foodOrderingApplication.repository.BaseRepository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SyncService {
    private static final int SYNC_INTERVAL_MS = 30000;
    private final Map<String, Long> fileTimeStamps = new HashMap<>();
    private final List<BaseRepository<?>> repositories;

    public SyncService(List<BaseRepository<?>> repositories) {
        this.repositories = repositories;
        repositories.forEach(r ->
                fileTimeStamps.put(r.getFilePath(), r.getFileLastModified()));
    }

    public void start() {
        Thread syncThread = new Thread(() -> {
            while (true) {
                try {
                    Thread.sleep(SYNC_INTERVAL_MS);
                    sync();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        });
        syncThread.setDaemon(true);
        syncThread.setName("sync-daemon");
        syncThread.start();
    }

    public void sync() {
        for (BaseRepository<?> repository : repositories) {
            String path = repository.getFilePath();
            long actualModifiedTime = FileUtil.lastModified(path);
            long knownModifiedTime = fileTimeStamps.get(path);
            if (actualModifiedTime > knownModifiedTime) {
                repository.reload();
                fileTimeStamps.put(path, actualModifiedTime);
                System.out.println("\n[Sync] " + path + " reloaded.");
            }
        }
    }
}
