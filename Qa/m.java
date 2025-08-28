package qa;

import kotlin.jvm.internal.s;

public abstract class m {
    public static final int $stable;
    public final String a;

    public m(String s, int v, s s1) {
        if((v & 1) != 0) {
            s = String.valueOf(System.nanoTime());
        }
        this(s, null);
    }

    public m(String s, s s1) {
        super();
        this.a = s;
    }

    public String getId() {
        return this.a;
    }
}

