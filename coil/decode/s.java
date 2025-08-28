package coil.decode;

import Z7.B;
import kotlin.v;
import okio.ByteString;
import okio.g0;
import okio.l;
import okio.z;

public final class s extends z {
    public final l c;
    public static final ByteString d;

    static {
        new r(null);
        s.d = ByteString.Companion.decodeHex("0021F904");
    }

    public s(g0 g00) {
        super(g00);
        this.c = new l();
    }

    public final boolean a(long v) {
        l l0 = this.c;
        if(Long.compare(l0.size(), v) >= 0) {
            return true;
        }
        long v1 = v - l0.size();
        return super.read(l0, v1) == v1;
    }

    @Override  // okio.z
    public long read(l l0, long v) {
        this.a(v);
        l l1 = this.c;
        if(Long.compare(l1.size(), 0L) == 0) {
            return v == 0L ? 0L : -1L;
        }
        long v1 = 0L;
        while(true) {
            long v2 = -1L;
            do {
                v2 = l1.indexOf(s.d.getByte(0), v2 + 1L);
                int v3 = Long.compare(v2, -1L);
            }
            while(v3 != 0 && (!this.a(((long)s.d.size())) || !l1.rangeEquals(v2, s.d)));
            if(v3 == 0) {
                break;
            }
            v1 += B.coerceAtLeast(l1.read(l0, v2 + 4L), 0L);
            if(this.a(5L) && l1.getByte(4L) == 0) {
                int v4 = v.constructor-impl(l1.getByte(2L));
                if((v.constructor-impl(l1.getByte(1L)) & 0xFF | (v4 & 0xFF) << 8) < 2) {
                    l0.writeByte(l1.getByte(0L));
                    l0.writeByte(10);
                    l0.writeByte(0);
                    l1.skip(3L);
                }
            }
        }
        if(v1 < v) {
            v1 += B.coerceAtLeast(l1.read(l0, v - v1), 0L);
        }
        return v1 == 0L ? -1L : v1;
    }
}

