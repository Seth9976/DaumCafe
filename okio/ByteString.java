package okio;

import B.e;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.collections.G;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.text.N;
import okio.internal.b;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000F\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000F\b\u0016\u0018\u0000 v2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001wB\u0011\b\u0000\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u00A2\u0006\u0004\b\u0005\u0010\u0006J\u000F\u0010\b\u001A\u00020\u0007H\u0016\u00A2\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001A\u00020\u00072\u0006\u0010\u000B\u001A\u00020\nH\u0016\u00A2\u0006\u0004\b\f\u0010\rJ\u000F\u0010\u000E\u001A\u00020\u0007H\u0016\u00A2\u0006\u0004\b\u000E\u0010\tJ\r\u0010\u000F\u001A\u00020\u0000\u00A2\u0006\u0004\b\u000F\u0010\u0010J\r\u0010\u0011\u001A\u00020\u0000\u00A2\u0006\u0004\b\u0011\u0010\u0010J\r\u0010\u0012\u001A\u00020\u0000\u00A2\u0006\u0004\b\u0012\u0010\u0010J\r\u0010\u0013\u001A\u00020\u0000\u00A2\u0006\u0004\b\u0013\u0010\u0010J\u0017\u0010\u0017\u001A\u00020\u00002\u0006\u0010\u0014\u001A\u00020\u0007H\u0010\u00A2\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001A\u00020\u00002\u0006\u0010\u0018\u001A\u00020\u0000H\u0016\u00A2\u0006\u0004\b\u0019\u0010\u001AJ\u0017\u0010\u001B\u001A\u00020\u00002\u0006\u0010\u0018\u001A\u00020\u0000H\u0016\u00A2\u0006\u0004\b\u001B\u0010\u001AJ\u0017\u0010\u001C\u001A\u00020\u00002\u0006\u0010\u0018\u001A\u00020\u0000H\u0016\u00A2\u0006\u0004\b\u001C\u0010\u001AJ\u001F\u0010\u001F\u001A\u00020\u00002\u0006\u0010\u0014\u001A\u00020\u00072\u0006\u0010\u0018\u001A\u00020\u0000H\u0010\u00A2\u0006\u0004\b\u001D\u0010\u001EJ\u000F\u0010 \u001A\u00020\u0007H\u0016\u00A2\u0006\u0004\b \u0010\tJ\u000F\u0010!\u001A\u00020\u0007H\u0016\u00A2\u0006\u0004\b!\u0010\tJ\u000F\u0010\"\u001A\u00020\u0000H\u0016\u00A2\u0006\u0004\b\"\u0010\u0010J\u000F\u0010#\u001A\u00020\u0000H\u0016\u00A2\u0006\u0004\b#\u0010\u0010J#\u0010\'\u001A\u00020\u00002\b\b\u0002\u0010%\u001A\u00020$2\b\b\u0002\u0010&\u001A\u00020$H\u0017\u00A2\u0006\u0004\b\'\u0010(J\u0017\u0010-\u001A\u00020*2\u0006\u0010)\u001A\u00020$H\u0010\u00A2\u0006\u0004\b+\u0010,J\u0018\u00100\u001A\u00020*2\u0006\u0010.\u001A\u00020$H\u0087\u0002\u00A2\u0006\u0004\b/\u0010,J\u000F\u00103\u001A\u00020$H\u0010\u00A2\u0006\u0004\b1\u00102J\u000F\u00104\u001A\u00020\u0003H\u0016\u00A2\u0006\u0004\b4\u00105J\u000F\u00107\u001A\u00020\u0003H\u0010\u00A2\u0006\u0004\b6\u00105J\u000F\u00109\u001A\u000208H\u0016\u00A2\u0006\u0004\b9\u0010:J\u0017\u0010>\u001A\u00020=2\u0006\u0010<\u001A\u00020;H\u0016\u00A2\u0006\u0004\b>\u0010?J\'\u0010>\u001A\u00020=2\u0006\u0010A\u001A\u00020@2\u0006\u0010B\u001A\u00020$2\u0006\u0010C\u001A\u00020$H\u0010\u00A2\u0006\u0004\bD\u0010EJ/\u0010I\u001A\u00020H2\u0006\u0010B\u001A\u00020$2\u0006\u0010F\u001A\u00020\u00002\u0006\u0010G\u001A\u00020$2\u0006\u0010C\u001A\u00020$H\u0016\u00A2\u0006\u0004\bI\u0010JJ/\u0010I\u001A\u00020H2\u0006\u0010B\u001A\u00020$2\u0006\u0010F\u001A\u00020\u00032\u0006\u0010G\u001A\u00020$2\u0006\u0010C\u001A\u00020$H\u0016\u00A2\u0006\u0004\bI\u0010KJ3\u0010N\u001A\u00020=2\b\b\u0002\u0010B\u001A\u00020$2\u0006\u0010L\u001A\u00020\u00032\b\b\u0002\u0010M\u001A\u00020$2\u0006\u0010C\u001A\u00020$H\u0016\u00A2\u0006\u0004\bN\u0010OJ\u0015\u0010Q\u001A\u00020H2\u0006\u0010P\u001A\u00020\u0000\u00A2\u0006\u0004\bQ\u0010RJ\u0015\u0010Q\u001A\u00020H2\u0006\u0010P\u001A\u00020\u0003\u00A2\u0006\u0004\bQ\u0010SJ\u0015\u0010U\u001A\u00020H2\u0006\u0010T\u001A\u00020\u0000\u00A2\u0006\u0004\bU\u0010RJ\u0015\u0010U\u001A\u00020H2\u0006\u0010T\u001A\u00020\u0003\u00A2\u0006\u0004\bU\u0010SJ!\u0010W\u001A\u00020$2\u0006\u0010F\u001A\u00020\u00002\b\b\u0002\u0010V\u001A\u00020$H\u0007\u00A2\u0006\u0004\bW\u0010XJ!\u0010W\u001A\u00020$2\u0006\u0010F\u001A\u00020\u00032\b\b\u0002\u0010V\u001A\u00020$H\u0017\u00A2\u0006\u0004\bW\u0010YJ!\u0010Z\u001A\u00020$2\u0006\u0010F\u001A\u00020\u00002\b\b\u0002\u0010V\u001A\u00020$H\u0007\u00A2\u0006\u0004\bZ\u0010XJ!\u0010Z\u001A\u00020$2\u0006\u0010F\u001A\u00020\u00032\b\b\u0002\u0010V\u001A\u00020$H\u0017\u00A2\u0006\u0004\bZ\u0010YJ\u001A\u0010\\\u001A\u00020H2\b\u0010F\u001A\u0004\u0018\u00010[H\u0096\u0002\u00A2\u0006\u0004\b\\\u0010]J\u000F\u0010^\u001A\u00020$H\u0016\u00A2\u0006\u0004\b^\u00102J\u0018\u0010_\u001A\u00020$2\u0006\u0010F\u001A\u00020\u0000H\u0096\u0002\u00A2\u0006\u0004\b_\u0010`J\u000F\u0010a\u001A\u00020\u0007H\u0016\u00A2\u0006\u0004\ba\u0010\tJ\u0017\u0010/\u001A\u00020*2\u0006\u0010.\u001A\u00020$H\u0007\u00A2\u0006\u0004\bb\u0010,J\u000F\u0010d\u001A\u00020$H\u0007\u00A2\u0006\u0004\bc\u00102J\u0017\u0010g\u001A\u00020=2\u0006\u0010f\u001A\u00020eH\u0002\u00A2\u0006\u0004\bg\u0010hJ\u0017\u0010j\u001A\u00020=2\u0006\u0010<\u001A\u00020iH\u0002\u00A2\u0006\u0004\bj\u0010kR\u001A\u0010\u0004\u001A\u00020\u00038\u0000X\u0080\u0004\u00A2\u0006\f\n\u0004\b\u0004\u0010l\u001A\u0004\bm\u00105R\"\u0010^\u001A\u00020$8\u0000@\u0000X\u0080\u000E\u00A2\u0006\u0012\n\u0004\b^\u0010n\u001A\u0004\bo\u00102\"\u0004\bp\u0010qR$\u0010\b\u001A\u0004\u0018\u00010\u00078\u0000@\u0000X\u0080\u000E\u00A2\u0006\u0012\n\u0004\b\b\u0010r\u001A\u0004\bs\u0010\t\"\u0004\bt\u0010uR\u0011\u0010d\u001A\u00020$8G\u00A2\u0006\u0006\u001A\u0004\bd\u00102\u00A8\u0006x"}, d2 = {"Lokio/ByteString;", "Ljava/io/Serializable;", "", "", "data", "<init>", "([B)V", "", "utf8", "()Ljava/lang/String;", "Ljava/nio/charset/Charset;", "charset", "string", "(Ljava/nio/charset/Charset;)Ljava/lang/String;", "base64", "md5", "()Lokio/ByteString;", "sha1", "sha256", "sha512", "algorithm", "digest$okio", "(Ljava/lang/String;)Lokio/ByteString;", "digest", "key", "hmacSha1", "(Lokio/ByteString;)Lokio/ByteString;", "hmacSha256", "hmacSha512", "hmac$okio", "(Ljava/lang/String;Lokio/ByteString;)Lokio/ByteString;", "hmac", "base64Url", "hex", "toAsciiLowercase", "toAsciiUppercase", "", "beginIndex", "endIndex", "substring", "(II)Lokio/ByteString;", "pos", "", "internalGet$okio", "(I)B", "internalGet", "index", "getByte", "get", "getSize$okio", "()I", "getSize", "toByteArray", "()[B", "internalArray$okio", "internalArray", "Ljava/nio/ByteBuffer;", "asByteBuffer", "()Ljava/nio/ByteBuffer;", "Ljava/io/OutputStream;", "out", "Lkotlin/L;", "write", "(Ljava/io/OutputStream;)V", "Lokio/l;", "buffer", "offset", "byteCount", "write$okio", "(Lokio/l;II)V", "other", "otherOffset", "", "rangeEquals", "(ILokio/ByteString;II)Z", "(I[BII)Z", "target", "targetOffset", "copyInto", "(I[BII)V", "prefix", "startsWith", "(Lokio/ByteString;)Z", "([B)Z", "suffix", "endsWith", "fromIndex", "indexOf", "(Lokio/ByteString;I)I", "([BI)I", "lastIndexOf", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "compareTo", "(Lokio/ByteString;)I", "toString", "-deprecated_getByte", "-deprecated_size", "size", "Ljava/io/ObjectInputStream;", "in", "readObject", "(Ljava/io/ObjectInputStream;)V", "Ljava/io/ObjectOutputStream;", "writeObject", "(Ljava/io/ObjectOutputStream;)V", "[B", "getData$okio", "I", "getHashCode$okio", "setHashCode$okio", "(I)V", "Ljava/lang/String;", "getUtf8$okio", "setUtf8$okio", "(Ljava/lang/String;)V", "Companion", "okio/o", "okio"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public class ByteString implements Serializable, Comparable {
    public static final o Companion = null;
    public static final ByteString EMPTY = null;
    private final byte[] data;
    private transient int hashCode;
    private static final long serialVersionUID = 1L;
    private transient String utf8;

    @f
    public final byte -deprecated_getByte(int v) {
        return this.getByte(v);
    }

    @f
    public final int -deprecated_size() {
        return this.size();
    }

    static {
        ByteString.Companion = new o(null);
        ByteString.EMPTY = new ByteString(new byte[0]);
    }

    public ByteString(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "data");
        super();
        this.data = arr_b;
    }

    public ByteBuffer asByteBuffer() {
        ByteBuffer byteBuffer0 = ByteBuffer.wrap(this.data).asReadOnlyBuffer();
        A.checkNotNullExpressionValue(byteBuffer0, "asReadOnlyBuffer(...)");
        return byteBuffer0;
    }

    public String base64() {
        return a.encodeBase64$default(this.getData$okio(), null, 1, null);
    }

    public String base64Url() {
        return a.encodeBase64(this.getData$okio(), a.getBASE64_URL_SAFE());
    }

    @Override
    public int compareTo(Object object0) {
        return this.compareTo(((ByteString)object0));
    }

    public int compareTo(ByteString byteString0) {
        A.checkNotNullParameter(byteString0, "other");
        int v = this.size();
        int v1 = byteString0.size();
        int v2 = Math.min(v, v1);
        int v3 = 0;
        while(v3 < v2) {
            int v4 = this.getByte(v3) & 0xFF;
            int v5 = byteString0.getByte(v3) & 0xFF;
            if(v4 == v5) {
                ++v3;
                continue;
            }
            return v4 >= v5 ? 1 : -1;
        }
        if(v != v1) {
            return v >= v1 ? 1 : -1;
        }
        return 0;
    }

    public void copyInto(int v, byte[] arr_b, int v1, int v2) {
        A.checkNotNullParameter(arr_b, "target");
        G.copyInto(this.getData$okio(), arr_b, v1, v, v2 + v);
    }

    public static void copyInto$default(ByteString byteString0, int v, byte[] arr_b, int v1, int v2, int v3, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copyInto");
        }
        if((v3 & 1) != 0) {
            v = 0;
        }
        if((v3 & 4) != 0) {
            v1 = 0;
        }
        byteString0.copyInto(v, arr_b, v1, v2);
    }

    public static final ByteString decodeBase64(String s) {
        return ByteString.Companion.decodeBase64(s);
    }

    public static final ByteString decodeHex(String s) {
        return ByteString.Companion.decodeHex(s);
    }

    public ByteString digest$okio(String s) {
        A.checkNotNullParameter(s, "algorithm");
        MessageDigest messageDigest0 = MessageDigest.getInstance(s);
        messageDigest0.update(this.data, 0, this.size());
        byte[] arr_b = messageDigest0.digest();
        A.checkNotNull(arr_b);
        return new ByteString(arr_b);
    }

    public static final ByteString encodeString(String s, Charset charset0) {
        return ByteString.Companion.encodeString(s, charset0);
    }

    public static final ByteString encodeUtf8(String s) {
        return ByteString.Companion.encodeUtf8(s);
    }

    public final boolean endsWith(ByteString byteString0) {
        A.checkNotNullParameter(byteString0, "suffix");
        return this.rangeEquals(this.size() - byteString0.size(), byteString0, 0, byteString0.size());
    }

    public final boolean endsWith(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "suffix");
        return this.rangeEquals(this.size() - arr_b.length, arr_b, 0, arr_b.length);
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 == this || object0 instanceof ByteString && ((ByteString)object0).size() == this.getData$okio().length && ((ByteString)object0).rangeEquals(0, this.getData$okio(), 0, this.getData$okio().length);
    }

    public final byte getByte(int v) {
        return this.internalGet$okio(v);
    }

    public final byte[] getData$okio() {
        return this.data;
    }

    public final int getHashCode$okio() {
        return this.hashCode;
    }

    public int getSize$okio() {
        return this.getData$okio().length;
    }

    public final String getUtf8$okio() {
        return this.utf8;
    }

    @Override
    public int hashCode() {
        int v = this.getHashCode$okio();
        if(v == 0) {
            v = Arrays.hashCode(this.getData$okio());
            this.setHashCode$okio(v);
        }
        return v;
    }

    public String hex() {
        char[] arr_c = new char[this.getData$okio().length * 2];
        byte[] arr_b = this.getData$okio();
        int v1 = 0;
        for(int v = 0; v < arr_b.length; ++v) {
            int v2 = arr_b[v];
            int v3 = v1 + 1;
            arr_c[v1] = b.getHEX_DIGIT_CHARS()[v2 >> 4 & 15];
            v1 += 2;
            arr_c[v3] = b.getHEX_DIGIT_CHARS()[v2 & 15];
        }
        return N.concatToString(arr_c);
    }

    public ByteString hmac$okio(String s, ByteString byteString0) {
        A.checkNotNullParameter(s, "algorithm");
        A.checkNotNullParameter(byteString0, "key");
        try {
            Mac mac0 = Mac.getInstance(s);
            mac0.init(new SecretKeySpec(byteString0.toByteArray(), s));
            byte[] arr_b = mac0.doFinal(this.data);
            A.checkNotNullExpressionValue(arr_b, "doFinal(...)");
            return new ByteString(arr_b);
        }
        catch(InvalidKeyException invalidKeyException0) {
            throw new IllegalArgumentException(invalidKeyException0);
        }
    }

    public ByteString hmacSha1(ByteString byteString0) {
        A.checkNotNullParameter(byteString0, "key");
        return this.hmac$okio("HmacSHA1", byteString0);
    }

    public ByteString hmacSha256(ByteString byteString0) {
        A.checkNotNullParameter(byteString0, "key");
        return this.hmac$okio("HmacSHA256", byteString0);
    }

    public ByteString hmacSha512(ByteString byteString0) {
        A.checkNotNullParameter(byteString0, "key");
        return this.hmac$okio("HmacSHA512", byteString0);
    }

    public final int indexOf(ByteString byteString0) {
        A.checkNotNullParameter(byteString0, "other");
        return ByteString.indexOf$default(this, byteString0, 0, 2, null);
    }

    public final int indexOf(ByteString byteString0, int v) {
        A.checkNotNullParameter(byteString0, "other");
        return this.indexOf(byteString0.internalArray$okio(), v);
    }

    public final int indexOf(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "other");
        return ByteString.indexOf$default(this, arr_b, 0, 2, null);
    }

    public int indexOf(byte[] arr_b, int v) {
        A.checkNotNullParameter(arr_b, "other");
        int v1 = this.getData$okio().length - arr_b.length;
        int v2 = Math.max(v, 0);
        if(v2 <= v1) {
            while(!okio.b.arrayRangeEquals(this.getData$okio(), v2, arr_b, 0, arr_b.length)) {
                if(v2 == v1) {
                    return -1;
                }
                ++v2;
            }
            return v2;
        }
        return -1;
    }

    public static int indexOf$default(ByteString byteString0, ByteString byteString1, int v, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: indexOf");
        }
        if((v1 & 2) != 0) {
            v = 0;
        }
        return byteString0.indexOf(byteString1, v);
    }

    public static int indexOf$default(ByteString byteString0, byte[] arr_b, int v, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: indexOf");
        }
        if((v1 & 2) != 0) {
            v = 0;
        }
        return byteString0.indexOf(arr_b, v);
    }

    public byte[] internalArray$okio() {
        return this.getData$okio();
    }

    public byte internalGet$okio(int v) {
        return this.getData$okio()[v];
    }

    public final int lastIndexOf(ByteString byteString0) {
        A.checkNotNullParameter(byteString0, "other");
        return ByteString.lastIndexOf$default(this, byteString0, 0, 2, null);
    }

    public final int lastIndexOf(ByteString byteString0, int v) {
        A.checkNotNullParameter(byteString0, "other");
        return this.lastIndexOf(byteString0.internalArray$okio(), v);
    }

    public final int lastIndexOf(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "other");
        return ByteString.lastIndexOf$default(this, arr_b, 0, 2, null);
    }

    public int lastIndexOf(byte[] arr_b, int v) {
        A.checkNotNullParameter(arr_b, "other");
        int v1 = Math.min(okio.b.resolveDefaultParameter(this, v), this.getData$okio().length - arr_b.length);
        while(-1 < v1) {
            if(!okio.b.arrayRangeEquals(this.getData$okio(), v1, arr_b, 0, arr_b.length)) {
                --v1;
                continue;
            }
            return v1;
        }
        return -1;
    }

    public static int lastIndexOf$default(ByteString byteString0, ByteString byteString1, int v, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lastIndexOf");
        }
        if((v1 & 2) != 0) {
            v = okio.b.getDEFAULT__ByteString_size();
        }
        return byteString0.lastIndexOf(byteString1, v);
    }

    public static int lastIndexOf$default(ByteString byteString0, byte[] arr_b, int v, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lastIndexOf");
        }
        if((v1 & 2) != 0) {
            v = okio.b.getDEFAULT__ByteString_size();
        }
        return byteString0.lastIndexOf(arr_b, v);
    }

    public final ByteString md5() {
        return this.digest$okio("MD5");
    }

    public static final ByteString of(ByteBuffer byteBuffer0) {
        return ByteString.Companion.of(byteBuffer0);
    }

    public static final ByteString of(byte[] arr_b) {
        return ByteString.Companion.of(arr_b);
    }

    public static final ByteString of(byte[] arr_b, int v, int v1) {
        return ByteString.Companion.of(arr_b, v, v1);
    }

    public boolean rangeEquals(int v, ByteString byteString0, int v1, int v2) {
        A.checkNotNullParameter(byteString0, "other");
        return byteString0.rangeEquals(v1, this.getData$okio(), v, v2);
    }

    public boolean rangeEquals(int v, byte[] arr_b, int v1, int v2) {
        A.checkNotNullParameter(arr_b, "other");
        return v >= 0 && v <= this.getData$okio().length - v2 && v1 >= 0 && v1 <= arr_b.length - v2 && okio.b.arrayRangeEquals(this.getData$okio(), v, arr_b, v1, v2);
    }

    public static final ByteString read(InputStream inputStream0, int v) {
        return ByteString.Companion.read(inputStream0, v);
    }

    private final void readObject(ObjectInputStream objectInputStream0) {
        int v = objectInputStream0.readInt();
        ByteString byteString0 = ByteString.Companion.read(objectInputStream0, v);
        Field field0 = ByteString.class.getDeclaredField("data");
        field0.setAccessible(true);
        field0.set(this, byteString0.data);
    }

    public final void setHashCode$okio(int v) {
        this.hashCode = v;
    }

    public final void setUtf8$okio(String s) {
        this.utf8 = s;
    }

    public final ByteString sha1() {
        return this.digest$okio("SHA-1");
    }

    public final ByteString sha256() {
        return this.digest$okio("SHA-256");
    }

    public final ByteString sha512() {
        return this.digest$okio("SHA-512");
    }

    public final int size() {
        return this.getSize$okio();
    }

    public final boolean startsWith(ByteString byteString0) {
        A.checkNotNullParameter(byteString0, "prefix");
        return this.rangeEquals(0, byteString0, 0, byteString0.size());
    }

    public final boolean startsWith(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "prefix");
        return this.rangeEquals(0, arr_b, 0, arr_b.length);
    }

    public String string(Charset charset0) {
        A.checkNotNullParameter(charset0, "charset");
        return new String(this.data, charset0);
    }

    public final ByteString substring() {
        return ByteString.substring$default(this, 0, 0, 3, null);
    }

    public final ByteString substring(int v) {
        return ByteString.substring$default(this, v, 0, 2, null);
    }

    public ByteString substring(int v, int v1) {
        int v2 = okio.b.resolveDefaultParameter(this, v1);
        if(v < 0) {
            throw new IllegalArgumentException("beginIndex < 0");
        }
        if(v2 > this.getData$okio().length) {
            throw new IllegalArgumentException(e.r(new StringBuilder("endIndex > length("), this.getData$okio().length, ')').toString());
        }
        if(v2 - v < 0) {
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        return v != 0 || v2 != this.getData$okio().length ? new ByteString(G.copyOfRange(this.getData$okio(), v, v2)) : this;
    }

    public static ByteString substring$default(ByteString byteString0, int v, int v1, int v2, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: substring");
        }
        if((v2 & 1) != 0) {
            v = 0;
        }
        if((v2 & 2) != 0) {
            v1 = okio.b.getDEFAULT__ByteString_size();
        }
        return byteString0.substring(v, v1);
    }

    public ByteString toAsciiLowercase() {
        for(int v = 0; v < this.getData$okio().length; ++v) {
            int v1 = this.getData$okio()[v];
            if(v1 >= 65 && v1 <= 90) {
                byte[] arr_b = this.getData$okio();
                byte[] arr_b1 = Arrays.copyOf(arr_b, arr_b.length);
                A.checkNotNullExpressionValue(arr_b1, "copyOf(this, size)");
                int v2 = v + 1;
                arr_b1[v] = (byte)(v1 + 0x20);
                while(v2 < arr_b1.length) {
                    int v3 = arr_b1[v2];
                    if(v3 >= 65 && v3 <= 90) {
                        arr_b1[v2] = (byte)(v3 + 0x20);
                    }
                    ++v2;
                }
                return new ByteString(arr_b1);
            }
        }
        return this;
    }

    public ByteString toAsciiUppercase() {
        for(int v = 0; v < this.getData$okio().length; ++v) {
            int v1 = this.getData$okio()[v];
            if(v1 >= 97 && v1 <= 0x7A) {
                byte[] arr_b = this.getData$okio();
                byte[] arr_b1 = Arrays.copyOf(arr_b, arr_b.length);
                A.checkNotNullExpressionValue(arr_b1, "copyOf(this, size)");
                int v2 = v + 1;
                arr_b1[v] = (byte)(v1 - 0x20);
                while(v2 < arr_b1.length) {
                    int v3 = arr_b1[v2];
                    if(v3 >= 97 && v3 <= 0x7A) {
                        arr_b1[v2] = (byte)(v3 - 0x20);
                    }
                    ++v2;
                }
                return new ByteString(arr_b1);
            }
        }
        return this;
    }

    public byte[] toByteArray() {
        byte[] arr_b = this.getData$okio();
        byte[] arr_b1 = Arrays.copyOf(arr_b, arr_b.length);
        A.checkNotNullExpressionValue(arr_b1, "copyOf(this, size)");
        return arr_b1;
    }

    @Override
    public String toString() {
        if(this.getData$okio().length == 0) {
            return "[size=0]";
        }
        int v = b.access$codePointIndexToCharIndex(this.getData$okio(), 0x40);
        if(v == -1) {
            if(this.getData$okio().length <= 0x40) {
                return "[hex=" + this.hex() + ']';
            }
            StringBuilder stringBuilder0 = new StringBuilder("[size=");
            stringBuilder0.append(this.getData$okio().length);
            stringBuilder0.append(" hex=");
            int v1 = okio.b.resolveDefaultParameter(this, 0x40);
            if(v1 > this.getData$okio().length) {
                throw new IllegalArgumentException(e.r(new StringBuilder("endIndex > length("), this.getData$okio().length, ')').toString());
            }
            if(v1 < 0) {
                throw new IllegalArgumentException("endIndex < beginIndex");
            }
            stringBuilder0.append((v1 == this.getData$okio().length ? this : new ByteString(G.copyOfRange(this.getData$okio(), 0, v1))).hex());
            stringBuilder0.append("…]");
            return stringBuilder0.toString();
        }
        String s = this.utf8();
        String s1 = s.substring(0, v);
        A.checkNotNullExpressionValue(s1, "this as java.lang.String…ing(startIndex, endIndex)");
        String s2 = N.replace$default(N.replace$default(N.replace$default(s1, "\\", "\\\\", false, 4, null), "\n", "\\n", false, 4, null), "\r", "\\r", false, 4, null);
        return v >= s.length() ? "[text=" + s2 + ']' : "[size=" + this.getData$okio().length + " text=" + s2 + "…]";
    }

    public String utf8() {
        String s = this.getUtf8$okio();
        if(s == null) {
            s = n0.toUtf8String(this.internalArray$okio());
            this.setUtf8$okio(s);
        }
        return s;
    }

    public void write(OutputStream outputStream0) {
        A.checkNotNullParameter(outputStream0, "out");
        outputStream0.write(this.data);
    }

    public void write$okio(l l0, int v, int v1) {
        A.checkNotNullParameter(l0, "buffer");
        b.commonWrite(this, l0, v, v1);
    }

    private final void writeObject(ObjectOutputStream objectOutputStream0) {
        objectOutputStream0.writeInt(this.data.length);
        objectOutputStream0.write(this.data);
    }
}

