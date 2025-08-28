package com.google.gson;

import com.google.gson.internal.bind.SerializationDelegatingTypeAdapter;
import v6.b;
import v6.c;

class Gson.FutureTypeAdapter extends SerializationDelegatingTypeAdapter {
    public TypeAdapter a;

    public Gson.FutureTypeAdapter() {
        super();
        this.a = null;
    }

    @Override  // com.google.gson.internal.bind.SerializationDelegatingTypeAdapter
    public TypeAdapter getSerializationDelegate() {
        TypeAdapter typeAdapter0 = this.a;
        if(typeAdapter0 == null) {
            throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        }
        return typeAdapter0;
    }

    @Override  // com.google.gson.TypeAdapter
    public Object read(b b0) {
        TypeAdapter typeAdapter0 = this.a;
        if(typeAdapter0 == null) {
            throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        }
        return typeAdapter0.read(b0);
    }

    public void setDelegate(TypeAdapter typeAdapter0) {
        if(this.a != null) {
            throw new AssertionError("Delegate is already set");
        }
        this.a = typeAdapter0;
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(c c0, Object object0) {
        TypeAdapter typeAdapter0 = this.a;
        if(typeAdapter0 == null) {
            throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        }
        typeAdapter0.write(c0, object0);
    }
}

