package org.prudhvi.springboot.repository;

import org.prudhvi.springboot.entity.WikimediaData;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface WikimediaDataRepository extends MongoRepository<WikimediaData, String> {
}
