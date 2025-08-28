package okio.internal;

import B.e;
import U7.p;
import java.io.EOFException;
import kotlin.collections.G;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.widget.errorlayout.d;
import okio.ByteString;
import okio.S;
import okio.SegmentedByteString;
import okio.b;
import okio.c0;
import okio.d0;
import okio.e0;
import okio.g0;
import okio.i;
import okio.l;
import okio.n0;

public abstract class a {
    public static final long OVERFLOW_DIGIT_START = -7L;
    public static final long OVERFLOW_ZONE = -922337203685477580L;
    public static final int SEGMENTING_THRESHOLD = 0x1000;
    public static final byte[] a;

    static {
        a.a = n0.asUtf8ToByteArray("0123456789abcdef");
    }

    public static final void commonClear(l l0) {
        A.checkNotNullParameter(l0, "<this>");
        l0.skip(l0.size());
    }

    public static final void commonClose(i i0) {
        A.checkNotNullParameter(i0, "<this>");
        if(i0.buffer == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        i0.buffer = null;
        i0.setSegment$okio(null);
        i0.offset = -1L;
        i0.data = null;
        i0.start = -1;
        i0.end = -1;
    }

    public static final long commonCompleteSegmentByteCount(l l0) {
        A.checkNotNullParameter(l0, "<this>");
        long v = l0.size();
        if(v == 0L) {
            return 0L;
        }
        c0 c00 = l0.head;
        A.checkNotNull(c00);
        c0 c01 = c00.prev;
        A.checkNotNull(c01);
        return c01.limit >= 0x2000 || !c01.owner ? v : v - ((long)(c01.limit - c01.pos));
    }

    public static final l commonCopy(l l0) {
        A.checkNotNullParameter(l0, "<this>");
        l l1 = new l();
        if(l0.size() == 0L) {
            return l1;
        }
        c0 c00 = l0.head;
        A.checkNotNull(c00);
        c0 c01 = c00.sharedCopy();
        l1.head = c01;
        c01.prev = c01;
        c01.next = c01;
        for(c0 c02 = c00.next; c02 != c00; c02 = c02.next) {
            c0 c03 = c01.prev;
            A.checkNotNull(c03);
            A.checkNotNull(c02);
            c03.push(c02.sharedCopy());
        }
        l1.setSize$okio(l0.size());
        return l1;
    }

    public static final l commonCopyTo(l l0, l l1, long v, long v1) {
        A.checkNotNullParameter(l0, "<this>");
        A.checkNotNullParameter(l1, "out");
        b.checkOffsetAndCount(l0.size(), v, v1);
        if(v1 == 0L) {
            return l0;
        }
        l1.setSize$okio(l1.size() + v1);
        c0 c00;
        for(c00 = l0.head; true; c00 = c00.next) {
            A.checkNotNull(c00);
            int v2 = c00.limit;
            int v3 = c00.pos;
            if(v < ((long)(v2 - v3))) {
                break;
            }
            v -= (long)(v2 - v3);
        }
        while(v1 > 0L) {
            A.checkNotNull(c00);
            c0 c01 = c00.sharedCopy();
            int v4 = c01.pos + ((int)v);
            c01.pos = v4;
            c01.limit = Math.min(v4 + ((int)v1), c01.limit);
            c0 c02 = l1.head;
            if(c02 == null) {
                c01.prev = c01;
                c01.next = c01;
                l1.head = c01;
            }
            else {
                A.checkNotNull(c02);
                c0 c03 = c02.prev;
                A.checkNotNull(c03);
                c03.push(c01);
            }
            v1 -= (long)(c01.limit - c01.pos);
            c00 = c00.next;
            v = 0L;
        }
        return l0;
    }

    public static final boolean commonEquals(l l0, Object object0) {
        A.checkNotNullParameter(l0, "<this>");
        if(l0 == object0) {
            return true;
        }
        if(!(object0 instanceof l)) {
            return false;
        }
        if(l0.size() != ((l)object0).size()) {
            return false;
        }
        if(l0.size() == 0L) {
            return true;
        }
        c0 c00 = l0.head;
        A.checkNotNull(c00);
        c0 c01 = ((l)object0).head;
        A.checkNotNull(c01);
        int v = c00.pos;
        int v1 = c01.pos;
        for(long v2 = 0L; v2 < l0.size(); v2 += v3) {
            long v3 = (long)Math.min(c00.limit - v, c01.limit - v1);
            long v4 = 0L;
            while(v4 < v3) {
                if(c00.data[v] != c01.data[v1]) {
                    return false;
                }
                ++v4;
                ++v;
                ++v1;
            }
            if(v == c00.limit) {
                c00 = c00.next;
                A.checkNotNull(c00);
                v = c00.pos;
            }
            if(v1 == c01.limit) {
                c01 = c01.next;
                A.checkNotNull(c01);
                v1 = c01.pos;
            }
        }
        return true;
    }

    public static final long commonExpandBuffer(i i0, int v) {
        A.checkNotNullParameter(i0, "<this>");
        if(v <= 0) {
            throw new IllegalArgumentException(("minByteCount <= 0: " + v).toString());
        }
        if(v > 0x2000) {
            throw new IllegalArgumentException(("minByteCount > Segment.SIZE: " + v).toString());
        }
        l l0 = i0.buffer;
        if(l0 == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        if(!i0.readWrite) {
            throw new IllegalStateException("expandBuffer() only permitted for read/write buffers");
        }
        long v1 = l0.size();
        c0 c00 = l0.writableSegment$okio(v);
        int v2 = 0x2000 - c00.limit;
        c00.limit = 0x2000;
        l0.setSize$okio(v1 + ((long)v2));
        i0.setSegment$okio(c00);
        i0.offset = v1;
        i0.data = c00.data;
        i0.start = 0x2000 - v2;
        i0.end = 0x2000;
        return (long)v2;
    }

    public static final byte commonGet(l l0, long v) {
        A.checkNotNullParameter(l0, "<this>");
        b.checkOffsetAndCount(l0.size(), v, 1L);
        c0 c00 = l0.head;
        if(c00 != null) {
            if(l0.size() - v < v) {
                long v1;
                for(v1 = l0.size(); v1 > v; v1 -= (long)(c00.limit - c00.pos)) {
                    c00 = c00.prev;
                    A.checkNotNull(c00);
                }
                A.checkNotNull(c00);
                return c00.data[((int)(((long)c00.pos) + v - v1))];
            }
            long v2 = 0L;
            long v3;
            while((v3 = ((long)(c00.limit - c00.pos)) + v2) <= v) {
                c00 = c00.next;
                A.checkNotNull(c00);
                v2 = v3;
            }
            A.checkNotNull(c00);
            return c00.data[((int)(((long)c00.pos) + v - v2))];
        }
        A.checkNotNull(null);
        throw null;
    }

    public static final int commonHashCode(l l0) {
        A.checkNotNullParameter(l0, "<this>");
        c0 c00 = l0.head;
        if(c00 == null) {
            return 0;
        }
        int v = 1;
        do {
            int v1 = c00.pos;
            int v2 = c00.limit;
            while(v1 < v2) {
                v = v * 0x1F + c00.data[v1];
                ++v1;
            }
            c00 = c00.next;
            A.checkNotNull(c00);
        }
        while(c00 != l0.head);
        return v;
    }

    public static final long commonIndexOf(l l0, byte b, long v, long v1) {
        int v4;
        A.checkNotNullParameter(l0, "<this>");
        long v2 = 0L;
        if(0L > v || v > v1) {
            throw new IllegalArgumentException(("size=" + l0.size() + " fromIndex=" + v + " toIndex=" + v1).toString());
        }
        if(v1 > l0.size()) {
            v1 = l0.size();
        }
        if(Long.compare(v, v1) == 0) {
            return -1L;
        }
        c0 c00 = l0.head;
        if(c00 == null) {
            return -1L;
        }
        if(l0.size() - v < v) {
            for(v2 = l0.size(); v2 > v; v2 -= (long)(c00.limit - c00.pos)) {
                c00 = c00.prev;
                A.checkNotNull(c00);
            }
            while(v2 < v1) {
                byte[] arr_b = c00.data;
                int v3 = (int)Math.min(c00.limit, ((long)c00.pos) + v1 - v2);
                for(v4 = (int)(((long)c00.pos) + v - v2); v4 < v3; ++v4) {
                    if(arr_b[v4] == b) {
                        return ((long)(v4 - c00.pos)) + v2;
                    }
                }
                v2 += (long)(c00.limit - c00.pos);
                c00 = c00.next;
                A.checkNotNull(c00);
                v = v2;
            }
            return -1L;
        }
        long v5;
        while((v5 = ((long)(c00.limit - c00.pos)) + v2) <= v) {
            c00 = c00.next;
            A.checkNotNull(c00);
            v2 = v5;
        }
        while(v2 < v1) {
            byte[] arr_b1 = c00.data;
            int v6 = (int)Math.min(c00.limit, ((long)c00.pos) + v1 - v2);
            v4 = (int)(((long)c00.pos) + v - v2);
            while(v4 < v6) {
                if(arr_b1[v4] != b) {
                    ++v4;
                    continue;
                }
                return ((long)(v4 - c00.pos)) + v2;
            }
            v2 += (long)(c00.limit - c00.pos);
            c00 = c00.next;
            A.checkNotNull(c00);
            v = v2;
        }
        return -1L;
    }

    public static final long commonIndexOf(l l0, ByteString byteString0, long v) {
        int v7;
        long v1 = 0L;
        A.checkNotNullParameter(l0, "<this>");
        A.checkNotNullParameter(byteString0, "bytes");
        if(byteString0.size() <= 0) {
            throw new IllegalArgumentException("bytes is empty");
        }
        if(v < 0L) {
            throw new IllegalArgumentException(e.m(v, "fromIndex < 0: ").toString());
        }
        c0 c00 = l0.head;
        if(c00 == null) {
            return -1L;
        }
        if(Long.compare(l0.size() - v, v) < 0) {
            long v2;
            for(v2 = l0.size(); v2 > v; v2 -= (long)(c00.limit - c00.pos)) {
                c00 = c00.prev;
                A.checkNotNull(c00);
            }
            byte[] arr_b = byteString0.internalArray$okio();
            int v3 = arr_b[0];
            int v4 = byteString0.size();
            long v5 = l0.size() - ((long)v4) + 1L;
            while(v2 < v5) {
                byte[] arr_b1 = c00.data;
                int v6 = (int)Math.min(c00.limit, ((long)c00.pos) + v5 - v2);
                for(v7 = (int)(((long)c00.pos) + v - v2); v7 < v6; ++v7) {
                    if(arr_b1[v7] == v3 && a.rangeEquals(c00, v7 + 1, arr_b, 1, v4)) {
                        return ((long)(v7 - c00.pos)) + v2;
                    }
                }
                v2 += (long)(c00.limit - c00.pos);
                c00 = c00.next;
                A.checkNotNull(c00);
                v = v2;
            }
            return -1L;
        }
        long v8;
        while((v8 = ((long)(c00.limit - c00.pos)) + v1) <= v) {
            c00 = c00.next;
            A.checkNotNull(c00);
            v1 = v8;
        }
        byte[] arr_b2 = byteString0.internalArray$okio();
        int v9 = arr_b2[0];
        int v10 = byteString0.size();
        long v11 = l0.size() - ((long)v10) + 1L;
        v2 = v1;
        while(v2 < v11) {
            byte[] arr_b3 = c00.data;
            int v12 = (int)Math.min(c00.limit, ((long)c00.pos) + v11 - v2);
            v7 = (int)(((long)c00.pos) + v - v2);
            while(v7 < v12) {
                if(arr_b3[v7] != v9 || !a.rangeEquals(c00, v7 + 1, arr_b2, 1, v10)) {
                    ++v7;
                    continue;
                }
                return ((long)(v7 - c00.pos)) + v2;
            }
            v2 += (long)(c00.limit - c00.pos);
            c00 = c00.next;
            A.checkNotNull(c00);
            v = v2;
        }
        return -1L;
    }

    public static final long commonIndexOfElement(l l0, ByteString byteString0, long v) {
        int v4;
        A.checkNotNullParameter(l0, "<this>");
        A.checkNotNullParameter(byteString0, "targetBytes");
        long v1 = 0L;
        if(v < 0L) {
            throw new IllegalArgumentException(e.m(v, "fromIndex < 0: ").toString());
        }
        c0 c00 = l0.head;
        if(c00 == null) {
            return -1L;
        }
        if(Long.compare(l0.size() - v, v) < 0) {
            for(v1 = l0.size(); v1 > v; v1 -= (long)(c00.limit - c00.pos)) {
                c00 = c00.prev;
                A.checkNotNull(c00);
            }
            if(byteString0.size() == 2) {
                int v2 = byteString0.getByte(0);
                int v3 = byteString0.getByte(1);
                while(v1 < l0.size()) {
                    byte[] arr_b = c00.data;
                    v4 = (int)(((long)c00.pos) + v - v1);
                    int v5 = c00.limit;
                    while(v4 < v5) {
                        int v6 = arr_b[v4];
                        if(v6 == v2 || v6 == v3) {
                            return ((long)(v4 - c00.pos)) + v1;
                        }
                        ++v4;
                    }
                    v1 += (long)(c00.limit - c00.pos);
                    c00 = c00.next;
                    A.checkNotNull(c00);
                    v = v1;
                }
                return -1L;
            }
            byte[] arr_b1 = byteString0.internalArray$okio();
            while(v1 < l0.size()) {
                byte[] arr_b2 = c00.data;
                v4 = (int)(((long)c00.pos) + v - v1);
                int v7 = c00.limit;
                while(v4 < v7) {
                    int v8 = arr_b2[v4];
                    for(int v9 = 0; v9 < arr_b1.length; ++v9) {
                        if(v8 == arr_b1[v9]) {
                            return ((long)(v4 - c00.pos)) + v1;
                        }
                    }
                    ++v4;
                }
                v1 += (long)(c00.limit - c00.pos);
                c00 = c00.next;
                A.checkNotNull(c00);
                v = v1;
            }
            return -1L;
        }
        long v10;
        while((v10 = ((long)(c00.limit - c00.pos)) + v1) <= v) {
            c00 = c00.next;
            A.checkNotNull(c00);
            v1 = v10;
        }
        if(byteString0.size() == 2) {
            int v11 = byteString0.getByte(0);
            int v12 = byteString0.getByte(1);
            while(v1 < l0.size()) {
                byte[] arr_b3 = c00.data;
                v4 = (int)(((long)c00.pos) + v - v1);
                int v13 = c00.limit;
                while(v4 < v13) {
                    int v14 = arr_b3[v4];
                    if(v14 != v11 && v14 != v12) {
                        ++v4;
                        continue;
                    }
                    return ((long)(v4 - c00.pos)) + v1;
                }
                v1 += (long)(c00.limit - c00.pos);
                c00 = c00.next;
                A.checkNotNull(c00);
                v = v1;
            }
            return -1L;
        }
        byte[] arr_b4 = byteString0.internalArray$okio();
        while(v1 < l0.size()) {
            byte[] arr_b5 = c00.data;
            v4 = (int)(((long)c00.pos) + v - v1);
            int v15 = c00.limit;
            while(v4 < v15) {
                int v16 = arr_b5[v4];
                int v17 = 0;
                while(v17 < arr_b4.length) {
                    if(v16 != arr_b4[v17]) {
                        ++v17;
                        continue;
                    }
                    return ((long)(v4 - c00.pos)) + v1;
                }
                ++v4;
            }
            v1 += (long)(c00.limit - c00.pos);
            c00 = c00.next;
            A.checkNotNull(c00);
            v = v1;
        }
        return -1L;
    }

    public static final int commonNext(i i0) {
        A.checkNotNullParameter(i0, "<this>");
        long v = i0.offset;
        l l0 = i0.buffer;
        A.checkNotNull(l0);
        if(v == l0.size()) {
            throw new IllegalStateException("no more bytes");
        }
        return i0.offset == -1L ? i0.seek(0L) : i0.seek(i0.offset + ((long)(i0.end - i0.start)));
    }

    public static final boolean commonRangeEquals(l l0, long v, ByteString byteString0, int v1, int v2) {
        A.checkNotNullParameter(l0, "<this>");
        A.checkNotNullParameter(byteString0, "bytes");
        if(Long.compare(v, 0L) >= 0 && v1 >= 0 && v2 >= 0 && l0.size() - v >= ((long)v2) && byteString0.size() - v1 >= v2) {
            for(int v3 = 0; v3 < v2; ++v3) {
                if(l0.getByte(((long)v3) + v) != byteString0.getByte(v1 + v3)) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public static final int commonRead(l l0, byte[] arr_b) {
        A.checkNotNullParameter(l0, "<this>");
        A.checkNotNullParameter(arr_b, "sink");
        return l0.read(arr_b, 0, arr_b.length);
    }

    public static final int commonRead(l l0, byte[] arr_b, int v, int v1) {
        A.checkNotNullParameter(l0, "<this>");
        A.checkNotNullParameter(arr_b, "sink");
        b.checkOffsetAndCount(arr_b.length, v, v1);
        c0 c00 = l0.head;
        if(c00 == null) {
            return -1;
        }
        int v2 = Math.min(v1, c00.limit - c00.pos);
        G.copyInto(c00.data, arr_b, v, c00.pos, c00.pos + v2);
        c00.pos += v2;
        l0.setSize$okio(l0.size() - ((long)v2));
        if(c00.pos == c00.limit) {
            l0.head = c00.pop();
            d0.recycle(c00);
        }
        return v2;
    }

    public static final long commonRead(l l0, l l1, long v) {
        A.checkNotNullParameter(l0, "<this>");
        A.checkNotNullParameter(l1, "sink");
        if(v < 0L) {
            throw new IllegalArgumentException(e.m(v, "byteCount < 0: ").toString());
        }
        if(l0.size() == 0L) {
            return -1L;
        }
        if(v > l0.size()) {
            v = l0.size();
        }
        l1.write(l0, v);
        return v;
    }

    public static final long commonReadAll(l l0, e0 e00) {
        A.checkNotNullParameter(l0, "<this>");
        A.checkNotNullParameter(e00, "sink");
        long v = l0.size();
        if(v > 0L) {
            e00.write(l0, v);
        }
        return v;
    }

    public static final i commonReadAndWriteUnsafe(l l0, i i0) {
        A.checkNotNullParameter(l0, "<this>");
        A.checkNotNullParameter(i0, "unsafeCursor");
        i i1 = b.resolveDefaultParameter(i0);
        if(i1.buffer != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        i1.buffer = l0;
        i1.readWrite = true;
        return i1;
    }

    public static final byte commonReadByte(l l0) {
        A.checkNotNullParameter(l0, "<this>");
        if(l0.size() == 0L) {
            throw new EOFException();
        }
        c0 c00 = l0.head;
        A.checkNotNull(c00);
        int v = c00.limit;
        int v1 = c00.pos + 1;
        byte b = c00.data[c00.pos];
        l0.setSize$okio(l0.size() - 1L);
        if(v1 == v) {
            l0.head = c00.pop();
            d0.recycle(c00);
            return b;
        }
        c00.pos = v1;
        return b;
    }

    public static final byte[] commonReadByteArray(l l0) {
        A.checkNotNullParameter(l0, "<this>");
        return l0.readByteArray(l0.size());
    }

    public static final byte[] commonReadByteArray(l l0, long v) {
        A.checkNotNullParameter(l0, "<this>");
        if(v < 0L || v > 0x7FFFFFFFL) {
            throw new IllegalArgumentException(e.m(v, "byteCount: ").toString());
        }
        if(l0.size() < v) {
            throw new EOFException();
        }
        byte[] arr_b = new byte[((int)v)];
        l0.readFully(arr_b);
        return arr_b;
    }

    public static final ByteString commonReadByteString(l l0) {
        A.checkNotNullParameter(l0, "<this>");
        return l0.readByteString(l0.size());
    }

    public static final ByteString commonReadByteString(l l0, long v) {
        A.checkNotNullParameter(l0, "<this>");
        if(v < 0L || v > 0x7FFFFFFFL) {
            throw new IllegalArgumentException(e.m(v, "byteCount: ").toString());
        }
        if(l0.size() < v) {
            throw new EOFException();
        }
        if(v >= 0x1000L) {
            ByteString byteString0 = l0.snapshot(((int)v));
            l0.skip(v);
            return byteString0;
        }
        return new ByteString(l0.readByteArray(v));
    }

    public static final long commonReadDecimalLong(l l0) {
        A.checkNotNullParameter(l0, "<this>");
        if(l0.size() == 0L) {
            throw new EOFException();
        }
        int v = 0;
        boolean z = false;
        long v1 = 0L;
        long v2 = -7L;
        boolean z1 = false;
        do {
            c0 c00 = l0.head;
            A.checkNotNull(c00);
            byte[] arr_b = c00.data;
            int v3 = c00.pos;
            int v4 = c00.limit;
            while(v3 < v4) {
                int v5 = arr_b[v3];
                if(v5 >= 0x30 && v5 <= 57) {
                    int v6 = Long.compare(v1, -922337203685477580L);
                    if(v6 >= 0 && (v6 != 0 || ((long)(0x30 - v5)) >= v2)) {
                        v1 = v1 * 10L + ((long)(0x30 - v5));
                        ++v3;
                        ++v;
                        continue;
                    }
                    l l1 = new l().writeDecimalLong(v1).writeByte(v5);
                    if(!z) {
                        l1.readByte();
                    }
                    throw new NumberFormatException("Number too large: " + l1.readUtf8());
                }
                else if(v5 == 45 && v == 0) {
                    --v2;
                    z = true;
                }
                else {
                    goto label_29;
                }
                ++v3;
                ++v;
                continue;
            label_29:
                z1 = true;
                if(true) {
                    break;
                }
            }
            if(v3 == v4) {
                l0.head = c00.pop();
                d0.recycle(c00);
            }
            else {
                c00.pos = v3;
            }
        }
        while(!z1 && l0.head != null);
        l0.setSize$okio(l0.size() - ((long)v));
        if(v < (z ? 2 : 1)) {
            if(l0.size() == 0L) {
                throw new EOFException();
            }
            StringBuilder stringBuilder0 = e.x((z ? "Expected a digit" : "Expected a digit or \'-\'"), " but was 0x");
            stringBuilder0.append(b.toHexString(l0.getByte(0L)));
            throw new NumberFormatException(stringBuilder0.toString());
        }
        return z ? v1 : -v1;
    }

    public static final void commonReadFully(l l0, l l1, long v) {
        A.checkNotNullParameter(l0, "<this>");
        A.checkNotNullParameter(l1, "sink");
        if(l0.size() >= v) {
            l1.write(l0, v);
            return;
        }
        l1.write(l0, l0.size());
        throw new EOFException();
    }

    public static final void commonReadFully(l l0, byte[] arr_b) {
        A.checkNotNullParameter(l0, "<this>");
        A.checkNotNullParameter(arr_b, "sink");
        for(int v = 0; v < arr_b.length; v += v1) {
            int v1 = l0.read(arr_b, v, arr_b.length - v);
            if(v1 == -1) {
                throw new EOFException();
            }
        }
    }

    public static final long commonReadHexadecimalUnsignedLong(l l0) {
        int v5;
        A.checkNotNullParameter(l0, "<this>");
        if(l0.size() == 0L) {
            throw new EOFException();
        }
        int v = 0;
        boolean z = false;
        long v1 = 0L;
        do {
            c0 c00 = l0.head;
            A.checkNotNull(c00);
            byte[] arr_b = c00.data;
            int v2 = c00.pos;
            int v3 = c00.limit;
            while(v2 < v3) {
                int v4 = arr_b[v2];
                if(v4 >= 0x30 && v4 <= 57) {
                    v5 = v4 - 0x30;
                }
                else if(v4 >= 97 && v4 <= 102) {
                    v5 = v4 - 87;
                }
                else if(v4 < 65 || v4 > 70) {
                    goto label_26;
                }
                else {
                    v5 = v4 - 55;
                }
                if((0xF000000000000000L & v1) != 0L) {
                    throw new NumberFormatException("Number too large: " + new l().writeHexadecimalUnsignedLong(v1).writeByte(v4).readUtf8());
                }
                v1 = v1 << 4 | ((long)v5);
                ++v2;
                ++v;
                continue;
            label_26:
                if(v == 0) {
                    throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + b.toHexString(((byte)v4)));
                }
                z = true;
                break;
            }
            if(v2 == v3) {
                l0.head = c00.pop();
                d0.recycle(c00);
            }
            else {
                c00.pos = v2;
            }
        }
        while(!z && l0.head != null);
        l0.setSize$okio(l0.size() - ((long)v));
        return v1;
    }

    public static final int commonReadInt(l l0) {
        A.checkNotNullParameter(l0, "<this>");
        if(l0.size() < 4L) {
            throw new EOFException();
        }
        c0 c00 = l0.head;
        A.checkNotNull(c00);
        int v = c00.pos;
        int v1 = c00.limit;
        if(((long)(v1 - v)) < 4L) {
            int v2 = l0.readByte();
            int v3 = l0.readByte();
            int v4 = l0.readByte();
            return l0.readByte() & 0xFF | ((v2 & 0xFF) << 24 | (v3 & 0xFF) << 16 | (v4 & 0xFF) << 8);
        }
        int v5 = c00.data[v + 3] & 0xFF | ((c00.data[v + 1] & 0xFF) << 16 | (c00.data[v] & 0xFF) << 24 | (c00.data[v + 2] & 0xFF) << 8);
        l0.setSize$okio(l0.size() - 4L);
        if(v + 4 == v1) {
            l0.head = c00.pop();
            d0.recycle(c00);
            return v5;
        }
        c00.pos = v + 4;
        return v5;
    }

    public static final long commonReadLong(l l0) {
        A.checkNotNullParameter(l0, "<this>");
        if(l0.size() < 8L) {
            throw new EOFException();
        }
        c0 c00 = l0.head;
        A.checkNotNull(c00);
        int v = c00.pos;
        int v1 = c00.limit;
        if(Long.compare(v1 - v, 8L) < 0) {
            return (((long)l0.readInt()) & 0xFFFFFFFFL) << 0x20 | 0xFFFFFFFFL & ((long)l0.readInt());
        }
        long v2 = (((long)c00.data[v]) & 0xFFL) << 56 | (((long)c00.data[v + 1]) & 0xFFL) << 0x30 | (((long)c00.data[v + 2]) & 0xFFL) << 40 | (((long)c00.data[v + 3]) & 0xFFL) << 0x20 | (((long)c00.data[v + 4]) & 0xFFL) << 24 | (((long)c00.data[v + 5]) & 0xFFL) << 16 | (((long)c00.data[v + 6]) & 0xFFL) << 8 | ((long)c00.data[v + 7]) & 0xFFL;
        l0.setSize$okio(l0.size() - 8L);
        if(v + 8 == v1) {
            l0.head = c00.pop();
            d0.recycle(c00);
            return v2;
        }
        c00.pos = v + 8;
        return v2;
    }

    public static final short commonReadShort(l l0) {
        A.checkNotNullParameter(l0, "<this>");
        if(l0.size() < 2L) {
            throw new EOFException();
        }
        c0 c00 = l0.head;
        A.checkNotNull(c00);
        int v = c00.pos;
        int v1 = c00.limit;
        if(v1 - v < 2) {
            int v2 = l0.readByte();
            return (short)(l0.readByte() & 0xFF | (v2 & 0xFF) << 8);
        }
        int v3 = c00.data[v + 1] & 0xFF | (c00.data[v] & 0xFF) << 8;
        l0.setSize$okio(l0.size() - 2L);
        if(v + 2 == v1) {
            l0.head = c00.pop();
            d0.recycle(c00);
            return (short)v3;
        }
        c00.pos = v + 2;
        return (short)v3;
    }

    public static final i commonReadUnsafe(l l0, i i0) {
        A.checkNotNullParameter(l0, "<this>");
        A.checkNotNullParameter(i0, "unsafeCursor");
        i i1 = b.resolveDefaultParameter(i0);
        if(i1.buffer != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        i1.buffer = l0;
        i1.readWrite = false;
        return i1;
    }

    public static final String commonReadUtf8(l l0, long v) {
        A.checkNotNullParameter(l0, "<this>");
        int v1 = Long.compare(v, 0L);
        if(v1 < 0 || v > 0x7FFFFFFFL) {
            throw new IllegalArgumentException(e.m(v, "byteCount: ").toString());
        }
        if(l0.size() < v) {
            throw new EOFException();
        }
        if(v1 == 0) {
            return "";
        }
        c0 c00 = l0.head;
        A.checkNotNull(c00);
        int v2 = c00.pos;
        if(((long)v2) + v > ((long)c00.limit)) {
            return j.commonToUtf8String$default(l0.readByteArray(v), 0, 0, 3, null);
        }
        String s = j.commonToUtf8String(c00.data, v2, v2 + ((int)v));
        c00.pos += (int)v;
        l0.setSize$okio(l0.size() - v);
        if(c00.pos == c00.limit) {
            l0.head = c00.pop();
            d0.recycle(c00);
        }
        return s;
    }

    public static final int commonReadUtf8CodePoint(l l0) {
        int v4;
        int v3;
        int v2;
        A.checkNotNullParameter(l0, "<this>");
        if(l0.size() == 0L) {
            throw new EOFException();
        }
        int v = l0.getByte(0L);
        int v1 = 1;
        if((v & 0x80) == 0) {
            v2 = v & 0x7F;
            v3 = 0;
            v4 = 1;
            goto label_23;
        }
        if((v & 0xE0) == 0xC0) {
            v2 = v & 0x1F;
            v4 = 2;
            v3 = 0x80;
            goto label_23;
        }
        boolean z = false;
        if((v & 0xF0) == 0xE0) {
            z = true;
            v2 = v & 15;
            v4 = 3;
            v3 = 0x800;
        }
        else if((v & 0xF8) == 0xF0) {
            z = true;
            v2 = v & 7;
            v4 = 4;
            v3 = 0x10000;
        }
        if(z) {
        label_23:
            if(l0.size() >= ((long)v4)) {
                while(v1 < v4) {
                    int v5 = l0.getByte(((long)v1));
                    if((v5 & 0xC0) == 0x80) {
                        v2 = v2 << 6 | v5 & 0x3F;
                        ++v1;
                        continue;
                    }
                    l0.skip(((long)v1));
                    return 0xFFFD;
                }
                l0.skip(((long)v4));
                return v2 > 0x10FFFF || 0xD800 <= v2 && v2 < 0xE000 || v2 < v3 ? 0xFFFD : v2;
            }
            StringBuilder stringBuilder0 = d.f(v4, "size < ", ": ");
            stringBuilder0.append(l0.size());
            stringBuilder0.append(" (to read code point prefixed 0x");
            stringBuilder0.append(b.toHexString(((byte)v)));
            stringBuilder0.append(')');
            throw new EOFException(stringBuilder0.toString());
        }
        l0.skip(1L);
        return 0xFFFD;
    }

    public static final String commonReadUtf8Line(l l0) {
        A.checkNotNullParameter(l0, "<this>");
        long v = l0.indexOf(10);
        if(v != -1L) {
            return a.readUtf8Line(l0, v);
        }
        return l0.size() == 0L ? null : l0.readUtf8(l0.size());
    }

    public static final String commonReadUtf8LineStrict(l l0, long v) {
        long v1 = 0x7FFFFFFFFFFFFFFFL;
        A.checkNotNullParameter(l0, "<this>");
        if(v < 0L) {
            throw new IllegalArgumentException(e.m(v, "limit < 0: ").toString());
        }
        if(Long.compare(v, 0x7FFFFFFFFFFFFFFFL) != 0) {
            v1 = v + 1L;
        }
        long v2 = l0.indexOf(10, 0L, v1);
        if(v2 != -1L) {
            return a.readUtf8Line(l0, v2);
        }
        if(v1 < l0.size() && l0.getByte(v1 - 1L) == 13 && l0.getByte(v1) == 10) {
            return a.readUtf8Line(l0, v1);
        }
        l l1 = new l();
        l0.copyTo(l1, 0L, Math.min(0x20L, l0.size()));
        throw new EOFException("\\n not found: limit=" + Math.min(l0.size(), v) + " content=" + l1.readByteString().hex() + '…');
    }

    public static final long commonResizeBuffer(i i0, long v) {
        A.checkNotNullParameter(i0, "<this>");
        l l0 = i0.buffer;
        if(l0 == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        if(!i0.readWrite) {
            throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers");
        }
        long v1 = l0.size();
        if(Long.compare(v, v1) <= 0) {
            if(v < 0L) {
                throw new IllegalArgumentException(e.m(v, "newSize < 0: ").toString());
            }
            long v2 = v1 - v;
            while(v2 > 0L) {
                c0 c00 = l0.head;
                A.checkNotNull(c00);
                c0 c01 = c00.prev;
                A.checkNotNull(c01);
                int v3 = c01.limit;
                long v4 = (long)(v3 - c01.pos);
                if(v4 <= v2) {
                    l0.head = c01.pop();
                    d0.recycle(c01);
                    v2 -= v4;
                }
                else {
                    c01.limit = v3 - ((int)v2);
                    if(true) {
                        break;
                    }
                }
            }
            i0.setSegment$okio(null);
            i0.offset = v;
            i0.data = null;
            i0.start = -1;
            i0.end = -1;
        }
        else {
            long v5 = v - v1;
            boolean z = true;
            while(v5 > 0L) {
                c0 c02 = l0.writableSegment$okio(1);
                int v6 = (int)Math.min(v5, 0x2000 - c02.limit);
                c02.limit += v6;
                v5 -= (long)v6;
                if(z) {
                    i0.setSegment$okio(c02);
                    i0.offset = v1;
                    i0.data = c02.data;
                    i0.start = c02.limit - v6;
                    i0.end = c02.limit;
                    z = false;
                }
            }
        }
        l0.setSize$okio(v);
        return v1;
    }

    public static final int commonSeek(i i0, long v) {
        c0 c02;
        A.checkNotNullParameter(i0, "<this>");
        l l0 = i0.buffer;
        if(l0 == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        int v1 = Long.compare(v, -1L);
        if(v1 < 0 || v > l0.size()) {
            throw new ArrayIndexOutOfBoundsException("offset=" + v + " > size=" + l0.size());
        }
        if(v1 != 0 && v != l0.size()) {
            long v2 = l0.size();
            c0 c00 = l0.head;
            long v3 = 0L;
            if(i0.getSegment$okio() == null) {
                c02 = c00;
            }
            else {
                long v4 = i0.offset;
                int v5 = i0.start;
                c0 c01 = i0.getSegment$okio();
                A.checkNotNull(c01);
                long v6 = v4 - ((long)(v5 - c01.pos));
                if(v6 > v) {
                    c02 = c00;
                    c00 = i0.getSegment$okio();
                    v2 = v6;
                }
                else {
                    c02 = i0.getSegment$okio();
                    v3 = v6;
                }
            }
            if(v2 - v > v - v3) {
                while(true) {
                    A.checkNotNull(c02);
                    int v7 = c02.limit;
                    int v8 = c02.pos;
                    if(v < ((long)(v7 - v8)) + v3) {
                        break;
                    }
                    v3 += (long)(v7 - v8);
                    c02 = c02.next;
                }
            }
            else {
                while(v2 > v) {
                    A.checkNotNull(c00);
                    c00 = c00.prev;
                    A.checkNotNull(c00);
                    v2 -= (long)(c00.limit - c00.pos);
                }
                v3 = v2;
                c02 = c00;
            }
            if(i0.readWrite) {
                A.checkNotNull(c02);
                if(c02.shared) {
                    c0 c03 = c02.unsharedCopy();
                    if(l0.head == c02) {
                        l0.head = c03;
                    }
                    c02 = c02.push(c03);
                    c0 c04 = c02.prev;
                    A.checkNotNull(c04);
                    c04.pop();
                }
            }
            i0.setSegment$okio(c02);
            i0.offset = v;
            A.checkNotNull(c02);
            i0.data = c02.data;
            int v9 = c02.pos + ((int)(v - v3));
            i0.start = v9;
            i0.end = c02.limit;
            return c02.limit - v9;
        }
        i0.setSegment$okio(null);
        i0.offset = v;
        i0.data = null;
        i0.start = -1;
        i0.end = -1;
        return -1;
    }

    public static final int commonSelect(l l0, S s0) {
        A.checkNotNullParameter(l0, "<this>");
        A.checkNotNullParameter(s0, "options");
        int v = a.selectPrefix$default(l0, s0, false, 2, null);
        if(v == -1) {
            return -1;
        }
        l0.skip(((long)s0.getByteStrings$okio()[v].size()));
        return v;
    }

    public static final void commonSkip(l l0, long v) {
        A.checkNotNullParameter(l0, "<this>");
        while(v > 0L) {
            c0 c00 = l0.head;
            if(c00 == null) {
                throw new EOFException();
            }
            int v1 = (int)Math.min(v, c00.limit - c00.pos);
            l0.setSize$okio(l0.size() - ((long)v1));
            v -= (long)v1;
            int v2 = c00.pos + v1;
            c00.pos = v2;
            if(v2 == c00.limit) {
                l0.head = c00.pop();
                d0.recycle(c00);
            }
        }
    }

    public static final ByteString commonSnapshot(l l0) {
        A.checkNotNullParameter(l0, "<this>");
        if(l0.size() > 0x7FFFFFFFL) {
            throw new IllegalStateException(("size > Int.MAX_VALUE: " + l0.size()).toString());
        }
        return l0.snapshot(((int)l0.size()));
    }

    public static final ByteString commonSnapshot(l l0, int v) {
        A.checkNotNullParameter(l0, "<this>");
        if(v == 0) {
            return ByteString.EMPTY;
        }
        b.checkOffsetAndCount(l0.size(), 0L, v);
        c0 c00 = l0.head;
        int v1 = 0;
        int v2 = 0;
        int v3 = 0;
        while(v2 < v) {
            A.checkNotNull(c00);
            int v4 = c00.limit;
            int v5 = c00.pos;
            if(v4 == v5) {
                throw new AssertionError("s.limit == s.pos");
            }
            v2 += v4 - v5;
            ++v3;
            c00 = c00.next;
        }
        byte[][] arr2_b = new byte[v3][];
        int[] arr_v = new int[v3 * 2];
        c0 c01 = l0.head;
        int v6 = 0;
        while(v1 < v) {
            A.checkNotNull(c01);
            arr2_b[v6] = c01.data;
            v1 += c01.limit - c01.pos;
            arr_v[v6] = Math.min(v1, v);
            arr_v[v6 + v3] = c01.pos;
            c01.shared = true;
            ++v6;
            c01 = c01.next;
        }
        return new SegmentedByteString(arr2_b, arr_v);
    }

    public static final c0 commonWritableSegment(l l0, int v) {
        A.checkNotNullParameter(l0, "<this>");
        if(v < 1 || v > 0x2000) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        c0 c00 = l0.head;
        if(c00 == null) {
            c0 c01 = d0.take();
            l0.head = c01;
            c01.prev = c01;
            c01.next = c01;
            return c01;
        }
        A.checkNotNull(c00);
        c0 c02 = c00.prev;
        A.checkNotNull(c02);
        return c02.limit + v <= 0x2000 && c02.owner ? c02 : c02.push(d0.take());
    }

    public static final l commonWrite(l l0, ByteString byteString0, int v, int v1) {
        A.checkNotNullParameter(l0, "<this>");
        A.checkNotNullParameter(byteString0, "byteString");
        byteString0.write$okio(l0, v, v1);
        return l0;
    }

    public static final l commonWrite(l l0, g0 g00, long v) {
        A.checkNotNullParameter(l0, "<this>");
        A.checkNotNullParameter(g00, "source");
        while(v > 0L) {
            long v1 = g00.read(l0, v);
            if(v1 == -1L) {
                throw new EOFException();
            }
            v -= v1;
        }
        return l0;
    }

    public static final l commonWrite(l l0, byte[] arr_b) {
        A.checkNotNullParameter(l0, "<this>");
        A.checkNotNullParameter(arr_b, "source");
        return l0.write(arr_b, 0, arr_b.length);
    }

    public static final l commonWrite(l l0, byte[] arr_b, int v, int v1) {
        A.checkNotNullParameter(l0, "<this>");
        A.checkNotNullParameter(arr_b, "source");
        b.checkOffsetAndCount(arr_b.length, v, v1);
        int v2 = v1 + v;
        while(v < v2) {
            c0 c00 = l0.writableSegment$okio(1);
            int v3 = Math.min(v2 - v, 0x2000 - c00.limit);
            int v4 = v + v3;
            G.copyInto(arr_b, c00.data, c00.limit, v, v4);
            c00.limit += v3;
            v = v4;
        }
        l0.setSize$okio(l0.size() + ((long)v1));
        return l0;
    }

    public static final void commonWrite(l l0, l l1, long v) {
        c0 c03;
        A.checkNotNullParameter(l0, "<this>");
        A.checkNotNullParameter(l1, "source");
        if(l1 == l0) {
            throw new IllegalArgumentException("source == this");
        }
        b.checkOffsetAndCount(l1.size(), 0L, v);
        while(v > 0L) {
            c0 c00 = l1.head;
            A.checkNotNull(c00);
            int v1 = c00.limit;
            c0 c01 = l1.head;
            A.checkNotNull(c01);
            if(v < ((long)(v1 - c01.pos))) {
                c0 c02 = l0.head;
                if(c02 == null) {
                    c03 = null;
                }
                else {
                    A.checkNotNull(c02);
                    c03 = c02.prev;
                }
                if(c03 != null && c03.owner && ((long)c03.limit) + v - ((long)(c03.shared ? 0 : c03.pos)) <= 0x2000L) {
                    c0 c04 = l1.head;
                    A.checkNotNull(c04);
                    c04.writeTo(c03, ((int)v));
                    l1.setSize$okio(l1.size() - v);
                    l0.setSize$okio(l0.size() + v);
                    return;
                }
                c0 c05 = l1.head;
                A.checkNotNull(c05);
                l1.head = c05.split(((int)v));
            }
            c0 c06 = l1.head;
            A.checkNotNull(c06);
            long v2 = (long)(c06.limit - c06.pos);
            l1.head = c06.pop();
            c0 c07 = l0.head;
            if(c07 == null) {
                l0.head = c06;
                c06.prev = c06;
                c06.next = c06;
            }
            else {
                A.checkNotNull(c07);
                c0 c08 = c07.prev;
                A.checkNotNull(c08);
                c08.push(c06).compact();
            }
            l1.setSize$okio(l1.size() - v2);
            l0.setSize$okio(l0.size() + v2);
            v -= v2;
        }
    }

    public static l commonWrite$default(l l0, ByteString byteString0, int v, int v1, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v = 0;
        }
        if((v2 & 4) != 0) {
            v1 = byteString0.size();
        }
        A.checkNotNullParameter(l0, "<this>");
        A.checkNotNullParameter(byteString0, "byteString");
        byteString0.write$okio(l0, v, v1);
        return l0;
    }

    public static final long commonWriteAll(l l0, g0 g00) {
        A.checkNotNullParameter(l0, "<this>");
        A.checkNotNullParameter(g00, "source");
        long v = 0L;
        long v1;
        while((v1 = g00.read(l0, 0x2000L)) != -1L) {
            v += v1;
        }
        return v;
    }

    public static final l commonWriteByte(l l0, int v) {
        A.checkNotNullParameter(l0, "<this>");
        c0 c00 = l0.writableSegment$okio(1);
        int v1 = c00.limit;
        c00.limit = v1 + 1;
        c00.data[v1] = (byte)v;
        l0.setSize$okio(l0.size() + 1L);
        return l0;
    }

    public static final l commonWriteDecimalLong(l l0, long v) {
        boolean z;
        int v1 = 1;
        A.checkNotNullParameter(l0, "<this>");
        int v2 = Long.compare(v, 0L);
        if(v2 == 0) {
            return l0.writeByte(0x30);
        }
        if(v2 < 0) {
            v = -v;
            if(v < 0L) {
                return l0.writeUtf8("-9223372036854775808");
            }
            z = true;
        }
        else {
            z = false;
        }
        if(Long.compare(v, 100000000L) >= 0) {
            if(v >= 1000000000000L) {
                if(v >= 1000000000000000L) {
                    if(v >= 100000000000000000L) {
                        v1 = v >= 1000000000000000000L ? 19 : 18;
                    }
                    else if(v < 10000000000000000L) {
                        v1 = 16;
                    }
                    else {
                        v1 = 17;
                    }
                }
                else if(v < 10000000000000L) {
                    v1 = 13;
                }
                else if(v < 100000000000000L) {
                    v1 = 14;
                }
                else {
                    v1 = 15;
                }
            }
            else if(v >= 10000000000L) {
                v1 = v < 100000000000L ? 11 : 12;
            }
            else if(v < 1000000000L) {
                v1 = 9;
            }
            else {
                v1 = 10;
            }
        }
        else if(v >= 10000L) {
            if(v >= 1000000L) {
                v1 = v < 10000000L ? 7 : 8;
            }
            else if(v < 100000L) {
                v1 = 5;
            }
            else {
                v1 = 6;
            }
        }
        else if(v >= 100L) {
            v1 = v < 1000L ? 3 : 4;
        }
        else if(v >= 10L) {
            v1 = 2;
        }
        if(z) {
            ++v1;
        }
        c0 c00 = l0.writableSegment$okio(v1);
        byte[] arr_b = c00.data;
        int v3 = c00.limit + v1;
        while(v != 0L) {
            --v3;
            arr_b[v3] = a.getHEX_DIGIT_BYTES()[((int)(v % 10L))];
            v /= 10L;
        }
        if(z) {
            arr_b[v3 - 1] = 45;
        }
        c00.limit += v1;
        l0.setSize$okio(l0.size() + ((long)v1));
        return l0;
    }

    public static final l commonWriteHexadecimalUnsignedLong(l l0, long v) {
        A.checkNotNullParameter(l0, "<this>");
        if(v == 0L) {
            return l0.writeByte(0x30);
        }
        long v1 = v >>> 1 | v;
        long v2 = v1 | v1 >>> 2;
        long v3 = v2 | v2 >>> 4;
        long v4 = v3 | v3 >>> 8;
        long v5 = v4 | v4 >>> 16;
        long v6 = v5 | v5 >>> 0x20;
        long v7 = v6 - (v6 >>> 1 & 0x5555555555555555L);
        long v8 = (v7 >>> 2 & 0x3333333333333333L) + (v7 & 0x3333333333333333L);
        long v9 = (v8 >>> 4) + v8 & 0xF0F0F0F0F0F0F0FL;
        long v10 = v9 + (v9 >>> 8);
        long v11 = v10 + (v10 >>> 16);
        int v12 = (int)(((v11 & 0x3FL) + (v11 >>> 0x20 & 0x3FL) + 3L) / 4L);
        c0 c00 = l0.writableSegment$okio(v12);
        byte[] arr_b = c00.data;
        int v13 = c00.limit;
        for(int v14 = v13 + v12 - 1; v14 >= v13; --v14) {
            arr_b[v14] = a.getHEX_DIGIT_BYTES()[((int)(15L & v))];
            v >>>= 4;
        }
        c00.limit += v12;
        l0.setSize$okio(l0.size() + ((long)v12));
        return l0;
    }

    public static final l commonWriteInt(l l0, int v) {
        A.checkNotNullParameter(l0, "<this>");
        c0 c00 = l0.writableSegment$okio(4);
        int v1 = c00.limit;
        c00.data[v1] = (byte)(v >>> 24 & 0xFF);
        c00.data[v1 + 1] = (byte)(v >>> 16 & 0xFF);
        c00.data[v1 + 2] = (byte)(v >>> 8 & 0xFF);
        c00.data[v1 + 3] = (byte)(v & 0xFF);
        c00.limit = v1 + 4;
        l0.setSize$okio(l0.size() + 4L);
        return l0;
    }

    public static final l commonWriteLong(l l0, long v) {
        A.checkNotNullParameter(l0, "<this>");
        c0 c00 = l0.writableSegment$okio(8);
        int v1 = c00.limit;
        c00.data[v1] = (byte)(((int)(v >>> 56 & 0xFFL)));
        c00.data[v1 + 1] = (byte)(((int)(v >>> 0x30 & 0xFFL)));
        c00.data[v1 + 2] = (byte)(((int)(v >>> 40 & 0xFFL)));
        c00.data[v1 + 3] = (byte)(((int)(v >>> 0x20 & 0xFFL)));
        c00.data[v1 + 4] = (byte)(((int)(v >>> 24 & 0xFFL)));
        c00.data[v1 + 5] = (byte)(((int)(v >>> 16 & 0xFFL)));
        c00.data[v1 + 6] = (byte)(((int)(v >>> 8 & 0xFFL)));
        c00.data[v1 + 7] = (byte)(((int)(v & 0xFFL)));
        c00.limit = v1 + 8;
        l0.setSize$okio(l0.size() + 8L);
        return l0;
    }

    public static final l commonWriteShort(l l0, int v) {
        A.checkNotNullParameter(l0, "<this>");
        c0 c00 = l0.writableSegment$okio(2);
        int v1 = c00.limit;
        c00.data[v1] = (byte)(v >>> 8 & 0xFF);
        c00.data[v1 + 1] = (byte)(v & 0xFF);
        c00.limit = v1 + 2;
        l0.setSize$okio(l0.size() + 2L);
        return l0;
    }

    public static final l commonWriteUtf8(l l0, String s, int v, int v1) {
        A.checkNotNullParameter(l0, "<this>");
        A.checkNotNullParameter(s, "string");
        if(v < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + v).toString());
        }
        if(v1 < v) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + v1 + " < " + v).toString());
        }
        if(v1 <= s.length()) {
            while(v < v1) {
                int v2 = s.charAt(v);
                if(v2 < 0x80) {
                    c0 c00 = l0.writableSegment$okio(1);
                    byte[] arr_b = c00.data;
                    int v3 = c00.limit - v;
                    int v4 = Math.min(v1, 0x2000 - v3);
                    int v5 = v + 1;
                    arr_b[v + v3] = (byte)v2;
                    while(true) {
                        v = v5;
                        if(v >= v4) {
                            break;
                        }
                        int v6 = s.charAt(v);
                        if(v6 >= 0x80) {
                            break;
                        }
                        v5 = v + 1;
                        arr_b[v + v3] = (byte)v6;
                    }
                    int v7 = v3 + v - c00.limit;
                    c00.limit += v7;
                    l0.setSize$okio(l0.size() + ((long)v7));
                }
                else {
                    if(v2 < 0x800) {
                        c0 c01 = l0.writableSegment$okio(2);
                        int v8 = c01.limit;
                        c01.data[v8] = (byte)(v2 >> 6 | 0xC0);
                        c01.data[v8 + 1] = (byte)(v2 & 0x3F | 0x80);
                        c01.limit = v8 + 2;
                        l0.setSize$okio(l0.size() + 2L);
                    }
                    else if(v2 < 0xD800 || v2 > 0xDFFF) {
                        c0 c03 = l0.writableSegment$okio(3);
                        int v12 = c03.limit;
                        c03.data[v12] = (byte)(v2 >> 12 | 0xE0);
                        c03.data[v12 + 1] = (byte)(0x3F & v2 >> 6 | 0x80);
                        c03.data[v12 + 2] = (byte)(v2 & 0x3F | 0x80);
                        c03.limit = v12 + 3;
                        l0.setSize$okio(l0.size() + 3L);
                    }
                    else {
                        int v9 = v + 1 >= v1 ? 0 : s.charAt(v + 1);
                        if(v2 > 0xDBFF || 0xDC00 > v9 || v9 >= 0xE000) {
                            l0.writeByte(0x3F);
                            ++v;
                        }
                        else {
                            int v10 = ((v2 & 0x3FF) << 10 | v9 & 0x3FF) + 0x10000;
                            c0 c02 = l0.writableSegment$okio(4);
                            int v11 = c02.limit;
                            c02.data[v11] = (byte)(v10 >> 18 | 0xF0);
                            c02.data[v11 + 1] = (byte)(v10 >> 12 & 0x3F | 0x80);
                            c02.data[v11 + 2] = (byte)(v10 >> 6 & 0x3F | 0x80);
                            c02.data[v11 + 3] = (byte)(v10 & 0x3F | 0x80);
                            c02.limit = v11 + 4;
                            l0.setSize$okio(l0.size() + 4L);
                            v += 2;
                        }
                        continue;
                    }
                    ++v;
                }
            }
            return l0;
        }
        StringBuilder stringBuilder0 = d.f(v1, "endIndex > string.length: ", " > ");
        stringBuilder0.append(s.length());
        throw new IllegalArgumentException(stringBuilder0.toString().toString());
    }

    public static final l commonWriteUtf8CodePoint(l l0, int v) {
        A.checkNotNullParameter(l0, "<this>");
        if(v < 0x80) {
            l0.writeByte(v);
            return l0;
        }
        if(v < 0x800) {
            c0 c00 = l0.writableSegment$okio(2);
            int v1 = c00.limit;
            c00.data[v1] = (byte)(v >> 6 | 0xC0);
            c00.data[v1 + 1] = (byte)(v & 0x3F | 0x80);
            c00.limit = v1 + 2;
            l0.setSize$okio(l0.size() + 2L);
            return l0;
        }
        if(0xD800 <= v && v < 0xE000) {
            l0.writeByte(0x3F);
            return l0;
        }
        if(v < 0x10000) {
            c0 c01 = l0.writableSegment$okio(3);
            int v2 = c01.limit;
            c01.data[v2] = (byte)(v >> 12 | 0xE0);
            c01.data[v2 + 1] = (byte)(v >> 6 & 0x3F | 0x80);
            c01.data[v2 + 2] = (byte)(v & 0x3F | 0x80);
            c01.limit = v2 + 3;
            l0.setSize$okio(l0.size() + 3L);
            return l0;
        }
        if(v > 0x10FFFF) {
            throw new IllegalArgumentException("Unexpected code point: 0x" + b.toHexString(v));
        }
        c0 c02 = l0.writableSegment$okio(4);
        int v3 = c02.limit;
        c02.data[v3] = (byte)(v >> 18 | 0xF0);
        c02.data[v3 + 1] = (byte)(v >> 12 & 0x3F | 0x80);
        c02.data[v3 + 2] = (byte)(v >> 6 & 0x3F | 0x80);
        c02.data[v3 + 3] = (byte)(v & 0x3F | 0x80);
        c02.limit = v3 + 4;
        l0.setSize$okio(l0.size() + 4L);
        return l0;
    }

    public static final byte[] getHEX_DIGIT_BYTES() {
        return a.a;
    }

    public static void getHEX_DIGIT_BYTES$annotations() {
    }

    public static final boolean rangeEquals(c0 c00, int v, byte[] arr_b, int v1, int v2) {
        A.checkNotNullParameter(c00, "segment");
        A.checkNotNullParameter(arr_b, "bytes");
        int v3 = c00.limit;
        byte[] arr_b1 = c00.data;
        while(v1 < v2) {
            if(v == v3) {
                c00 = c00.next;
                A.checkNotNull(c00);
                arr_b1 = c00.data;
                v = c00.pos;
                v3 = c00.limit;
            }
            if(arr_b1[v] != arr_b[v1]) {
                return false;
            }
            ++v;
            ++v1;
        }
        return true;
    }

    public static final String readUtf8Line(l l0, long v) {
        String s;
        A.checkNotNullParameter(l0, "<this>");
        if(Long.compare(v, 0L) > 0 && l0.getByte(v - 1L) == 13) {
            s = l0.readUtf8(v - 1L);
            l0.skip(2L);
            return s;
        }
        s = l0.readUtf8(v);
        l0.skip(1L);
        return s;
    }

    public static final Object seek(l l0, long v, p p0) {
        A.checkNotNullParameter(l0, "<this>");
        A.checkNotNullParameter(p0, "lambda");
        c0 c00 = l0.head;
        if(c00 == null) {
            return p0.invoke(null, -1L);
        }
        if(l0.size() - v < v) {
            long v1;
            for(v1 = l0.size(); v1 > v; v1 -= (long)(c00.limit - c00.pos)) {
                c00 = c00.prev;
                A.checkNotNull(c00);
            }
            return p0.invoke(c00, v1);
        }
        long v2 = 0L;
        long v3;
        while((v3 = ((long)(c00.limit - c00.pos)) + v2) <= v) {
            c00 = c00.next;
            A.checkNotNull(c00);
            v2 = v3;
        }
        return p0.invoke(c00, v2);
    }

    public static final int selectPrefix(l l0, S s0, boolean z) {
        int v11;
        int v10;
        c0 c03;
        int v9;
        int v8;
        A.checkNotNullParameter(l0, "<this>");
        A.checkNotNullParameter(s0, "options");
        c0 c00 = l0.head;
        if(c00 == null) {
            return z ? -2 : -1;
        }
        byte[] arr_b = c00.data;
        int v = c00.pos;
        int v1 = c00.limit;
        int[] arr_v = s0.getTrie$okio();
        c0 c01 = c00;
        int v2 = -1;
        int v3 = 0;
    alab1:
        while(true) {
            int v4 = arr_v[v3];
            int v5 = v3 + 2;
            int v6 = arr_v[v3 + 1];
            if(v6 != -1) {
                v2 = v6;
            }
            if(c01 == null) {
                break;
            }
            if(v4 < 0) {
                int v7 = v5 - v4;
                while(true) {
                    if((arr_b[v] & 0xFF) != arr_v[v5]) {
                        return v2;
                    }
                    boolean z1 = v5 + 1 == v7;
                    if(v + 1 == v1) {
                        A.checkNotNull(c01);
                        c0 c02 = c01.next;
                        A.checkNotNull(c02);
                        v8 = c02.pos;
                        byte[] arr_b1 = c02.data;
                        v9 = c02.limit;
                        if(c02 == c00) {
                            if(!z1) {
                                break alab1;
                            }
                            arr_b = arr_b1;
                            c03 = null;
                        }
                        else {
                            c03 = c02;
                            arr_b = arr_b1;
                        }
                    }
                    else {
                        c03 = c01;
                        v9 = v1;
                        v8 = v + 1;
                    }
                    if(z1) {
                        v10 = arr_v[v5 + 1];
                        v11 = v8;
                        v1 = v9;
                        c01 = c03;
                        break;
                    }
                    v = v8;
                    v1 = v9;
                    c01 = c03;
                    ++v5;
                }
            }
            else {
                v11 = v + 1;
                int v12 = arr_b[v] & 0xFF;
                int v13 = v5 + v4;
                while(true) {
                    if(v5 == v13) {
                        return v2;
                    }
                    if(v12 == arr_v[v5]) {
                        break;
                    }
                    ++v5;
                }
                v10 = arr_v[v5 + v4];
                if(v11 == v1) {
                    c01 = c01.next;
                    A.checkNotNull(c01);
                    v11 = c01.pos;
                    arr_b = c01.data;
                    v1 = c01.limit;
                    if(c01 == c00) {
                        c01 = null;
                    }
                }
            }
            if(v10 >= 0) {
                return v10;
            }
            v3 = -v10;
            v = v11;
        }
        return z ? -2 : v2;
    }

    public static int selectPrefix$default(l l0, S s0, boolean z, int v, Object object0) {
        if((v & 2) != 0) {
            z = false;
        }
        return a.selectPrefix(l0, s0, z);
    }
}

