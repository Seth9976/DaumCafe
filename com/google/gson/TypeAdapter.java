package com.google.gson;

import com.google.gson.internal.bind.e;
import com.google.gson.internal.bind.g;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import v6.b;
import v6.c;

public abstract class TypeAdapter {
    public TypeAdapter() {
        super();
    }

    public final Object fromJson(Reader reader0) {
        return this.read(new b(reader0));
    }

    public final Object fromJson(String s) {
        return this.fromJson(new StringReader(s));
    }

    public final Object fromJsonTree(i i0) {
        try {
            return this.read(new e(i0));
        }
        catch(IOException iOException0) {
            throw new JsonIOException(iOException0);
        }
    }

    public final TypeAdapter nullSafe() {
        return new TypeAdapter() {
            public final TypeAdapter a;

            {
                this.a = typeAdapter0;
                super();
            }

            @Override  // com.google.gson.TypeAdapter
            public Object read(b b0) {
                if(b0.peek() == JsonToken.NULL) {
                    b0.nextNull();
                    return null;
                }
                return this.a.read(b0);
            }

            @Override  // com.google.gson.TypeAdapter
            public void write(c c0, Object object0) {
                if(object0 == null) {
                    c0.nullValue();
                    return;
                }
                this.a.write(c0, object0);
            }
        };
    }

    public abstract Object read(b arg1);

    public final String toJson(Object object0) {
        StringWriter stringWriter0 = new StringWriter();
        try {
            this.toJson(stringWriter0, object0);
            return stringWriter0.toString();
        }
        catch(IOException iOException0) {
            throw new JsonIOException(iOException0);
        }
    }

    public final void toJson(Writer writer0, Object object0) {
        this.write(new c(writer0), object0);
    }

    public final i toJsonTree(Object object0) {
        try {
            g g0 = new g();
            this.write(g0, object0);
            return g0.get();
        }
        catch(IOException iOException0) {
            throw new JsonIOException(iOException0);
        }
    }

    public abstract void write(c arg1, Object arg2);
}

