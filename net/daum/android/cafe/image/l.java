package net.daum.android.cafe.image;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public abstract class l {
    public static final int $stable = 0;
    public static final f Companion = null;
    public static final String THUMBNAIL_SCODE_FACE_PROFILE_BIG = "default_face_profile_big";
    public final int a;
    public final int b;
    public final Character c;
    public boolean d;
    public Integer e;
    public int f;

    static {
        l.Companion = new f(null);
        l.$stable = 8;
    }

    public l(int v, int v1, Character character0, int v2, s s0) {
        if((v2 & 1) != 0) {
            v = 0;
        }
        if((v2 & 2) != 0) {
            v1 = 0;
        }
        if((v2 & 4) != 0) {
            character0 = null;
        }
        this(v, v1, character0, null);
    }

    public l(int v, int v1, Character character0, s s0) {
        super();
        this.a = v;
        this.b = v1;
        this.c = character0;
        this.f = 100;
    }

    public final l density(int v) {
        this.e = v;
        return this;
    }

    // 去混淆评级： 低(20)
    public final boolean isOriginalOrImage() {
        return A.areEqual(this, i.INSTANCE) || A.areEqual(this, h.INSTANCE);
    }

    public final l quality(int v) {
        this.f = v;
        return this;
    }

    public final l stillImage() {
        this.d = true;
        return this;
    }

    @Override
    public String toString() {
        String s = this.c + this.a + "x" + this.b;
        Integer integer0 = this.e;
        if(integer0 != null) {
            s = s + "@" + integer0 + "x";
        }
        if(this.d) {
            s = s + "a";
        }
        return this.f >= 100 ? s : s + ".q" + this.f;
    }
}

