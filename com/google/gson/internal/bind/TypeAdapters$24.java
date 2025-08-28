package com.google.gson.internal.bind;

import B.e;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonToken;
import java.util.UUID;
import v6.b;
import v6.c;

class TypeAdapters.24 extends TypeAdapter {
    public TypeAdapters.24() {
        super();
    }

    @Override  // com.google.gson.TypeAdapter
    public Object read(b b0) {
        return this.read(b0);
    }

    public UUID read(b b0) {
        if(b0.peek() == JsonToken.NULL) {
            b0.nextNull();
            return null;
        }
        String s = b0.nextString();
        try {
            return UUID.fromString(s);
        }
        catch(IllegalArgumentException illegalArgumentException0) {
            StringBuilder stringBuilder0 = e.y("Failed parsing \'", s, "\' as UUID; at path ");
            stringBuilder0.append(b0.getPreviousPath());
            throw new JsonSyntaxException(stringBuilder0.toString(), illegalArgumentException0);
        }
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(c c0, Object object0) {
        this.write(c0, ((UUID)object0));
    }

    public void write(c c0, UUID uUID0) {
        c0.value((uUID0 == null ? null : uUID0.toString()));
    }
}

