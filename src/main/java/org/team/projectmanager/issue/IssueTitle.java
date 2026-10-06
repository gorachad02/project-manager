package org.team.projectmanager.issue;

import org.team.projectmanager.common.vo.Title;

record IssueTitle(String value) implements Title {

    public IssueTitle {
        value = validateAndNormalize(value);
    }
}
