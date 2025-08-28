package net.daum.android.cafe.image;

import kotlin.jvm.internal.s;

public final class k extends l {
    public static final int $stable = 8;
    public final String g;

    public k(int v, int v1, String s) {
        super(v, v1, Character.valueOf('S'), null);
        this.g = s;
    }

    public k(int v, int v1, String s, int v2, s s1) {
        if((v2 & 4) != 0) {
            s = null;
        }
        this(v, v1, s);
    }

    public final String getScode() {
        return this.g;
    }
}

