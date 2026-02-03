package org.example.mongo;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

public class ConexionMongo {

    private static final MongoDatabase DB;

    static {
        MongoClient client = MongoClients.create(
                "mongodb+srv://gemamaisapanta09_db_user:vF4V85UZ4pTQSVyI@cluster0.uiqe591.mongodb.net/?appName=Cluster0"
        );
        DB = client.getDatabase("devrental");
    }

    public static MongoDatabase getDatabase() {
        return DB;
    }
}
