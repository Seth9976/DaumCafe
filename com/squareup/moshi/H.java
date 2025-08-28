package com.squareup.moshi;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.Set;

public final class h implements B {
    @Override  // com.squareup.moshi.B
    public C create(Type type0, Set set0, h0 h00) {
        Type type1;
        if(type0 instanceof GenericArrayType) {
            type1 = ((GenericArrayType)type0).getGenericComponentType();
        }
        else if(type0 instanceof Class) {
            type1 = ((Class)type0).getComponentType();
        }
        else {
            type1 = null;
        }
        if(type1 == null) {
            return null;
        }
        return set0.isEmpty() ? new i(y0.getRawType(type1), h00.adapter(type1)).nullSafe() : null;
    }
}

