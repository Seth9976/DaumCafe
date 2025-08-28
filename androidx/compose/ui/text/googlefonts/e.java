package androidx.compose.ui.text.googlefonts;

import kotlin.jvm.internal.s;

public final class e {
    public static final int $stable;
    public final String a;
    public final boolean b;

    public e(String s, boolean z) {
        super();
        this.a = s;
        this.b = z;
        if(s.length() <= 0) {
            throw new IllegalArgumentException("name cannot be empty");
        }
    }

    public e(String s, boolean z, int v, s s1) {
        if((v & 2) != 0) {
            z = true;
        }
        this(s, z);
    }

    public final boolean getBestEffort() {
        return this.b;
    }

    public final String getName() {
        return this.a;
    }
}

