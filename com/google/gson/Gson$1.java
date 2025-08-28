package com.google.gson;

import com.google.gson.stream.JsonToken;
import v6.b;
import v6.c;

class Gson.1 extends TypeAdapter {
    public Double read(b b0) {
        if(b0.peek() == JsonToken.NULL) {
            b0.nextNull();
            return null;
        }
        return b0.nextDouble();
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
        double f = number0.doubleValue();
        d.a(f);
        c0.value(f);
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(c c0, Object object0) {
        this.write(c0, ((Number)object0));
    }
}

