package com.md.dto;

import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;


public class TagFilterDto {
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private Date date_from;
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private Date date_to;

    public Date getDate_from() {
        return date_from;
    }

    public void setDate_from(Date date_from) {
        this.date_from = date_from;
    }

    public Date getDate_to() {
        return date_to;
    }

    public void setDate_to(Date date_to) {
        this.date_to = date_to;
    }

    public TagFilterDto(Date date_from, Date date_to) {
        this.date_from = date_from;
        this.date_to = date_to;
    }
}
