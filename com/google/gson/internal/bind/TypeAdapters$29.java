package com.google.gson.internal.bind;

import com.google.gson.TypeAdapter;
import com.google.gson.d;
import com.google.gson.v;
import u6.a;

class TypeAdapters.29 implements v {
    public TypeAdapters.29() {
        super();
    }

    @Override  // com.google.gson.v
    public TypeAdapter create(d d0, a a0) {
        Class class0 = a0.getRawType();
        if(Enum.class.isAssignableFrom(class0) && class0 != Enum.class) {
            if(!class0.isEnum()) {
                class0 = class0.getSuperclass();
            }
            return new TypeAdapters.EnumTypeAdapter(class0);
        }
        return null;
    }
}

