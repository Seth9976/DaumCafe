package net.daum.android.cafe.activity.write.article;

import kotlin.jvm.internal.A;

public final class e extends g {
    public static final int $stable;
    public final c a;

    public e(c c0) {
        A.checkNotNullParameter(c0, "action");
        super(null);
        this.a = c0;
    }

    public final c component1() {
        return this.a;
    }

    public final e copy(c c0) {
        A.checkNotNullParameter(c0, "action");
        return new e(c0);
    }

    public static e copy$default(e e0, c c0, int v, Object object0) {
        if((v & 1) != 0) {
            c0 = e0.a;
        }
        return e0.copy(c0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof e ? A.areEqual(this.a, ((e)object0).a) : false;
    }

    public final c getAction() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "Posting(action=" + this.a + ")";
    }
}

