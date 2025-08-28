package kotlin.time;

import kotlin.jvm.internal.A;

public final class q implements s {
    public final String a;
    public final CharSequence b;

    public q(String s, CharSequence charSequence0) {
        A.checkNotNullParameter(s, "error");
        A.checkNotNullParameter(charSequence0, "input");
        super();
        this.a = s;
        this.b = charSequence0;
    }

    public final String getError() {
        return this.a;
    }

    public final CharSequence getInput() {
        return this.b;
    }

    @Override  // kotlin.time.s
    public Instant toInstant() {
        throw new InstantFormatException(this.a + " when parsing an Instant from \"" + p.access$truncateForErrorMessage(this.b, 0x40) + '\"');
    }

    @Override  // kotlin.time.s
    public Instant toInstantOrNull() {
        return null;
    }
}

