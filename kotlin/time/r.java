package kotlin.time;

public final class r implements s {
    public final long a;
    public final int b;

    public r(long v, int v1) {
        super();
        this.a = v;
        this.b = v1;
    }

    public final long getEpochSeconds() {
        return this.a;
    }

    public final int getNanosecondsOfSecond() {
        return this.b;
    }

    @Override  // kotlin.time.s
    public Instant toInstant() {
        n n0 = Instant.Companion;
        long v = this.a;
        if(v < n0.getMIN$kotlin_stdlib().getEpochSeconds() || v > n0.getMAX$kotlin_stdlib().getEpochSeconds()) {
            throw new InstantFormatException("The parsed date is outside the range representable by Instant (Unix epoch second " + v + ')');
        }
        return n0.fromEpochSeconds(v, this.b);
    }

    @Override  // kotlin.time.s
    public Instant toInstantOrNull() {
        return this.a < Instant.Companion.getMIN$kotlin_stdlib().getEpochSeconds() || this.a > Instant.Companion.getMAX$kotlin_stdlib().getEpochSeconds() ? null : Instant.Companion.fromEpochSeconds(this.a, this.b);
    }
}

