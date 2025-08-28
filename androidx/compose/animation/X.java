package androidx.compose.animation;

import kotlin.collections.G0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public abstract class x {
    public static final int $stable;
    public static final w Companion;
    public static final y a;

    static {
        x.Companion = new w(null);
        x.a = new y(new n0(null, null, null, null, false, null, 0x3F, null));
    }

    public x(s s0) {
        super();
    }

    public static final x access$getNone$cp() {
        return x.a;
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof x && A.areEqual(((x)object0).getData$animation_release(), this.getData$animation_release());
    }

    public abstract n0 getData$animation_release();

    @Override
    public int hashCode() {
        return this.getData$animation_release().hashCode();
    }

    public final x plus(x x0) {
        C c0 = x0.getData$animation_release().getFade();
        if(c0 == null) {
            c0 = this.getData$animation_release().getFade();
        }
        i0 i00 = x0.getData$animation_release().getSlide();
        if(i00 == null) {
            i00 = this.getData$animation_release().getSlide();
        }
        ChangeSize changeSize0 = x0.getData$animation_release().getChangeSize();
        if(changeSize0 == null) {
            changeSize0 = this.getData$animation_release().getChangeSize();
        }
        N n0 = x0.getData$animation_release().getScale();
        if(n0 == null) {
            n0 = this.getData$animation_release().getScale();
        }
        return new y(new n0(c0, i00, changeSize0, n0, false, G0.plus(this.getData$animation_release().getEffectsMap(), x0.getData$animation_release().getEffectsMap()), 16, null));
    }

    @Override
    public String toString() {
        if(A.areEqual(this, x.a)) {
            return "EnterTransition.None";
        }
        n0 n00 = this.getData$animation_release();
        StringBuilder stringBuilder0 = new StringBuilder("EnterTransition: \nFade - ");
        C c0 = n00.getFade();
        String s = null;
        stringBuilder0.append((c0 == null ? null : c0.toString()));
        stringBuilder0.append(",\nSlide - ");
        i0 i00 = n00.getSlide();
        stringBuilder0.append((i00 == null ? null : i00.toString()));
        stringBuilder0.append(",\nShrink - ");
        ChangeSize changeSize0 = n00.getChangeSize();
        stringBuilder0.append((changeSize0 == null ? null : changeSize0.toString()));
        stringBuilder0.append(",\nScale - ");
        N n0 = n00.getScale();
        if(n0 != null) {
            s = n0.toString();
        }
        stringBuilder0.append(s);
        return stringBuilder0.toString();
    }
}

