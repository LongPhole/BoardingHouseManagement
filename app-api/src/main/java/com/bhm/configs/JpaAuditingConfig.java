package com.bhm.configs;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@Configuration
@EnableJpaAuditing
public class JpaAuditingConfig {
    // Sau này khi có Spring Security, sẽ thêm bean AuditorAware<String> ở đây
}

