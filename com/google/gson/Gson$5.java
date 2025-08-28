package com.google.gson;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLongArray;
import v6.b;
import v6.c;

class Gson.5 extends TypeAdapter {
    public final TypeAdapter a;

    public Gson.5(TypeAdapter typeAdapter0) {
        this.a = typeAdapter0;
        super();
    }

    @Override  // com.google.gson.TypeAdapter
    public Object read(b b0) {
        return this.read(b0);
    }

    public AtomicLongArray read(b b0) {
        ArrayList arrayList0 = new ArrayList();
        b0.beginArray();
        while(b0.hasNext()) {
            arrayList0.add(((Number)this.a.read(b0)).longValue());
        }
        b0.endArray();
        int v = arrayList0.size();
        AtomicLongArray atomicLongArray0 = new AtomicLongArray(v);
        for(int v1 = 0; v1 < v; ++v1) {
            atomicLongArray0.set(v1, ((long)(((Long)arrayList0.get(v1)))));
        }
        return atomicLongArray0;
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(c c0, Object object0) {
        this.write(c0, ((AtomicLongArray)object0));
    }

    public void write(c c0, AtomicLongArray atomicLongArray0) {
        c0.beginArray();
        int v = atomicLongArray0.length();
        for(int v1 = 0; v1 < v; ++v1) {
            Long long0 = atomicLongArray0.get(v1);
            this.a.write(c0, long0);
        }
        c0.endArray();
    }
}

