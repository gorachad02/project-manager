package org.team.projectmanager.project;

import org.team.projectmanager.common.vo.DomainId;

record ProjectId(long value) implements DomainId {

    ProjectId {
        validate(value);
    }

    public static ProjectId generate() {
        return new ProjectId(DomainId.generateLong());
    }
}
