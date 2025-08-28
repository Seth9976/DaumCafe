package com.airbnb.lottie.parser.moshi;

import B.e;
import java.io.Closeable;
import java.util.Arrays;
import okio.n;

public abstract class b implements Closeable {
    public int b;
    public int[] c;
    public String[] d;
    public int[] e;
    public static final String[] f;

    static {
        b.f = new String[0x80];
        for(int v = 0; v <= 0x1F; ++v) {
            b.f[v] = String.format("\\u%04x", v);
        }
        b.f[34] = "\\\"";
        b.f[92] = "\\\\";
        b.f[9] = "\\t";
        b.f[8] = "\\b";
        b.f[10] = "\\n";
        b.f[13] = "\\r";
        b.f[12] = "\\f";
    }

    public final void a(int v) {
        int v1 = this.b;
        int[] arr_v = this.c;
        if(v1 == arr_v.length) {
            if(v1 == 0x100) {
                throw new JsonDataException("Nesting too deep at " + this.getPath());
            }
            this.c = Arrays.copyOf(arr_v, arr_v.length * 2);
            this.d = (String[])Arrays.copyOf(this.d, this.d.length * 2);
            this.e = Arrays.copyOf(this.e, this.e.length * 2);
        }
        int v2 = this.b;
        this.b = v2 + 1;
        this.c[v2] = v;
    }

    public final void b(String s) {
        StringBuilder stringBuilder0 = e.x(s, " at path ");
        stringBuilder0.append(this.getPath());
        throw new JsonEncodingException(stringBuilder0.toString());
    }

    public abstract void beginArray();

    public abstract void beginObject();

    public abstract void endArray();

    public abstract void endObject();

    public final String getPath() {
        int v = this.b;
        int[] arr_v = this.c;
        String[] arr_s = this.d;
        int[] arr_v1 = this.e;
        StringBuilder stringBuilder0 = new StringBuilder("$");
        for(int v1 = 0; v1 < v; ++v1) {
            switch(arr_v[v1]) {
                case 1: 
                case 2: {
                    stringBuilder0.append('[');
                    stringBuilder0.append(arr_v1[v1]);
                    stringBuilder0.append(']');
                    break;
                }
                case 3: 
                case 4: 
                case 5: {
                    stringBuilder0.append('.');
                    String s = arr_s[v1];
                    if(s != null) {
                        stringBuilder0.append(s);
                    }
                }
            }
        }
        return stringBuilder0.toString();
    }

    public abstract boolean hasNext();

    public abstract boolean nextBoolean();

    public abstract double nextDouble();

    public abstract int nextInt();

    public abstract String nextName();

    public abstract String nextString();

    public static b of(n n0) {
        return new c(n0);
    }

    public abstract JsonReader.Token peek();

    public abstract int selectName(a arg1);

    public abstract void skipName();

    public abstract void skipValue();
}

