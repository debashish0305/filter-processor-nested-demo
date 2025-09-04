package com.example.filterprocessor.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * FilterProperties binds to properties prefixed with "app" in application.yml.
 * It holds a list of filtering conditions to be applied on Person objects.
 * @author debashish
 */
@Component
@ConfigurationProperties(prefix = "app")
public class FilterProperties {
    private List<String> filters;

    public List<String> getFilters() {
        return filters;
    }

    public void setFilters(List<String> filters) {
        this.filters = filters;
    }
}
