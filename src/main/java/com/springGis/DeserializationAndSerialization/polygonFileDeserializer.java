//package com.springGis.DeserializationAndSerialization;
//
//import com.fasterxml.jackson.core.JsonParser;
//import com.fasterxml.jackson.core.JsonProcessingException;
//import com.fasterxml.jackson.databind.DeserializationContext;
//import com.fasterxml.jackson.databind.JsonDeserializer;
//import com.fasterxml.jackson.databind.JsonNode;
//import org.springframework.data.geo.Point;
//import org.springframework.data.mongodb.core.geo.GeoJsonPolygon;
//
//import java.io.IOException;
//import java.util.ArrayList;
//import java.util.List;
//
//public class polygonFileDeserializer extends JsonDeserializer<GeoJsonPolygon> {
//
//    public GeoJsonPolygon deserialize (JsonParser jsonParser , DeserializationContext ctx) throws
//            IOException, JsonProcessingException {
//
//        JsonNode node = jsonParser.getCodec().readTree(jsonParser);
//        List<Point> points = new ArrayList<>();
//
//        for(JsonNode ringNode : node.get("coordinates").get(0)){
//
//            for (JsonNode coordinate : ringNode){
//                double x = coordinate.get(0).doubleValue();
//                double y = coordinate.get(1).doubleValue();
//
//                points.add(new Point(x, y ));
//            }
//        }
//
//        return new GeoJsonPolygon(points);
//    }
//}
