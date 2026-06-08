package main;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
        "CONFIG_SERVER_URL=http://localhost:8888",
        "spring.config.import=optional:configserver:http://localhost:8888",
        "spring.cloud.config.fail-fast=false",
        "FINANCES_DB_URL=jdbc:h2:mem:finance_test;MODE=MySQL;DB_CLOSE_DELAY=-1",
        "FINANCES_DB_DRIVER=org.h2.Driver",
        "FINANCES_DB_USERNAME=sa",
        "FINANCES_DB_PASSWORD=",
        "FINANCES_DB_DIALECT=org.hibernate.dialect.H2Dialect",
        "JPA_DDL_AUTO=create-drop",
        "SQL_INIT_MODE=never",
        "spring.jpa.properties.hibernate.hbm2ddl.import_files=",
        "FINANCES_PUBLIC_URL=http://localhost",
        "BOOKINGS_SERVICE_URL=http://localhost:8084",
        "spring.rabbitmq.listener.simple.auto-startup=false"
})
class FinanceMikroservisApplicationTests {

    @Test
    void contextLoads() {
    }

}
