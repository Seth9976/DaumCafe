package androidx.compose.foundation.layout;

import U7.l;
import androidx.compose.animation.j0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.platform.w1;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.w;
import g0.j;
import kotlin.L;

public abstract class PaddingKt {
    public static final O0 PaddingValues-0680j_4(float f) {
        return new Q0(f, f, f, f, null);
    }

    public static final O0 PaddingValues-YgX7TsA(float f, float f1) {
        return new Q0(f, f1, f, f1, null);
    }

    public static O0 PaddingValues-YgX7TsA$default(float f, float f1, int v, Object object0) {
        if((v & 1) != 0) {
            f = 0.0f;
        }
        if((v & 2) != 0) {
            f1 = 0.0f;
        }
        return PaddingKt.PaddingValues-YgX7TsA(f, f1);
    }

    public static final O0 PaddingValues-a9UjIt4(float f, float f1, float f2, float f3) {
        return new Q0(f, f1, f2, f3, null);
    }

    public static O0 PaddingValues-a9UjIt4$default(float f, float f1, float f2, float f3, int v, Object object0) {
        if((v & 1) != 0) {
            f = 0.0f;
        }
        if((v & 2) != 0) {
            f1 = 0.0f;
        }
        if((v & 4) != 0) {
            f2 = 0.0f;
        }
        if((v & 8) != 0) {
            f3 = 0.0f;
        }
        return PaddingKt.PaddingValues-a9UjIt4(f, f1, f2, f3);
    }

    public static final w absolutePadding-qDBjuR0(w w0, float f, float f1, float f2, float f3) {
        return w0.then(new PaddingElement(f, f1, f2, f3, false, new l(f, f1, f2, f3) {
            final float $bottom;
            final float $left;
            final float $right;
            final float $top;

            {
                this.$left = f;
                this.$top = f1;
                this.$right = f2;
                this.$bottom = f3;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("absolutePadding");
                w1 w10 = j0.j(this.$left, n00.getProperties(), "left", n00);
                w1 w11 = j0.j(this.$top, w10, "top", n00);
                j0.j(this.$right, w11, "right", n00).set("bottom", j.box-impl(this.$bottom));
            }
        }, null));
    }

    public static w absolutePadding-qDBjuR0$default(w w0, float f, float f1, float f2, float f3, int v, Object object0) {
        if((v & 1) != 0) {
            f = 0.0f;
        }
        if((v & 2) != 0) {
            f1 = 0.0f;
        }
        if((v & 4) != 0) {
            f2 = 0.0f;
        }
        if((v & 8) != 0) {
            f3 = 0.0f;
        }
        return PaddingKt.absolutePadding-qDBjuR0(w0, f, f1, f2, f3);
    }

    public static final float calculateEndPadding(O0 o00, LayoutDirection layoutDirection0) {
        return layoutDirection0 == LayoutDirection.Ltr ? o00.calculateRightPadding-u2uoSUM(layoutDirection0) : o00.calculateLeftPadding-u2uoSUM(layoutDirection0);
    }

    public static final float calculateStartPadding(O0 o00, LayoutDirection layoutDirection0) {
        return layoutDirection0 == LayoutDirection.Ltr ? o00.calculateLeftPadding-u2uoSUM(layoutDirection0) : o00.calculateRightPadding-u2uoSUM(layoutDirection0);
    }

    public static final w padding(w w0, O0 o00) {
        return w0.then(new PaddingValuesElement(o00, new l(o00) {
            final O0 $paddingValues;

            {
                this.$paddingValues = o00;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("padding");
                n00.getProperties().set("paddingValues", this.$paddingValues);
            }
        }));
    }

    public static final w padding-3ABfNKs(w w0, float f) {
        return w0.then(new PaddingElement(f, f, f, f, true, new l(f) {
            final float $all;

            {
                this.$all = f;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("padding");
                n00.setValue(j.box-impl(this.$all));
            }
        }, null));
    }

    public static final w padding-VpY3zN4(w w0, float f, float f1) {
        return w0.then(new PaddingElement(f, f1, f, f1, true, new l(f, f1) {
            final float $horizontal;
            final float $vertical;

            {
                this.$horizontal = f;
                this.$vertical = f1;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("padding");
                j0.j(this.$horizontal, n00.getProperties(), "horizontal", n00).set("vertical", j.box-impl(this.$vertical));
            }
        }, null));
    }

    public static w padding-VpY3zN4$default(w w0, float f, float f1, int v, Object object0) {
        if((v & 1) != 0) {
            f = 0.0f;
        }
        if((v & 2) != 0) {
            f1 = 0.0f;
        }
        return PaddingKt.padding-VpY3zN4(w0, f, f1);
    }

    public static final w padding-qDBjuR0(w w0, float f, float f1, float f2, float f3) {
        return w0.then(new PaddingElement(f, f1, f2, f3, true, new l(f, f1, f2, f3) {
            final float $bottom;
            final float $end;
            final float $start;
            final float $top;

            {
                this.$start = f;
                this.$top = f1;
                this.$end = f2;
                this.$bottom = f3;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("padding");
                w1 w10 = j0.j(this.$start, n00.getProperties(), "start", n00);
                w1 w11 = j0.j(this.$top, w10, "top", n00);
                j0.j(this.$end, w11, "end", n00).set("bottom", j.box-impl(this.$bottom));
            }
        }, null));
    }

    public static w padding-qDBjuR0$default(w w0, float f, float f1, float f2, float f3, int v, Object object0) {
        if((v & 1) != 0) {
            f = 0.0f;
        }
        if((v & 2) != 0) {
            f1 = 0.0f;
        }
        if((v & 4) != 0) {
            f2 = 0.0f;
        }
        if((v & 8) != 0) {
            f3 = 0.0f;
        }
        return PaddingKt.padding-qDBjuR0(w0, f, f1, f2, f3);
    }
}

