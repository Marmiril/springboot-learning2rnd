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

    @Column(nullable=false, unique=true)
    private String developer;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false)
    private Platform platform;
    
    @Column
    private Integer year;

    @Column
    private BigDecimal price;

    
    public Long       getId       () { return        id; }
    public String     getName     () { return      name; }
    public String     getDeveloper() { return developer; }
    public Platform   getPlatfrom () { return  platform; }
    public Integer    getYear     () { return      year; }
    public BigDecimal getPrice    () { return     price; }
}
