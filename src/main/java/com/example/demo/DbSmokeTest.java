// package com.example.demo;

// import org.springframework.beans.factory.annotation.Value;
// import org.springframework.boot.CommandLineRunner;
// import org.springframework.jdbc.core.JdbcTemplate;
// import org.springframework.stereotype.Component;

// import javax.sql.DataSource;
// import java.sql.Connection;
// import java.sql.DatabaseMetaData;
// import java.sql.SQLException;

// @Component
// public class DbSmokeTest implements CommandLineRunner {

//     private final DataSource dataSource;
//     private final JdbcTemplate jdbcTemplate;

//     @Value("${app.schema}")
//     private String schema;

//     @Value("${app.table}")
//     private String table;

//     public DbSmokeTest(DataSource dataSource, JdbcTemplate jdbcTemplate) {
//         this.dataSource = dataSource;
//         this.jdbcTemplate = jdbcTemplate;
//     }

//     @Override
//     public void run(String... args) {
//         System.out.println("\n=== DB Smoke Test: start ===");
//         // 1) Basic connectivity info
//         try (Connection conn = dataSource.getConnection()) {
//             DatabaseMetaData meta = conn.getMetaData();
//             System.out.println("Connected as      : " + meta.getUserName());
//             System.out.println("DB Product        : " + meta.getDatabaseProductName() + " " + meta.getDatabaseProductVersion());
//             System.out.println("Driver            : " + meta.getDriverName() + " " + meta.getDriverVersion());
//         } catch (SQLException e) {
//             System.out.println("❌ Could not get a connection.");
//             e.printStackTrace();
//             System.out.println("=== DB Smoke Test: end (failed) ===\n");
//             return;
//         }

//         // 2) Quick ping
//         try {
//             Integer one = jdbcTemplate.queryForObject("SELECT 1 FROM dual", Integer.class);
//             System.out.println("Ping (SELECT 1)   : " + one);
//         } catch (Exception e) {
//             System.out.println("❌ Ping failed (SELECT 1 FROM dual).");
//             e.printStackTrace();
//         }

//         // 3) Actual table count
//         String fqTable = schema + "." + table;
//         String sql = "SELECT COUNT(*) FROM " + fqTable;
//         System.out.println("Executing         : " + sql);
//         try {
//             Integer cnt = jdbcTemplate.queryForObject(sql, Integer.class);
//             System.out.println("Row count [" + fqTable + "] = " + cnt);
//         } catch (Exception e) {
//             System.out.println("❌ Count failed for table: " + fqTable);
//             e.printStackTrace();
//             System.out.println("Hint: verify schema/table names, privileges, and case-sensitivity.");
//         }

//         System.out.println("=== DB Smoke Test: end ===\n");
//     }
// }
