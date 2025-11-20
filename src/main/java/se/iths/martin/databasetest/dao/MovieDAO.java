package se.iths.martin.databasetest.dao;

import org.bson.Document;

import java.util.List;

public interface MovieDAO {

    void insert(String title, int year);

    List<Document> findAll();

    Document findByTitle(String title);

    void updateOne(String title, int year);

    void updateMany(String title, int year);

    void deleteOne(String title);

    void deleteMany(int year);
}
