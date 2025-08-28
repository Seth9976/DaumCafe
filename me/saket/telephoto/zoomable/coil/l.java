package me.saket.telephoto.zoomable.coil;

import coil.decode.h;
import kotlin.jvm.internal.A;
import okio.ByteString;
import okio.n;

public abstract class l {
    public static final ByteString a;
    public static final ByteString b;

    static {
        l.a = ByteString.Companion.encodeUtf8("<svg");
        l.b = ByteString.Companion.encodeUtf8("<");
    }

    public static final long indexOf(n n0, ByteString byteString0, long v, long v1) {
        A.checkNotNullParameter(n0, "<this>");
        A.checkNotNullParameter(byteString0, "bytes");
        if(byteString0.size() <= 0) {
            throw new IllegalArgumentException("bytes is empty");
        }
        int v2 = byteString0.getByte(0);
        long v3 = v1 - ((long)byteString0.size());
        long v4 = v;
        while(Long.compare(v4, v3) < 0) {
            long v5 = n0.indexOf(((byte)v2), v4, v3);
            if(v5 != -1L && !n0.rangeEquals(v5, byteString0)) {
                v4 = v5 + 1L;
                continue;
            }
            return v5;
        }
        return -1L;
    }

    public static final boolean isSvg(h h0, n n0) {
        A.checkNotNullParameter(h0, "<this>");
        A.checkNotNullParameter(n0, "source");
        return n0.rangeEquals(0L, l.b) && l.indexOf(n0, l.a, 0L, 0x400L) != -1L;
    }
}

