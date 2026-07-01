package com.foodOrderingApplication.util.sync;

import com.foodOrderingApplication.entity.Identifiable;

import java.io.*;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.List;

public class FileUtil {
    public static <T> List<T> readFromFile(String filePath) {
        File file = new File(filePath);
        if (!file.exists()) return new ArrayList<>();
        try (RandomAccessFile randomAccessFile = new RandomAccessFile(filePath, "r")) {
            FileChannel fileChannel = randomAccessFile.getChannel();
            if (fileChannel.size() == 0) return new ArrayList<>();
            ObjectInputStream objectInputStream = new ObjectInputStream(
                    Channels.newInputStream(fileChannel)
            );
            return (List<T>) objectInputStream.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Failed to read " + filePath + ": " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public static <T extends Identifiable> void writeToFile(T item, String filePath) {
        new File("data").mkdir();
        try (RandomAccessFile randomAccessFile = new RandomAccessFile(filePath, "rw");
             FileChannel fileChannel = randomAccessFile.getChannel();
             FileLock lock = tryLockWithTimeout(fileChannel, 10000)) {

            List<T> current = new ArrayList<>();
            if (fileChannel.size() > 0) {
                ObjectInputStream objectInputStream = new ObjectInputStream(Channels.newInputStream(fileChannel));
                current = (List<T>) objectInputStream.readObject();
            }

            item.setId(current.stream().mapToLong(T ::getId).max().orElse(0) + 1);
            current.add(item);

            fileChannel.position(0);
            fileChannel.truncate(0);
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(Channels.newOutputStream(fileChannel));
            objectOutputStream.writeObject(current);

        } catch (IOException | ClassNotFoundException | InterruptedException e) {
            System.err.println("Failed to write " + filePath + ": " + e.getMessage());

        }
    }

    public static <T> void updateFile(List<T> updatedList, String filePath) {
        new File("data").mkdir();
        try (RandomAccessFile randomAccessFile = new RandomAccessFile(filePath, "rw");
             FileChannel fileChannel = randomAccessFile.getChannel();
             FileLock lock = tryLockWithTimeout(fileChannel, 3000)) {

            fileChannel.position(0);
            fileChannel.truncate(0);
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(Channels.newOutputStream(fileChannel));
            objectOutputStream.writeObject(updatedList);
        } catch (IOException | InterruptedException e) {
            System.err.println("Failed to update " + filePath + ": " + e.getMessage());
        }
    }

    private static FileLock tryLockWithTimeout(FileChannel fileChannel, long timeoutMs)
            throws IOException, InterruptedException {
        long deadline = System.currentTimeMillis() + timeoutMs;
        while (System.currentTimeMillis() < deadline) {
            FileLock lock = fileChannel.tryLock();
            if (lock != null) {
                return lock;
            }
            Thread.sleep(50);
        }
        throw new IOException("Could not acquire file lock within " + timeoutMs + "ms");
    }

    public static long lastModified(String filePath) {
        return new File(filePath).lastModified();
    }
}
