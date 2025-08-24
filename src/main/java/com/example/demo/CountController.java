package com.example.demo;


import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin
public class CountController {

    private final JdbcTemplate jdbcTemplate;

    public CountController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping("/count")
    public String getCount() {
        String sql = "SELECT COUNT(*) FROM HR.departments";  // use your schema + table
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class);
        return String.valueOf(count);
    }
}
