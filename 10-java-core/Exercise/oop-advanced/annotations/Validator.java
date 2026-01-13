package annotations;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public class Validator {
    public static List<String> validate(Object obj) {
        List<String> errors = new ArrayList<>();
        Class<?> clazz = obj.getClass();

        for (Field field : clazz.getDeclaredFields()) {
            field.setAccessible(true);

            try {
                Object value = field.get(obj);

                // Process @NotNull
                if (field.isAnnotationPresent(NotNull.class)) {
                    NotNull annotation = field.getAnnotation(NotNull.class);
                    if (value == null) {
                        errors.add(annotation.message());
                    }
                }

                // Process @Validate
                if (field.isAnnotationPresent(Validate.class)) {
                    Validate annotation = field.getAnnotation(Validate.class);
                    // Check if value is a Number
                    if (value instanceof Number) {
                        long numVal = ((Number) value).longValue(); // Use long to cover int
                        if (numVal < annotation.min() || numVal > annotation.max()) {
                            errors.add(annotation.message());
                        }
                    } else if (value == null) {
                        // If null, we skip min/max validation (handled by NotNull if present)
                        // Or should we fail? Usually primitives like int are 0, not null.
                        // Objects could be null.
                        // Assuming prompt usage on int age.
                    }
                }

            } catch (IllegalAccessException e) {
                e.printStackTrace();
            }
        }
        return errors;
    }
}
