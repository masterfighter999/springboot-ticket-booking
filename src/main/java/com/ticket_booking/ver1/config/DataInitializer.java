package com.ticket_booking.ver1.config;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final JdbcTemplate jdbcTemplate;

    @Override
    public void run(String... args) {
        log.info("Checking if Aiven database needs seeding...");

        // Check if events table has data
        Integer count = jdbcTemplate.queryForObject("SELECT count(*) FROM events", Integer.class);

        if (count != null && count == 0) {
            log.info("Seeding events into Aiven database...");
            
            String sql = """
                INSERT INTO events (id, name, description, event_date, total_seats, available_seats, price, version)
                VALUES 
                (1, 'Concert: The Weeknd', 'Live in Concert', NOW() + INTERVAL '30 days', 100, 100, 150.00, 0),
                (2, 'Movie: Dune Part 2', 'IMAX Experience', NOW() + INTERVAL '5 days', 50, 50, 20.00, 0),
                (3, 'Sports: NBA Finals', 'Lakers vs Celtics', NOW() + INTERVAL '10 days', 20000, 20000, 300.00, 0)
                """;
            
            jdbcTemplate.execute(sql);
            log.info("Database seeding completed successfully.");
        } else {
            log.info("Database already contains {} events. Skipping seed.", count);
        }
    }
}
