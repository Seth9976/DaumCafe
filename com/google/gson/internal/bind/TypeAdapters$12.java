package com.google.gson.internal.bind;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonToken;
import v6.b;
import v6.c;

class TypeAdapters.12 extends TypeAdapter {
    public TypeAdapters.12() {
        super();
    }

    public Number read(b b0) {
        if(b0.peek() == JsonToken.NULL) {
            b0.nextNull();
            return null;
        }
        return (float)b0.nextDouble();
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
        if(!(number0 instanceof Float)) {
            number0 = number0.floatValue();
        }
        c0.value(number0);
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(c c0, Object object0) {
        this.write(c0, ((Number)object0));
    }
}

