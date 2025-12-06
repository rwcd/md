package com.md.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;
import com.md.dto.TagDto;
import com.md.dto.TagFilterDto;
import com.md.repository.DataRepository;

import java.util.List;

@Service
public class DataService {
    @Autowired
    private DataRepository dataRepository;
    @Autowired
    private MongoTemplate mongoTemplate;


    public TagDto findTagDtoById(String id) {
        return dataRepository.findTagDtoById(id);
    }

    public TagDto save(TagDto tagDto) {
        return dataRepository.save(tagDto);
    }

    public List<TagDto> findAll() {
        return dataRepository.findAll();
    }


    public List<TagDto> findByDate(TagFilterDto dto) {
        Query query = new Query();
        query.addCriteria(Criteria.where("tsp").lte(dto.getDate_to()).gte(dto.getDate_from()));
        List<TagDto> tags = mongoTemplate.find(query, TagDto.class);
        return tags;
    }
}
