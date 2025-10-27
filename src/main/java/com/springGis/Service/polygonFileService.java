package com.springGis.Service;

import com.springGis.DTO.polygonFileDto;

import java.util.List;

public interface polygonFileService {

    polygonFileDto createPolygon(polygonFileDto polygonFileDto);
    List<polygonFileDto> getAllWards();

}
