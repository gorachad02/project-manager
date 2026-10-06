package org.team.projectmanager.task;

import org.team.projectmanager.common.vo.DomainId;

record TaskId(long value) implements DomainId {

    TaskId {
        validate(value);
    }

    static TaskId generate() {
        return new TaskId(DomainId.generateLong());
    }
}
