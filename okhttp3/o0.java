package okhttp3;

import java.util.List;
import kotlin.f;
import kotlin.jvm.internal.A;
import okio.ByteString;
import okio.l;
import okio.m;

public final class o0 extends B0 {
    public static final j0 ALTERNATIVE;
    public static final l0 Companion;
    public static final j0 DIGEST;
    public static final j0 FORM;
    public static final j0 MIXED;
    public static final j0 PARALLEL;
    public final ByteString a;
    public final j0 b;
    public final List c;
    public final j0 d;
    public long e;
    public static final byte[] f;
    public static final byte[] g;
    public static final byte[] h;

    @f
    public final String -deprecated_boundary() {
        return this.boundary();
    }

    @f
    public final List -deprecated_parts() {
        return this.c;
    }

    @f
    public final int -deprecated_size() {
        return this.size();
    }

    @f
    public final j0 -deprecated_type() {
        return this.b;
    }

    static {
        o0.Companion = new l0(null);
        o0.MIXED = j0.Companion.get("multipart/mixed");
        o0.ALTERNATIVE = j0.Companion.get("multipart/alternative");
        o0.DIGEST = j0.Companion.get("multipart/digest");
        o0.PARALLEL = j0.Companion.get("multipart/parallel");
        o0.FORM = j0.Companion.get("multipart/form-data");
        o0.f = new byte[]{58, 0x20};
        o0.g = new byte[]{13, 10};
        o0.h = new byte[]{45, 45};
    }

    public o0(ByteString byteString0, j0 j00, List list0) {
        A.checkNotNullParameter(byteString0, "boundaryByteString");
        A.checkNotNullParameter(j00, "type");
        A.checkNotNullParameter(list0, "parts");
        super();
        this.a = byteString0;
        this.b = j00;
        this.c = list0;
        this.d = j0.Companion.get(j00 + "; boundary=" + this.boundary());
        this.e = -1L;
    }

    public final long a(m m0, boolean z) {
        byte[] arr_b1;
        byte[] arr_b;
        ByteString byteString0;
        m m2;
        m m1;
        if(z) {
            m1 = new l();
            m2 = m1;
        }
        else {
            m2 = null;
            m1 = m0;
        }
        List list0 = this.c;
        int v = list0.size();
        long v1 = 0L;
        for(int v2 = 0; true; ++v2) {
            byteString0 = this.a;
            arr_b = o0.h;
            arr_b1 = o0.g;
            if(v2 >= v) {
                break;
            }
            n0 n00 = (n0)list0.get(v2);
            Z z1 = n00.headers();
            B0 b00 = n00.body();
            A.checkNotNull(m1);
            m1.write(arr_b);
            m1.write(byteString0);
            m1.write(arr_b1);
            if(z1 != null) {
                int v3 = z1.size();
                for(int v4 = 0; v4 < v3; ++v4) {
                    m1.writeUtf8(z1.name(v4)).write(o0.f).writeUtf8(z1.value(v4)).write(arr_b1);
                }
            }
            j0 j00 = b00.contentType();
            if(j00 != null) {
                m1.writeUtf8("Content-Type: ").writeUtf8(j00.toString()).write(arr_b1);
            }
            long v5 = b00.contentLength();
            if(v5 != -1L) {
                m1.writeUtf8("Content-Length: ").writeDecimalLong(v5).write(arr_b1);
            }
            else if(z) {
                A.checkNotNull(m2);
                ((l)m2).clear();
                return -1L;
            }
            m1.write(arr_b1);
            if(z) {
                v1 += v5;
            }
            else {
                b00.writeTo(m1);
            }
            m1.write(arr_b1);
        }
        A.checkNotNull(m1);
        m1.write(arr_b);
        m1.write(byteString0);
        m1.write(arr_b);
        m1.write(arr_b1);
        if(z) {
            A.checkNotNull(m2);
            v1 += ((l)m2).size();
            ((l)m2).clear();
        }
        return v1;
    }

    public final String boundary() {
        return this.a.utf8();
    }

    @Override  // okhttp3.B0
    public long contentLength() {
        long v = this.e;
        if(v == -1L) {
            v = this.a(null, true);
            this.e = v;
        }
        return v;
    }

    @Override  // okhttp3.B0
    public j0 contentType() {
        return this.d;
    }

    public final n0 part(int v) {
        return (n0)this.c.get(v);
    }

    public final List parts() {
        return this.c;
    }

    public final int size() {
        return this.c.size();
    }

    public final j0 type() {
        return this.b;
    }

    @Override  // okhttp3.B0
    public void writeTo(m m0) {
        A.checkNotNullParameter(m0, "sink");
        this.a(m0, false);
    }
}

