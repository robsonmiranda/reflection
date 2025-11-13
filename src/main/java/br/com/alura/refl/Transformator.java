package br.com.alura.refl;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;

public class Transformator {

    public <I, O> O trsansformToDTO(I input) throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        Class<?> source = input.getClass();
        Class<?> target = Class.forName(input.getClass().getName() + "DTO");
        O targetClass = (O) target.getDeclaredConstructor().newInstance();
        Field[] sourceFields = source.getDeclaredFields();
        Field[] targetFields = target.getDeclaredFields();

        // Código sem uso de streams
//        for (Field sourceField : sourceFields) {
//            for (Field targetField : targetFields) {
//                if (validate(sourceField, targetField)) {
//                    try {
//                        targetField.set(targetClass, sourceField.get(input));
//                    } catch (IllegalAccessException e) {
//                        System.out.println(e.getMessage());
//                    }
//                }
//            }
//        }

        Arrays.stream(sourceFields).forEach(sourceField ->
                Arrays.stream(targetFields).forEach(targetField -> {
                    if (validate(sourceField, targetField)) {
                        try {
                            targetField.set(targetClass, sourceField.get(input)); // sourceField.get(input) - retorna o valor do campo
                        } catch (IllegalAccessException e) {
                            e.printStackTrace();
                        }
                    }
                }));

        return targetClass;
    }

    private boolean validate(Field sourceField, Field targetField) {
        if (sourceField.getName().equals(targetField.getName())
                && sourceField.getType().equals(targetField.getType())) {
            sourceField.setAccessible(true); // Para ter acesso aos campos privados do objeto
            targetField.setAccessible(true);
            return true;
        }
        return false;
    }
}
