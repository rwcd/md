package com.md.dto;

import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;
import java.util.List;

@Document("tag")
public class TagDto {

    private String id;
    private double lon;
    private double lan;
    private double alt;
    private int cmd;
    private Date tsp;
    private List<BeaconDto> beaconDtoList;

    public TagDto(String id, double lon, double lan, double alt, int cmd, Date tsp, List<BeaconDto> beaconDtoList) {
        this.id = id;
        this.lon = lon;
        this.lan = lan;
        this.alt = alt;
        this.cmd = cmd;
        this.tsp = tsp;
        this.beaconDtoList = beaconDtoList;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public double getLon() {
        return lon;
    }

    public void setLon(double lon) {
        this.lon = lon;
    }

    public double getLan() {
        return lan;
    }

    public void setLan(double lan) {
        this.lan = lan;
    }

    public double getAlt() {
        return alt;
    }

    public void setAlt(double alt) {
        this.alt = alt;
    }

    public int getCmd() {
        return cmd;
    }

    public void setCmd(int cmd) {
        this.cmd = cmd;
    }

    public Date getTsp() {
        return tsp;
    }

    public void setTsp(Date tsp) {
        this.tsp = tsp;
    }

    public List<BeaconDto> getBeaconDtoList() {
        return beaconDtoList;
    }

    public void setBeaconDtoList(List<BeaconDto> beaconDtoList) {
        this.beaconDtoList = beaconDtoList;
    }
}
