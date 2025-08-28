package P1;

import java.util.Objects;

public final class k {
    public static final int TYPE_ARRAY_BUFFER = 1;
    public static final int TYPE_STRING;
    public final m[] a;
    public final String b;
    public final byte[] c;
    public final int d;

    public k(String s) {
        this(s, null);
    }

    public k(String s, m[] arr_m) {
        super();
        this.b = s;
        this.c = null;
        this.a = arr_m;
        this.d = 0;
    }

    public k(byte[] arr_b) {
        this(arr_b, null);
    }

    public k(byte[] arr_b, m[] arr_m) {
        super();
        Objects.requireNonNull(arr_b);
        this.c = arr_b;
        this.b = null;
        this.a = arr_m;
        this.d = 1;
    }

    public final void a(int v) {
        String s1;
        int v1 = this.d;
        if(v == v1) {
            return;
        }
        StringBuilder stringBuilder0 = new StringBuilder("Wrong data accessor type detected. ");
        String s = "String";
        switch(v1) {
            case 0: {
                s1 = "String";
                break;
            }
            case 1: {
                s1 = "ArrayBuffer";
                break;
            }
            default: {
                s1 = "Unknown";
            }
        }
        stringBuilder0.append(s1);
        stringBuilder0.append(" expected, but got ");
        if(v != 0) {
            s = v == 1 ? "ArrayBuffer" : "Unknown";
        }
        stringBuilder0.append(s);
        throw new IllegalStateException(stringBuilder0.toString());
    }

    public byte[] getArrayBuffer() {
        this.a(1);
        Objects.requireNonNull(this.c);
        return this.c;
    }

    public String getData() {
        this.a(0);
        return this.b;
    }

    public m[] getPorts() {
        return this.a;
    }

    public int getType() {
        return this.d;
    }
}

