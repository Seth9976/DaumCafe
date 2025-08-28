package com.google.gson.internal.bind;

import B.e;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonToken;
import v6.b;
import v6.c;

class TypeAdapters.14 extends TypeAdapter {
    public TypeAdapters.14() {
        super();
    }

    public Character read(b b0) {
        if(b0.peek() == JsonToken.NULL) {
            b0.nextNull();
            return null;
        }
        String s = b0.nextString();
        if(s.length() == 1) {
            return Character.valueOf(s.charAt(0));
        }
        StringBuilder stringBuilder0 = e.y("Expecting character, got: ", s, "; at ");
        stringBuilder0.append(b0.getPreviousPath());
        throw new JsonSyntaxException(stringBuilder0.toString());
    }

    @Override  // com.google.gson.TypeAdapter
    public Object read(b b0) {
        return this.read(b0);
    }

    public void write(c c0, Character character0) {
        c0.value((character0 == null ? null : String.valueOf(character0)));
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(c c0, Object object0) {
        this.write(c0, ((Character)object0));
    }
}

