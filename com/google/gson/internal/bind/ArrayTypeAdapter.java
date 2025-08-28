package com.google.gson.internal.bind;

import com.google.gson.TypeAdapter;
import com.google.gson.d;
import com.google.gson.internal.b;
import com.google.gson.stream.JsonToken;
import com.google.gson.v;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import u6.a;
import v6.c;

public final class ArrayTypeAdapter extends TypeAdapter {
    public static final v FACTORY;
    public final Class a;
    public final TypeAdapter b;

    static {
        ArrayTypeAdapter.FACTORY = new v() {
            {
                super();
            }

            @Override  // com.google.gson.v
            public TypeAdapter create(d d0, a a0) {
                Type type0 = a0.getType();
                if(!(type0 instanceof GenericArrayType) && (!(type0 instanceof Class) || !((Class)type0).isArray())) {
                    return null;
                }
                Type type1 = b.getArrayComponentType(type0);
                return new ArrayTypeAdapter(d0, d0.getAdapter(a.get(type1)), b.getRawType(type1));
            }
        };
    }

    public ArrayTypeAdapter(d d0, TypeAdapter typeAdapter0, Class class0) {
        super();
        this.b = new TypeAdapterRuntimeTypeWrapper(d0, typeAdapter0, class0);
        this.a = class0;
    }

    @Override  // com.google.gson.TypeAdapter
    public Object read(v6.b b0) {
        if(b0.peek() == JsonToken.NULL) {
            b0.nextNull();
            return null;
        }
        ArrayList arrayList0 = new ArrayList();
        b0.beginArray();
        while(b0.hasNext()) {
            arrayList0.add(this.b.read(b0));
        }
        b0.endArray();
        int v = arrayList0.size();
        Class class0 = this.a;
        if(class0.isPrimitive()) {
            Object object0 = Array.newInstance(class0, v);
            for(int v1 = 0; v1 < v; ++v1) {
                Array.set(object0, v1, arrayList0.get(v1));
            }
            return object0;
        }
        return arrayList0.toArray(((Object[])Array.newInstance(class0, v)));
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(c c0, Object object0) {
        if(object0 == null) {
            c0.nullValue();
            return;
        }
        c0.beginArray();
        int v = Array.getLength(object0);
        for(int v1 = 0; v1 < v; ++v1) {
            Object object1 = Array.get(object0, v1);
            this.b.write(c0, object1);
        }
        c0.endArray();
    }
}

