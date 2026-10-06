package org.team.projectmanager.task;

import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.ReadingConverter;
import org.springframework.stereotype.Component;

@Component
@ReadingConverter
class TaskIdReader implements Converter<Long, TaskId> {

    @Override
    public TaskId convert(Long source) {
        return new TaskId(source);
    }
}
