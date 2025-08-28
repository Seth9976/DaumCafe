package com.google.gson.internal.bind;

import com.google.gson.TypeAdapter;
import v6.b;
import v6.c;

class TypeAdapters.1 extends TypeAdapter {
    public TypeAdapters.1() {
        super();
    }

    public Class read(b b0) {
        throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
    }

    @Override  // com.google.gson.TypeAdapter
    public Object read(b b0) {
        return this.read(b0);
    }

    public void write(c c0, Class class0) {
        throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + class0.getName() + ". Forgot to register a type adapter?");
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(c c0, Object object0) {
        this.write(c0, ((Class)object0));
    }
}

