package org.team.projectmanager.common.vo;

public interface Title {

    String value();

    default String validateAndNormalize(String value) {

        if (value == null)
            throw new IllegalArgumentException("Value cannot be null for" + getClass().getSimpleName());

        value = value.replaceAll("\\s+", " ").trim();

        if (value.isBlank())
            throw new IllegalArgumentException("Value cannot be blank for " + getClass().getSimpleName());

        return value;
    }
}
