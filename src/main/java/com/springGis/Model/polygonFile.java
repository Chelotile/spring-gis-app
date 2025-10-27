package com.springGis.Model;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
//import com.springGis.DeserializationAndSerialization.polygonFileDeserializer;
import com.mongodb.client.model.geojson.Polygon;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.geo.GeoJsonPolygon;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "newData")
public class polygonFile {

    @Id
    private String id;
    private String ward;
//    @JsonDeserialize(using = polygonFileDeserializer.class)
//    private GeoJsonPolygon geometry;
    private Polygon geometry;
}
