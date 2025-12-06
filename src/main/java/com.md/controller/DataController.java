package com.md.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.md.dto.TagDto;
import com.md.dto.TagFilterDto;
import com.md.service.DataService;

import java.util.List;

@RestController
@RequestMapping("/data")

public class DataController {
    @Autowired
    private DataService dataService;


    @GetMapping("/tagAll")

    public List<TagDto> getDataAll() {
        return dataService.findAll();
    }

    @GetMapping("/tag/{id}")
    public TagDto getData(@PathVariable String id) {
        return dataService.findTagDtoById(id);
    }

    @PostMapping("/tag")
    public TagDto postData(@RequestBody TagDto tagDto) {
        return dataService.save(tagDto);
    }

    @GetMapping("/tag")
    public List<TagDto> getDataDate(TagFilterDto filter) {
        return dataService.findByDate(filter);
    }


}
