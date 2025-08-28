package com.google.gson.internal.bind;

import com.google.gson.f;
import com.google.gson.i;
import com.google.gson.j;
import com.google.gson.k;
import com.google.gson.m;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map.Entry;
import v6.b;

public final class e extends b {
    public Object[] q;
    public int r;
    public String[] s;
    public int[] t;
    public static final c u;
    public static final Object v;

    static {
        e.u = new c();
        e.v = new Object();
    }

    public e(i i0) {
        super(e.u);
        this.q = new Object[0x20];
        this.r = 0;
        this.s = new String[0x20];
        this.t = new int[0x20];
        this.v(i0);
    }

    @Override  // v6.b
    public void beginArray() {
        this.p(JsonToken.BEGIN_ARRAY);
        this.v(((f)this.t()).iterator());
        this.t[this.r - 1] = 0;
    }

    @Override  // v6.b
    public void beginObject() {
        this.p(JsonToken.BEGIN_OBJECT);
        this.v(((k)this.t()).entrySet().iterator());
    }

    @Override  // v6.b
    public void close() {
        this.q = new Object[]{e.v};
        this.r = 1;
    }

    @Override  // v6.b
    public void endArray() {
        this.p(JsonToken.END_ARRAY);
        this.u();
        this.u();
        int v = this.r;
        if(v > 0) {
            ++this.t[v - 1];
        }
    }

    @Override  // v6.b
    public void endObject() {
        this.p(JsonToken.END_OBJECT);
        this.s[this.r - 1] = null;
        this.u();
        this.u();
        int v = this.r;
        if(v > 0) {
            ++this.t[v - 1];
        }
    }

    @Override  // v6.b
    public String getPath() {
        return this.q(false);
    }

    @Override  // v6.b
    public String getPreviousPath() {
        return this.q(true);
    }

    @Override  // v6.b
    public boolean hasNext() {
        JsonToken jsonToken0 = this.peek();
        return jsonToken0 != JsonToken.END_OBJECT && jsonToken0 != JsonToken.END_ARRAY && jsonToken0 != JsonToken.END_DOCUMENT;
    }

    @Override  // v6.b
    public boolean nextBoolean() {
        this.p(JsonToken.BOOLEAN);
        boolean z = ((m)this.u()).getAsBoolean();
        int v = this.r;
        if(v > 0) {
            ++this.t[v - 1];
        }
        return z;
    }

    @Override  // v6.b
    public double nextDouble() {
        JsonToken jsonToken0 = this.peek();
        JsonToken jsonToken1 = JsonToken.NUMBER;
        if(jsonToken0 != jsonToken1 && jsonToken0 != JsonToken.STRING) {
            throw new IllegalStateException("Expected " + jsonToken1 + " but was " + jsonToken0 + this.r());
        }
        double f = ((m)this.t()).getAsDouble();
        if(!this.isLenient() && (Double.isNaN(f) || Double.isInfinite(f))) {
            throw new MalformedJsonException("JSON forbids NaN and infinities: " + f);
        }
        this.u();
        int v = this.r;
        if(v > 0) {
            ++this.t[v - 1];
        }
        return f;
    }

    @Override  // v6.b
    public int nextInt() {
        JsonToken jsonToken0 = this.peek();
        JsonToken jsonToken1 = JsonToken.NUMBER;
        if(jsonToken0 != jsonToken1 && jsonToken0 != JsonToken.STRING) {
            throw new IllegalStateException("Expected " + jsonToken1 + " but was " + jsonToken0 + this.r());
        }
        int v = ((m)this.t()).getAsInt();
        this.u();
        int v1 = this.r;
        if(v1 > 0) {
            ++this.t[v1 - 1];
        }
        return v;
    }

    @Override  // v6.b
    public long nextLong() {
        JsonToken jsonToken0 = this.peek();
        JsonToken jsonToken1 = JsonToken.NUMBER;
        if(jsonToken0 != jsonToken1 && jsonToken0 != JsonToken.STRING) {
            throw new IllegalStateException("Expected " + jsonToken1 + " but was " + jsonToken0 + this.r());
        }
        long v = ((m)this.t()).getAsLong();
        this.u();
        int v1 = this.r;
        if(v1 > 0) {
            ++this.t[v1 - 1];
        }
        return v;
    }

    @Override  // v6.b
    public String nextName() {
        return this.s(false);
    }

    @Override  // v6.b
    public void nextNull() {
        this.p(JsonToken.NULL);
        this.u();
        int v = this.r;
        if(v > 0) {
            ++this.t[v - 1];
        }
    }

    @Override  // v6.b
    public String nextString() {
        JsonToken jsonToken0 = this.peek();
        JsonToken jsonToken1 = JsonToken.STRING;
        if(jsonToken0 != jsonToken1 && jsonToken0 != JsonToken.NUMBER) {
            throw new IllegalStateException("Expected " + jsonToken1 + " but was " + jsonToken0 + this.r());
        }
        String s = ((m)this.u()).getAsString();
        int v = this.r;
        if(v > 0) {
            ++this.t[v - 1];
        }
        return s;
    }

