package org.team.projectmanager.config;

import java.util.Collections;
import java.util.List;
import org.jspecify.annotations.NonNull;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.jdbc.repository.config.AbstractJdbcConfiguration;
import org.springframework.data.jdbc.repository.config.EnableJdbcRepositories;
import org.team.projectmanager.common.vo.CommonConverters;

@Configuration
@EnableJdbcRepositories(basePackages = {
        "org.team.projectmanager.project",
        "org.team.projectmanager.task",
        "org.team.projectmanager.issue",
        "org.team.projectmanager.comments"
})
class JdbcConfig extends AbstractJdbcConfiguration {

    private final List<Converter<?, ?>> customConverters;

    public JdbcConfig(List<Converter<?, ?>> customConverters) {
        this.customConverters = customConverters;
    }

    @Override
    protected @NonNull List<?> userConverters() {
        customConverters.addAll(CommonConverters.getConverters());
        return Collections.unmodifiableList(customConverters);
    }

}
