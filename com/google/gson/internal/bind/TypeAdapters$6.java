package com.google.gson.internal.bind;

import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonToken;
import net.daum.android.cafe.widget.errorlayout.d;
import v6.b;
import v6.c;

class TypeAdapters.6 extends TypeAdapter {
    public TypeAdapters.6() {
        super();
    }

    public Number read(b b0) {
        int v;
        if(b0.peek() == JsonToken.NULL) {
            b0.nextNull();
            return null;
        }
        try {
            v = b0.nextInt();
        }
        catch(NumberFormatException numberFormatException0) {
            throw new JsonSyntaxException(numberFormatException0);
        }
        if(v <= 0xFFFF && v >= 0xFFFF8000) {
            return (short)v;
        }
        StringBuilder stringBuilder0 = d.f(v, "Lossy conversion from ", " to short; at path ");
        stringBuilder0.append(b0.getPreviousPath());
        throw new JsonSyntaxException(stringBuilder0.toString());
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
        c0.value(((long)number0.shortValue()));
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(c c0, Object object0) {
        this.write(c0, ((Number)object0));
    }
}

