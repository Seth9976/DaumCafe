package com.google.gson.internal.bind;

import B.e;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import java.util.Currency;
import v6.b;
import v6.c;

class TypeAdapters.25 extends TypeAdapter {
    public TypeAdapters.25() {
        super();
    }

    @Override  // com.google.gson.TypeAdapter
    public Object read(b b0) {
        return this.read(b0);
    }

    public Currency read(b b0) {
        String s = b0.nextString();
        try {
            return Currency.getInstance(s);
        }
        catch(IllegalArgumentException illegalArgumentException0) {
            StringBuilder stringBuilder0 = e.y("Failed parsing \'", s, "\' as Currency; at path ");
            stringBuilder0.append(b0.getPreviousPath());
            throw new JsonSyntaxException(stringBuilder0.toString(), illegalArgumentException0);
        }
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(c c0, Object object0) {
        this.write(c0, ((Currency)object0));
    }

    public void write(c c0, Currency currency0) {
        c0.value(currency0.getCurrencyCode());
    }
}

