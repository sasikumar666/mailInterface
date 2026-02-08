package com.example.mailInterface.repository;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;



@Repository
public class MailRepository{

    @Autowired
    private JdbcTemplate jdbcTemplate;


    public int addEmail(String email) {
        String sql = "INSERT INTO recipients (email) VALUES (?)";
        return jdbcTemplate.update(sql, email);
    }

    public List<String> getAllEmails() {
        String sql = "SELECT email FROM recipients";
        return jdbcTemplate.queryForList(sql, String.class);
    }

    public int deleteByEmail(String email) {
        String sql = "DELETE FROM recipients WHERE email = ?";
        return jdbcTemplate.update(sql, email);
    }


















}