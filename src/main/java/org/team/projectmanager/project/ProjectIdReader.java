package org.team.projectmanager.project;

import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.ReadingConverter;
import org.springframework.stereotype.Component;

@Component
@ReadingConverter
class ProjectIdReader implements Converter<Long, ProjectId> {

    @Override
    public ProjectId convert(Long source) {
        return new ProjectId(source);
    }
}
