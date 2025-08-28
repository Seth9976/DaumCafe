package okio;

import B.e;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.jvm.internal.A;
import kotlin.text.c;
import okio.internal.a;

public final class a0 implements n {
    public final l bufferField;
    public boolean closed;
    public final g0 source;

    public a0(g0 g00) {
        A.checkNotNullParameter(g00, "source");
        super();
        this.source = g00;
        this.bufferField = new l();
    }

    @Override  // okio.n
    public l buffer() {
        return this.bufferField;
    }

    @Override  // okio.n
    public void close() {
        if(!this.closed) {
            this.closed = true;
            this.source.close();
            this.bufferField.clear();
        }
    }

    @Override  // okio.n
    public boolean exhausted() {
        if(this.closed) {
            throw new IllegalStateException("closed");
        }
        return this.bufferField.exhausted() && this.source.read(this.bufferField, 0x2000L) == -1L;
    }

    @Override  // okio.n
    public l getBuffer() {
        return this.bufferField;
    }

    public static void getBuffer$annotations() {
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
        if(this.closed) {
            throw new IllegalStateException("closed");
        }
        if(0L > v || v > v1) {
            throw new IllegalArgumentException(("fromIndex=" + v + " toIndex=" + v1).toString());
        }
        while(Long.compare(v, v1) < 0) {
            long v2 = this.bufferField.indexOf(b, v, v1);
            if(v2 != -1L) {
                return v2;
            }
            long v3 = this.bufferField.size();
            if(v3 >= v1 || this.source.read(this.bufferField, 0x2000L) == -1L) {
                break;
            }
            v = Math.max(v, v3);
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
        A.checkNotNullParameter(byteString0, "bytes");
        if(this.closed) {
            throw new IllegalStateException("closed");
        }
        long v1;
        while((v1 = this.bufferField.indexOf(byteString0, v)) == -1L) {
            long v2 = this.bufferField.size();
            if(this.source.read(this.bufferField, 0x2000L) == -1L) {
                return -1L;
            }
            v = Math.max(v, v2 - ((long)byteString0.size()) + 1L);
        }
        return v1;
    }

    @Override  // okio.n
    public long indexOfElement(ByteString byteString0) {
        A.checkNotNullParameter(byteString0, "targetBytes");
        return this.indexOfElement(byteString0, 0L);
    }

    @Override  // okio.n
    public long indexOfElement(ByteString byteString0, long v) {
        A.checkNotNullParameter(byteString0, "targetBytes");
        if(this.closed) {
            throw new IllegalStateException("closed");
        }
        long v1;
        while((v1 = this.bufferField.indexOfElement(byteString0, v)) == -1L) {
            long v2 = this.bufferField.size();
            if(this.source.read(this.bufferField, 0x2000L) == -1L) {
                return -1L;
            }
            v = Math.max(v, v2);
        }
        return v1;
    }

    @Override  // okio.n
    public InputStream inputStream() {
        return new Z(this);
    }

    @Override
    public boolean isOpen() {
        return !this.closed;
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
        if(this.closed) {
            throw new IllegalStateException("closed");
        }
        if(Long.compare(v, 0L) >= 0 && v1 >= 0 && v2 >= 0 && byteString0.size() - v1 >= v2) {
            for(int v3 = 0; v3 < v2; ++v3) {
                long v4 = ((long)v3) + v;
                if(!this.request(v4 + 1L) || this.bufferField.getByte(v4) != byteString0.getByte(v1 + v3)) {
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
        return this.bufferField.size() != 0L || this.source.read(this.bufferField, 0x2000L) != -1L ? this.bufferField.read(byteBuffer0) : -1;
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
        return this.bufferField.size() != 0L || this.source.read(this.bufferField, 0x2000L) != -1L ? this.bufferField.read(arr_b, v, ((int)Math.min(v1, this.bufferField.size()))) : -1;
    }

    @Override  // okio.n
    public long read(l l0, long v) {
        A.checkNotNullParameter(l0, "sink");
        if(v < 0L) {
            throw new IllegalArgumentException(e.m(v, "byteCount < 0: ").toString());
        }
        if(this.closed) {
            throw new IllegalStateException("closed");
        }
        return this.bufferField.size() == 0L && this.source.read(this.bufferField, 0x2000L) == -1L ? -1L : this.bufferField.read(l0, Math.min(v, this.bufferField.size()));
    }

    @Override  // okio.n
    public long readAll(e0 e00) {
        A.checkNotNullParameter(e00, "sink");
        long v = 0L;
        while(this.source.read(this.bufferField, 0x2000L) != -1L) {
            long v1 = this.bufferField.completeSegmentByteCount();
            if(v1 > 0L) {
                v += v1;
                e00.write(this.bufferField, v1);
            }
        }
        if(this.bufferField.size() > 0L) {
            v += this.bufferField.size();
            e00.write(this.bufferField, this.bufferField.size());
        }
        return v;
    }

    @Override  // okio.n
    public byte readByte() {
        this.require(1L);
        return this.bufferField.readByte();
    }

    @Override  // okio.n
    public byte[] readByteArray() {
        this.bufferField.writeAll(this.source);
        return this.bufferField.readByteArray();
    }

    @Override  // okio.n
    public byte[] readByteArray(long v) {
        this.require(v);
        return this.bufferField.readByteArray(v);
    }

    @Override  // okio.n
    public ByteString readByteString() {
        this.bufferField.writeAll(this.source);
        return this.bufferField.readByteString();
    }

    @Override  // okio.n
    public ByteString readByteString(long v) {
        this.require(v);
        return this.bufferField.readByteString(v);
    }

    @Override  // okio.n
    public long readDecimalLong() {
        this.require(1L);
        for(long v = 0L; this.request(v + 1L); ++v) {
            int v1 = this.bufferField.getByte(v);
            if(v1 < 0x30 || v1 > 57) {
                int v2 = Long.compare(v, 0L);
                if(v2 != 0 || v1 != 45) {
                    if(v2 != 0) {
                        break;
                    }
                    String s = Integer.toString(v1, c.checkRadix(c.checkRadix(16)));
                    A.checkNotNullExpressionValue(s, "toString(this, checkRadix(radix))");
                    throw new NumberFormatException("Expected a digit or \'-\' but was 0x" + s);
                }
            }
        }
        return this.bufferField.readDecimalLong();
    }

    @Override  // okio.n
    public void readFully(l l0, long v) {
        A.checkNotNullParameter(l0, "sink");
        try {
            this.require(v);
        }
        catch(EOFException eOFException0) {
            l0.writeAll(this.bufferField);
            throw eOFException0;
        }
        this.bufferField.readFully(l0, v);
    }

    @Override  // okio.n
    public void readFully(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "sink");
        try {
            this.require(((long)arr_b.length));
        }
        catch(EOFException eOFException0) {
            for(int v = 0; this.bufferField.size() > 0L; v += v1) {
                int v1 = this.bufferField.read(arr_b, v, ((int)this.bufferField.size()));
                if(v1 == -1) {
                    throw new AssertionError();
                }
            }
            throw eOFException0;
        }
        this.bufferField.readFully(arr_b);
    }

    @Override  // okio.n
    public long readHexadecimalUnsignedLong() {
        this.require(1L);
        int v = 0;
        while(this.request(((long)(v + 1)))) {
            int v1 = this.bufferField.getByte(((long)v));
            if(v1 >= 0x30 && v1 <= 57 || v1 >= 97 && v1 <= 102 || v1 >= 65 && v1 <= 70) {
                ++v;
                continue;
            }
            if(v != 0) {
                break;
            }
            String s = Integer.toString(v1, c.checkRadix(c.checkRadix(16)));
            A.checkNotNullExpressionValue(s, "toString(this, checkRadix(radix))");
            throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + s);
        }
        return this.bufferField.readHexadecimalUnsignedLong();
    }

    @Override  // okio.n
    public int readInt() {
        this.require(4L);
        return this.bufferField.readInt();
    }

    @Override  // okio.n
    public int readIntLe() {
        this.require(4L);
        return this.bufferField.readIntLe();
    }

    @Override  // okio.n
    public long readLong() {
        this.require(8L);
        return this.bufferField.readLong();
    }

    @Override  // okio.n
    public long readLongLe() {
        this.require(8L);
        return this.bufferField.readLongLe();
    }

    @Override  // okio.n
    public short readShort() {
        this.require(2L);
        return this.bufferField.readShort();
    }

    @Override  // okio.n
    public short readShortLe() {
        this.require(2L);
        return this.bufferField.readShortLe();
    }

    @Override  // okio.n
    public String readString(long v, Charset charset0) {
        A.checkNotNullParameter(charset0, "charset");
        this.require(v);
        return this.bufferField.readString(v, charset0);
    }

    @Override  // okio.n
    public String readString(Charset charset0) {
        A.checkNotNullParameter(charset0, "charset");
        this.bufferField.writeAll(this.source);
        return this.bufferField.readString(charset0);
    }

    @Override  // okio.n
    public String readUtf8() {
        this.bufferField.writeAll(this.source);
        return this.bufferField.readUtf8();
    }

    @Override  // okio.n
    public String readUtf8(long v) {
        this.require(v);
        return this.bufferField.readUtf8(v);
    }

    @Override  // okio.n
    public int readUtf8CodePoint() {
        this.require(1L);
        int v = this.bufferField.getByte(0L);
        if((v & 0xE0) == 0xC0) {
            this.require(2L);
            return this.bufferField.readUtf8CodePoint();
        }
        if((v & 0xF0) == 0xE0) {
            this.require(3L);
            return this.bufferField.readUtf8CodePoint();
        }
        if((v & 0xF8) == 0xF0) {
            this.require(4L);
        }
        return this.bufferField.readUtf8CodePoint();
    }

    @Override  // okio.n
    public String readUtf8Line() {
        long v = this.indexOf(10);
        if(v == -1L) {
            return this.bufferField.size() == 0L ? null : this.readUtf8(this.bufferField.size());
        }
        return a.readUtf8Line(this.bufferField, v);
    }

    @Override  // okio.n
    public String readUtf8LineStrict() {
        return this.readUtf8LineStrict(0x7FFFFFFFFFFFFFFFL);
    }

    @Override  // okio.n
    public String readUtf8LineStrict(long v) {
        if(v < 0L) {
            throw new IllegalArgumentException(e.m(v, "limit < 0: ").toString());
        }
        long v1 = Long.compare(v, 0x7FFFFFFFFFFFFFFFL) == 0 ? 0x7FFFFFFFFFFFFFFFL : v + 1L;
        long v2 = this.indexOf(10, 0L, v1);
        if(v2 != -1L) {
            return a.readUtf8Line(this.bufferField, v2);
        }
        if(v1 < 0x7FFFFFFFFFFFFFFFL && this.request(v1) && this.bufferField.getByte(v1 - 1L) == 13 && this.request(v1 + 1L) && this.bufferField.getByte(v1) == 10) {
            return a.readUtf8Line(this.bufferField, v1);
        }
        l l0 = new l();
        this.bufferField.copyTo(l0, 0L, Math.min(0x20L, this.bufferField.size()));
        throw new EOFException("\\n not found: limit=" + Math.min(this.bufferField.size(), v) + " content=" + l0.readByteString().hex() + '…');
    }

    @Override  // okio.n
    public boolean request(long v) {
        if(v < 0L) {
            throw new IllegalArgumentException(e.m(v, "byteCount < 0: ").toString());
        }
        if(this.closed) {
            throw new IllegalStateException("closed");
        }
        while(this.bufferField.size() < v) {
            if(this.source.read(this.bufferField, 0x2000L) == -1L) {
                return false;
            }
            if(false) {
                break;
            }
        }
        return true;
    }

    @Override  // okio.n
    public void require(long v) {
        if(!this.request(v)) {
            throw new EOFException();
        }
    }

    @Override  // okio.n
    public int select(S s0) {
        A.checkNotNullParameter(s0, "options");
        if(this.closed) {
            throw new IllegalStateException("closed");
        }
    alab1:
        while(true) {
            int v = a.selectPrefix(this.bufferField, s0, true);
            switch(v) {
                case -2: {
                    if(this.source.read(this.bufferField, 0x2000L) != -1L) {
                        break;
                    }
                    break alab1;
                }
                case -1: {
                    return -1;
                }
                default: {
                    this.bufferField.skip(((long)s0.getByteStrings$okio()[v].size()));
                    return v;
                }
            }
        }
        return -1;
    }

    @Override  // okio.n
    public void skip(long v) {
        if(this.closed) {
            throw new IllegalStateException("closed");
        }
        while(v > 0L) {
            if(this.bufferField.size() == 0L && this.source.read(this.bufferField, 0x2000L) == -1L) {
                throw new EOFException();
            }
            long v1 = Math.min(v, this.bufferField.size());
            this.bufferField.skip(v1);
            v -= v1;
        }
    }

    @Override  // okio.n
    public j0 timeout() {
        return this.source.timeout();
    }

    @Override
    public String toString() {
        return "buffer(" + this.source + ')';
    }
}

