package ru.arkhipov.MyRestService.util;

import org.springframework.validation.BindingResult;

import java.util.stream.Collectors;

public final class ValidationUtil {

    private ValidationUtil() {
    }

    public static String describeErrors(BindingResult bindingResult) {
        return bindingResult.getFieldErrors().stream()
                .map(e -> e.getField() + ": " + e.getDefaultMessage())
                .collect(Collectors.joining("; "));
    }
}
