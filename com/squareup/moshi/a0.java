package com.squareup.moshi;

import e7.f;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

public final class a0 implements B {
    @Override  // com.squareup.moshi.B
    public C create(Type type0, Set set0, h0 h00) {
        if(!set0.isEmpty()) {
            return null;
        }
        Class class0 = y0.getRawType(type0);
        Class class1 = Map.class;
        if(class0 != class1) {
            return null;
        }
        if(type0 == Properties.class) {
            return new b0(h00, String.class, String.class).nullSafe();
        }
        if(!class1.isAssignableFrom(class0)) {
            throw new IllegalArgumentException();
        }
        Type type1 = f.resolve(type0, class0, f.getGenericSupertype(type0, class0, class1));
        if(type1 instanceof ParameterizedType) {
            Type[] arr_type = ((ParameterizedType)type1).getActualTypeArguments();
            return new b0(h00, arr_type[0], arr_type[1]).nullSafe();
        }
        return new b0(h00, Object.class, Object.class).nullSafe();
    }
}

