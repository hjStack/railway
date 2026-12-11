package com.sandbar.saju;

import com.sandbar.saju.engine.SajuProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(SajuProperties.class)
public class SajuConfig {}
