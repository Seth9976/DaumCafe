package okio;

import java.io.EOFException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.jvm.internal.A;

public final class Y implements m {
    public final l bufferField;
    public boolean closed;
    public final e0 sink;

    public Y(e0 e00) {
        A.checkNotNullParameter(e00, "sink");
        super();
        this.sink = e00;
        this.bufferField = new l();
    }

    @Override  // okio.m
    public l buffer() {
        return this.bufferField;
    }

    @Override  // okio.m
    public void close() {
        if(!this.closed) {
            try {
                if(this.bufferField.size() > 0L) {
                    this.sink.write(this.bufferField, this.bufferField.size());
                }
                throwable0 = null;
            }
            catch(Throwable throwable0) {
            }
            try {
                this.sink.close();
            }
            catch(Throwable throwable1) {
                if(throwable0 == null) {
                    throwable0 = throwable1;
                }
            }
            this.closed = true;
            if(throwable0 != null) {
                throw throwable0;
            }
        }
    }

    @Override  // okio.m
    public m emit() {
        if(this.closed) {
            throw new IllegalStateException("closed");
        }
        long v = this.bufferField.size();
        if(v > 0L) {
            this.sink.write(this.bufferField, v);
        }
        return this;
    }

    @Override  // okio.m
    public m emitCompleteSegments() {
        if(this.closed) {
            throw new IllegalStateException("closed");
        }
        long v = this.bufferField.completeSegmentByteCount();
        if(v > 0L) {
            this.sink.write(this.bufferField, v);
        }
        return this;
    }

    @Override  // okio.m
    public void flush() {
        if(this.closed) {
            throw new IllegalStateException("closed");
        }
        if(this.bufferField.size() > 0L) {
            this.sink.write(this.bufferField, this.bufferField.size());
        }
        this.sink.flush();
    }

    @Override  // okio.m
    public l getBuffer() {
        return this.bufferField;
    }

    public static void getBuffer$annotations() {
    }

    @Override
    public boolean isOpen() {
        return !this.closed;
    }

    @Override  // okio.m
    public OutputStream outputStream() {
        return new X(this);
    }

    @Override  // okio.m
    public j0 timeout() {
        return this.sink.timeout();
    }

    @Override
    public String toString() {
        return "buffer(" + this.sink + ')';
    }

    @Override
    public int write(ByteBuffer byteBuffer0) {
        A.checkNotNullParameter(byteBuffer0, "source");
        if(this.closed) {
            throw new IllegalStateException("closed");
        }
        int v = this.bufferField.write(byteBuffer0);
        this.emitCompleteSegments();
        return v;
    }

    @Override  // okio.m
    public m write(ByteString byteString0) {
        A.checkNotNullParameter(byteString0, "byteString");
        if(this.closed) {
            throw new IllegalStateException("closed");
        }
        this.bufferField.write(byteString0);
        return this.emitCompleteSegments();
    }

    @Override  // okio.m
    public m write(ByteString byteString0, int v, int v1) {
        A.checkNotNullParameter(byteString0, "byteString");
        if(this.closed) {
            throw new IllegalStateException("closed");
        }
        this.bufferField.write(byteString0, v, v1);
        return this.emitCompleteSegments();
    }

    @Override  // okio.m
    public m write(g0 g00, long v) {
        A.checkNotNullParameter(g00, "source");
        while(v > 0L) {
            long v1 = g00.read(this.bufferField, v);
            if(v1 == -1L) {
                throw new EOFException();
            }
            v -= v1;
            this.emitCompleteSegments();
        }
        return this;
    }

