package com.linkelee.api.model.cvas;

import lombok.Data;

@Data
public class Area {
    private Integer id;
    private String pid;
    private String shortname;
    private String name;
    private String mergename;
    private String level;
    private String pinyin;
    private String code;
    private String zip;
    private String first;
    private String lng;
    private String lat;
}
