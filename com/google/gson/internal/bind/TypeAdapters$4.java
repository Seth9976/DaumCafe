package com.google.gson.internal.bind;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonToken;
import v6.b;
import v6.c;

class TypeAdapters.4 extends TypeAdapter {
    public TypeAdapters.4() {
        super();
    }

    public Boolean read(b b0) {
        if(b0.peek() == JsonToken.NULL) {
            b0.nextNull();
            return null;
        }
        return Boolean.valueOf(b0.nextString());
    }

    @Override  // com.google.gson.TypeAdapter
    public Object read(b b0) {
        return this.read(b0);
    }

    public void write(c c0, Boolean boolean0) {
        c0.value((boolean0 == null ? "null" : boolean0.toString()));
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(c c0, Object object0) {
        this.write(c0, ((Boolean)object0));
    }
}

