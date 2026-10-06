package org.team.projectmanager.common.exceptions;

public abstract class NotFoundException extends DomainException {

    public NotFoundException(String message) {
        super(message);
    }

}
