package okio;

import B.e;
import java.io.EOFException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.collections.G;
import kotlin.f;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.widget.errorlayout.d;
import okio.internal.a;

public final class l implements Cloneable, ByteChannel, m, n {
    public long b;
    public c0 head;

    @f
    public final byte -deprecated_getByte(long v) {
        return this.getByte(v);
    }

    @f
    public final long -deprecated_size() {
        return this.b;
    }

    public l() {
        super();
    }

    public final ByteString a(String s) {
        MessageDigest messageDigest0 = MessageDigest.getInstance(s);
        c0 c00 = this.head;
        if(c00 != null) {
            messageDigest0.update(c00.data, c00.pos, c00.limit - c00.pos);
            c0 c01 = c00.next;
            A.checkNotNull(c01);
            while(c01 != c00) {
                messageDigest0.update(c01.data, c01.pos, c01.limit - c01.pos);
                c01 = c01.next;
                A.checkNotNull(c01);
            }
        }
        byte[] arr_b = messageDigest0.digest();
        A.checkNotNullExpressionValue(arr_b, "digest(...)");
        return new ByteString(arr_b);
    }

    public final ByteString b(String s, ByteString byteString0) {
        try {
            Mac mac0 = Mac.getInstance(s);
            mac0.init(new SecretKeySpec(byteString0.internalArray$okio(), s));
            c0 c00 = this.head;
            if(c00 != null) {
                mac0.update(c00.data, c00.pos, c00.limit - c00.pos);
                c0 c01 = c00.next;
                A.checkNotNull(c01);
                while(c01 != c00) {
                    mac0.update(c01.data, c01.pos, c01.limit - c01.pos);
                    c01 = c01.next;
                    A.checkNotNull(c01);
                }
            }
            byte[] arr_b = mac0.doFinal();
            A.checkNotNullExpressionValue(arr_b, "doFinal(...)");
            return new ByteString(arr_b);
        }
        catch(InvalidKeyException invalidKeyException0) {
        }
        throw new IllegalArgumentException(invalidKeyException0);
    }

    @Override  // okio.n, okio.m
    public l buffer() {
        return this;
    }

    public final void c(InputStream inputStream0, long v, boolean z) {
        while(true) {
            if(v <= 0L && !z) {
                return;
            }
            c0 c00 = this.writableSegment$okio(1);
            int v1 = inputStream0.read(c00.data, c00.limit, ((int)Math.min(v, 0x2000 - c00.limit)));
            if(v1 == -1) {
                if(c00.pos == c00.limit) {
                    this.head = c00.pop();
                    d0.recycle(c00);
                }
                if(!z) {
                    throw new EOFException();
                }
                return;
            }
            c00.limit += v1;
            this.b += (long)v1;
            v -= (long)v1;
        }
    }

    public final void clear() {
        this.skip(this.size());
    }

    @Override
    public Object clone() {
        return this.clone();
    }

    public l clone() {
        return this.copy();
    }

    @Override  // okio.n, okio.m
    public void close() {
    }

    public final long completeSegmentByteCount() {
        long v = this.size();
        if(v != 0L) {
            c0 c00 = this.head;
            A.checkNotNull(c00);
            c0 c01 = c00.prev;
            A.checkNotNull(c01);
            return c01.limit >= 0x2000 || !c01.owner ? v : v - ((long)(c01.limit - c01.pos));
        }
        return 0L;
    }

    public final l copy() {
        l l0 = new l();
        if(this.size() != 0L) {
            c0 c00 = this.head;
            A.checkNotNull(c00);
            c0 c01 = c00.sharedCopy();
            l0.head = c01;
            c01.prev = c01;
            c01.next = c01;
            for(c0 c02 = c00.next; c02 != c00; c02 = c02.next) {
                c0 c03 = c01.prev;
                A.checkNotNull(c03);
                A.checkNotNull(c02);
                c03.push(c02.sharedCopy());
            }
            l0.setSize$okio(this.size());
        }
        return l0;
    }

    public final l copyTo(OutputStream outputStream0) {
        A.checkNotNullParameter(outputStream0, "out");
        return l.copyTo$default(this, outputStream0, 0L, 0L, 6, null);
    }

    public final l copyTo(OutputStream outputStream0, long v) {
        A.checkNotNullParameter(outputStream0, "out");
        return l.copyTo$default(this, outputStream0, v, 0L, 4, null);
    }

    public final l copyTo(OutputStream outputStream0, long v, long v1) {
        A.checkNotNullParameter(outputStream0, "out");
        b.checkOffsetAndCount(this.b, v, v1);
        if(v1 == 0L) {
            return this;
        }
        c0 c00;
        for(c00 = this.head; true; c00 = c00.next) {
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
            int v4 = (int)(((long)c00.pos) + v);
            int v5 = (int)Math.min(c00.limit - v4, v1);
            outputStream0.write(c00.data, v4, v5);
            v1 -= (long)v5;
            c00 = c00.next;
            v = 0L;
        }
        return this;
    }

    public final l copyTo(l l0, long v) {
        A.checkNotNullParameter(l0, "out");
        return this.copyTo(l0, v, this.b - v);
    }

    public final l copyTo(l l0, long v, long v1) {
        A.checkNotNullParameter(l0, "out");
        b.checkOffsetAndCount(this.size(), v, v1);
        if(v1 != 0L) {
            l0.setSize$okio(l0.size() + v1);
            c0 c00;
            for(c00 = this.head; true; c00 = c00.next) {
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
                c0 c02 = l0.head;
                if(c02 == null) {
                    c01.prev = c01;
                    c01.next = c01;
                    l0.head = c01;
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
        }
        return this;
    }

    public static l copyTo$default(l l0, OutputStream outputStream0, long v, long v1, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v = 0L;
        }
        if((v2 & 4) != 0) {
            v1 = l0.b - v;
        }
        return l0.copyTo(outputStream0, v, v1);
    }

    public static l copyTo$default(l l0, l l1, long v, int v1, Object object0) {
        if((v1 & 2) != 0) {
            v = 0L;
        }
        return l0.copyTo(l1, v);
    }

    public static l copyTo$default(l l0, l l1, long v, long v1, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v = 0L;
        }
        return l0.copyTo(l1, v, v1);
    }

