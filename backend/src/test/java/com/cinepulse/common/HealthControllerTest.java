package com.cinepulse.common;

import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class HealthControllerTest {
    @Test
    void healthEndpointShouldReturnUpStatus(){
        HealthController controller = new HealthController();
        Map<String, String> response = controller.health();
        assertEquals("UP",response.get("status"));
        assertEquals("CinePulse API", response.get("service"));
        assertNotNull(response.get("timestamp"));
    }
}
