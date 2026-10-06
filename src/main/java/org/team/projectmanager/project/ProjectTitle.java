package org.team.projectmanager.project;

import java.util.regex.Pattern;
import org.team.projectmanager.common.vo.Title;

record ProjectTitle(String value) implements Title {
    private static final Pattern TITLE_PATTERN = Pattern.compile("^[a-zA-Z0-9\\-& ]+$");

    public ProjectTitle {
        value = validateAndNormalize(value);
        if (!TITLE_PATTERN.matcher(value).matches())
            throw new IllegalArgumentException("Project title contains invalid characters. Only alphanumeric, '-', and '&' are allowed.");
    }
}
