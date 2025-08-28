package com.google.gson.internal.bind;

import com.google.gson.JsonIOException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonToken;
import java.net.URI;
import java.net.URISyntaxException;
import v6.b;
import v6.c;

class TypeAdapters.22 extends TypeAdapter {
    public TypeAdapters.22() {
        super();
    }

    @Override  // com.google.gson.TypeAdapter
    public Object read(b b0) {
        return this.read(b0);
    }

    public URI read(b b0) {
        if(b0.peek() == JsonToken.NULL) {
            b0.nextNull();
            return null;
        }
        try {
            String s = b0.nextString();
            return "null".equals(s) ? null : new URI(s);
        }
        catch(URISyntaxException uRISyntaxException0) {
            throw new JsonIOException(uRISyntaxException0);
        }
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(c c0, Object object0) {
        this.write(c0, ((URI)object0));
    }

    public void write(c c0, URI uRI0) {
        c0.value((uRI0 == null ? null : uRI0.toASCIIString()));
    }
}

