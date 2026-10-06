package org.team.projectmanager.issue;

import org.team.projectmanager.common.vo.DomainId;

public record IssueId(long value) implements DomainId {

    public IssueId {
        validate(value);
    }

    public static IssueId generate() {
        return new IssueId(DomainId.generateLong());
    }

}
