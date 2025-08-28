package com.google.gson.internal.bind;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonToken;
import v6.b;
import v6.c;

class TypeAdapters.20 extends TypeAdapter {
    public TypeAdapters.20() {
        super();
    }

    @Override  // com.google.gson.TypeAdapter
    public Object read(b b0) {
        return this.read(b0);
    }

    public StringBuffer read(b b0) {
        if(b0.peek() == JsonToken.NULL) {
            b0.nextNull();
            return null;
        }
        return new StringBuffer(b0.nextString());
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(c c0, Object object0) {
        this.write(c0, ((StringBuffer)object0));
    }

    public void write(c c0, StringBuffer stringBuffer0) {
        c0.value((stringBuffer0 == null ? null : stringBuffer0.toString()));
    }
}

