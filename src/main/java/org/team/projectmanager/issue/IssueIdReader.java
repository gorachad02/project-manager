package org.team.projectmanager.issue;

import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.ReadingConverter;
import org.springframework.stereotype.Component;

@Component
@ReadingConverter
class IssueIdReader implements Converter<Long, IssueId> {

    @Override
    public IssueId convert(Long source) {
        return new IssueId(source);
    }
}
