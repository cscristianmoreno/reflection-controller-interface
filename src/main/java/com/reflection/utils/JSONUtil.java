package com.reflection.utils;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

import org.json.JSONException;
import org.json.JSONObject;

public abstract class JSONUtil {

    // private final ObjectMApper
    
    public static boolean isJson(final String object) {
        try {
            new JSONObject(object);
            return true;
        }
        catch (JSONException e) {
            return false;
        }
    }

    public static <T> String objectToString(final T instance) throws Exception {
        Class<?> clazz = instance.getClass();
        Field[] fields = clazz.getDeclaredFields();

        String fieldName = null;
        T fieldValue = null;
        Map<String, T> property = new HashMap<>();
        JSONObject jsonObject = new JSONObject();

        for (Field field: fields) {
            field.setAccessible(true);
            fieldName = field.getName();
            fieldValue = (T) field.get(instance);
            jsonObject.put(fieldName, fieldValue);
        }

        return jsonObject.toString();
    }
}
