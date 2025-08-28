package com.google.gson.internal.bind;

import B.e;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonToken;
import java.math.BigInteger;
import v6.b;
import v6.c;

class TypeAdapters.17 extends TypeAdapter {
    public TypeAdapters.17() {
        super();
    }

    @Override  // com.google.gson.TypeAdapter
    public Object read(b b0) {
        return this.read(b0);
    }

    public BigInteger read(b b0) {
        if(b0.peek() == JsonToken.NULL) {
            b0.nextNull();
            return null;
        }
        String s = b0.nextString();
        try {
            return new BigInteger(s);
        }
        catch(NumberFormatException numberFormatException0) {
            StringBuilder stringBuilder0 = e.y("Failed parsing \'", s, "\' as BigInteger; at path ");
            stringBuilder0.append(b0.getPreviousPath());
            throw new JsonSyntaxException(stringBuilder0.toString(), numberFormatException0);
        }
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(c c0, Object object0) {
        this.write(c0, ((BigInteger)object0));
    }

    public void write(c c0, BigInteger bigInteger0) {
        c0.value(bigInteger0);
    }
}

