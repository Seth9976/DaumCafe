package com.squareup.moshi;

import java.util.Arrays;

public final class t0 extends C {
    public final Class a;
    public final String[] b;
    public final Enum[] c;
    public final G d;

    public t0(Class class0) {
        super();
        this.a = class0;
        try {
            Enum[] arr_enum = (Enum[])class0.getEnumConstants();
            this.c = arr_enum;
            this.b = new String[arr_enum.length];
            for(int v = 0; true; ++v) {
                Enum[] arr_enum1 = this.c;
                if(v >= arr_enum1.length) {
                    break;
                }
                Enum enum0 = arr_enum1[v];
                w w0 = (w)class0.getField(enum0.name()).getAnnotation(w.class);
                this.b[v] = w0 == null ? enum0.name() : w0.name();
            }
            this.d = G.of(this.b);
            return;
        }
        catch(NoSuchFieldException noSuchFieldException0) {
        }
        throw new AssertionError("Missing field in " + class0.getName(), noSuchFieldException0);
    }

    public Enum fromJson(H h0) {
        int v = h0.selectString(this.d);
        if(v != -1) {
            return this.c[v];
        }
        String s = h0.getPath();
        String s1 = h0.nextString();
        throw new JsonDataException("Expected one of " + Arrays.asList(this.b) + " but was " + s1 + " at path " + s);
    }

    @Override  // com.squareup.moshi.C
    public Object fromJson(H h0) {
        return this.fromJson(h0);
    }

    public void toJson(Q q0, Enum enum0) {
        q0.value(this.b[enum0.ordinal()]);
    }

    @Override  // com.squareup.moshi.C
    public void toJson(Q q0, Object object0) {
        this.toJson(q0, ((Enum)object0));
    }

    @Override
    public String toString() {
        return "JsonAdapter(" + this.a.getName() + ")";
    }
}

