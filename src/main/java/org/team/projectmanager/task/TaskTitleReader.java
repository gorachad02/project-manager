package org.team.projectmanager.task;

import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.ReadingConverter;
import org.springframework.stereotype.Component;

@Component
@ReadingConverter
class TaskTitleReader implements Converter<String, TaskTitle> {

    @Override
    public TaskTitle convert(String value) {
        return new TaskTitle(value);
    }
}
