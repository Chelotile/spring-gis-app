//package com.springGis.Configuration;
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.fasterxml.jackson.databind.module.SimpleModule;
////import com.springGis.DeserializationAndSerialization.polygonFileDeserializer;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.data.mongodb.core.geo.GeoJsonPolygon;
//
//@Configuration
//public class polygonConfiguration {
//    @Bean
//    public ObjectMapper objectMapper(){
//        ObjectMapper mapper = new ObjectMapper();
//        SimpleModule module = new SimpleModule();
////        module.addDeserializer(GeoJsonPolygon.class, new polygonFileDeserializer());
//        mapper.registerModule(module);
//        return mapper;
//    }
//}
