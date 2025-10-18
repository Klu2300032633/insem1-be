package com.klu.hospital; // <-- CORRECTED PACKAGE

import org.springframework.boot.test.context.SpringBootTest;
import org.junit.jupiter.api.Test; 

// This annotation tells Spring to load the context based on HospitalApplication
@SpringBootTest 
class HospitalApplicationTests { // <-- CORRECTED CLASS NAME

    @Test
    void contextLoads() {
        // Test content goes here (often just a blank method to verify context loading)
    }
}