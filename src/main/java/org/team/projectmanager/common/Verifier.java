package org.team.projectmanager.common;

import java.util.Map;
import java.util.regex.Pattern;
import org.team.projectmanager.common.exceptions.InvalidInputException;

public class Verifier {

    private static final Pattern DIGITS = Pattern.compile("^[0-9]{1,19}$");
    private static final Pattern ALPHANUMERIC = Pattern.compile("^[A-Za-z0-9]+$");

    public static void blankCheck(String field, String value) {
        nullCheck(field, value);
        if (value.isBlank())
            throw invalid(field + "can not be blank");
    }

    public static void checkNumeric(String field, String value){
        nullCheck(field,value);
        if (!DIGITS.matcher(value).find())
            throw invalid(field + " does not follow numeric pattern");
    }

    public static void nullCheck(String field, Object value) {
        if (value == null)
            throw invalid(field + "can not be null");
    }

    public static void lengthCheck(String value, int length) {
        if (value.length() < length)
            throw invalid("Length exceed maximum allowed limit");
    }

    public static void referencedValueCheck(String field, Long value) {
        nullCheck(field,value);

        if (value < 1_000_000L)
            throw invalid(field + " invalid reference");
    }

    public static void validateAlphaNumericString(String value, String field) {
        blankCheck(value, field);
        if (!ALPHANUMERIC.matcher(value).find())
            throw invalid(field + " does not follow alphanumeric pattern");
    }

    public static void validateStrings(Map<String, String> args) {
        args.forEach(Verifier::blankCheck);
    }

    private static InvalidInputException invalid(String message) {
        return new InvalidInputException(message);
    }
}