    public final void p(JsonToken jsonToken0) {
        if(this.peek() != jsonToken0) {
            throw new IllegalStateException("Expected " + jsonToken0 + " but was " + this.peek() + this.r());
        }
    }

    @Override  // v6.b
    public JsonToken peek() {
        if(this.r == 0) {
            return JsonToken.END_DOCUMENT;
        }
        Object object0 = this.t();
        if(object0 instanceof Iterator) {
            boolean z = this.q[this.r - 2] instanceof k;
            if(((Iterator)object0).hasNext()) {
                if(z) {
                    return JsonToken.NAME;
                }
                Object object1 = ((Iterator)object0).next();
                this.v(object1);
                return this.peek();
            }
            return z ? JsonToken.END_OBJECT : JsonToken.END_ARRAY;
        }
        if(object0 instanceof k) {
            return JsonToken.BEGIN_OBJECT;
        }
        if(object0 instanceof f) {
            return JsonToken.BEGIN_ARRAY;
        }
        if(object0 instanceof m) {
            if(((m)object0).isString()) {
                return JsonToken.STRING;
            }
            if(((m)object0).isBoolean()) {
                return JsonToken.BOOLEAN;
            }
            if(!((m)object0).isNumber()) {
                throw new AssertionError();
            }
            return JsonToken.NUMBER;
        }
        if(object0 instanceof j) {
            return JsonToken.NULL;
        }
        if(object0 != e.v) {
            throw new MalformedJsonException("Custom JsonElement subclass " + object0.getClass().getName() + " is not supported");
        }
        throw new IllegalStateException("JsonReader is closed");
    }

    public void promoteNameToValue() {
        this.p(JsonToken.NAME);
        Object object0 = ((Iterator)this.t()).next();
        this.v(((Map.Entry)object0).getValue());
        this.v(new m(((String)((Map.Entry)object0).getKey())));
    }

    public final String q(boolean z) {
        StringBuilder stringBuilder0 = new StringBuilder("$");
        for(int v = 0; true; ++v) {
            int v1 = this.r;
            if(v >= v1) {
                break;
            }
            Object[] arr_object = this.q;
            Object object0 = arr_object[v];
            if(object0 instanceof f) {
                ++v;
                if(v < v1 && arr_object[v] instanceof Iterator) {
                    int v2 = this.t[v];
                    if(z && v2 > 0 && (v == v1 - 1 || v == v1 - 2)) {
                        --v2;
                    }
                    stringBuilder0.append('[');
                    stringBuilder0.append(v2);
                    stringBuilder0.append(']');
                }
            }
            else if(object0 instanceof k) {
                ++v;
                if(v < v1 && arr_object[v] instanceof Iterator) {
                    stringBuilder0.append('.');
                    String s = this.s[v];
                    if(s != null) {
                        stringBuilder0.append(s);
                    }
                }
            }
        }
        return stringBuilder0.toString();
    }

    public final String r() {
        return " at path " + this.getPath();
    }

    public final String s(boolean z) {
        this.p(JsonToken.NAME);
        Object object0 = ((Iterator)this.t()).next();
        String s = (String)((Map.Entry)object0).getKey();
        this.s[this.r - 1] = z ? "<skipped>" : s;
        this.v(((Map.Entry)object0).getValue());
        return s;
    }

    @Override  // v6.b
    public void skipValue() {
        switch(d.a[this.peek().ordinal()]) {
            case 1: {
                this.s(true);
                break;
            }
            case 2: {
                this.endArray();
                return;
            }
            case 3: {
                this.endObject();
                return;
            label_6:
                this.u();
                int v = this.r;
                if(v > 0) {
                    ++this.t[v - 1];
                    return;
                }
                break;
            }
            case 4: {
                break;
            }
            default: {
                goto label_6;
            }
        }
    }

    public final Object t() {
        return this.q[this.r - 1];
    }

    @Override  // v6.b
    public String toString() {
        return e.class.getSimpleName() + this.r();
    }

    public final Object u() {
        Object[] arr_object = this.q;
        int v = this.r - 1;
        this.r = v;
        Object object0 = arr_object[v];
        arr_object[v] = null;
        return object0;
    }

    public final void v(Object object0) {
        int v = this.r;
        Object[] arr_object = this.q;
        if(v == arr_object.length) {
            this.q = Arrays.copyOf(arr_object, v * 2);
            this.t = Arrays.copyOf(this.t, v * 2);
            this.s = (String[])Arrays.copyOf(this.s, v * 2);
        }
        int v1 = this.r;
        this.r = v1 + 1;
        this.q[v1] = object0;
    }
}

