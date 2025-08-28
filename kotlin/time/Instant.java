package kotlin.time;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000B\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \'2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00060\u0002j\u0002`\u0003:\u0001\'B\u0019\b\u0000\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u000E\u001A\u00020\u0005J\u0018\u0010\u000F\u001A\u00020\u00002\u0006\u0010\u0010\u001A\u00020\u0011H\u0086\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0014\u001A\u00020\u00002\u0006\u0010\u0010\u001A\u00020\u0011H\u0086\u0002¢\u0006\u0004\b\u0015\u0010\u0013J\u0018\u0010\u0014\u001A\u00020\u00112\u0006\u0010\u0016\u001A\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u0019\u001A\u00020\u00072\u0006\u0010\u0016\u001A\u00020\u0000H\u0096\u0002J\u0013\u0010\u001A\u001A\u00020\u001B2\b\u0010\u0016\u001A\u0004\u0018\u00010\u001CH\u0096\u0002J\b\u0010\u001D\u001A\u00020\u0007H\u0016J\b\u0010\u001E\u001A\u00020\u001FH\u0016J\b\u0010 \u001A\u00020\u001CH\u0002J\u0019\u0010!\u001A\u00020\"2\n\u0010#\u001A\u00060$j\u0002`%H\u0002¢\u0006\u0002\u0010&R\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\r¨\u0006("}, d2 = {"Lkotlin/time/Instant;", "", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "epochSeconds", "", "nanosecondsOfSecond", "", "<init>", "(JI)V", "getEpochSeconds", "()J", "getNanosecondsOfSecond", "()I", "toEpochMilliseconds", "plus", "duration", "Lkotlin/time/Duration;", "plus-LRDsOJo", "(J)Lkotlin/time/Instant;", "minus", "minus-LRDsOJo", "other", "minus-UwyO8pc", "(Lkotlin/time/Instant;)J", "compareTo", "equals", "", "", "hashCode", "toString", "", "writeReplace", "readObject", "", "input", "Ljava/io/ObjectInputStream;", "Lkotlin/internal/ReadObjectParameterType;", "(Ljava/io/ObjectInputStream;)V", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class Instant implements Serializable, Comparable {
    public static final n Companion;
    private static final Instant MAX;
    private static final Instant MIN;
    private final long epochSeconds;
    private final int nanosecondsOfSecond;

    static {
        Instant.Companion = new n(null);
        Instant.MIN = new Instant(0xFF8FE31014641400L, 0);
        Instant.MAX = new Instant(0x701CD2FA9578FFL, 0x3B9AC9FF);
    }

    public Instant(long v, int v1) {
        super();
        this.epochSeconds = v;
        this.nanosecondsOfSecond = v1;
        if(0xFF8FE31014641400L > v || v >= 0x701CD2FA957900L) {
            throw new IllegalArgumentException("Instant exceeds minimum or maximum instant");
        }
    }

    @Override
    public int compareTo(Object object0) {
        return this.compareTo(((Instant)object0));
    }

    public int compareTo(Instant instant0) {
        A.checkNotNullParameter(instant0, "other");
        int v = A.compare(this.epochSeconds, instant0.epochSeconds);
        return v == 0 ? A.compare(this.nanosecondsOfSecond, instant0.nanosecondsOfSecond) : v;
    }

    @Override
    public boolean equals(Object object0) {
        return this == object0 || object0 instanceof Instant && this.epochSeconds == ((Instant)object0).epochSeconds && this.nanosecondsOfSecond == ((Instant)object0).nanosecondsOfSecond;
    }

    public final long getEpochSeconds() {
        return this.epochSeconds;
    }

    public final int getNanosecondsOfSecond() {
        return this.nanosecondsOfSecond;
    }

    @Override
    public int hashCode() {
        return this.nanosecondsOfSecond * 51 + Long.hashCode(this.epochSeconds);
    }

    public final Instant minus-LRDsOJo(long v) {
        return this.plus-LRDsOJo(g.unaryMinus-UwyO8pc(v));
    }

    public final long minus-UwyO8pc(Instant instant0) {
        A.checkNotNullParameter(instant0, "other");
        return g.plus-LRDsOJo(i.toDuration(this.epochSeconds - instant0.epochSeconds, DurationUnit.SECONDS), i.toDuration(this.nanosecondsOfSecond - instant0.nanosecondsOfSecond, DurationUnit.NANOSECONDS));
    }

    public final Instant plus-LRDsOJo(long v) {
        long v1 = g.getInWholeSeconds-impl(v);
        int v2 = g.getNanosecondsComponent-impl(v);
        if(v1 == 0L && v2 == 0) {
            return this;
        }
        long v3 = this.epochSeconds + v1;
        if((this.epochSeconds ^ v3) < 0L && (v1 ^ this.epochSeconds) >= 0L) {
            return g.isPositive-impl(v) ? Instant.MAX : Instant.MIN;
        }
        return Instant.Companion.fromEpochSeconds(v3, this.nanosecondsOfSecond + v2);
    }

    private final void readObject(ObjectInputStream objectInputStream0) {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    public final long toEpochMilliseconds() {
        long v = this.epochSeconds;
        long v1 = 1000L;
        if(Long.compare(v, 0L) >= 0) {
            if(Long.compare(v, 1L) != 0) {
                if(v == 0L) {
                    v1 = 0L;
                }
                else {
                    if(v * 1000L / 1000L == v) {
                        v1 = v * 1000L;
                        goto label_10;
                    }
                    return 0x7FFFFFFFFFFFFFFFL;
                }
            }
        label_10:
            long v2 = (long)(this.nanosecondsOfSecond / 1000000);
            long v3 = v1 + v2;
            return (v1 ^ v3) >= 0L || (v2 ^ v1) < 0L ? v3 : 0x7FFFFFFFFFFFFFFFL;
        }
        if(v + 1L != 1L) {
            if(v + 1L == 0L) {
                v1 = 0L;
            }
            else {
                long v4 = (v + 1L) * 1000L;
                if(v4 / 1000L == v + 1L) {
                    v1 = v4;
                    goto label_21;
                }
                return 0x8000000000000000L;
            }
        }
    label_21:
        long v5 = (long)(this.nanosecondsOfSecond / 1000000 - 1000);
        long v6 = v1 + v5;
        return (v1 ^ v6) >= 0L || (v5 ^ v1) < 0L ? v6 : 0x8000000000000000L;
    }

    @Override
    public String toString() {
        return p.access$formatIso(this);
    }

    private final Object writeReplace() {
        return o.serializedInstant(this);
    }
}

