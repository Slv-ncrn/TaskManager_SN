package it.validation;
import it.annotation.NotNull;
import java.lang.reflect.Field;

public class Validator {
    
    public static void validate(Object obj) throws IllegalAccessException {
        if (obj == null) {
            throw new IllegalArgumentException("The object to validate can't be null");
        }

        Class<?> clazz = obj.getClass();
        for (Field field : clazz.getDeclaredFields()) {
            field.setAccessible(true);
            Object value = field.get(obj);

            if (field.isAnnotationPresent(NotNull.class)) {
                throw new IllegalArgumentException(
                    "[FAILED VALIDATION]: The field " + field.getName() +
                    " in the class " + clazz.getName() + " can't be null1");
            }
            else {
                IO.println("[Field : " + field.toString().toUpperCase() +
                            "]: " + value);
            }
        }
    }
}
