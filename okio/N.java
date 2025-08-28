package okio;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;
import kotlin.f;

public interface n extends ReadableByteChannel, g0 {
    @f
    l buffer();

    @Override  // okio.g0
    void close();

    boolean exhausted();

    l getBuffer();

    long indexOf(byte arg1);

    long indexOf(byte arg1, long arg2);

    long indexOf(byte arg1, long arg2, long arg3);

    long indexOf(ByteString arg1);

    long indexOf(ByteString arg1, long arg2);

    long indexOfElement(ByteString arg1);

    long indexOfElement(ByteString arg1, long arg2);

    InputStream inputStream();

    n peek();

    boolean rangeEquals(long arg1, ByteString arg2);

    boolean rangeEquals(long arg1, ByteString arg2, int arg3, int arg4);

    int read(byte[] arg1);

    int read(byte[] arg1, int arg2, int arg3);

    @Override  // okio.g0
    long read(l arg1, long arg2);

    long readAll(e0 arg1);

    byte readByte();

    byte[] readByteArray();

    byte[] readByteArray(long arg1);

    ByteString readByteString();

    ByteString readByteString(long arg1);

    long readDecimalLong();

    void readFully(l arg1, long arg2);

    void readFully(byte[] arg1);

    long readHexadecimalUnsignedLong();

    int readInt();

    int readIntLe();

    long readLong();

    long readLongLe();

    short readShort();

    short readShortLe();

    String readString(long arg1, Charset arg2);

    String readString(Charset arg1);

    String readUtf8();

    String readUtf8(long arg1);

    int readUtf8CodePoint();

    String readUtf8Line();

    String readUtf8LineStrict();

    String readUtf8LineStrict(long arg1);

    boolean request(long arg1);

    void require(long arg1);

    int select(S arg1);

    void skip(long arg1);

    @Override  // okio.g0
    j0 timeout();
}

