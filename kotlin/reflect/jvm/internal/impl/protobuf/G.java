package kotlin.reflect.jvm.internal.impl.protobuf;

import O2.a;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Stack;

public abstract class g implements Iterable {
    public static final g EMPTY;

    static {
        g.EMPTY = new C(new byte[0]);
    }

    public static g a(Iterator iterator0, int v) {
        return v == 1 ? iterator0.next() : g.a(iterator0, v >>> 1).concat(g.a(iterator0, v - (v >>> 1)));
    }

    public abstract void b(byte[] arg1, int arg2, int arg3, int arg4);

    public g concat(g g0) {
        int v = this.size();
        int v1 = g0.size();
        if(((long)v) + ((long)v1) >= 0x7FFFFFFFL) {
            throw new IllegalArgumentException("ByteString would be too long: " + v + "+" + v1);
        }
        L l0 = this instanceof L ? ((L)this) : null;
        if(g0.size() == 0) {
            return this;
        }
        if(this.size() != 0) {
            int v2 = g0.size() + this.size();
            if(v2 < 0x80) {
                int v3 = this.size();
                int v4 = g0.size();
                byte[] arr_b = new byte[v3 + v4];
                this.copyTo(arr_b, 0, 0, v3);
                g0.copyTo(arr_b, 0, v3, v4);
                return new C(arr_b);
            }
            if(l0 != null) {
                g g1 = l0.d;
                if(g0.size() + g1.size() < 0x80) {
                    int v5 = g1.size();
                    int v6 = g0.size();
                    byte[] arr_b1 = new byte[v5 + v6];
                    g1.copyTo(arr_b1, 0, 0, v5);
                    g0.copyTo(arr_b1, 0, v5, v6);
                    C c0 = new C(arr_b1);
                    return new L(l0.c, c0);
                }
            }
            if(l0 != null) {
                g g2 = l0.c;
                int v7 = g2.e();
                g g3 = l0.d;
                if(v7 > g3.e()) {
                    int v8 = g0.e();
                    if(l0.f > v8) {
                        return new L(g2, new L(g3, g0));
                    }
                }
            }
            if(v2 >= L.h[Math.max(this.e(), g0.e()) + 1]) {
                return new L(this, g0);
            }
            a a0 = new a(8);
            a0.a(this);
            a0.a(g0);
            Stack stack0 = (Stack)a0.a;
            g g4;
            for(g4 = (g)stack0.pop(); !stack0.isEmpty(); g4 = new L(((g)stack0.pop()), g4)) {
            }
            return g4;
        }
        return g0;
    }

    public static g copyFrom(Iterable iterable0) {
        Collection collection0;
        if(!(iterable0 instanceof Collection)) {
            collection0 = new ArrayList();
            for(Object object0: iterable0) {
                ((ArrayList)collection0).add(((g)object0));
            }
            return collection0.isEmpty() ? g.EMPTY : g.a(collection0.iterator(), collection0.size());
        }
        collection0 = (Collection)iterable0;
        return collection0.isEmpty() ? g.EMPTY : g.a(collection0.iterator(), collection0.size());
    }

    public static g copyFrom(byte[] arr_b) {
        return g.copyFrom(arr_b, 0, arr_b.length);
    }

    public static g copyFrom(byte[] arr_b, int v, int v1) {
        byte[] arr_b1 = new byte[v1];
        System.arraycopy(arr_b, v, arr_b1, 0, v1);
        return new C(arr_b1);
    }

    public static g copyFromUtf8(String s) {
        try {
            return new C(s.getBytes("UTF-8"));
        }
        catch(UnsupportedEncodingException unsupportedEncodingException0) {
            throw new RuntimeException("UTF-8 not supported?", unsupportedEncodingException0);
        }
    }

    public void copyTo(byte[] arr_b, int v, int v1, int v2) {
        if(v < 0) {
            throw new IndexOutOfBoundsException("Source offset < 0: " + v);
        }
        if(v1 < 0) {
            throw new IndexOutOfBoundsException("Target offset < 0: " + v1);
        }
        if(v2 < 0) {
            throw new IndexOutOfBoundsException("Length < 0: " + v2);
        }
        int v3 = v + v2;
        if(v3 > this.size()) {
            throw new IndexOutOfBoundsException("Source end offset < 0: " + v3);
        }
        int v4 = v1 + v2;
        if(v4 > arr_b.length) {
            throw new IndexOutOfBoundsException("Target end offset < 0: " + v4);
        }
        if(v2 > 0) {
            this.b(arr_b, v, v1, v2);
        }
    }

    public abstract int e();

    public abstract boolean f();

    public abstract int g(int arg1, int arg2, int arg3);

    public abstract int h(int arg1, int arg2, int arg3);

    public abstract int i();

    public boolean isEmpty() {
        return this.size() == 0;
    }

    public abstract boolean isValidUtf8();

    @Override
    public Iterator iterator() {
        return this.iterator();
    }

    public abstract e iterator();

    public abstract void j(OutputStream arg1, int arg2, int arg3);

    public abstract h newCodedInput();

    public static f newOutput() {
        return new f();
    }

    public abstract int size();

    public byte[] toByteArray() {
        int v = this.size();
        if(v == 0) {
            return x.EMPTY_BYTE_ARRAY;
        }
        byte[] arr_b = new byte[v];
        this.b(arr_b, 0, 0, v);
        return arr_b;
    }

    @Override
    public String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), this.size());
    }

    public abstract String toString(String arg1);

    public String toStringUtf8() {
        try {
            return this.toString("UTF-8");
        }
        catch(UnsupportedEncodingException unsupportedEncodingException0) {
            throw new RuntimeException("UTF-8 not supported?", unsupportedEncodingException0);
        }
    }
}

