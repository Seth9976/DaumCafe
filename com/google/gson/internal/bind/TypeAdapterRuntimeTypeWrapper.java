package com.google.gson.internal.bind;

import com.google.gson.TypeAdapter;
import com.google.gson.d;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import u6.a;
import v6.b;
import v6.c;

final class TypeAdapterRuntimeTypeWrapper extends TypeAdapter {
    public final d a;
    public final TypeAdapter b;
    public final Type c;

    public TypeAdapterRuntimeTypeWrapper(d d0, TypeAdapter typeAdapter0, Type type0) {
        super();
        this.a = d0;
        this.b = typeAdapter0;
        this.c = type0;
    }

    @Override  // com.google.gson.TypeAdapter
    public Object read(b b0) {
        return this.b.read(b0);
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(c c0, Object object0) {
        Type type0 = this.c;
        Type type1 = object0 == null || !(type0 instanceof Class) && !(type0 instanceof TypeVariable) ? type0 : object0.getClass();
        TypeAdapter typeAdapter0 = this.b;
        if(type1 != type0) {
            a a0 = a.get(type1);
            TypeAdapter typeAdapter1 = this.a.getAdapter(a0);
            if(typeAdapter1 instanceof Adapter) {
                TypeAdapter typeAdapter2;
                for(typeAdapter2 = typeAdapter0; typeAdapter2 instanceof SerializationDelegatingTypeAdapter; typeAdapter2 = typeAdapter3) {
                    TypeAdapter typeAdapter3 = ((SerializationDelegatingTypeAdapter)typeAdapter2).getSerializationDelegate();
                    if(typeAdapter3 == typeAdapter2) {
                        break;
                    }
                }
                if(typeAdapter2 instanceof Adapter) {
                    typeAdapter0 = typeAdapter1;
                }
            }
            else {
                typeAdapter0 = typeAdapter1;
            }
        }
        typeAdapter0.write(c0, object0);
    }
}

