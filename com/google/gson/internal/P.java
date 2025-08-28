package com.google.gson.internal;

import com.google.gson.JsonIOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.EnumSet;

public final class p implements F {
    public final Type a;

    public p(Type type0) {
        super();
        this.a = type0;
    }

    @Override  // com.google.gson.internal.F
    public Object construct() {
        Type type0 = this.a;
        if(!(type0 instanceof ParameterizedType)) {
            throw new JsonIOException("Invalid EnumSet type: " + type0.toString());
        }
        Type type1 = ((ParameterizedType)type0).getActualTypeArguments()[0];
        if(!(type1 instanceof Class)) {
            throw new JsonIOException("Invalid EnumSet type: " + type0.toString());
        }
        return EnumSet.noneOf(((Class)type1));
    }
}

