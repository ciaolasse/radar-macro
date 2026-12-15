package me.caio.radarmacro.integration.bcb;

import org.springframework.boot.context.properties.ConfigurationProperties;
import java.time.Duration;

@ConfigurationProperties(prefix = "bcb.sgs")
public record BcbProperties(
        String baseUrl,
        Duration timeoutConnect,
        Duration timeoutRead) {
}