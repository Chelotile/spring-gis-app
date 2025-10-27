package com.springGis.API;

import com.springGis.DTO.polygonFileDto;
import com.springGis.Service.polygonFileService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/data")
public class polygonFileController {

    private polygonFileService polygonFileService;

    @PostMapping
    public ResponseEntity<polygonFileDto> createPolygonFile (@RequestBody polygonFileDto polygonFileDto){
        polygonFileDto savedPolygonFile = polygonFileService.createPolygon(polygonFileDto);
        return new ResponseEntity<>(savedPolygonFile, HttpStatus.CREATED);


    }

    @GetMapping("/all")
    public ResponseEntity<List<polygonFileDto>> getAllWards(){
        List<polygonFileDto> polygonFiles = polygonFileService.getAllWards();
        return ResponseEntity.ok(polygonFiles);
    }


 }
