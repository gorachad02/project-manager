package org.team.projectmanager.project;

import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.ReadingConverter;
import org.springframework.stereotype.Component;

@Component
@ReadingConverter
class ProjectTitleReader implements Converter<String, ProjectTitle> {

    @Override
    public ProjectTitle convert(String value) {
        return new ProjectTitle(value);
    }
}
