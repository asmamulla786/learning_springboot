package org.learning.di;

import org.learning.di.annotations.Component;
import org.learning.di.annotations.Primary;
import org.learning.di.error.BeanCreationError;

import java.lang.reflect.Constructor;
import java.lang.reflect.Parameter;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;

public class ApplicationContext {
    private final HashMap<String, Object> cache;

    public ApplicationContext(HashMap<String, Object> cache) {
        this.cache = cache;
    }

    public static ApplicationContext getInstance() {
        ApplicationContext applicationContext = new ApplicationContext(new HashMap<>());
        applicationContext.init();
        return applicationContext;
    }

    private void init() {
        Collection<Class<?>> classes = ClassScanner.getAllComponentClasses("");
        for (Class<?> aClass : classes) {
            get(aClass, classes);
        }
    }

    @SuppressWarnings("unchecked")
    public <T> T get(Class<T> clz, Collection<Class<?>> classes) {

        if (cache.containsKey(clz.getName())) {
            System.out.println("Returing from cache....");
            return (T) cache.get(clz.getName());
        }

        if (!clz.isAnnotationPresent(Component.class) && !clz.isInterface()) {
            throw BeanCreationError.notAComponent(clz);
        }

        if (clz.isInterface()) {
            Class<T> implementation = findImplementationOf(clz, classes);

            if (implementation == null) {
                throw BeanCreationError.noImplementationFound(clz);
            }

            T instance = createInstanceOf(implementation, classes);
            this.cache.put(clz.getName(), instance);
            return instance;
        }
        return createInstanceOf(clz, classes);
    }

    @SuppressWarnings("unchecked")
    private <T> Class<T> findImplementationOf(Class<T> clz, Collection<Class<?>> classes) {

        List<Class<?>> implementations = classes.stream()
                .filter(clz::isAssignableFrom)
                .toList();

        if (implementations.isEmpty()) {
            throw BeanCreationError.noImplementationFound(clz);
        }

        if (implementations.size() == 1) {
            return (Class<T>) implementations.get(0);
        }

        List<Class<?>> primaryImplementations = classes.stream()
                .filter(cls -> cls.isAnnotationPresent(Primary.class))
                .toList();

        if(primaryImplementations.size() > 1){
            throw BeanCreationError.moreThanOnePrimaryImplementation(clz, primaryImplementations);
        }

        if(primaryImplementations.isEmpty()){
            throw BeanCreationError.noPrimaryImplementationFound(clz, implementations);
        }

        return (Class<T>) primaryImplementations.get(0);
    }

    @SuppressWarnings("unchecked")
    private <T> T createInstanceOf(Class<T> clz, Collection<Class<?>> classes) {
        System.out.println("Creating instance of " + clz.getSimpleName());
        Constructor<?> constructor = clz.getConstructors()[0];
        Parameter[] parameters = constructor.getParameters();
        Object[] args = new Object[parameters.length];

        for (int i = 0; i < parameters.length; i++) {
            args[i] = get(parameters[i].getType(), classes);
        }

        try {
            T t = (T) constructor.newInstance(args);
            cache.put(clz.getName(), t);
            return t;

        } catch (Throwable e) {
            String message = "Unable to create instance of " + clz.getSimpleName();
            System.out.println("Error : " + message);
            throw new RuntimeException(message);
        }
    }

    @SuppressWarnings("unchecked")
    public <T> T getBean(Class<T> beanClass) {
        return (T) cache.get(beanClass.getName());
    }
}
