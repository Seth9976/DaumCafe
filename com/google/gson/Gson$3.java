package com.google.gson;

import com.google.gson.stream.JsonToken;
import v6.b;
import v6.c;

class Gson.3 extends TypeAdapter {
    public Gson.3() {
        super();
    }

    public Number read(b b0) {
        if(b0.peek() == JsonToken.NULL) {
            b0.nextNull();
            return null;
        }
        return b0.nextLong();
    }

    @Override  // com.google.gson.TypeAdapter
    public Object read(b b0) {
        return this.read(b0);
    }

    public void write(c c0, Number number0) {
        if(number0 == null) {
            c0.nullValue();
            return;
        }
        c0.value(number0.toString());
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(c c0, Object object0) {
        this.write(c0, ((Number)object0));
    }
}

