package androidx.compose.ui.graphics.vector;

import androidx.compose.animation.j0;
import androidx.compose.ui.graphics.K;
import androidx.compose.ui.graphics.b0;
import g0.j;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class f {
    public static final int $stable;
    public static final e Companion;
    public final String a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final J f;
    public final long g;
    public final int h;
    public final boolean i;
    public final int j;
    public static int k;

    static {
        f.Companion = new e(null);
    }

    public f(String s, float f, float f1, float f2, float f3, J j0, long v, int v1, boolean z, int v2, int v3, s s1) {
        this(s, f, f1, f2, f3, j0, v, v1, z, ((v3 & 0x200) == 0 ? v2 : f.Companion.generateImageVectorId$ui_release()), null);
    }

    public f(String s, float f, float f1, float f2, float f3, J j0, long v, int v1, boolean z, int v2, s s1) {
        super();
        this.a = s;
        this.b = f;
        this.c = f1;
        this.d = f2;
        this.e = f3;
        this.f = j0;
        this.g = v;
        this.h = v1;
        this.i = z;
        this.j = v2;
    }

    public static final int access$getImageVectorCount$cp() {
        return f.k;
    }

    public static final void access$setImageVectorCount$cp(int v) {
        f.k = v;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof f)) {
            return false;
        }
        if(!A.areEqual(this.a, ((f)object0).a)) {
            return false;
        }
        if(!j.equals-impl0(this.b, ((f)object0).b)) {
            return false;
        }
        if(!j.equals-impl0(this.c, ((f)object0).c)) {
            return false;
        }
        if(this.d != ((f)object0).d || this.e != ((f)object0).e || !A.areEqual(this.f, ((f)object0).f)) {
            return false;
        }
        if(!b0.equals-impl0(this.g, ((f)object0).g)) {
            return false;
        }
        return K.equals-impl0(this.h, ((f)object0).h) ? this.i == ((f)object0).i : false;
    }

    public final boolean getAutoMirror() {
        return this.i;
    }

    public final float getDefaultHeight-D9Ej5fM() {
        return this.c;
    }

    public final float getDefaultWidth-D9Ej5fM() {
        return this.b;
    }

    public final int getGenId$ui_release() {
        return this.j;
    }

    public final String getName() {
        return this.a;
    }

    public final J getRoot() {
        return this.f;
    }

    public final int getTintBlendMode-0nO6VwU() {
        return this.h;
    }

    public final long getTintColor-0d7_KjU() {
        return this.g;
    }

    public final float getViewportHeight() {
        return this.e;
    }

    public final float getViewportWidth() {
        return this.d;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.i) + (K.hashCode-impl(this.h) + j0.d((this.f.hashCode() + B.e.a(this.e, B.e.a(this.d, j0.b(this.c, j0.b(this.b, this.a.hashCode() * 0x1F, 0x1F), 0x1F), 0x1F), 0x1F)) * 0x1F, 0x1F, this.g)) * 0x1F;
    }
}

