package com.google.gson.internal.bind;

import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerArray;
import v6.b;
import v6.c;

class TypeAdapters.10 extends TypeAdapter {
    public TypeAdapters.10() {
        super();
    }

    @Override  // com.google.gson.TypeAdapter
    public Object read(b b0) {
        return this.read(b0);
    }

    public AtomicIntegerArray read(b b0) {
        ArrayList arrayList0 = new ArrayList();
        b0.beginArray();
        while(b0.hasNext()) {
            try {
                arrayList0.add(b0.nextInt());
            }
            catch(NumberFormatException numberFormatException0) {
                throw new JsonSyntaxException(numberFormatException0);
            }
        }
        b0.endArray();
        int v = arrayList0.size();
        AtomicIntegerArray atomicIntegerArray0 = new AtomicIntegerArray(v);
        for(int v1 = 0; v1 < v; ++v1) {
            atomicIntegerArray0.set(v1, ((int)(((Integer)arrayList0.get(v1)))));
        }
        return atomicIntegerArray0;
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(c c0, Object object0) {
        this.write(c0, ((AtomicIntegerArray)object0));
    }

    public void write(c c0, AtomicIntegerArray atomicIntegerArray0) {
        c0.beginArray();
        int v = atomicIntegerArray0.length();
        for(int v1 = 0; v1 < v; ++v1) {
            c0.value(((long)atomicIntegerArray0.get(v1)));
        }
        c0.endArray();
    }
}

