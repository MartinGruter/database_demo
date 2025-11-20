package se.iths.martin.databasetest.dao;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import com.mongodb.client.result.DeleteResult;
import com.mongodb.client.result.InsertOneResult;
import com.mongodb.client.result.UpdateResult;
import org.bson.BsonValue;
import org.bson.Document;
import org.bson.conversions.Bson;

import java.util.ArrayList;
import java.util.List;

public class MovieDAOMongo implements MovieDAO {

    private final MongoCollection<Document> collection;

    public MovieDAOMongo(MongoCollection<Document> collection) {
        this.collection = collection;
    }


    @Override
    public void insert(String title, int year) {
        Document doc = new Document();
        doc.append("title", title);
        doc.append("year", year);
        InsertOneResult result = collection.insertOne(doc);
        if (result.wasAcknowledged()) {
            BsonValue insertedId = result.getInsertedId();
            System.out.println("Insatt dokument med ID: " + insertedId);
        } else {
            System.out.println("Insättning misslyckades!");
        }
    }

    @Override
    public List<Document> findAll() {
        List<Document> movies = collection.find().into(new ArrayList<>());
        for (Document doc : movies) {
            System.out.println(doc);
        }
        return movies;
    }

    @Override
    public Document findByTitle(String title) {
        Bson filter = Filters.eq("title", title);
        Document document = collection.find(filter).first();
        return document;
    }

    @Override
    public void updateOne(String title, int year) {
        Bson filter = Filters.eq("title", title);
        Bson update = Updates.set("year", year);
        UpdateResult result = collection.updateOne(filter, update);

        if (result.wasAcknowledged()) {
            System.out.println("Antal dokument uppdaterades: " + result.getModifiedCount());
        } else {
            System.out.println("Uppdatering bekräftades inte av servern.");
        }
    }

    @Override
    public void updateMany(String title, int year) {
        Bson filter = Filters.gt("year", year);
        Bson update = Updates.combine(
                Updates.set("year", year),
                Updates.set("director", "Martin")
        );

        UpdateResult result = collection.updateOne(filter, update);

        if (result.wasAcknowledged()) {
            System.out.println("Antal dokument uppdaterades: " + result.getModifiedCount());
        } else {
            System.out.println("Uppdatering bekräftades inte av servern.");
        }
    }

    @Override
    public void deleteOne(String title) {
        Bson filter = Filters.eq("title", title);
        DeleteResult result = collection.deleteOne(filter);

        if (result.wasAcknowledged()) {
            System.out.println("Antal dokument raderade: " + result.getDeletedCount());
        } else {
            System.out.println("Raderingen bekräftades inte av servern.");
        }
    }

    @Override
    public void deleteMany(int year) {
        Bson filter = Filters.lt("year", year);

        DeleteResult result = collection.deleteMany(filter);

        if (result.wasAcknowledged()) {
            System.out.println("Antal dokument raderade: " + result.getDeletedCount());
        } else {
            System.out.println("Raderingen bekräftades inte av servern.");
        }
    }


}
