package com.google.gson.internal.bind;

import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import java.util.concurrent.atomic.AtomicInteger;
import v6.b;
import v6.c;

class TypeAdapters.8 extends TypeAdapter {
    public TypeAdapters.8() {
        super();
    }

    @Override  // com.google.gson.TypeAdapter
    public Object read(b b0) {
        return this.read(b0);
    }

    public AtomicInteger read(b b0) {
        try {
            return new AtomicInteger(b0.nextInt());
        }
        catch(NumberFormatException numberFormatException0) {
            throw new JsonSyntaxException(numberFormatException0);
        }
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(c c0, Object object0) {
        this.write(c0, ((AtomicInteger)object0));
    }

    public void write(c c0, AtomicInteger atomicInteger0) {
        c0.value(((long)atomicInteger0.get()));
    }
}

