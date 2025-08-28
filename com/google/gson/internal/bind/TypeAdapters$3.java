package com.google.gson.internal.bind;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonToken;
import v6.b;
import v6.c;

class TypeAdapters.3 extends TypeAdapter {
    public TypeAdapters.3() {
        super();
    }

    public Boolean read(b b0) {
        JsonToken jsonToken0 = b0.peek();
        if(jsonToken0 == JsonToken.NULL) {
            b0.nextNull();
            return null;
        }
        return jsonToken0 == JsonToken.STRING ? Boolean.valueOf(Boolean.parseBoolean(b0.nextString())) : Boolean.valueOf(b0.nextBoolean());
    }

    @Override  // com.google.gson.TypeAdapter
    public Object read(b b0) {
        return this.read(b0);
    }

    public void write(c c0, Boolean boolean0) {
        c0.value(boolean0);
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(c c0, Object object0) {
        this.write(c0, ((Boolean)object0));
    }
}

