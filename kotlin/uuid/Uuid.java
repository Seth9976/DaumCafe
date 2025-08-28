package kotlin.uuid;

import U7.p;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.D;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.N;
import kotlin.x;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00000\u00012\u00060\u0002j\u0002`\u0003:\u00010B\u0019\b\u0002\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u00A2\u0006\u0004\b\u0007\u0010\bJ\\\u0010\u000F\u001A\u0002H\u0010\"\u0004\b\u0000\u0010\u001026\u0010\u0011\u001A2\u0012\u0013\u0012\u00110\u0005\u00A2\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0004\u0012\u0013\u0012\u00110\u0005\u00A2\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u0002H\u00100\u0012H\u0087\b\u00F8\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001\u00A2\u0006\u0002\u0010\u0015J\\\u0010\u0016\u001A\u0002H\u0010\"\u0004\b\u0000\u0010\u001026\u0010\u0011\u001A2\u0012\u0013\u0012\u00110\u0017\u00A2\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0004\u0012\u0013\u0012\u00110\u0017\u00A2\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u0002H\u00100\u0012H\u0087\b\u00F8\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001\u00A2\u0006\u0002\u0010\u0015J\b\u0010\u0018\u001A\u00020\u0019H\u0016J\b\u0010\u001A\u001A\u00020\u0019H\u0007J\u0006\u0010\u001B\u001A\u00020\u0019J\u0006\u0010\u001C\u001A\u00020\u001DJ\u000F\u0010\u001E\u001A\u00020\u001FH\u0007\u00A2\u0006\u0004\b \u0010!J\u0013\u0010\"\u001A\u00020#2\b\u0010$\u001A\u0004\u0018\u00010%H\u0096\u0002J\u0011\u0010&\u001A\u00020\'2\u0006\u0010$\u001A\u00020\u0000H\u0097\u0002J\b\u0010(\u001A\u00020\'H\u0016J\b\u0010)\u001A\u00020%H\u0002J\u0019\u0010*\u001A\u00020+2\n\u0010,\u001A\u00060-j\u0002`.H\u0002\u00A2\u0006\u0002\u0010/R\u001C\u0010\u0004\u001A\u00020\u00058\u0000X\u0081\u0004\u00A2\u0006\u000E\n\u0000\u0012\u0004\b\t\u0010\n\u001A\u0004\b\u000B\u0010\fR\u001C\u0010\u0006\u001A\u00020\u00058\u0000X\u0081\u0004\u00A2\u0006\u000E\n\u0000\u0012\u0004\b\r\u0010\n\u001A\u0004\b\u000E\u0010\f\u0082\u0002\u0007\n\u0005\b\u009920\u0001\u00A8\u00061"}, d2 = {"Lkotlin/uuid/Uuid;", "", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "mostSignificantBits", "", "leastSignificantBits", "<init>", "(JJ)V", "getMostSignificantBits$annotations", "()V", "getMostSignificantBits", "()J", "getLeastSignificantBits$annotations", "getLeastSignificantBits", "toLongs", "T", "action", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "(Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "toULongs", "Lkotlin/ULong;", "toString", "", "toHexDashString", "toHexString", "toByteArray", "", "toUByteArray", "Lkotlin/UByteArray;", "toUByteArray-TcUX1vc", "()[B", "equals", "", "other", "", "compareTo", "", "hashCode", "writeReplace", "readObject", "", "input", "Ljava/io/ObjectInputStream;", "Lkotlin/internal/ReadObjectParameterType;", "(Ljava/io/ObjectInputStream;)V", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class Uuid implements Serializable, Comparable {
    public static final b Companion = null;
    private static final Uuid NIL = null;
    public static final int SIZE_BITS = 0x80;
    public static final int SIZE_BYTES = 16;
    private final long leastSignificantBits;
    private final long mostSignificantBits;

    static {
        Uuid.Companion = new b(null);
        Uuid.NIL = new Uuid(0L, 0L);
    }

    private Uuid(long v, long v1) {
        super();
        this.mostSignificantBits = v;
        this.leastSignificantBits = v1;
    }

    public Uuid(long v, long v1, s s0) {
        this(v, v1);
    }

    @Override
    public int compareTo(Object object0) {
        return this.compareTo(((Uuid)object0));
    }

    public int compareTo(Uuid uuid0) {
        A.checkNotNullParameter(uuid0, "other");
        return this.mostSignificantBits == uuid0.mostSignificantBits ? Long.compareUnsigned(this.leastSignificantBits, uuid0.leastSignificantBits) : Long.compareUnsigned(this.mostSignificantBits, uuid0.mostSignificantBits);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof Uuid ? this.mostSignificantBits == ((Uuid)object0).mostSignificantBits && this.leastSignificantBits == ((Uuid)object0).leastSignificantBits : false;
    }

    public final long getLeastSignificantBits() {
        return this.leastSignificantBits;
    }

    public static void getLeastSignificantBits$annotations() {
    }

    public final long getMostSignificantBits() {
        return this.mostSignificantBits;
    }

    public static void getMostSignificantBits$annotations() {
    }

    @Override
    public int hashCode() {
        return Long.hashCode(this.mostSignificantBits ^ this.leastSignificantBits);
    }

    private final void readObject(ObjectInputStream objectInputStream0) {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    public final byte[] toByteArray() {
        byte[] arr_b = new byte[16];
        c.setLongAt(arr_b, 0, this.mostSignificantBits);
        c.setLongAt(arr_b, 8, this.leastSignificantBits);
        return arr_b;
    }

    public final String toHexDashString() {
        byte[] arr_b = new byte[36];
        c.formatBytesInto(this.mostSignificantBits, arr_b, 0, 0, 4);
        arr_b[8] = 45;
        c.formatBytesInto(this.mostSignificantBits, arr_b, 9, 4, 6);
        arr_b[13] = 45;
        c.formatBytesInto(this.mostSignificantBits, arr_b, 14, 6, 8);
        arr_b[18] = 45;
        c.formatBytesInto(this.leastSignificantBits, arr_b, 19, 0, 2);
        arr_b[23] = 45;
        c.formatBytesInto(this.leastSignificantBits, arr_b, 24, 2, 8);
        return N.decodeToString(arr_b);
    }

    public final String toHexString() {
        byte[] arr_b = new byte[0x20];
        c.formatBytesInto(this.mostSignificantBits, arr_b, 0, 0, 8);
        c.formatBytesInto(this.leastSignificantBits, arr_b, 16, 0, 8);
        return N.decodeToString(arr_b);
    }

    private final Object toLongs(p p0) {
        A.checkNotNullParameter(p0, "action");
        return p0.invoke(this.getMostSignificantBits(), this.getLeastSignificantBits());
    }

    @Override
    public String toString() {
        return this.toHexDashString();
    }

    public final byte[] toUByteArray-TcUX1vc() {
        return x.constructor-impl(this.toByteArray());
    }

    private final Object toULongs(p p0) {
        A.checkNotNullParameter(p0, "action");
        return p0.invoke(D.box-impl(this.getMostSignificantBits()), D.box-impl(this.getLeastSignificantBits()));
    }

    private final Object writeReplace() {
        return c.serializedUuid(this);
    }
}

