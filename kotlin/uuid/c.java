package kotlin.uuid;

import java.nio.BufferOverflowException;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.UUID;
import kotlin.jvm.internal.A;

public class c {
    public c() {
        super();
    }

    public static final void formatBytesInto(long v, byte[] arr_b, int v1, int v2, int v3) {
        A.checkNotNullParameter(arr_b, "dst");
        d.formatBytesIntoCommonImpl(v, arr_b, v1, v2, v3);
    }

    public static final long getLongAt(byte[] arr_b, int v) {
        A.checkNotNullParameter(arr_b, "<this>");
        return d.getLongAtCommonImpl(arr_b, v);
    }

    public static final Uuid getUuid(ByteBuffer byteBuffer0) {
        A.checkNotNullParameter(byteBuffer0, "<this>");
        if(byteBuffer0.position() + 15 >= byteBuffer0.limit()) {
            throw new BufferUnderflowException();
        }
        long v = byteBuffer0.getLong();
        long v1 = byteBuffer0.getLong();
        if(A.areEqual(byteBuffer0.order(), ByteOrder.LITTLE_ENDIAN)) {
            v = Long.reverseBytes(v);
            v1 = Long.reverseBytes(v1);
        }
        return Uuid.Companion.fromLongs(v, v1);
    }

    public static final Uuid getUuid(ByteBuffer byteBuffer0, int v) {
        A.checkNotNullParameter(byteBuffer0, "<this>");
        if(v < 0) {
            throw new IndexOutOfBoundsException("Negative index: " + v);
        }
        if(v + 15 < byteBuffer0.limit()) {
            long v1 = byteBuffer0.getLong(v);
            long v2 = byteBuffer0.getLong(v + 8);
            if(A.areEqual(byteBuffer0.order(), ByteOrder.LITTLE_ENDIAN)) {
                v1 = Long.reverseBytes(v1);
                v2 = Long.reverseBytes(v2);
            }
            return Uuid.Companion.fromLongs(v1, v2);
        }
        StringBuilder stringBuilder0 = net.daum.android.cafe.widget.errorlayout.d.f(v, "Not enough bytes to read a uuid at index: ", ", with limit: ");
        stringBuilder0.append(byteBuffer0.limit());
        stringBuilder0.append(' ');
        throw new IndexOutOfBoundsException(stringBuilder0.toString());
    }

    public static final ByteBuffer putUuid(ByteBuffer byteBuffer0, int v, Uuid uuid0) {
        ByteBuffer byteBuffer1;
        A.checkNotNullParameter(byteBuffer0, "<this>");
        A.checkNotNullParameter(uuid0, "uuid");
        long v1 = uuid0.getMostSignificantBits();
        long v2 = uuid0.getLeastSignificantBits();
        if(v < 0) {
            throw new IndexOutOfBoundsException("Negative index: " + v);
        }
        if(v + 15 < byteBuffer0.limit()) {
            if(A.areEqual(byteBuffer0.order(), ByteOrder.BIG_ENDIAN)) {
                byteBuffer0.putLong(v, v1);
                byteBuffer1 = byteBuffer0.putLong(v + 8, v2);
            }
            else {
                byteBuffer0.putLong(v, Long.reverseBytes(v1));
                byteBuffer1 = byteBuffer0.putLong(v + 8, Long.reverseBytes(v2));
            }
            A.checkNotNullExpressionValue(byteBuffer1, "toLongs(...)");
            return byteBuffer1;
        }
        StringBuilder stringBuilder0 = net.daum.android.cafe.widget.errorlayout.d.f(v, "Not enough capacity to write a uuid at index: ", ", with limit: ");
        stringBuilder0.append(byteBuffer0.limit());
        stringBuilder0.append(' ');
        throw new IndexOutOfBoundsException(stringBuilder0.toString());
    }

    public static final ByteBuffer putUuid(ByteBuffer byteBuffer0, Uuid uuid0) {
        ByteBuffer byteBuffer1;
        A.checkNotNullParameter(byteBuffer0, "<this>");
        A.checkNotNullParameter(uuid0, "uuid");
        long v = uuid0.getMostSignificantBits();
        long v1 = uuid0.getLeastSignificantBits();
        if(byteBuffer0.position() + 15 >= byteBuffer0.limit()) {
            throw new BufferOverflowException();
        }
        if(A.areEqual(byteBuffer0.order(), ByteOrder.BIG_ENDIAN)) {
            byteBuffer0.putLong(v);
            byteBuffer1 = byteBuffer0.putLong(v1);
        }
        else {
            byteBuffer0.putLong(Long.reverseBytes(v));
            byteBuffer1 = byteBuffer0.putLong(Long.reverseBytes(v1));
        }
        A.checkNotNullExpressionValue(byteBuffer1, "toLongs(...)");
        return byteBuffer1;
    }

    public static final long reverseBytes(long v) {
        return Long.reverseBytes(v);
    }

    public static final Uuid secureRandomUuid() {
        byte[] arr_b = new byte[16];
        a.INSTANCE.getInstance().nextBytes(arr_b);
        return d.uuidFromRandomBytes(arr_b);
    }

    public static final Object serializedUuid(Uuid uuid0) {
        A.checkNotNullParameter(uuid0, "uuid");
        return new UuidSerialized(uuid0.getMostSignificantBits(), uuid0.getLeastSignificantBits());
    }

    public static final void setLongAt(byte[] arr_b, int v, long v1) {
        A.checkNotNullParameter(arr_b, "<this>");
        d.setLongAtCommonImpl(arr_b, v, v1);
    }

    public static final UUID toJavaUuid(Uuid uuid0) {
        A.checkNotNullParameter(uuid0, "<this>");
        return new UUID(uuid0.getMostSignificantBits(), uuid0.getLeastSignificantBits());
    }

    public static final Uuid toKotlinUuid(UUID uUID0) {
        A.checkNotNullParameter(uUID0, "<this>");
        long v = uUID0.getMostSignificantBits();
        long v1 = uUID0.getLeastSignificantBits();
        return Uuid.Companion.fromLongs(v, v1);
    }

    public static final Uuid uuidParseHex(String s) {
        A.checkNotNullParameter(s, "hexString");
        return d.uuidParseHexCommonImpl(s);
    }

    public static final Uuid uuidParseHexDash(String s) {
        A.checkNotNullParameter(s, "hexDashString");
        return d.uuidParseHexDashCommonImpl(s);
    }
}

