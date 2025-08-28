package androidx.compose.animation;

import B.e;
import U7.l;
import androidx.compose.animation.core.H;
import androidx.compose.ui.g;
import g0.A;
import g0.B;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;

public final class ChangeSize {
    public static final int $stable;
    public final g a;
    public final l b;
    public final H c;
    public final boolean d;

    public ChangeSize(g g0, l l0, H h0, boolean z) {
        super();
        this.a = g0;
        this.b = l0;
        this.c = h0;
        this.d = z;
    }

    public ChangeSize(g g0, l l0, H h0, boolean z, int v, s s0) {
        if((v & 2) != 0) {
            l0 = androidx.compose.animation.ChangeSize.1.INSTANCE;
        }
        if((v & 8) != 0) {
            z = true;
        }
        this(g0, l0, h0, z);

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001A\u00020\u00002\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lg0/A;", "it", "invoke-mzRDjE0", "(J)J", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.animation.ChangeSize.1 extends Lambda implements l {
            public static final androidx.compose.animation.ChangeSize.1 INSTANCE;

            static {
                androidx.compose.animation.ChangeSize.1.INSTANCE = new androidx.compose.animation.ChangeSize.1();
            }

            public androidx.compose.animation.ChangeSize.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return A.box-impl(this.invoke-mzRDjE0(((A)object0).unbox-impl()));
            }

            public final long invoke-mzRDjE0(long v) {
                return B.IntSize(0, 0);
            }
        }

    }

    public final g component1() {
        return this.a;
    }

    public final l component2() {
        return this.b;
    }

    public final H component3() {
        return this.c;
    }

    public final boolean component4() {
        return this.d;
    }

    public final ChangeSize copy(g g0, l l0, H h0, boolean z) {
        return new ChangeSize(g0, l0, h0, z);
    }

    public static ChangeSize copy$default(ChangeSize changeSize0, g g0, l l0, H h0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            g0 = changeSize0.a;
        }
        if((v & 2) != 0) {
            l0 = changeSize0.b;
        }
        if((v & 4) != 0) {
            h0 = changeSize0.c;
        }
        if((v & 8) != 0) {
            z = changeSize0.d;
        }
        return changeSize0.copy(g0, l0, h0, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof ChangeSize)) {
            return false;
        }
        if(!kotlin.jvm.internal.A.areEqual(this.a, ((ChangeSize)object0).a)) {
            return false;
        }
        if(!kotlin.jvm.internal.A.areEqual(this.b, ((ChangeSize)object0).b)) {
            return false;
        }
        return kotlin.jvm.internal.A.areEqual(this.c, ((ChangeSize)object0).c) ? this.d == ((ChangeSize)object0).d : false;
    }

    public final g getAlignment() {
        return this.a;
    }

    public final H getAnimationSpec() {
        return this.c;
    }

    public final boolean getClip() {
        return this.d;
    }

    public final l getSize() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.d) + (this.c.hashCode() + e.b(this.a.hashCode() * 0x1F, 0x1F, this.b)) * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("ChangeSize(alignment=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", size=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", animationSpec=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", clip=");
        return e.s(stringBuilder0, this.d, ')');
    }
}

