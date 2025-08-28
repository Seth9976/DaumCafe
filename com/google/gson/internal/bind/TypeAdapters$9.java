package com.google.gson.internal.bind;

import com.google.gson.TypeAdapter;
import java.util.concurrent.atomic.AtomicBoolean;
import v6.b;
import v6.c;

class TypeAdapters.9 extends TypeAdapter {
    public TypeAdapters.9() {
        super();
    }

    @Override  // com.google.gson.TypeAdapter
    public Object read(b b0) {
        return this.read(b0);
    }

    public AtomicBoolean read(b b0) {
        return new AtomicBoolean(b0.nextBoolean());
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(c c0, Object object0) {
        this.write(c0, ((AtomicBoolean)object0));
    }

    public void write(c c0, AtomicBoolean atomicBoolean0) {
        c0.value(atomicBoolean0.get());
    }
}

