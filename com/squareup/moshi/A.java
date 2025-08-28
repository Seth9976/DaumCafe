package com.squareup.moshi;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.Set;

public final class a extends C {
    public final f a;
    public final C b;
    public final h0 c;
    public final f d;
    public final Set e;
    public final Type f;

    public a(f f0, C c0, h0 h00, f f1, Set set0, Type type0) {
        this.a = f0;
        this.b = c0;
        this.c = h00;
        this.d = f1;
        this.e = set0;
        this.f = type0;
        super();
    }

    @Override  // com.squareup.moshi.C
    public Object fromJson(H h0) {
        f f0 = this.d;
        if(f0 == null) {
            return this.b.fromJson(h0);
        }
        if(!f0.g && h0.peek() == JsonReader.Token.NULL) {
            h0.nextNull();
            return null;
        }
        try {
            return f0.fromJson(this.c, h0);
        }
        catch(InvocationTargetException invocationTargetException0) {
            Throwable throwable0 = invocationTargetException0.getCause();
            if(!(throwable0 instanceof IOException)) {
                throw new JsonDataException(throwable0 + " at " + h0.getPath(), throwable0);
            }
            throw (IOException)throwable0;
        }
    }

    @Override  // com.squareup.moshi.C
    public void toJson(Q q0, Object object0) {
        f f0 = this.a;
        if(f0 == null) {
            this.b.toJson(q0, object0);
            return;
        }
        if(!f0.g && object0 == null) {
            q0.nullValue();
            return;
        }
        try {
            f0.toJson(this.c, q0, object0);
            return;
        }
        catch(InvocationTargetException invocationTargetException0) {
            Throwable throwable0 = invocationTargetException0.getCause();
            if(!(throwable0 instanceof IOException)) {
                throw new JsonDataException(throwable0 + " at " + q0.getPath(), throwable0);
            }
            throw (IOException)throwable0;
        }
    }

    @Override
    public String toString() {
        return "JsonAdapter" + this.e + "(" + this.f + ")";
    }
}

