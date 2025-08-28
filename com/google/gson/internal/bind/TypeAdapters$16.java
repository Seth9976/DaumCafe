package com.google.gson.internal.bind;

import B.e;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonToken;
import java.math.BigDecimal;
import v6.b;
import v6.c;

class TypeAdapters.16 extends TypeAdapter {
    public TypeAdapters.16() {
        super();
    }

    @Override  // com.google.gson.TypeAdapter
    public Object read(b b0) {
        return this.read(b0);
    }

    public BigDecimal read(b b0) {
        if(b0.peek() == JsonToken.NULL) {
            b0.nextNull();
            return null;
        }
        String s = b0.nextString();
        try {
            return new BigDecimal(s);
        }
        catch(NumberFormatException numberFormatException0) {
            StringBuilder stringBuilder0 = e.y("Failed parsing \'", s, "\' as BigDecimal; at path ");
            stringBuilder0.append(b0.getPreviousPath());
            throw new JsonSyntaxException(stringBuilder0.toString(), numberFormatException0);
        }
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(c c0, Object object0) {
        this.write(c0, ((BigDecimal)object0));
    }

    public void write(c c0, BigDecimal bigDecimal0) {
        c0.value(bigDecimal0);
    }
}

