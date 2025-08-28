package androidx.compose.foundation.layout;

import U7.l;
import androidx.compose.animation.j0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.w;
import g0.j;
import kotlin.L;

public abstract class OffsetKt {
    public static final w absoluteOffset(w w0, l l0) {
        return w0.then(new OffsetPxElement(l0, false, new l(l0) {
            final l $offset;

            {
                this.$offset = l0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("absoluteOffset");
                n00.getProperties().set("offset", this.$offset);
            }
        }));
    }

    public static final w absoluteOffset-VpY3zN4(w w0, float f, float f1) {
        return w0.then(new OffsetElement(f, f1, false, new l(f, f1) {
            final float $x;
            final float $y;

            {
                this.$x = f;
                this.$y = f1;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("absoluteOffset");
                j0.j(this.$x, n00.getProperties(), "x", n00).set("y", j.box-impl(this.$y));
            }
        }, null));
    }

    public static w absoluteOffset-VpY3zN4$default(w w0, float f, float f1, int v, Object object0) {
        if((v & 1) != 0) {
            f = 0.0f;
        }
        if((v & 2) != 0) {
            f1 = 0.0f;
        }
        return OffsetKt.absoluteOffset-VpY3zN4(w0, f, f1);
    }

    public static final w offset(w w0, l l0) {
        return w0.then(new OffsetPxElement(l0, true, new l(l0) {
            final l $offset;

            {
                this.$offset = l0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("offset");
                n00.getProperties().set("offset", this.$offset);
            }
        }));
    }

    public static final w offset-VpY3zN4(w w0, float f, float f1) {
        return w0.then(new OffsetElement(f, f1, true, new l(f, f1) {
            final float $x;
            final float $y;

            {
                this.$x = f;
                this.$y = f1;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("offset");
                j0.j(this.$x, n00.getProperties(), "x", n00).set("y", j.box-impl(this.$y));
            }
        }, null));
    }

    public static w offset-VpY3zN4$default(w w0, float f, float f1, int v, Object object0) {
        if((v & 1) != 0) {
            f = 0.0f;
        }
        if((v & 2) != 0) {
            f1 = 0.0f;
        }
        return OffsetKt.offset-VpY3zN4(w0, f, f1);
    }
}

