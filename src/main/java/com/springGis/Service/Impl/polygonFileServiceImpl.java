package com.springGis.Service.Impl;

import com.springGis.DTO.polygonFileDto;
import com.springGis.Mapper.polygonFileMapper;
import com.springGis.Model.polygonFile;
import com.springGis.Repository.polygonFileRepository;
import com.springGis.Service.polygonFileService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class polygonFileServiceImpl implements polygonFileService {

    private polygonFileRepository polygonFileRepository;
    @Override
    public polygonFileDto createPolygon(polygonFileDto polygonFileDto) {
        polygonFile polygonFile = polygonFileMapper.mapToPolygonFile(polygonFileDto);
        polygonFile savedPolygonFile = polygonFileRepository.save(polygonFile);

        return polygonFileMapper.mapToPolygonFileDto(savedPolygonFile);
    }

    @Override
    public List<polygonFileDto> getAllWards() {
        List<polygonFile> polygonFiles=polygonFileRepository.findAll();
        return polygonFiles.stream().map(polygonFileMapper::mapToPolygonFileDto)
                .collect(Collectors.toList());
    }
}
