package org.example.repository.mongo;


import com.mongodb.client.MongoCollection;
import org.bson.Document;
import org.example.modelo.Alquiler;
import org.example.mongo.ConexionMongo;
import org.example.repositoryI.IVehiculoRepository;

public class MongoVehiculoRepository implements IVehiculoRepository {

    @Override
    public void guardarAlquiler(Alquiler a) {

        MongoCollection<Document> col =
                ConexionMongo.getDatabase().getCollection("alquileres");

        Document doc = new Document()
                .append("cliente", a.getCliente())
                .append("vehiculo", a.getVehiculo().getInfoDetallada())
                .append("dias", a.getDias())
                .append("total", a.getTotal())
                .append("fecha", a.getFecha().toString());

        col.insertOne(doc);
    }
}
