package com.md.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import com.md.dto.TagDto;

@Repository
public interface DataRepository extends MongoRepository<TagDto, String> {
    TagDto findTagDtoById(String id);
}

