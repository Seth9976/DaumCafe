package com.google.gson.internal.bind;

import com.google.gson.ToNumberPolicy;
import com.google.gson.TypeAdapter;
import com.google.gson.d;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.stream.JsonToken;
import com.google.gson.u;
import com.google.gson.v;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import v6.b;
import v6.c;

public final class ObjectTypeAdapter extends TypeAdapter {
    public final d a;
    public final u b;
    public static final v c;

    static {
        ObjectTypeAdapter.c = new ObjectTypeAdapter.1(ToNumberPolicy.DOUBLE);
    }

    public ObjectTypeAdapter(d d0, u u0) {
        super();
        this.a = d0;
        this.b = u0;
    }

    public final Serializable a(b b0, JsonToken jsonToken0) {
        switch(i.a[jsonToken0.ordinal()]) {
            case 3: {
                return b0.nextString();
            }
            case 4: {
                return this.b.readNumber(b0);
            }
            case 5: {
                return Boolean.valueOf(b0.nextBoolean());
            }
            case 6: {
                b0.nextNull();
                return null;
            }
            default: {
                throw new IllegalStateException("Unexpected token: " + jsonToken0);
            }
        }
    }

    public static Serializable b(b b0, JsonToken jsonToken0) {
        switch(i.a[jsonToken0.ordinal()]) {
            case 1: {
                b0.beginArray();
                return new ArrayList();
            }
            case 2: {
                b0.beginObject();
                return new LinkedTreeMap();
            }
            default: {
                return null;
            }
        }
    }

    public static v getFactory(u u0) {
        return u0 == ToNumberPolicy.DOUBLE ? ObjectTypeAdapter.c : new ObjectTypeAdapter.1(u0);
    }

    @Override  // com.google.gson.TypeAdapter
    public Object read(b b0) {
        JsonToken jsonToken0 = b0.peek();
        Object object0 = ObjectTypeAdapter.b(b0, jsonToken0);
        if(object0 == null) {
            return this.a(b0, jsonToken0);
        }
        ArrayDeque arrayDeque0 = new ArrayDeque();
        while(true) {
            if(b0.hasNext()) {
                String s = object0 instanceof Map ? b0.nextName() : null;
                JsonToken jsonToken1 = b0.peek();
                Serializable serializable0 = ObjectTypeAdapter.b(b0, jsonToken1);
                boolean z = serializable0 != null;
                if(serializable0 == null) {
                    serializable0 = this.a(b0, jsonToken1);
                }
                if(object0 instanceof List) {
                    ((List)object0).add(serializable0);
                }
                else {
                    ((Map)object0).put(s, serializable0);
                }
                if(!z) {
                    continue;
                }
                arrayDeque0.addLast(object0);
                object0 = serializable0;
            }
            else {
                if(object0 instanceof List) {
                    b0.endArray();
                }
                else {
                    b0.endObject();
                }
                if(arrayDeque0.isEmpty()) {
                    break;
                }
                object0 = arrayDeque0.removeLast();
            }
        }
        return object0;
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(c c0, Object object0) {
        if(object0 == null) {
            c0.nullValue();
            return;
        }
        Class class0 = object0.getClass();
        TypeAdapter typeAdapter0 = this.a.getAdapter(class0);
        if(typeAdapter0 instanceof ObjectTypeAdapter) {
            c0.beginObject();
            c0.endObject();
            return;
        }
        typeAdapter0.write(c0, object0);
    }
}

