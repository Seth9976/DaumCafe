package com.google.gson.internal.bind;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonToken;
import java.net.URL;
import v6.b;
import v6.c;

class TypeAdapters.21 extends TypeAdapter {
    public TypeAdapters.21() {
        super();
    }

    @Override  // com.google.gson.TypeAdapter
    public Object read(b b0) {
        return this.read(b0);
    }

    public URL read(b b0) {
        if(b0.peek() == JsonToken.NULL) {
            b0.nextNull();
            return null;
        }
        String s = b0.nextString();
        return "null".equals(s) ? null : new URL(s);
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(c c0, Object object0) {
        this.write(c0, ((URL)object0));
    }

    public void write(c c0, URL uRL0) {
        c0.value((uRL0 == null ? null : uRL0.toExternalForm()));
    }
}

