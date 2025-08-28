package com.google.gson.internal.bind;

import com.google.gson.TypeAdapter;
import com.google.gson.f;
import com.google.gson.i;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.j;
import com.google.gson.k;
import com.google.gson.m;
import com.google.gson.stream.JsonToken;
import java.util.ArrayDeque;
import java.util.Map.Entry;
import v6.b;
import v6.c;

class TypeAdapters.28 extends TypeAdapter {
    public TypeAdapters.28() {
        super();
    }

    public static i a(b b0, JsonToken jsonToken0) {
        switch(l.a[jsonToken0.ordinal()]) {
            case 1: {
                return new m(new LazilyParsedNumber(b0.nextString()));
            }
            case 2: {
                return new m(b0.nextString());
            }
            case 3: {
                return new m(Boolean.valueOf(b0.nextBoolean()));
            }
            case 6: {
                b0.nextNull();
                return j.INSTANCE;
            }
            default: {
                throw new IllegalStateException("Unexpected token: " + jsonToken0);
            }
        }
    }

    public static i b(b b0, JsonToken jsonToken0) {
        switch(l.a[jsonToken0.ordinal()]) {
            case 4: {
                b0.beginArray();
                return new f();
            }
            case 5: {
                b0.beginObject();
                return new k();
            }
            default: {
                return null;
            }
        }
    }

    public i read(b b0) {
        if(b0 instanceof e) {
            JsonToken jsonToken0 = ((e)b0).peek();
            if(jsonToken0 == JsonToken.NAME || jsonToken0 == JsonToken.END_ARRAY || jsonToken0 == JsonToken.END_OBJECT || jsonToken0 == JsonToken.END_DOCUMENT) {
                throw new IllegalStateException("Unexpected " + jsonToken0 + " when reading a JsonElement.");
            }
            i i0 = (i)((e)b0).t();
            ((e)b0).skipValue();
            return i0;
        }
        JsonToken jsonToken1 = b0.peek();
        i i1 = TypeAdapters.28.b(b0, jsonToken1);
        if(i1 == null) {
            return TypeAdapters.28.a(b0, jsonToken1);
        }
        ArrayDeque arrayDeque0 = new ArrayDeque();
        while(true) {
            if(b0.hasNext()) {
                String s = i1 instanceof k ? b0.nextName() : null;
                JsonToken jsonToken2 = b0.peek();
                i i2 = TypeAdapters.28.b(b0, jsonToken2);
                boolean z = i2 != null;
                if(i2 == null) {
                    i2 = TypeAdapters.28.a(b0, jsonToken2);
                }
                if(i1 instanceof f) {
                    ((f)i1).add(i2);
                }
                else {
                    ((k)i1).add(s, i2);
                }
                if(!z) {
                    continue;
                }
                arrayDeque0.addLast(i1);
                i1 = i2;
            }
            else {
                if(i1 instanceof f) {
                    b0.endArray();
                }
                else {
                    b0.endObject();
                }
                if(arrayDeque0.isEmpty()) {
                    break;
                }
                i1 = (i)arrayDeque0.removeLast();
            }
        }
        return i1;
    }

    @Override  // com.google.gson.TypeAdapter
    public Object read(b b0) {
        return this.read(b0);
    }

    public void write(c c0, i i0) {
        if(i0 != null && !i0.isJsonNull()) {
            if(i0.isJsonPrimitive()) {
                m m0 = i0.getAsJsonPrimitive();
                if(m0.isNumber()) {
                    c0.value(m0.getAsNumber());
                    return;
                }
                if(m0.isBoolean()) {
                    c0.value(m0.getAsBoolean());
                    return;
                }
                c0.value(m0.getAsString());
                return;
            }
            if(i0.isJsonArray()) {
                c0.beginArray();
                for(Object object0: i0.getAsJsonArray()) {
                    this.write(c0, ((i)object0));
                }
                c0.endArray();
                return;
            }
            if(!i0.isJsonObject()) {
                throw new IllegalArgumentException("Couldn\'t write " + i0.getClass());
            }
            c0.beginObject();
            for(Object object1: i0.getAsJsonObject().entrySet()) {
                c0.name(((String)((Map.Entry)object1).getKey()));
                this.write(c0, ((i)((Map.Entry)object1).getValue()));
            }
            c0.endObject();
            return;
        }
        c0.nullValue();
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(c c0, Object object0) {
        this.write(c0, ((i)object0));
    }
}

