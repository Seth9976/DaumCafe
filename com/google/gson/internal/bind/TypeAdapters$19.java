package com.google.gson.internal.bind;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonToken;
import v6.b;
import v6.c;

class TypeAdapters.19 extends TypeAdapter {
    public TypeAdapters.19() {
        super();
    }

    @Override  // com.google.gson.TypeAdapter
    public Object read(b b0) {
        return this.read(b0);
    }

    public StringBuilder read(b b0) {
        if(b0.peek() == JsonToken.NULL) {
            b0.nextNull();
            return null;
        }
        return new StringBuilder(b0.nextString());
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(c c0, Object object0) {
        this.write(c0, ((StringBuilder)object0));
    }

    public void write(c c0, StringBuilder stringBuilder0) {
        c0.value((stringBuilder0 == null ? null : stringBuilder0.toString()));
    }
}

