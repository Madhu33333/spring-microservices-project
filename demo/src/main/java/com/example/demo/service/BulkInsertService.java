package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;

@Service
public class BulkInsertService {
	
	private final JdbcTemplate jdbcTemplate;
    private static final int BATCH = 1000;     // tune if needed
    private static final long TOTAL = 100_000; // rows to insert

    public BulkInsertService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Transactional
    public void runInsert() {
        String sql = "INSERT INTO my_data (id, name, created_at) VALUES (?, ?, ?)";
        List<Object[]> batch = new ArrayList<>(BATCH);

        for (long i = 1; i <= TOTAL; i++) {
            batch.add(new Object[]{i, "name_" + i, System.currentTimeMillis()});
            if (batch.size() == BATCH) {
                jdbcTemplate.batchUpdate(sql, batch);
                batch.clear();
            }
        }
        if (!batch.isEmpty()) {
            jdbcTemplate.batchUpdate(sql, batch);
        }
        System.out.println("Inserted " + TOTAL + " rows");
   

    }
}
