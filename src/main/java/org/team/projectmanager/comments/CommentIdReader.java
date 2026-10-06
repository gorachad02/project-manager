package org.team.projectmanager.comments;

import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.ReadingConverter;
import org.springframework.stereotype.Component;

@Component
@ReadingConverter
class CommentIdReader implements Converter<Long, CommentId> {

    @Override
    public CommentId convert(Long source) {
        return new CommentId(source);
    }
}
