package com.google.gson.internal.bind;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonToken;
import java.util.Locale;
import java.util.StringTokenizer;
import v6.b;
import v6.c;

class TypeAdapters.27 extends TypeAdapter {
    public TypeAdapters.27() {
        super();
    }

    @Override  // com.google.gson.TypeAdapter
    public Object read(b b0) {
        return this.read(b0);
    }

    public Locale read(b b0) {
        String s = null;
        if(b0.peek() == JsonToken.NULL) {
            b0.nextNull();
            return null;
        }
        StringTokenizer stringTokenizer0 = new StringTokenizer(b0.nextString(), "_");
        String s1 = stringTokenizer0.hasMoreElements() ? stringTokenizer0.nextToken() : null;
        String s2 = stringTokenizer0.hasMoreElements() ? stringTokenizer0.nextToken() : null;
        if(stringTokenizer0.hasMoreElements()) {
            s = stringTokenizer0.nextToken();
        }
        if(s2 == null && s == null) {
            return new Locale(s1);
        }
        return s == null ? new Locale(s1, s2) : new Locale(s1, s2, s);
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(c c0, Object object0) {
        this.write(c0, ((Locale)object0));
    }

    public void write(c c0, Locale locale0) {
        c0.value((locale0 == null ? null : locale0.toString()));
    }
}

