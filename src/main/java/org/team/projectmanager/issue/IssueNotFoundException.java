package org.team.projectmanager.issue;

import org.team.projectmanager.common.exceptions.DomainException;

class IssueNotFoundException extends DomainException {

    public IssueNotFoundException(String message) {
        super(message);
    }

    public static IssueNotFoundException notFoundException(long value) {
        return new IssueNotFoundException("Issue not found for " + value);
    }
}
