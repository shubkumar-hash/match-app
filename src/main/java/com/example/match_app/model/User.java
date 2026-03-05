package com.example.match_app.model;

import lombok.Data;
import java.util.List;

@Data
public class User {
    private Long id;
    private String name;
    private String interests;
    private List<Double> embedding;
}