package com.springGis.Mapper;

import com.springGis.DTO.polygonFileDto;
import com.springGis.Model.polygonFile;

public class polygonFileMapper {

    public static polygonFileDto mapToPolygonFileDto(polygonFile polygonFile){
        return new polygonFileDto(
                polygonFile.getId(),
                polygonFile.getWard(),
                polygonFile.getGeometry()
        );
    }

    public static polygonFile mapToPolygonFile(polygonFileDto polygonFile){
        return new polygonFile(
                polygonFile.getId(),
                polygonFile.getWard(),
                polygonFile.getGeometry()
        );
    }
}
