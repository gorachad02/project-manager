package org.team.projectmanager.comments;

import org.team.projectmanager.common.vo.DomainId;

record CommentId(long value) implements DomainId {

    CommentId {
        validate(value);
    }

    public static CommentId generateId() {
        return new CommentId(DomainId.generateLong());
    }
}
