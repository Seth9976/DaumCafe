package com.google.gson;

import java.util.concurrent.atomic.AtomicLong;
import v6.b;
import v6.c;

class Gson.4 extends TypeAdapter {
    public final TypeAdapter a;

    public Gson.4(TypeAdapter typeAdapter0) {
        this.a = typeAdapter0;
        super();
    }

    @Override  // com.google.gson.TypeAdapter
    public Object read(b b0) {
        return this.read(b0);
    }

    public AtomicLong read(b b0) {
        return new AtomicLong(((Number)this.a.read(b0)).longValue());
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(c c0, Object object0) {
        this.write(c0, ((AtomicLong)object0));
    }

    public void write(c c0, AtomicLong atomicLong0) {
        Long long0 = atomicLong0.get();
        this.a.write(c0, long0);
    }
}

