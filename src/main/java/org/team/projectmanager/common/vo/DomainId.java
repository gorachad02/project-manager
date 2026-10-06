package org.team.projectmanager.common.vo;

import io.hypersistence.tsid.TSID.Factory;

public interface DomainId {

    static long generateLong() {
        return Factory.getTsid().toLong();
    }

    default void validate(long value) {
        if (value < 1_000_000L)
            throw new IllegalArgumentException("Invalid id for " + getClass().getSimpleName());
    }

    long value();

}
