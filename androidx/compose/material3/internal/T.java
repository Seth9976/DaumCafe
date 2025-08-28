package androidx.compose.material3.internal;

import kotlin.jvm.internal.A;
import kotlin.text.N;

public final class t {
    public static final int $stable;
    public final String a;
    public final char b;
    public final String c;

    public t(String s, char c) {
        super();
        this.a = s;
        this.b = c;
        this.c = N.replace$default(s, String.valueOf(c), "", false, 4, null);
    }

    public final String component1() {
        return this.a;
    }

    public final char component2() {
        return this.b;
    }

    public final t copy(String s, char c) {
        return new t(s, c);
    }

    public static t copy$default(t t0, String s, char c, int v, Object object0) {
        if((v & 1) != 0) {
            s = t0.a;
        }
        if((v & 2) != 0) {
            c = t0.b;
        }
        return t0.copy(s, c);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof t)) {
            return false;
        }
        return A.areEqual(this.a, ((t)object0).a) ? this.b == ((t)object0).b : false;
    }

    public final char getDelimiter() {
        return this.b;
    }

    public final String getPatternWithDelimiters() {
        return this.a;
    }

    public final String getPatternWithoutDelimiters() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return Character.hashCode(this.b) + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "DateInputFormat(patternWithDelimiters=" + this.a + ", delimiter=" + this.b + ')';
    }
}

