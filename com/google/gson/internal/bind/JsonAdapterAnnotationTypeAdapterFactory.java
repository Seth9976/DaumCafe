package com.google.gson.internal.bind;

import com.google.gson.TypeAdapter;
import com.google.gson.d;
import com.google.gson.h;
import com.google.gson.internal.u;
import com.google.gson.v;
import r6.b;
import u6.a;

public final class JsonAdapterAnnotationTypeAdapterFactory implements v {
    public final u b;

    public JsonAdapterAnnotationTypeAdapterFactory(u u0) {
        super();
        this.b = u0;
    }

    public static TypeAdapter a(u u0, d d0, a a0, b b0) {
        TypeAdapter typeAdapter0;
        Object object0 = u0.get(a.get(b0.value())).construct();
        boolean z = b0.nullSafe();
        if(object0 instanceof TypeAdapter) {
            typeAdapter0 = (TypeAdapter)object0;
            return typeAdapter0 == null || !z ? typeAdapter0 : typeAdapter0.nullSafe();
        }
        if(object0 instanceof v) {
            typeAdapter0 = ((v)object0).create(d0, a0);
            return typeAdapter0 == null || !z ? typeAdapter0 : typeAdapter0.nullSafe();
        }
        if(!(object0 instanceof h)) {
            throw new IllegalArgumentException("Invalid attempt to bind an instance of " + object0.getClass().getName() + " as a @JsonAdapter for " + a0.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
        }
        return new TreeTypeAdapter(null, ((h)object0), d0, a0, null, z);
    }

    @Override  // com.google.gson.v
    public TypeAdapter create(d d0, a a0) {
        b b0 = (b)a0.getRawType().getAnnotation(b.class);
        return b0 == null ? null : JsonAdapterAnnotationTypeAdapterFactory.a(this.b, d0, a0, b0);
    }
}

