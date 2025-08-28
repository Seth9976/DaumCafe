package com.google.gson.internal.bind;

import com.google.gson.JsonSyntaxException;
import com.google.gson.ToNumberPolicy;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonToken;
import com.google.gson.u;
import com.google.gson.v;
import v6.b;
import v6.c;

public final class NumberTypeAdapter extends TypeAdapter {
    public final u a;
    public static final v b;

    static {
        NumberTypeAdapter.b = new NumberTypeAdapter.1(new NumberTypeAdapter(ToNumberPolicy.LAZILY_PARSED_NUMBER));
    }

    public NumberTypeAdapter(u u0) {
        super();
        this.a = u0;
    }

    public static v getFactory(u u0) {
        return u0 == ToNumberPolicy.LAZILY_PARSED_NUMBER ? NumberTypeAdapter.b : new NumberTypeAdapter.1(new NumberTypeAdapter(u0));
    }

    public Number read(b b0) {
        JsonToken jsonToken0 = b0.peek();
        switch(h.a[jsonToken0.ordinal()]) {
            case 1: {
                b0.nextNull();
                return null;
            }
            case 2: 
            case 3: {
                return this.a.readNumber(b0);
            }
            default: {
                throw new JsonSyntaxException("Expecting number, got: " + jsonToken0 + "; at path " + b0.getPath());
            }
        }
    }

    @Override  // com.google.gson.TypeAdapter
    public Object read(b b0) {
        return this.read(b0);
    }

    public void write(c c0, Number number0) {
        c0.value(number0);
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(c c0, Object object0) {
        this.write(c0, ((Number)object0));
    }
}

