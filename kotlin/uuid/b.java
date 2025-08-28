package kotlin.uuid;

import M7.e;
import java.util.Comparator;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class b {
    public b(s s0) {
        super();
    }

    public final Uuid fromByteArray(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "byteArray");
        if(arr_b.length != 16) {
            throw new IllegalArgumentException(("Expected exactly 16 bytes, but was " + d.access$truncateForErrorMessage(arr_b, 0x20) + " of size " + arr_b.length).toString());
        }
        return this.fromLongs(c.getLongAt(arr_b, 0), c.getLongAt(arr_b, 8));
    }

    public final Uuid fromLongs(long v, long v1) {
        return v != 0L || v1 != 0L ? new Uuid(v, v1, null) : this.getNIL();
    }

    public final Uuid fromUByteArray-GBYM_sE(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "ubyteArray");
        return this.fromByteArray(arr_b);
    }

    public final Uuid fromULongs-eb3DHEI(long v, long v1) {
        return this.fromLongs(v, v1);
    }

    public final Comparator getLEXICAL_ORDER() {
        return e.naturalOrder();
    }

    @f
    public static void getLEXICAL_ORDER$annotations() {
    }

    public final Uuid getNIL() {
        return Uuid.NIL;
    }

    public final Uuid parse(String s) {
        A.checkNotNullParameter(s, "uuidString");
        switch(s.length()) {
            case 0x20: {
                return c.uuidParseHex(s);
            }
            case 36: {
                return c.uuidParseHexDash(s);
            }
            default: {
                throw new IllegalArgumentException("Expected either a 36-char string in the standard hex-and-dash UUID format or a 32-char hexadecimal string, but was \"" + d.access$truncateForErrorMessage(s, 0x40) + "\" of length " + s.length());
            }
        }
    }

    public final Uuid parseHex(String s) {
        A.checkNotNullParameter(s, "hexString");
        if(s.length() != 0x20) {
            throw new IllegalArgumentException(("Expected a 32-char hexadecimal string, but was \"" + d.access$truncateForErrorMessage(s, 0x40) + "\" of length " + s.length()).toString());
        }
        return c.uuidParseHex(s);
    }

    public final Uuid parseHexDash(String s) {
        A.checkNotNullParameter(s, "hexDashString");
        if(s.length() != 36) {
            throw new IllegalArgumentException(("Expected a 36-char string in the standard hex-and-dash UUID format, but was \"" + d.access$truncateForErrorMessage(s, 0x40) + "\" of length " + s.length()).toString());
        }
        return c.uuidParseHexDash(s);
    }

    public final Uuid random() {
        return c.secureRandomUuid();
    }
}