    @Override  // okio.m
    public m write(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "source");
        if(this.closed) {
            throw new IllegalStateException("closed");
        }
        this.bufferField.write(arr_b);
        return this.emitCompleteSegments();
    }

    @Override  // okio.m
    public m write(byte[] arr_b, int v, int v1) {
        A.checkNotNullParameter(arr_b, "source");
        if(this.closed) {
            throw new IllegalStateException("closed");
        }
        this.bufferField.write(arr_b, v, v1);
        return this.emitCompleteSegments();
    }

    @Override  // okio.m
    public void write(l l0, long v) {
        A.checkNotNullParameter(l0, "source");
        if(this.closed) {
            throw new IllegalStateException("closed");
        }
        this.bufferField.write(l0, v);
        this.emitCompleteSegments();
    }

    @Override  // okio.m
    public long writeAll(g0 g00) {
        A.checkNotNullParameter(g00, "source");
        long v = 0L;
        long v1;
        while((v1 = g00.read(this.bufferField, 0x2000L)) != -1L) {
            v += v1;
            this.emitCompleteSegments();
        }
        return v;
    }

    @Override  // okio.m
    public m writeByte(int v) {
        if(this.closed) {
            throw new IllegalStateException("closed");
        }
        this.bufferField.writeByte(v);
        return this.emitCompleteSegments();
    }

    @Override  // okio.m
    public m writeDecimalLong(long v) {
        if(this.closed) {
            throw new IllegalStateException("closed");
        }
        this.bufferField.writeDecimalLong(v);
        return this.emitCompleteSegments();
    }

    @Override  // okio.m
    public m writeHexadecimalUnsignedLong(long v) {
        if(this.closed) {
            throw new IllegalStateException("closed");
        }
        this.bufferField.writeHexadecimalUnsignedLong(v);
        return this.emitCompleteSegments();
    }

    @Override  // okio.m
    public m writeInt(int v) {
        if(this.closed) {
            throw new IllegalStateException("closed");
        }
        this.bufferField.writeInt(v);
        return this.emitCompleteSegments();
    }

    @Override  // okio.m
    public m writeIntLe(int v) {
        if(this.closed) {
            throw new IllegalStateException("closed");
        }
        this.bufferField.writeIntLe(v);
        return this.emitCompleteSegments();
    }

    @Override  // okio.m
    public m writeLong(long v) {
        if(this.closed) {
            throw new IllegalStateException("closed");
        }
        this.bufferField.writeLong(v);
        return this.emitCompleteSegments();
    }

    @Override  // okio.m
    public m writeLongLe(long v) {
        if(this.closed) {
            throw new IllegalStateException("closed");
        }
        this.bufferField.writeLongLe(v);
        return this.emitCompleteSegments();
    }

    @Override  // okio.m
    public m writeShort(int v) {
        if(this.closed) {
            throw new IllegalStateException("closed");
        }
        this.bufferField.writeShort(v);
        return this.emitCompleteSegments();
    }

    @Override  // okio.m
    public m writeShortLe(int v) {
        if(this.closed) {
            throw new IllegalStateException("closed");
        }
        this.bufferField.writeShortLe(v);
        return this.emitCompleteSegments();
    }

    @Override  // okio.m
    public m writeString(String s, int v, int v1, Charset charset0) {
        A.checkNotNullParameter(s, "string");
        A.checkNotNullParameter(charset0, "charset");
        if(this.closed) {
            throw new IllegalStateException("closed");
        }
        this.bufferField.writeString(s, v, v1, charset0);
        return this.emitCompleteSegments();
    }

    @Override  // okio.m
    public m writeString(String s, Charset charset0) {
        A.checkNotNullParameter(s, "string");
        A.checkNotNullParameter(charset0, "charset");
        if(this.closed) {
            throw new IllegalStateException("closed");
        }
        this.bufferField.writeString(s, charset0);
        return this.emitCompleteSegments();
    }

    @Override  // okio.m
    public m writeUtf8(String s) {
        A.checkNotNullParameter(s, "string");
        if(this.closed) {
            throw new IllegalStateException("closed");
        }
        this.bufferField.writeUtf8(s);
        return this.emitCompleteSegments();
    }

    @Override  // okio.m
    public m writeUtf8(String s, int v, int v1) {
        A.checkNotNullParameter(s, "string");
        if(this.closed) {
            throw new IllegalStateException("closed");
        }
        this.bufferField.writeUtf8(s, v, v1);
        return this.emitCompleteSegments();
    }

    @Override  // okio.m
    public m writeUtf8CodePoint(int v) {
        if(this.closed) {
            throw new IllegalStateException("closed");
        }
        this.bufferField.writeUtf8CodePoint(v);
        return this.emitCompleteSegments();
    }
}

