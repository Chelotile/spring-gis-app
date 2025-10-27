package com.springGis.Repository;

import com.springGis.Model.polygonFile;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface polygonFileRepository extends MongoRepository<polygonFile, String> {
}
