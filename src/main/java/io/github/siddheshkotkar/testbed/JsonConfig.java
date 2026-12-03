package io.github.siddheshkotkar.testbed;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Jackson usage.
 * <p>
 * {@code ObjectMapper.configure(MapperFeature, boolean)} is deprecated in Jackson 2.13+
 * (the replacement is {@code JsonMapper.builder().configure(...)}). Kept on purpose so the
 * usage scanner has a deprecated Jackson API to find.
 */
@Configuration
public class JsonConfig {

    @Bean
    @SuppressWarnings("deprecation")
    public ObjectMapper objectMapper() {
        ObjectMapper mapper = new ObjectMapper();
        mapper.configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        return mapper;
    }
}
