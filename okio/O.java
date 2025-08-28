package okio;

import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;
import kotlin.collections.G;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.e;
import okio.internal.b;

public final class o {
    @f
    public final ByteString -deprecated_decodeBase64(String s) {
        A.checkNotNullParameter(s, "string");
        return this.decodeBase64(s);
    }

    @f
    public final ByteString -deprecated_decodeHex(String s) {
        A.checkNotNullParameter(s, "string");
        return this.decodeHex(s);
    }

    @f
    public final ByteString -deprecated_encodeString(String s, Charset charset0) {
        A.checkNotNullParameter(s, "string");
        A.checkNotNullParameter(charset0, "charset");
        return this.encodeString(s, charset0);
    }

    @f
    public final ByteString -deprecated_encodeUtf8(String s) {
        A.checkNotNullParameter(s, "string");
        return this.encodeUtf8(s);
    }

    @f
    public final ByteString -deprecated_of(ByteBuffer byteBuffer0) {
        A.checkNotNullParameter(byteBuffer0, "buffer");
        return this.of(byteBuffer0);
    }

    @f
    public final ByteString -deprecated_of(byte[] arr_b, int v, int v1) {
        A.checkNotNullParameter(arr_b, "array");
        return this.of(arr_b, v, v1);
    }

    @f
    public final ByteString -deprecated_read(InputStream inputStream0, int v) {
        A.checkNotNullParameter(inputStream0, "inputstream");
        return this.read(inputStream0, v);
    }

    public o(s s0) {
        super();
    }

    public final ByteString decodeBase64(String s) {
        A.checkNotNullParameter(s, "<this>");
        byte[] arr_b = a.decodeBase64ToArray(s);
        return arr_b == null ? null : new ByteString(arr_b);
    }

    public final ByteString decodeHex(String s) {
        A.checkNotNullParameter(s, "<this>");
        if(s.length() % 2 != 0) {
            throw new IllegalArgumentException(("Unexpected hex string: " + s).toString());
        }
        int v = s.length();
        byte[] arr_b = new byte[v / 2];
        for(int v1 = 0; v1 < v / 2; ++v1) {
            int v2 = b.access$decodeHexDigit(s.charAt(v1 * 2));
            arr_b[v1] = (byte)(b.access$decodeHexDigit(s.charAt(v1 * 2 + 1)) + (v2 << 4));
        }
        return new ByteString(arr_b);
    }

    public final ByteString encodeString(String s, Charset charset0) {
        A.checkNotNullParameter(s, "<this>");
        A.checkNotNullParameter(charset0, "charset");
        byte[] arr_b = s.getBytes(charset0);
        A.checkNotNullExpressionValue(arr_b, "this as java.lang.String).getBytes(charset)");
        return new ByteString(arr_b);
    }

    public static ByteString encodeString$default(o o0, String s, Charset charset0, int v, Object object0) {
        if((v & 1) != 0) {
            charset0 = e.UTF_8;
        }
        return o0.encodeString(s, charset0);
    }

    public final ByteString encodeUtf8(String s) {
        A.checkNotNullParameter(s, "<this>");
        ByteString byteString0 = new ByteString(n0.asUtf8ToByteArray(s));
        byteString0.setUtf8$okio(s);
        return byteString0;
    }

    public final ByteString of(ByteBuffer byteBuffer0) {
        A.checkNotNullParameter(byteBuffer0, "<this>");
        byte[] arr_b = new byte[byteBuffer0.remaining()];
        byteBuffer0.get(arr_b);
        return new ByteString(arr_b);
    }

    public final ByteString of(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "data");
        byte[] arr_b1 = Arrays.copyOf(arr_b, arr_b.length);
        A.checkNotNullExpressionValue(arr_b1, "copyOf(this, size)");
        return new ByteString(arr_b1);
    }

    public final ByteString of(byte[] arr_b, int v, int v1) {
        A.checkNotNullParameter(arr_b, "<this>");
        int v2 = okio.b.resolveDefaultParameter(arr_b, v1);
        okio.b.checkOffsetAndCount(arr_b.length, v, v2);
        return new ByteString(G.copyOfRange(arr_b, v, v2 + v));
    }

    public static ByteString of$default(o o0, byte[] arr_b, int v, int v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = 0;
        }
        if((v2 & 2) != 0) {
            v1 = okio.b.getDEFAULT__ByteString_size();
        }
        return o0.of(arr_b, v, v1);
    }

    public final ByteString read(InputStream inputStream0, int v) {
        A.checkNotNullParameter(inputStream0, "<this>");
        if(v < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + v).toString());
        }
        byte[] arr_b = new byte[v];
        for(int v1 = 0; v1 < v; v1 += v2) {
            int v2 = inputStream0.read(arr_b, v1, v - v1);
            if(v2 == -1) {
                throw new EOFException();
            }
        }
        return new ByteString(arr_b);
    }
}

