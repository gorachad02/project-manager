package org.team.projectmanager.comments;

import org.team.projectmanager.common.exceptions.NotFoundException;

class CommentNotFoundException extends NotFoundException {

    public CommentNotFoundException(String message) {
        super(message);
    }

    public static CommentNotFoundException notFoundException( long value) {
        return new CommentNotFoundException("Comment not found for "+ value);
    }
}
