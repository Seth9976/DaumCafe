package com.google.gson.internal.bind;

import com.google.gson.TypeAdapter;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.stream.JsonToken;
import v6.b;
import v6.c;

class TypeAdapters.18 extends TypeAdapter {
    public TypeAdapters.18() {
        super();
    }

    public LazilyParsedNumber read(b b0) {
        if(b0.peek() == JsonToken.NULL) {
            b0.nextNull();
            return null;
        }
        return new LazilyParsedNumber(b0.nextString());
    }

    @Override  // com.google.gson.TypeAdapter
    public Object read(b b0) {
        return this.read(b0);
    }

    public void write(c c0, LazilyParsedNumber lazilyParsedNumber0) {
        c0.value(lazilyParsedNumber0);
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(c c0, Object object0) {
        this.write(c0, ((LazilyParsedNumber)object0));
    }
}

