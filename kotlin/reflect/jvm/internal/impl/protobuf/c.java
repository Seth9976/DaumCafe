package kotlin.reflect.jvm.internal.impl.protobuf;

import androidx.compose.animation.j0;
import java.io.OutputStream;
import java.util.Iterator;

public class C extends g {
    public final byte[] b;
    public int c;

    public C(byte[] arr_b) {
        super();
        this.c = 0;
        this.b = arr_b;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.g
    public void b(byte[] arr_b, int v, int v1, int v2) {
        System.arraycopy(this.b, v, arr_b, v1, v2);
    }

    public byte byteAt(int v) {
        return this.b[v];
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.g
    public final int e() {
        return 0;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(!(object0 instanceof g)) {
            return false;
        }
        if(this.size() != ((g)object0).size()) {
            return false;
        }
        if(this.size() == 0) {
            return true;
        }
        if(object0 instanceof C) {
            return this.k(((C)object0), 0, this.size());
        }
        if(object0 instanceof L) {
            return object0.equals(this);
        }
        String s = String.valueOf(object0.getClass());
        throw new IllegalArgumentException(j0.r(new StringBuilder(s.length() + 49), "Has a new type of ByteString been created? Found ", s));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.g
    public final boolean f() {
        return true;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.g
    public final int g(int v, int v1, int v2) {
        for(int v3 = v1; v3 < v1 + v2; ++v3) {
            v = v * 0x1F + this.b[v3];
        }
        return v;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.g
    public final int h(int v, int v1, int v2) {
        return Y.partialIsValidUtf8(v, this.b, v1, v2 + v1);
    }

    @Override
    public int hashCode() {
        int v = this.c;
        if(v == 0) {
            int v1 = this.size();
            v = this.g(v1, 0, v1);
            if(v == 0) {
                v = 1;
            }
            this.c = v;
        }
        return v;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.g
    public final int i() {
        return this.c;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.g
    public boolean isValidUtf8() {
        return Y.isValidUtf8(this.b, 0, this.size());
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.g
    public Iterator iterator() {
        return this.iterator();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.g
    public e iterator() {
        return new B(this);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.g
    public final void j(OutputStream outputStream0, int v, int v1) {
        outputStream0.write(this.b, v, v1);
    }

    public final boolean k(C c0, int v, int v1) {
        if(v1 > c0.size()) {
            throw new IllegalArgumentException("Length too large: " + v1 + this.size());
        }
        if(v + v1 > c0.size()) {
            throw new IllegalArgumentException("Ran off end of other: " + v + ", " + v1 + ", " + c0.size());
        }
        int v2 = 0;
        while(v2 < v1) {
            if(this.b[v2] != c0.b[v]) {
                return false;
            }
            ++v2;
            ++v;
        }
        return true;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.g
    public h newCodedInput() {
        h h0 = new h(this);
        try {
            h0.pushLimit(this.size());
            return h0;
        }
        catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
            throw new IllegalArgumentException(invalidProtocolBufferException0);
        }
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.g
    public int size() {
        return this.b.length;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.g
    public String toString(String s) {
        return new String(this.b, 0, this.size(), s);
    }
}

