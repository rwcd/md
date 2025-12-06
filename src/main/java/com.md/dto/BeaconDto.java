package com.md.dto;

public class BeaconDto {
    private String mac;
    private int avg;
    private int spr;

    public BeaconDto(String mac, int avg, int spr) {
        this.mac = mac;
        this.avg = avg;
        this.spr = spr;
    }

    public String getMac() {
        return mac;
    }

    public void setMac(String mac) {
        this.mac = mac;
    }

    public int getAvg() {
        return avg;
    }

    public void setAvg(int avg) {
        this.avg = avg;
    }

    public int getSpr() {
        return spr;
    }

    public void setSpr(int spr) {
        this.spr = spr;
    }
}