    public l emit() [...] // Inlined contents

    @Override  // okio.m
    public m emit() {
        return this;
    }

    public l emitCompleteSegments() [...] // Inlined contents

    @Override  // okio.m
    public m emitCompleteSegments() {
        return this;
    }

    @Override
    public boolean equals(Object object0) {
        if(this != object0) {
            if(!(object0 instanceof l) || this.size() != ((l)object0).size()) {
                return false;
            }
            if(this.size() != 0L) {
                c0 c00 = this.head;
                A.checkNotNull(c00);
                c0 c01 = ((l)object0).head;
                A.checkNotNull(c01);
                int v = c00.pos;
                int v1 = c01.pos;
                for(long v2 = 0L; v2 < this.size(); v2 += v3) {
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
        }
        return true;
    }

    @Override  // okio.n
    public boolean exhausted() {
        return this.b == 0L;
    }

    @Override  // okio.m
    public void flush() {
    }

    @Override  // okio.n, okio.m
    public l getBuffer() {
        return this;
    }

    public final byte getByte(long v) {
        b.checkOffsetAndCount(this.size(), v, 1L);
        c0 c00 = this.head;
        if(c00 != null) {
            if(this.size() - v < v) {
                long v1;
                for(v1 = this.size(); v1 > v; v1 -= (long)(c00.limit - c00.pos)) {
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

    @Override
    public int hashCode() {
        c0 c00 = this.head;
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
        while(c00 != this.head);
        return v;
    }

    public final ByteString hmacSha1(ByteString byteString0) {
        A.checkNotNullParameter(byteString0, "key");
        return this.b("HmacSHA1", byteString0);
    }

    public final ByteString hmacSha256(ByteString byteString0) {
        A.checkNotNullParameter(byteString0, "key");
        return this.b("HmacSHA256", byteString0);
    }

    public final ByteString hmacSha512(ByteString byteString0) {
        A.checkNotNullParameter(byteString0, "key");
        return this.b("HmacSHA512", byteString0);
    }

    @Override  // okio.n
    public long indexOf(byte b) {
        return this.indexOf(b, 0L, 0x7FFFFFFFFFFFFFFFL);
    }

    @Override  // okio.n
    public long indexOf(byte b, long v) {
        return this.indexOf(b, v, 0x7FFFFFFFFFFFFFFFL);
    }

    @Override  // okio.n
    public long indexOf(byte b, long v, long v1) {
        int v4;
        long v2 = 0L;
        if(0L > v || v > v1) {
            throw new IllegalArgumentException(("size=" + this.size() + " fromIndex=" + v + " toIndex=" + v1).toString());
        }
        if(v1 > this.size()) {
            v1 = this.size();
        }
        if(Long.compare(v, v1) != 0) {
            c0 c00 = this.head;
            if(c00 != null) {
                if(this.size() - v < v) {
                    for(v2 = this.size(); v2 > v; v2 -= (long)(c00.limit - c00.pos)) {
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
            }
        }
        return -1L;
    }

    @Override  // okio.n
    public long indexOf(ByteString byteString0) {
        A.checkNotNullParameter(byteString0, "bytes");
        return this.indexOf(byteString0, 0L);
    }

    @Override  // okio.n
    public long indexOf(ByteString byteString0, long v) {
        int v6;
        long v1 = 0L;
        A.checkNotNullParameter(byteString0, "bytes");
        if(byteString0.size() <= 0) {
            throw new IllegalArgumentException("bytes is empty");
        }
        if(v < 0L) {
            throw new IllegalArgumentException(e.m(v, "fromIndex < 0: ").toString());
        }
        c0 c00 = this.head;
        if(c00 != null) {
            if(Long.compare(this.size() - v, v) < 0) {
                for(v1 = this.size(); v1 > v; v1 -= (long)(c00.limit - c00.pos)) {
                    c00 = c00.prev;
                    A.checkNotNull(c00);
                }
                byte[] arr_b = byteString0.internalArray$okio();
                int v2 = arr_b[0];
                int v3 = byteString0.size();
                long v4 = this.size() - ((long)v3) + 1L;
                while(v1 < v4) {
                    byte[] arr_b1 = c00.data;
                    int v5 = (int)Math.min(c00.limit, ((long)c00.pos) + v4 - v1);
                    for(v6 = (int)(((long)c00.pos) + v - v1); v6 < v5; ++v6) {
                        if(arr_b1[v6] == v2 && a.rangeEquals(c00, v6 + 1, arr_b, 1, v3)) {
                            return ((long)(v6 - c00.pos)) + v1;
                        }
                    }
                    v1 += (long)(c00.limit - c00.pos);
                    c00 = c00.next;
                    A.checkNotNull(c00);
                    v = v1;
                }
                return -1L;
            }
            long v7;
            while((v7 = ((long)(c00.limit - c00.pos)) + v1) <= v) {
                c00 = c00.next;
                A.checkNotNull(c00);
                v1 = v7;
            }
            byte[] arr_b2 = byteString0.internalArray$okio();
            int v8 = arr_b2[0];
            int v9 = byteString0.size();
            long v10 = this.size() - ((long)v9) + 1L;
            while(v1 < v10) {
                byte[] arr_b3 = c00.data;
                int v11 = (int)Math.min(c00.limit, ((long)c00.pos) + v10 - v1);
                v6 = (int)(((long)c00.pos) + v - v1);
                while(v6 < v11) {
                    if(arr_b3[v6] != v8 || !a.rangeEquals(c00, v6 + 1, arr_b2, 1, v9)) {
                        ++v6;
                        continue;
                    }
                    return ((long)(v6 - c00.pos)) + v1;
                }
                v1 += (long)(c00.limit - c00.pos);
                c00 = c00.next;
                A.checkNotNull(c00);
                v = v1;
            }
        }
        return -1L;
    }

    @Override  // okio.n
    public long indexOfElement(ByteString byteString0) {
        A.checkNotNullParameter(byteString0, "targetBytes");
        return this.indexOfElement(byteString0, 0L);
    }

    @Override  // okio.n
    public long indexOfElement(ByteString byteString0, long v) {
        int v4;
        A.checkNotNullParameter(byteString0, "targetBytes");
        long v1 = 0L;
        if(v < 0L) {
            throw new IllegalArgumentException(e.m(v, "fromIndex < 0: ").toString());
        }
        c0 c00 = this.head;
        if(c00 != null) {
            if(Long.compare(this.size() - v, v) < 0) {
                for(v1 = this.size(); v1 > v; v1 -= (long)(c00.limit - c00.pos)) {
                    c00 = c00.prev;
                    A.checkNotNull(c00);
                }
                if(byteString0.size() == 2) {
                    int v2 = byteString0.getByte(0);
                    int v3 = byteString0.getByte(1);
                    while(v1 < this.size()) {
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
                while(v1 < this.size()) {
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
                while(v1 < this.size()) {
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
            while(v1 < this.size()) {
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
        }
        return -1L;
    }

    @Override  // okio.n
    public InputStream inputStream() {
        return new j(this);
    }

    @Override
    public boolean isOpen() {
        return true;
    }

    public final ByteString md5() {
        return this.a("MD5");
    }

    @Override  // okio.m
    public OutputStream outputStream() {
        return new k(this);
    }

    @Override  // okio.n
    public n peek() {
        return N.buffer(new W(this));
    }

    @Override  // okio.n
    public boolean rangeEquals(long v, ByteString byteString0) {
        A.checkNotNullParameter(byteString0, "bytes");
        return this.rangeEquals(v, byteString0, 0, byteString0.size());
    }

    @Override  // okio.n
    public boolean rangeEquals(long v, ByteString byteString0, int v1, int v2) {
        A.checkNotNullParameter(byteString0, "bytes");
        if(Long.compare(v, 0L) >= 0 && v1 >= 0 && v2 >= 0 && this.size() - v >= ((long)v2) && byteString0.size() - v1 >= v2) {
            for(int v3 = 0; v3 < v2; ++v3) {
                if(this.getByte(((long)v3) + v) != byteString0.getByte(v1 + v3)) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public int read(ByteBuffer byteBuffer0) {
        A.checkNotNullParameter(byteBuffer0, "sink");
        c0 c00 = this.head;
        if(c00 == null) {
            return -1;
        }
        int v = Math.min(byteBuffer0.remaining(), c00.limit - c00.pos);
        byteBuffer0.put(c00.data, c00.pos, v);
        int v1 = c00.pos + v;
        c00.pos = v1;
        this.b -= (long)v;
        if(v1 == c00.limit) {
            this.head = c00.pop();
            d0.recycle(c00);
        }
        return v;
    }

    @Override  // okio.n
    public int read(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "sink");
        return this.read(arr_b, 0, arr_b.length);
    }

    @Override  // okio.n
    public int read(byte[] arr_b, int v, int v1) {
        A.checkNotNullParameter(arr_b, "sink");
        b.checkOffsetAndCount(arr_b.length, v, v1);
        c0 c00 = this.head;
        if(c00 == null) {
            return -1;
        }
        int v2 = Math.min(v1, c00.limit - c00.pos);
        G.copyInto(c00.data, arr_b, v, c00.pos, c00.pos + v2);
        c00.pos += v2;
        this.setSize$okio(this.size() - ((long)v2));
        if(c00.pos == c00.limit) {
            this.head = c00.pop();
            d0.recycle(c00);
        }
        return v2;
    }

    @Override  // okio.n
    public long read(l l0, long v) {
        A.checkNotNullParameter(l0, "sink");
        if(v < 0L) {
            throw new IllegalArgumentException(e.m(v, "byteCount < 0: ").toString());
        }
        if(this.size() == 0L) {
            return -1L;
        }
        if(v > this.size()) {
            v = this.size();
        }
        l0.write(this, v);
        return v;
    }

    @Override  // okio.n
    public long readAll(e0 e00) {
        A.checkNotNullParameter(e00, "sink");
        long v = this.size();
        if(v > 0L) {
            e00.write(this, v);
        }
        return v;
    }

    public final i readAndWriteUnsafe() {
        return l.readAndWriteUnsafe$default(this, null, 1, null);
    }

    public final i readAndWriteUnsafe(i i0) {
        A.checkNotNullParameter(i0, "unsafeCursor");
        return a.commonReadAndWriteUnsafe(this, i0);
    }

    public static i readAndWriteUnsafe$default(l l0, i i0, int v, Object object0) {
        if((v & 1) != 0) {
            i0 = b.getDEFAULT__new_UnsafeCursor();
        }
        return l0.readAndWriteUnsafe(i0);
    }

    @Override  // okio.n
    public byte readByte() {
        if(this.size() == 0L) {
            throw new EOFException();
        }
        c0 c00 = this.head;
        A.checkNotNull(c00);
        int v = c00.limit;
        int v1 = c00.pos + 1;
        byte b = c00.data[c00.pos];
        this.setSize$okio(this.size() - 1L);
        if(v1 == v) {
            this.head = c00.pop();
            d0.recycle(c00);
            return b;
        }
        c00.pos = v1;
        return b;
    }

    @Override  // okio.n
    public byte[] readByteArray() {
        return this.readByteArray(this.size());
    }

    @Override  // okio.n
    public byte[] readByteArray(long v) {
        if(v < 0L || v > 0x7FFFFFFFL) {
            throw new IllegalArgumentException(e.m(v, "byteCount: ").toString());
        }
        if(this.size() < v) {
            throw new EOFException();
        }
        byte[] arr_b = new byte[((int)v)];
        this.readFully(arr_b);
        return arr_b;
    }

    @Override  // okio.n
    public ByteString readByteString() {
        return this.readByteString(this.size());
    }

    @Override  // okio.n
    public ByteString readByteString(long v) {
        if(v < 0L || v > 0x7FFFFFFFL) {
            throw new IllegalArgumentException(e.m(v, "byteCount: ").toString());
        }
        if(this.size() < v) {
            throw new EOFException();
        }
        if(v >= 0x1000L) {
            ByteString byteString0 = this.snapshot(((int)v));
            this.skip(v);
            return byteString0;
        }
        return new ByteString(this.readByteArray(v));
    }

    @Override  // okio.n
    public long readDecimalLong() {
        if(this.size() == 0L) {
            throw new EOFException();
        }
        int v = 0;
        boolean z = false;
        long v1 = 0L;
        long v2 = -7L;
        boolean z1 = false;
        do {
            c0 c00 = this.head;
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
                    l l0 = new l().writeDecimalLong(v1).writeByte(v5);
                    if(!z) {
                        l0.readByte();
                    }
                    throw new NumberFormatException("Number too large: " + l0.readUtf8());
                }
                else if(v5 == 45 && v == 0) {
                    --v2;
                    z = true;
                }
                else {
                    goto label_28;
                }
                ++v3;
                ++v;
                continue;
            label_28:
                z1 = true;
                if(true) {
                    break;
                }
            }
            if(v3 == v4) {
                this.head = c00.pop();
                d0.recycle(c00);
            }
            else {
                c00.pos = v3;
            }
        }
        while(!z1 && this.head != null);
        this.setSize$okio(this.size() - ((long)v));
        if(v < (z ? 2 : 1)) {
            if(this.size() == 0L) {
                throw new EOFException();
            }
            StringBuilder stringBuilder0 = e.x((z ? "Expected a digit" : "Expected a digit or \'-\'"), " but was 0x");
            stringBuilder0.append(b.toHexString(this.getByte(0L)));
            throw new NumberFormatException(stringBuilder0.toString());
        }
        return z ? v1 : -v1;
    }

    public final l readFrom(InputStream inputStream0) {
        A.checkNotNullParameter(inputStream0, "input");
        this.c(inputStream0, 0x7FFFFFFFFFFFFFFFL, true);
        return this;
    }

    public final l readFrom(InputStream inputStream0, long v) {
        A.checkNotNullParameter(inputStream0, "input");
        if(v < 0L) {
            throw new IllegalArgumentException(e.m(v, "byteCount < 0: ").toString());
        }
        this.c(inputStream0, v, false);
        return this;
    }

    @Override  // okio.n
    public void readFully(l l0, long v) {
        A.checkNotNullParameter(l0, "sink");
        if(this.size() >= v) {
            l0.write(this, v);
            return;
        }
        l0.write(this, this.size());
        throw new EOFException();
    }

    @Override  // okio.n
    public void readFully(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "sink");
        for(int v = 0; v < arr_b.length; v += v1) {
            int v1 = this.read(arr_b, v, arr_b.length - v);
            if(v1 == -1) {
                throw new EOFException();
            }
        }
    }

    @Override  // okio.n
    public long readHexadecimalUnsignedLong() {
        int v5;
        if(this.size() == 0L) {
            throw new EOFException();
        }
        int v = 0;
        boolean z = false;
        long v1 = 0L;
        do {
            c0 c00 = this.head;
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
                    goto label_25;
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
            label_25:
                if(v == 0) {
                    throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + b.toHexString(((byte)v4)));
                }
                z = true;
                break;
            }
            if(v2 == v3) {
                this.head = c00.pop();
                d0.recycle(c00);
            }
            else {
                c00.pos = v2;
            }
        }
        while(!z && this.head != null);
        this.setSize$okio(this.size() - ((long)v));
        return v1;
    }

    @Override  // okio.n
    public int readInt() {
        if(this.size() < 4L) {
            throw new EOFException();
        }
        c0 c00 = this.head;
        A.checkNotNull(c00);
        int v = c00.pos;
        int v1 = c00.limit;
        if(((long)(v1 - v)) < 4L) {
            return (this.readByte() & 0xFF) << 24 | (this.readByte() & 0xFF) << 16 | (this.readByte() & 0xFF) << 8 | this.readByte() & 0xFF;
        }
        int v2 = c00.data[v + 3] & 0xFF | ((c00.data[v + 1] & 0xFF) << 16 | (c00.data[v] & 0xFF) << 24 | (c00.data[v + 2] & 0xFF) << 8);
        this.setSize$okio(this.size() - 4L);
        if(v + 4 == v1) {
            this.head = c00.pop();
            d0.recycle(c00);
            return v2;
        }
        c00.pos = v + 4;
        return v2;
    }

    @Override  // okio.n
    public int readIntLe() {
        return b.reverseBytes(this.readInt());
    }

    @Override  // okio.n
    public long readLong() {
        if(this.size() < 8L) {
            throw new EOFException();
        }
        c0 c00 = this.head;
        A.checkNotNull(c00);
        int v = c00.pos;
        int v1 = c00.limit;
        if(Long.compare(v1 - v, 8L) < 0) {
            return (((long)this.readInt()) & 0xFFFFFFFFL) << 0x20 | 0xFFFFFFFFL & ((long)this.readInt());
        }
        long v2 = (((long)c00.data[v]) & 0xFFL) << 56 | (((long)c00.data[v + 1]) & 0xFFL) << 0x30 | (((long)c00.data[v + 2]) & 0xFFL) << 40 | (((long)c00.data[v + 3]) & 0xFFL) << 0x20 | (((long)c00.data[v + 4]) & 0xFFL) << 24 | (((long)c00.data[v + 5]) & 0xFFL) << 16 | (((long)c00.data[v + 6]) & 0xFFL) << 8 | ((long)c00.data[v + 7]) & 0xFFL;
        this.setSize$okio(this.size() - 8L);
        if(v + 8 == v1) {
            this.head = c00.pop();
            d0.recycle(c00);
            return v2;
        }
        c00.pos = v + 8;
        return v2;
    }

    @Override  // okio.n
    public long readLongLe() {
        return b.reverseBytes(this.readLong());
    }

    @Override  // okio.n
    public short readShort() {
        if(this.size() < 2L) {
            throw new EOFException();
        }
        c0 c00 = this.head;
        A.checkNotNull(c00);
        int v = c00.pos;
        int v1 = c00.limit;
        if(v1 - v < 2) {
            return (short)((this.readByte() & 0xFF) << 8 | this.readByte() & 0xFF);
        }
        int v2 = c00.data[v + 1] & 0xFF | (c00.data[v] & 0xFF) << 8;
        this.setSize$okio(this.size() - 2L);
        if(v + 2 == v1) {
            this.head = c00.pop();
            d0.recycle(c00);
            return (short)v2;
        }
        c00.pos = v + 2;
        return (short)v2;
    }

    @Override  // okio.n
    public short readShortLe() {
        return b.reverseBytes(this.readShort());
    }

    @Override  // okio.n
    public String readString(long v, Charset charset0) {
        A.checkNotNullParameter(charset0, "charset");
        int v1 = Long.compare(v, 0L);
        if(v1 < 0 || v > 0x7FFFFFFFL) {
            throw new IllegalArgumentException(e.m(v, "byteCount: ").toString());
        }
        if(this.b < v) {
            throw new EOFException();
        }
        if(v1 == 0) {
            return "";
        }
        c0 c00 = this.head;
        A.checkNotNull(c00);
        int v2 = c00.pos;
        if(((long)v2) + v > ((long)c00.limit)) {
            return new String(this.readByteArray(v), charset0);
        }
        String s = new String(c00.data, v2, ((int)v), charset0);
        int v3 = c00.pos + ((int)v);
        c00.pos = v3;
        this.b -= v;
        if(v3 == c00.limit) {
            this.head = c00.pop();
            d0.recycle(c00);
        }
        return s;
    }

    @Override  // okio.n
    public String readString(Charset charset0) {
        A.checkNotNullParameter(charset0, "charset");
        return this.readString(this.b, charset0);
    }

    public final i readUnsafe() {
        return l.readUnsafe$default(this, null, 1, null);
    }

    public final i readUnsafe(i i0) {
        A.checkNotNullParameter(i0, "unsafeCursor");
        return a.commonReadUnsafe(this, i0);
    }

    public static i readUnsafe$default(l l0, i i0, int v, Object object0) {
        if((v & 1) != 0) {
            i0 = b.getDEFAULT__new_UnsafeCursor();
        }
        return l0.readUnsafe(i0);
    }

    @Override  // okio.n
    public String readUtf8() {
        return this.readString(this.b, kotlin.text.e.UTF_8);
    }

    @Override  // okio.n
    public String readUtf8(long v) {
        return this.readString(v, kotlin.text.e.UTF_8);
    }

    @Override  // okio.n
    public int readUtf8CodePoint() {
        int v4;
        int v3;
        int v2;
        if(this.size() == 0L) {
            throw new EOFException();
        }
        int v = this.getByte(0L);
        int v1 = 1;
        if((v & 0x80) == 0) {
            v2 = v & 0x7F;
            v3 = 0;
            v4 = 1;
            goto label_22;
        }
        if((v & 0xE0) == 0xC0) {
            v2 = v & 0x1F;
            v4 = 2;
            v3 = 0x80;
            goto label_22;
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
        label_22:
            if(this.size() >= ((long)v4)) {
                while(v1 < v4) {
                    int v5 = this.getByte(((long)v1));
                    if((v5 & 0xC0) == 0x80) {
                        v2 = v2 << 6 | v5 & 0x3F;
                        ++v1;
                        continue;
                    }
                    this.skip(((long)v1));
                    return 0xFFFD;
                }
                this.skip(((long)v4));
                return v2 > 0x10FFFF || 0xD800 <= v2 && v2 < 0xE000 || v2 < v3 ? 0xFFFD : v2;
            }
            StringBuilder stringBuilder0 = d.f(v4, "size < ", ": ");
            stringBuilder0.append(this.size());
            stringBuilder0.append(" (to read code point prefixed 0x");
            stringBuilder0.append(b.toHexString(((byte)v)));
            stringBuilder0.append(')');
            throw new EOFException(stringBuilder0.toString());
        }
        this.skip(1L);
        return 0xFFFD;
    }

    @Override  // okio.n
    public String readUtf8Line() {
        long v = this.indexOf(10);
        if(v != -1L) {
            return a.readUtf8Line(this, v);
        }
        return this.size() == 0L ? null : this.readUtf8(this.size());
    }

    @Override  // okio.n
    public String readUtf8LineStrict() {
        return this.readUtf8LineStrict(0x7FFFFFFFFFFFFFFFL);
    }

    @Override  // okio.n
    public String readUtf8LineStrict(long v) {
        long v1 = 0x7FFFFFFFFFFFFFFFL;
        if(v < 0L) {
            throw new IllegalArgumentException(e.m(v, "limit < 0: ").toString());
        }
        if(Long.compare(v, 0x7FFFFFFFFFFFFFFFL) != 0) {
            v1 = v + 1L;
        }
        long v2 = this.indexOf(10, 0L, v1);
        if(v2 != -1L) {
            return a.readUtf8Line(this, v2);
        }
        if(v1 < this.size() && this.getByte(v1 - 1L) == 13 && this.getByte(v1) == 10) {
            return a.readUtf8Line(this, v1);
        }
        l l0 = new l();
        this.copyTo(l0, 0L, Math.min(0x20L, this.size()));
        throw new EOFException("\\n not found: limit=" + Math.min(this.size(), v) + " content=" + l0.readByteString().hex() + '…');
    }

    @Override  // okio.n
    public boolean request(long v) {
        return this.b >= v;
    }

    @Override  // okio.n
    public void require(long v) {
        if(this.b < v) {
            throw new EOFException();
        }
    }

    @Override  // okio.n
    public int select(S s0) {
        A.checkNotNullParameter(s0, "options");
        int v = a.selectPrefix$default(this, s0, false, 2, null);
        if(v == -1) {
            return -1;
        }
        this.skip(((long)s0.getByteStrings$okio()[v].size()));
        return v;
    }

    public final void setSize$okio(long v) {
        this.b = v;
    }

    public final ByteString sha1() {
        return this.a("SHA-1");
    }

    public final ByteString sha256() {
        return this.a("SHA-256");
    }

    public final ByteString sha512() {
        return this.a("SHA-512");
    }

    public final long size() {
        return this.b;
    }

    @Override  // okio.n
    public void skip(long v) {
        while(v > 0L) {
            c0 c00 = this.head;
            if(c00 == null) {
                throw new EOFException();
            }
            int v1 = (int)Math.min(v, c00.limit - c00.pos);
            this.setSize$okio(this.size() - ((long)v1));
            v -= (long)v1;
            int v2 = c00.pos + v1;
            c00.pos = v2;
            if(v2 == c00.limit) {
                this.head = c00.pop();
                d0.recycle(c00);
            }
        }
    }

    public final ByteString snapshot() {
        if(this.size() > 0x7FFFFFFFL) {
            throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.size()).toString());
        }
        return this.snapshot(((int)this.size()));
    }

    public final ByteString snapshot(int v) {
        if(v == 0) {
            return ByteString.EMPTY;
        }
        b.checkOffsetAndCount(this.size(), 0L, v);
        c0 c00 = this.head;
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
        c0 c01 = this.head;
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

    @Override  // okio.n, okio.m
    public j0 timeout() {
        return j0.NONE;
    }

    @Override
    public String toString() {
        return this.snapshot().toString();
    }

    public final c0 writableSegment$okio(int v) {
        if(v < 1 || v > 0x2000) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        c0 c00 = this.head;
        if(c00 == null) {
            c0 c01 = d0.take();
            this.head = c01;
            c01.prev = c01;
            c01.next = c01;
            return c01;
        }
        A.checkNotNull(c00);
        c0 c02 = c00.prev;
        A.checkNotNull(c02);
        return c02.limit + v > 0x2000 || !c02.owner ? c02.push(d0.take()) : c02;
    }

    @Override
    public int write(ByteBuffer byteBuffer0) {
        A.checkNotNullParameter(byteBuffer0, "source");
        int v = byteBuffer0.remaining();
        int v1 = v;
        while(v1 > 0) {
            c0 c00 = this.writableSegment$okio(1);
            int v2 = Math.min(v1, 0x2000 - c00.limit);
            byteBuffer0.get(c00.data, c00.limit, v2);
            v1 -= v2;
            c00.limit += v2;
        }
        this.b += (long)v;
        return v;
    }

    public l write(ByteString byteString0) {
        A.checkNotNullParameter(byteString0, "byteString");
        byteString0.write$okio(this, 0, byteString0.size());
        return this;
    }

    public l write(ByteString byteString0, int v, int v1) {
        A.checkNotNullParameter(byteString0, "byteString");
        byteString0.write$okio(this, v, v1);
        return this;
    }

    public l write(g0 g00, long v) {
        A.checkNotNullParameter(g00, "source");
        while(v > 0L) {
            long v1 = g00.read(this, v);
            if(v1 == -1L) {
                throw new EOFException();
            }
            v -= v1;
        }
        return this;
    }

    public l write(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "source");
        return this.write(arr_b, 0, arr_b.length);
    }

    public l write(byte[] arr_b, int v, int v1) {
        A.checkNotNullParameter(arr_b, "source");
        b.checkOffsetAndCount(arr_b.length, v, v1);
        int v2 = v1 + v;
        while(v < v2) {
            c0 c00 = this.writableSegment$okio(1);
            int v3 = Math.min(v2 - v, 0x2000 - c00.limit);
            int v4 = v + v3;
            G.copyInto(arr_b, c00.data, c00.limit, v, v4);
            c00.limit += v3;
            v = v4;
        }
        this.setSize$okio(this.size() + ((long)v1));
        return this;
    }

    @Override  // okio.m
    public m write(ByteString byteString0) {
        return this.write(byteString0);
    }

    @Override  // okio.m
    public m write(ByteString byteString0, int v, int v1) {
        return this.write(byteString0, v, v1);
    }

    @Override  // okio.m
    public m write(g0 g00, long v) {
        return this.write(g00, v);
    }

    @Override  // okio.m
    public m write(byte[] arr_b) {
        return this.write(arr_b);
    }

    @Override  // okio.m
    public m write(byte[] arr_b, int v, int v1) {
        return this.write(arr_b, v, v1);
    }

    @Override  // okio.m
    public void write(l l0, long v) {
        c0 c03;
        A.checkNotNullParameter(l0, "source");
        if(l0 == this) {
            throw new IllegalArgumentException("source == this");
        }
        b.checkOffsetAndCount(l0.size(), 0L, v);
        while(v > 0L) {
            c0 c00 = l0.head;
            A.checkNotNull(c00);
            int v1 = c00.limit;
            c0 c01 = l0.head;
            A.checkNotNull(c01);
            if(v < ((long)(v1 - c01.pos))) {
                c0 c02 = this.head;
                if(c02 == null) {
                    c03 = null;
                }
                else {
                    A.checkNotNull(c02);
                    c03 = c02.prev;
                }
                if(c03 != null && c03.owner && ((long)c03.limit) + v - ((long)(c03.shared ? 0 : c03.pos)) <= 0x2000L) {
                    c0 c04 = l0.head;
                    A.checkNotNull(c04);
                    c04.writeTo(c03, ((int)v));
                    l0.setSize$okio(l0.size() - v);
                    this.setSize$okio(this.size() + v);
                    return;
                }
                c0 c05 = l0.head;
                A.checkNotNull(c05);
                l0.head = c05.split(((int)v));
            }
            c0 c06 = l0.head;
            A.checkNotNull(c06);
            long v2 = (long)(c06.limit - c06.pos);
            l0.head = c06.pop();
            c0 c07 = this.head;
            if(c07 == null) {
                this.head = c06;
                c06.prev = c06;
                c06.next = c06;
            }
            else {
                A.checkNotNull(c07);
                c0 c08 = c07.prev;
                A.checkNotNull(c08);
                c08.push(c06).compact();
            }
            l0.setSize$okio(l0.size() - v2);
            this.setSize$okio(this.size() + v2);
            v -= v2;
        }
    }

    @Override  // okio.m
    public long writeAll(g0 g00) {
        A.checkNotNullParameter(g00, "source");
        long v = 0L;
        long v1;
        while((v1 = g00.read(this, 0x2000L)) != -1L) {
            v += v1;
        }
        return v;
    }

    public l writeByte(int v) {
        c0 c00 = this.writableSegment$okio(1);
        int v1 = c00.limit;
        c00.limit = v1 + 1;
        c00.data[v1] = (byte)v;
        this.setSize$okio(this.size() + 1L);
        return this;
    }

    @Override  // okio.m
    public m writeByte(int v) {
        return this.writeByte(v);
    }

    public l writeDecimalLong(long v) {
        boolean z;
        int v1 = 1;
        int v2 = Long.compare(v, 0L);
        if(v2 == 0) {
            return this.writeByte(0x30);
        }
        if(v2 < 0) {
            v = -v;
            if(v < 0L) {
                return this.writeUtf8("-9223372036854775808");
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
        c0 c00 = this.writableSegment$okio(v1);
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
        this.setSize$okio(this.size() + ((long)v1));
        return this;
    }

    @Override  // okio.m
    public m writeDecimalLong(long v) {
        return this.writeDecimalLong(v);
    }

    public l writeHexadecimalUnsignedLong(long v) {
        if(v == 0L) {
            return this.writeByte(0x30);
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
        c0 c00 = this.writableSegment$okio(v12);
        byte[] arr_b = c00.data;
        int v13 = c00.limit;
        for(int v14 = v13 + v12 - 1; v14 >= v13; --v14) {
            arr_b[v14] = a.getHEX_DIGIT_BYTES()[((int)(15L & v))];
            v >>>= 4;
        }
        c00.limit += v12;
        this.setSize$okio(this.size() + ((long)v12));
        return this;
    }

    @Override  // okio.m
    public m writeHexadecimalUnsignedLong(long v) {
        return this.writeHexadecimalUnsignedLong(v);
    }

    public l writeInt(int v) {
        c0 c00 = this.writableSegment$okio(4);
        int v1 = c00.limit;
        c00.data[v1] = (byte)(v >>> 24 & 0xFF);
        c00.data[v1 + 1] = (byte)(v >>> 16 & 0xFF);
        c00.data[v1 + 2] = (byte)(v >>> 8 & 0xFF);
        c00.data[v1 + 3] = (byte)(v & 0xFF);
        c00.limit = v1 + 4;
        this.setSize$okio(this.size() + 4L);
        return this;
    }

    @Override  // okio.m
    public m writeInt(int v) {
        return this.writeInt(v);
    }

    public l writeIntLe(int v) {
        return this.writeInt((v & 0xFF) << 24 | ((0xFF000000 & v) >>> 24 | (0xFF0000 & v) >>> 8 | (0xFF00 & v) << 8));
    }

    @Override  // okio.m
    public m writeIntLe(int v) {
        return this.writeIntLe(v);
    }

    public l writeLong(long v) {
        c0 c00 = this.writableSegment$okio(8);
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
        this.setSize$okio(this.size() + 8L);
        return this;
    }

    @Override  // okio.m
    public m writeLong(long v) {
        return this.writeLong(v);
    }

    public l writeLongLe(long v) {
        return this.writeLong(b.reverseBytes(v));
    }

    @Override  // okio.m
    public m writeLongLe(long v) {
        return this.writeLongLe(v);
    }

    public l writeShort(int v) {
        c0 c00 = this.writableSegment$okio(2);
        int v1 = c00.limit;
        c00.data[v1] = (byte)(v >>> 8 & 0xFF);
        c00.data[v1 + 1] = (byte)(v & 0xFF);
        c00.limit = v1 + 2;
        this.setSize$okio(this.size() + 2L);
        return this;
    }

    @Override  // okio.m
    public m writeShort(int v) {
        return this.writeShort(v);
    }

    public l writeShortLe(int v) {
        return this.writeShort(((int)(((short)((((short)v) & 0xFF) << 8 | (0xFF00 & ((short)v)) >>> 8)))));
    }

    @Override  // okio.m
    public m writeShortLe(int v) {
        return this.writeShortLe(v);
    }

    public l writeString(String s, int v, int v1, Charset charset0) {
        A.checkNotNullParameter(s, "string");
        A.checkNotNullParameter(charset0, "charset");
        if(v < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + v).toString());
        }
        if(v1 < v) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + v1 + " < " + v).toString());
        }
        if(v1 <= s.length()) {
            if(A.areEqual(charset0, kotlin.text.e.UTF_8)) {
                return this.writeUtf8(s, v, v1);
            }
            String s1 = s.substring(v, v1);
            A.checkNotNullExpressionValue(s1, "this as java.lang.String…ing(startIndex, endIndex)");
            byte[] arr_b = s1.getBytes(charset0);
            A.checkNotNullExpressionValue(arr_b, "this as java.lang.String).getBytes(charset)");
            return this.write(arr_b, 0, arr_b.length);
        }
        StringBuilder stringBuilder0 = d.f(v1, "endIndex > string.length: ", " > ");
        stringBuilder0.append(s.length());
        throw new IllegalArgumentException(stringBuilder0.toString().toString());
    }

    public l writeString(String s, Charset charset0) {
        A.checkNotNullParameter(s, "string");
        A.checkNotNullParameter(charset0, "charset");
        return this.writeString(s, 0, s.length(), charset0);
    }

    @Override  // okio.m
    public m writeString(String s, int v, int v1, Charset charset0) {
        return this.writeString(s, v, v1, charset0);
    }

    @Override  // okio.m
    public m writeString(String s, Charset charset0) {
        return this.writeString(s, charset0);
    }

    public final l writeTo(OutputStream outputStream0) {
        A.checkNotNullParameter(outputStream0, "out");
        return l.writeTo$default(this, outputStream0, 0L, 2, null);
    }

    public final l writeTo(OutputStream outputStream0, long v) {
        A.checkNotNullParameter(outputStream0, "out");
        b.checkOffsetAndCount(this.b, 0L, v);
        c0 c00 = this.head;
        while(v > 0L) {
            A.checkNotNull(c00);
            int v1 = (int)Math.min(v, c00.limit - c00.pos);
            outputStream0.write(c00.data, c00.pos, v1);
            int v2 = c00.pos + v1;
            c00.pos = v2;
            this.b -= (long)v1;
            v -= (long)v1;
            if(v2 == c00.limit) {
                c0 c01 = c00.pop();
                this.head = c01;
                d0.recycle(c00);
                c00 = c01;
            }
        }
        return this;
    }

    public static l writeTo$default(l l0, OutputStream outputStream0, long v, int v1, Object object0) {
        if((v1 & 2) != 0) {
            v = l0.b;
        }
        return l0.writeTo(outputStream0, v);
    }

    public l writeUtf8(String s) {
        A.checkNotNullParameter(s, "string");
        return this.writeUtf8(s, 0, s.length());
    }

    public l writeUtf8(String s, int v, int v1) {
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
                    c0 c00 = this.writableSegment$okio(1);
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
                    this.setSize$okio(this.size() + ((long)v7));
                }
                else {
                    if(v2 < 0x800) {
                        c0 c01 = this.writableSegment$okio(2);
                        int v8 = c01.limit;
                        c01.data[v8] = (byte)(v2 >> 6 | 0xC0);
                        c01.data[v8 + 1] = (byte)(v2 & 0x3F | 0x80);
                        c01.limit = v8 + 2;
                        this.setSize$okio(this.size() + 2L);
                    }
                    else if(v2 < 0xD800 || v2 > 0xDFFF) {
                        c0 c03 = this.writableSegment$okio(3);
                        int v12 = c03.limit;
                        c03.data[v12] = (byte)(v2 >> 12 | 0xE0);
                        c03.data[v12 + 1] = (byte)(0x3F & v2 >> 6 | 0x80);
                        c03.data[v12 + 2] = (byte)(v2 & 0x3F | 0x80);
                        c03.limit = v12 + 3;
                        this.setSize$okio(this.size() + 3L);
                    }
                    else {
                        int v9 = v + 1 >= v1 ? 0 : s.charAt(v + 1);
                        if(v2 > 0xDBFF || 0xDC00 > v9 || v9 >= 0xE000) {
                            this.writeByte(0x3F);
                            ++v;
                        }
                        else {
                            int v10 = ((v2 & 0x3FF) << 10 | v9 & 0x3FF) + 0x10000;
                            c0 c02 = this.writableSegment$okio(4);
                            int v11 = c02.limit;
                            c02.data[v11] = (byte)(v10 >> 18 | 0xF0);
                            c02.data[v11 + 1] = (byte)(v10 >> 12 & 0x3F | 0x80);
                            c02.data[v11 + 2] = (byte)(v10 >> 6 & 0x3F | 0x80);
                            c02.data[v11 + 3] = (byte)(v10 & 0x3F | 0x80);
                            c02.limit = v11 + 4;
                            this.setSize$okio(this.size() + 4L);
                            v += 2;
                        }
                        continue;
                    }
                    ++v;
                }
            }
            return this;
        }
        StringBuilder stringBuilder0 = d.f(v1, "endIndex > string.length: ", " > ");
        stringBuilder0.append(s.length());
        throw new IllegalArgumentException(stringBuilder0.toString().toString());
    }

    @Override  // okio.m
    public m writeUtf8(String s) {
        return this.writeUtf8(s);
    }

    @Override  // okio.m
    public m writeUtf8(String s, int v, int v1) {
        return this.writeUtf8(s, v, v1);
    }

    public l writeUtf8CodePoint(int v) {
        if(v < 0x80) {
            this.writeByte(v);
            return this;
        }
        if(v < 0x800) {
            c0 c00 = this.writableSegment$okio(2);
            int v1 = c00.limit;
            c00.data[v1] = (byte)(v >> 6 | 0xC0);
            c00.data[v1 + 1] = (byte)(v & 0x3F | 0x80);
            c00.limit = v1 + 2;
            this.setSize$okio(this.size() + 2L);
            return this;
        }
        if(0xD800 <= v && v < 0xE000) {
            this.writeByte(0x3F);
            return this;
        }
        if(v < 0x10000) {
            c0 c01 = this.writableSegment$okio(3);
            int v2 = c01.limit;
            c01.data[v2] = (byte)(v >> 12 | 0xE0);
            c01.data[v2 + 1] = (byte)(v >> 6 & 0x3F | 0x80);
            c01.data[v2 + 2] = (byte)(v & 0x3F | 0x80);
            c01.limit = v2 + 3;
            this.setSize$okio(this.size() + 3L);
            return this;
        }
        if(v > 0x10FFFF) {
            throw new IllegalArgumentException("Unexpected code point: 0x" + b.toHexString(v));
        }
        c0 c02 = this.writableSegment$okio(4);
        int v3 = c02.limit;
        c02.data[v3] = (byte)(v >> 18 | 0xF0);
        c02.data[v3 + 1] = (byte)(v >> 12 & 0x3F | 0x80);
        c02.data[v3 + 2] = (byte)(v >> 6 & 0x3F | 0x80);
        c02.data[v3 + 3] = (byte)(v & 0x3F | 0x80);
        c02.limit = v3 + 4;
        this.setSize$okio(this.size() + 4L);
        return this;
    }

    @Override  // okio.m
    public m writeUtf8CodePoint(int v) {
        return this.writeUtf8CodePoint(v);
    }
}

