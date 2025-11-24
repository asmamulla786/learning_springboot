package org.learning.di.error;

import java.util.List;
import java.util.stream.Collectors;

public class BeanCreationError extends RuntimeException{

    public BeanCreationError(String message) {
        super(message);
    }

    public static <T> BeanCreationError notAComponent(Class<T> clz) {
        String message = String.format("Cannot create instance for %s, to create instance mark it as component",clz.getName());
        return new BeanCreationError(message);
    }

    public static <T> BeanCreationError noImplementationFound(Class<T> clz) {
        String message = String.format("No concrete implementation found for %s", clz);
        return new BeanCreationError(message);
    }

    public static <T> BeanCreationError moreThanOnePrimaryImplementation(Class<T> clz, List<Class<?>> primaryImplementations) {
        String primaryClasses = primaryImplementations.stream().map(Class::getSimpleName).collect(Collectors.joining(","));
        String message = String.format("Unable to create instance of %s, More than one primary implementation found for %s", clz, primaryClasses);
        return new BeanCreationError(message);
    }

    public static <T> BeanCreationError noPrimaryImplementationFound(Class<T> clz, List<Class<?>> implementations) {
        String implClasses = implementations.stream().map(Class::getSimpleName).collect(Collectors.joining(","));
        String message = String.format("Unable to create instance of %s, More than one implementation found  %s, but none of them annotated with @Primary", clz, implClasses);
        return new BeanCreationError(message);
    }
}
