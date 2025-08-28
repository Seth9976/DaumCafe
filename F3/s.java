package f3;

import c3.c;
import java.util.Arrays;

public final class s {
    public final c a;
    public final byte[] b;

    public s(c c0, byte[] arr_b) {
        super();
        if(c0 == null) {
            throw new NullPointerException("encoding is null");
        }
        if(arr_b == null) {
            throw new NullPointerException("bytes is null");
        }
        this.a = c0;
        this.b = arr_b;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof s)) {
            return false;
        }
        return this.a.equals(((s)object0).a) ? Arrays.equals(this.b, ((s)object0).b) : false;
    }

    public byte[] getBytes() {
        return this.b;
    }

    public c getEncoding() {
        return this.a;
    }

    @Override
    public int hashCode() {
        int v = Arrays.hashCode(this.b);
        return (this.a.hashCode() ^ 1000003) * 1000003 ^ v;
    }

    @Override
    public String toString() {
        return "EncodedPayload{encoding=" + this.a + ", bytes=[...]}";
    }
}

