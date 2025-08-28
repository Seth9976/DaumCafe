package g3;

import java.util.Arrays;

public final class b extends h {
    public final Iterable a;
    public final byte[] b;

    public b(byte[] arr_b, Iterable iterable0) {
        super();
        this.a = iterable0;
        this.b = arr_b;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof h) {
            Iterable iterable0 = ((h)object0).getEvents();
            if(this.a.equals(iterable0)) {
                byte[] arr_b = ((h)object0) instanceof b ? ((b)(((h)object0))).b : ((h)object0).getExtras();
                return Arrays.equals(this.b, arr_b);
            }
            return false;
        }
        return false;
    }

    @Override  // g3.h
    public Iterable getEvents() {
        return this.a;
    }

    @Override  // g3.h
    public byte[] getExtras() {
        return this.b;
    }

    @Override
    public int hashCode() {
        int v = Arrays.hashCode(this.b);
        return (this.a.hashCode() ^ 1000003) * 1000003 ^ v;
    }

    @Override
    public String toString() {
        return "BackendRequest{events=" + this.a + ", extras=" + Arrays.toString(this.b) + "}";
    }
}

