package com.angel.springbootlearning.persistence5.ex_55.Models;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Table
@Entity(name="videoGame")
public class VideoGame {

    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable=false)
    private String name;

    @Column(nullable=false)
    private String developer;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false)
    private Platform platform;
    
    @Column
    private Integer year;

    @Column
    private BigDecimal price;

    public VideoGame(String name, String developer, Platform platform, Integer year, BigDecimal price) {
        this.name = name;
        this.developer = developer;
        this.platform = platform;
        this.year = year;
        this.price = price;
    }

    
    public Long       getId       () { return        id; }
    public String     getName     () { return      name; }
    public String     getDeveloper() { return developer; }
    public Platform   getPlatform () { return  platform; }
    public Integer    getYear     () { return      year; }
    public BigDecimal getPrice    () { return     price; }

    public void setName      (String       name) { this.name      =     name ; }
    public void setDeveloper (String  developer) { this.developer = developer; }
    public void setPlatform  (Platform platform) { this.platform  =  platform; }
    public void setYear      (Integer      year) { this.year      =      year; }
    public void serPrice     (BigDecimal  price) { this.price     =     price; }
}
