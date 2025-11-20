package se.iths.martin.databasetest;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import se.iths.martin.databasetest.dao.MovieDAO;
import se.iths.martin.databasetest.dao.MovieDAOMongo;

public class Main {
    public static void main(String[] args) {


        String uri = "mongodb+srv://martingrter_db_user:B5hOlphBAgD9zCP4@martingruter.3kdxc3b.mongodb.net/?appName=MartinGruter";
        try (MongoClient client = MongoClients.create(uri)) {
            MongoDatabase database = client.getDatabase("my_database");
            MongoCollection<Document> collection = database.getCollection("movies");

            MovieDAO movieDAOMongo = new MovieDAOMongo(collection);

            movieDAOMongo.insert("Insidious", 1992);
            movieDAOMongo.insert("Inception", 1985);
            movieDAOMongo.insert("Rush hour", 2001);

            System.out.println(movieDAOMongo.findAll());
            System.out.println(movieDAOMongo.findByTitle("Rush hour"));

            movieDAOMongo.updateOne("Rush hour", 2025);
            System.out.println(movieDAOMongo.findByTitle("Rush hour"));

            movieDAOMongo.updateMany("Rush hour", 2000);
            System.out.println(movieDAOMongo.findByTitle("Rush hour"));

            movieDAOMongo.deleteOne("Rush hour");
            System.out.println(movieDAOMongo.findByTitle("Rush hour"));

            movieDAOMongo.deleteMany(1995);
            System.out.println(movieDAOMongo.findByTitle("Insidious"));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
