package org.team.projectmanager.common.vo;

import org.team.projectmanager.common.Verifier;

public record UserId(String value) {

    public UserId {
        Verifier.nullCheck("User id", value);
    }

}
