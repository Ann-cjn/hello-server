package com.example.demo.entity;

public class User {
    private Long id;
    private String name;

    // 无参构造
    public User() {}

    // 有参构造
    public User(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    // getter/setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}