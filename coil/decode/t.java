package coil.decode;

import okio.ByteString;
import okio.n;

public abstract class t {
    public static final ByteString a;
    public static final ByteString b;
    public static final ByteString c;
    public static final ByteString d;
    public static final ByteString e;
    public static final ByteString f;
    public static final ByteString g;
    public static final ByteString h;
    public static final ByteString i;

    static {
        t.a = ByteString.Companion.encodeUtf8("GIF87a");
        t.b = ByteString.Companion.encodeUtf8("GIF89a");
        t.c = ByteString.Companion.encodeUtf8("RIFF");
        t.d = ByteString.Companion.encodeUtf8("WEBP");
        t.e = ByteString.Companion.encodeUtf8("VP8X");
        t.f = ByteString.Companion.encodeUtf8("ftyp");
        t.g = ByteString.Companion.encodeUtf8("msf1");
        t.h = ByteString.Companion.encodeUtf8("hevc");
        t.i = ByteString.Companion.encodeUtf8("hevx");
    }

    // 去混淆评级： 低(40)
    public static final boolean isAnimatedHeif(h h0, n n0) {
        return t.isHeif(h0, n0) && (n0.rangeEquals(8L, t.g) || n0.rangeEquals(8L, t.h) || n0.rangeEquals(8L, t.i));
    }

    // 去混淆评级： 低(30)
    public static final boolean isAnimatedWebP(h h0, n n0) {
        return t.isWebP(h0, n0) && n0.rangeEquals(12L, t.e) && n0.request(17L) && ((byte)(n0.getBuffer().getByte(16L) & 2)) > 0;
    }

    // 去混淆评级： 低(20)
    public static final boolean isGif(h h0, n n0) {
        return n0.rangeEquals(0L, t.b) || n0.rangeEquals(0L, t.a);
    }

    public static final boolean isHeif(h h0, n n0) {
        return n0.rangeEquals(4L, t.f);
    }

    // 去混淆评级： 低(20)
    public static final boolean isWebP(h h0, n n0) {
        return n0.rangeEquals(0L, t.c) && n0.rangeEquals(8L, t.d);
    }
}

