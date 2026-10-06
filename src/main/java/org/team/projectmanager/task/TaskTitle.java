package org.team.projectmanager.task;

import org.team.projectmanager.common.vo.Title;

record TaskTitle(String value) implements Title {

    TaskTitle {
        validateAndNormalize(value);
    }
}
