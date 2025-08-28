package com.google.gson.internal.bind;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonToken;
import v6.b;
import v6.c;

class TypeAdapters.15 extends TypeAdapter {
    public TypeAdapters.15() {
        super();
    }

    @Override  // com.google.gson.TypeAdapter
    public Object read(b b0) {
        return this.read(b0);
    }

    public String read(b b0) {
        JsonToken jsonToken0 = b0.peek();
        if(jsonToken0 == JsonToken.NULL) {
            b0.nextNull();
            return null;
        }
        return jsonToken0 == JsonToken.BOOLEAN ? Boolean.toString(b0.nextBoolean()) : b0.nextString();
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(c c0, Object object0) {
        this.write(c0, ((String)object0));
    }

    public void write(c c0, String s) {
        c0.value(s);
    }
}

