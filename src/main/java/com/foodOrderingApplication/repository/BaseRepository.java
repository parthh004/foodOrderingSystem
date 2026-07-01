package com.foodOrderingApplication.repository;

import com.foodOrderingApplication.entity.Identifiable;
import com.foodOrderingApplication.util.sync.FileUtil;

import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public abstract class BaseRepository<T extends Identifiable> implements Serializable {
    protected List<T> data = new ArrayList<>();
    protected final String filePath;

    public BaseRepository(String filePath) {
        this.filePath = filePath;
        new File("Data").mkdir();
    }

    public void reload() {
        this.data = FileUtil.readFromFile(filePath);
        onLoad();
    }

    protected void onLoad() {}

    public abstract Optional<T> findById(Long id);

    public void add(T item) {
        FileUtil.writeToFile(item, filePath);
        data.add(item);
    }

    public void update() {
        FileUtil.updateFile(data, filePath);
    }

    public void remove(T item) {
        data.remove(item);
        FileUtil.updateFile(data, filePath);
    }

    public List<T> getAll() {
        return data;
    }

    public long getFileLastModified() {
        return FileUtil.lastModified(filePath);
    }

    public String getFilePath() {
        return filePath;
    }
}
