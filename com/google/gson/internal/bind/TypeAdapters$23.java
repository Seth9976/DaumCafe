package com.google.gson.internal.bind;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonToken;
import java.net.InetAddress;
import v6.b;
import v6.c;

class TypeAdapters.23 extends TypeAdapter {
    public TypeAdapters.23() {
        super();
    }

    @Override  // com.google.gson.TypeAdapter
    public Object read(b b0) {
        return this.read(b0);
    }

    public InetAddress read(b b0) {
        if(b0.peek() == JsonToken.NULL) {
            b0.nextNull();
            return null;
        }
        return InetAddress.getByName(b0.nextString());
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(c c0, Object object0) {
        this.write(c0, ((InetAddress)object0));
    }

    public void write(c c0, InetAddress inetAddress0) {
        c0.value((inetAddress0 == null ? null : inetAddress0.getHostAddress()));
    }
}

