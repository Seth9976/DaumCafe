package kotlin.time;

import kotlin.NotImplementedError;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class n {
    public n(s s0) {
        super();
    }

    public final Instant fromEpochMilliseconds(long v) {
        long v1 = v / 1000L;
        v1 = (v ^ 1000L) >= 0L || v1 * 1000L == v ? v / 1000L : v1 - 1L;
        if(v1 < 0xFF8FE31014641400L) {
            return this.getMIN$kotlin_stdlib();
        }
        return v1 <= 0x701CD2FA9578FFL ? this.fromEpochSeconds(v1, ((int)((v % 1000L + (1000L & ((v % 1000L ^ 1000L) & (-(v % 1000L) | v % 1000L)) >> 0x3F)) * 1000000L))) : this.getMAX$kotlin_stdlib();
    }

    public final Instant fromEpochSeconds(long v, int v1) {
        return this.fromEpochSeconds(v, ((long)v1));
    }

    public final Instant fromEpochSeconds(long v, long v1) {
        long v2 = v1 / 1000000000L;
        v2 = (v1 ^ 1000000000L) >= 0L || v2 * 1000000000L == v1 ? v1 / 1000000000L : v2 - 1L;
        long v3 = v + v2;
        if((v ^ v3) < 0L && (v2 ^ v) >= 0L) {
            return v <= 0L ? Instant.Companion.getMIN$kotlin_stdlib() : Instant.Companion.getMAX$kotlin_stdlib();
        }
        if(v3 < 0xFF8FE31014641400L) {
            return this.getMIN$kotlin_stdlib();
        }
        return v3 <= 0x701CD2FA9578FFL ? new Instant(v3, ((int)(v1 % 1000000000L + (((v1 % 1000000000L ^ 1000000000L) & (-(v1 % 1000000000L) | v1 % 1000000000L)) >> 0x3F & 1000000000L)))) : this.getMAX$kotlin_stdlib();
    }

    public static Instant fromEpochSeconds$default(n n0, long v, long v1, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v1 = 0L;
        }
        return n0.fromEpochSeconds(v, v1);
    }

    public final Instant getDISTANT_FUTURE() {
        return this.fromEpochSeconds(3093527980800L, 0);
    }

    public final Instant getDISTANT_PAST() {
        return this.fromEpochSeconds(0xFFFFFD12C8741CFFL, 0x3B9AC9FF);
    }

    public final Instant getMAX$kotlin_stdlib() {
        return Instant.MAX;
    }

    public final Instant getMIN$kotlin_stdlib() {
        return Instant.MIN;
    }

    @f
    public final Instant now() {
        throw new NotImplementedError(null, 1, null);
    }

    public final Instant parse(CharSequence charSequence0) {
        A.checkNotNullParameter(charSequence0, "input");
        return p.access$parseIso(charSequence0).toInstant();
    }

    public final Instant parseOrNull(CharSequence charSequence0) {
        A.checkNotNullParameter(charSequence0, "input");
        return p.access$parseIso(charSequence0).toInstantOrNull();
    }
}

