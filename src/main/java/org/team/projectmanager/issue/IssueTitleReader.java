package org.team.projectmanager.issue;

import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.ReadingConverter;
import org.springframework.stereotype.Component;

@Component
@ReadingConverter
class IssueTitleReader implements Converter<String, IssueTitle> {

    @Override
    public IssueTitle convert(String value) {
        return new IssueTitle(value);
    }
}
