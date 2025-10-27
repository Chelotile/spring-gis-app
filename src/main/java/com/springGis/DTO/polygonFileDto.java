package com.springGis.DTO;


import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
//import com.springGis.DeserializationAndSerialization.polygonFileDeserializer;
import com.mongodb.client.model.geojson.Polygon;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.geo.GeoJsonPolygon;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class polygonFileDto {
    private String id;
    private String ward;

//    @JsonDeserialize(using = polygonFileDeserializer.class)
//    private GeoJsonPolygon geometry;
    private Polygon geometry;
}
