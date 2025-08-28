package okio;

import java.util.Arrays;
import kotlin.collections.G;
import kotlin.jvm.internal.A;

public final class c0 {
    public static final b0 Companion = null;
    public static final int SHARE_MINIMUM = 0x400;
    public static final int SIZE = 0x2000;
    public final byte[] data;
    public int limit;
    public c0 next;
    public boolean owner;
    public int pos;
    public c0 prev;
    public boolean shared;

    static {
        c0.Companion = new b0(null);
    }

    public c0() {
        super();
        this.data = new byte[0x2000];
        this.owner = true;
        this.shared = false;
    }

    public c0(byte[] arr_b, int v, int v1, boolean z, boolean z1) {
        A.checkNotNullParameter(arr_b, "data");
        super();
        this.data = arr_b;
        this.pos = v;
        this.limit = v1;
        this.shared = z;
        this.owner = z1;
    }

    public final void compact() {
        int v2;
        c0 c00 = this.prev;
        if(c00 == this) {
            throw new IllegalStateException("cannot compact");
        }
        A.checkNotNull(c00);
        if(!c00.owner) {
            return;
        }
        int v = this.limit - this.pos;
        c0 c01 = this.prev;
        A.checkNotNull(c01);
        int v1 = 0x2000 - c01.limit;
        c0 c02 = this.prev;
        A.checkNotNull(c02);
        if(c02.shared) {
            v2 = 0;
        }
        else {
            c0 c03 = this.prev;
            A.checkNotNull(c03);
            v2 = c03.pos;
        }
        if(v > v1 + v2) {
            return;
        }
        c0 c04 = this.prev;
        A.checkNotNull(c04);
        this.writeTo(c04, v);
        this.pop();
        d0.recycle(this);
    }

    public final c0 pop() {
        c0 c00 = this.next == this ? null : this.next;
        c0 c01 = this.prev;
        A.checkNotNull(c01);
        c01.next = this.next;
        c0 c02 = this.next;
        A.checkNotNull(c02);
        c02.prev = this.prev;
        this.next = null;
        this.prev = null;
        return c00;
    }

    public final c0 push(c0 c00) {
        A.checkNotNullParameter(c00, "segment");
        c00.prev = this;
        c00.next = this.next;
        c0 c01 = this.next;
        A.checkNotNull(c01);
        c01.prev = c00;
        this.next = c00;
        return c00;
    }

    public final c0 sharedCopy() {
        this.shared = true;
        return new c0(this.data, this.pos, this.limit, true, false);
    }

    public final c0 split(int v) {
        c0 c00;
        if(v <= 0 || v > this.limit - this.pos) {
            throw new IllegalArgumentException("byteCount out of range");
        }
        if(v >= 0x400) {
            c00 = this.sharedCopy();
        }
        else {
            c00 = d0.take();
            G.copyInto$default(this.data, c00.data, 0, this.pos, this.pos + v, 2, null);
        }
        c00.limit = c00.pos + v;
        this.pos += v;
        c0 c01 = this.prev;
        A.checkNotNull(c01);
        c01.push(c00);
        return c00;
    }

    public final c0 unsharedCopy() {
        byte[] arr_b = Arrays.copyOf(this.data, this.data.length);
        A.checkNotNullExpressionValue(arr_b, "copyOf(this, size)");
        return new c0(arr_b, this.pos, this.limit, false, true);
    }

    public final void writeTo(c0 c00, int v) {
        A.checkNotNullParameter(c00, "sink");
        if(!c00.owner) {
            throw new IllegalStateException("only owner can write");
        }
        int v1 = c00.limit;
        if(v1 + v > 0x2000) {
            if(c00.shared) {
                throw new IllegalArgumentException();
            }
            int v2 = c00.pos;
            if(v1 + v - v2 > 0x2000) {
                throw new IllegalArgumentException();
            }
            G.copyInto$default(c00.data, c00.data, 0, v2, v1, 2, null);
            c00.limit -= c00.pos;
            c00.pos = 0;
        }
        G.copyInto(this.data, c00.data, c00.limit, this.pos, this.pos + v);
        c00.limit += v;
        this.pos += v;
    }
}

