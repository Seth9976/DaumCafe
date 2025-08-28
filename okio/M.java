package okio;

import java.io.OutputStream;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.Charset;
import kotlin.f;

public interface m extends WritableByteChannel, e0 {
    @f
    l buffer();

    @Override  // okio.e0
    void close();

    m emit();

    m emitCompleteSegments();

    @Override  // okio.e0
    void flush();

    l getBuffer();

    OutputStream outputStream();

    @Override  // okio.e0
    j0 timeout();

    m write(ByteString arg1);

    m write(ByteString arg1, int arg2, int arg3);

    m write(g0 arg1, long arg2);

    m write(byte[] arg1);

    m write(byte[] arg1, int arg2, int arg3);

    @Override  // okio.e0
    void write(l arg1, long arg2);

    long writeAll(g0 arg1);

    m writeByte(int arg1);

    m writeDecimalLong(long arg1);

    m writeHexadecimalUnsignedLong(long arg1);

    m writeInt(int arg1);

    m writeIntLe(int arg1);

    m writeLong(long arg1);

    m writeLongLe(long arg1);

    m writeShort(int arg1);

    m writeShortLe(int arg1);

    m writeString(String arg1, int arg2, int arg3, Charset arg4);

    m writeString(String arg1, Charset arg2);

    m writeUtf8(String arg1);

    m writeUtf8(String arg1, int arg2, int arg3);

    m writeUtf8CodePoint(int arg1);
}

