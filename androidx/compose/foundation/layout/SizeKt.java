package androidx.compose.foundation.layout;

import U7.l;
import androidx.compose.animation.j0;
import androidx.compose.ui.d;
import androidx.compose.ui.e;
import androidx.compose.ui.f;
import androidx.compose.ui.g;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.platform.w1;
import androidx.compose.ui.w;
import g0.j;
import g0.q;
import kotlin.L;
import kotlin.jvm.internal.A;

public abstract class SizeKt {
    public static final FillElement a;
    public static final FillElement b;
    public static final FillElement c;
    public static final WrapContentElement d;
    public static final WrapContentElement e;
    public static final WrapContentElement f;
    public static final WrapContentElement g;
    public static final WrapContentElement h;
    public static final WrapContentElement i;

    static {
        SizeKt.a = FillElement.Companion.width(1.0f);
        SizeKt.b = FillElement.Companion.height(1.0f);
        SizeKt.c = FillElement.Companion.size(1.0f);
        e e0 = g.Companion.getCenterHorizontally();
        SizeKt.d = WrapContentElement.Companion.width(e0, false);
        SizeKt.e = WrapContentElement.Companion.width(g.Companion.getStart(), false);
        SizeKt.f = WrapContentElement.Companion.height(g.Companion.getCenterVertically(), false);
        SizeKt.g = WrapContentElement.Companion.height(g.Companion.getTop(), false);
        SizeKt.h = WrapContentElement.Companion.size(g.Companion.getCenter(), false);
        SizeKt.i = WrapContentElement.Companion.size(g.Companion.getTopStart(), false);
    }

    public static final w defaultMinSize-VpY3zN4(w w0, float f, float f1) {
        return w0.then(new UnspecifiedConstraintsElement(f, f1, null));
    }

    public static w defaultMinSize-VpY3zN4$default(w w0, float f, float f1, int v, Object object0) {
        if((v & 1) != 0) {
            f = j.Companion.getUnspecified-D9Ej5fM();
        }
        if((v & 2) != 0) {
            f1 = j.Companion.getUnspecified-D9Ej5fM();
        }
        return SizeKt.defaultMinSize-VpY3zN4(w0, f, f1);
    }

    public static final w fillMaxHeight(w w0, float f) {
        return f == 1.0f ? w0.then(SizeKt.b) : w0.then(FillElement.Companion.height(f));
    }

    public static w fillMaxHeight$default(w w0, float f, int v, Object object0) {
        if((v & 1) != 0) {
            f = 1.0f;
        }
        return SizeKt.fillMaxHeight(w0, f);
    }

    public static final w fillMaxSize(w w0, float f) {
        return f == 1.0f ? w0.then(SizeKt.c) : w0.then(FillElement.Companion.size(f));
    }

    public static w fillMaxSize$default(w w0, float f, int v, Object object0) {
        if((v & 1) != 0) {
            f = 1.0f;
        }
        return SizeKt.fillMaxSize(w0, f);
    }

    public static final w fillMaxWidth(w w0, float f) {
        return f == 1.0f ? w0.then(SizeKt.a) : w0.then(FillElement.Companion.width(f));
    }

    public static w fillMaxWidth$default(w w0, float f, int v, Object object0) {
        if((v & 1) != 0) {
            f = 1.0f;
        }
        return SizeKt.fillMaxWidth(w0, f);
    }

    // 去混淆评级： 低(20)
    public static final w height-3ABfNKs(w w0, float f) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? w0.then(new SizeElement(0.0f, f, 0.0f, f, true, new l(f) {
            final float $height$inlined;

            {
                this.$height$inlined = f;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("height");
                n00.setValue(j.box-impl(this.$height$inlined));
            }
        }, 5, null)) : w0.then(new SizeElement(0.0f, f, 0.0f, f, true, InspectableValueKt.getNoInspectorInfo(), 5, null));
    }

    // 去混淆评级： 低(20)
    public static final w heightIn-VpY3zN4(w w0, float f, float f1) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? w0.then(new SizeElement(0.0f, f, 0.0f, f1, true, new l(f, f1) {
            final float $max$inlined;
            final float $min$inlined;

            {
                this.$min$inlined = f;
                this.$max$inlined = f1;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("heightIn");
                j0.j(this.$min$inlined, n00.getProperties(), "min", n00).set("max", j.box-impl(this.$max$inlined));
            }
        }, 5, null)) : w0.then(new SizeElement(0.0f, f, 0.0f, f1, true, InspectableValueKt.getNoInspectorInfo(), 5, null));
    }

    public static w heightIn-VpY3zN4$default(w w0, float f, float f1, int v, Object object0) {
        if((v & 1) != 0) {
            f = j.Companion.getUnspecified-D9Ej5fM();
        }
        if((v & 2) != 0) {
            f1 = j.Companion.getUnspecified-D9Ej5fM();
        }
        return SizeKt.heightIn-VpY3zN4(w0, f, f1);
    }

    // 去混淆评级： 低(20)
    public static final w requiredHeight-3ABfNKs(w w0, float f) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? w0.then(new SizeElement(0.0f, f, 0.0f, f, false, new l(f) {
            final float $height$inlined;

            {
                this.$height$inlined = f;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("requiredHeight");
                n00.setValue(j.box-impl(this.$height$inlined));
            }
        }, 5, null)) : w0.then(new SizeElement(0.0f, f, 0.0f, f, false, InspectableValueKt.getNoInspectorInfo(), 5, null));
    }

    // 去混淆评级： 低(20)
    public static final w requiredHeightIn-VpY3zN4(w w0, float f, float f1) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? w0.then(new SizeElement(0.0f, f, 0.0f, f1, false, new l(f, f1) {
            final float $max$inlined;
            final float $min$inlined;

            {
                this.$min$inlined = f;
                this.$max$inlined = f1;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("requiredHeightIn");
                j0.j(this.$min$inlined, n00.getProperties(), "min", n00).set("max", j.box-impl(this.$max$inlined));
            }
        }, 5, null)) : w0.then(new SizeElement(0.0f, f, 0.0f, f1, false, InspectableValueKt.getNoInspectorInfo(), 5, null));
    }

    public static w requiredHeightIn-VpY3zN4$default(w w0, float f, float f1, int v, Object object0) {
        if((v & 1) != 0) {
            f = j.Companion.getUnspecified-D9Ej5fM();
        }
        if((v & 2) != 0) {
            f1 = j.Companion.getUnspecified-D9Ej5fM();
        }
        return SizeKt.requiredHeightIn-VpY3zN4(w0, f, f1);
    }

    // 去混淆评级： 低(20)
    public static final w requiredSize-3ABfNKs(w w0, float f) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? w0.then(new SizeElement(f, f, f, f, false, new l(f) {
            final float $size$inlined;

            {
                this.$size$inlined = f;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("requiredSize");
                n00.setValue(j.box-impl(this.$size$inlined));
            }
        }, null)) : w0.then(new SizeElement(f, f, f, f, false, InspectableValueKt.getNoInspectorInfo(), null));
    }

    public static final w requiredSize-6HolHcs(w w0, long v) {
        return SizeKt.requiredSize-VpY3zN4(w0, q.getWidth-D9Ej5fM(v), q.getHeight-D9Ej5fM(v));
    }

    // 去混淆评级： 低(20)
    public static final w requiredSize-VpY3zN4(w w0, float f, float f1) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? w0.then(new SizeElement(f, f1, f, f1, false, new l(f, f1) {
            final float $height$inlined;
            final float $width$inlined;

            {
                this.$width$inlined = f;
                this.$height$inlined = f1;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("requiredSize");
                j0.j(this.$width$inlined, n00.getProperties(), "width", n00).set("height", j.box-impl(this.$height$inlined));
            }
        }, null)) : w0.then(new SizeElement(f, f1, f, f1, false, InspectableValueKt.getNoInspectorInfo(), null));
    }

    // 去混淆评级： 低(20)
    public static final w requiredSizeIn-qDBjuR0(w w0, float f, float f1, float f2, float f3) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? w0.then(new SizeElement(f, f1, f2, f3, false, new l(f, f1, f2, f3) {
            final float $maxHeight$inlined;
            final float $maxWidth$inlined;
            final float $minHeight$inlined;
            final float $minWidth$inlined;

            {
                this.$minWidth$inlined = f;
                this.$minHeight$inlined = f1;
                this.$maxWidth$inlined = f2;
                this.$maxHeight$inlined = f3;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("requiredSizeIn");
                w1 w10 = j0.j(this.$minWidth$inlined, n00.getProperties(), "minWidth", n00);
                w1 w11 = j0.j(this.$minHeight$inlined, w10, "minHeight", n00);
                j0.j(this.$maxWidth$inlined, w11, "maxWidth", n00).set("maxHeight", j.box-impl(this.$maxHeight$inlined));
            }
        }, null)) : w0.then(new SizeElement(f, f1, f2, f3, false, InspectableValueKt.getNoInspectorInfo(), null));
    }

    public static w requiredSizeIn-qDBjuR0$default(w w0, float f, float f1, float f2, float f3, int v, Object object0) {
        if((v & 1) != 0) {
            f = j.Companion.getUnspecified-D9Ej5fM();
        }
        if((v & 2) != 0) {
            f1 = j.Companion.getUnspecified-D9Ej5fM();
        }
        if((v & 4) != 0) {
            f2 = j.Companion.getUnspecified-D9Ej5fM();
        }
        if((v & 8) != 0) {
            f3 = j.Companion.getUnspecified-D9Ej5fM();
        }
        return SizeKt.requiredSizeIn-qDBjuR0(w0, f, f1, f2, f3);
    }

    // 去混淆评级： 低(20)
    public static final w requiredWidth-3ABfNKs(w w0, float f) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? w0.then(new SizeElement(f, 0.0f, f, 0.0f, false, new l(f) {
            final float $width$inlined;

            {
                this.$width$inlined = f;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("requiredWidth");
                n00.setValue(j.box-impl(this.$width$inlined));
            }
        }, 10, null)) : w0.then(new SizeElement(f, 0.0f, f, 0.0f, false, InspectableValueKt.getNoInspectorInfo(), 10, null));
    }

    // 去混淆评级： 低(20)
    public static final w requiredWidthIn-VpY3zN4(w w0, float f, float f1) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? w0.then(new SizeElement(f, 0.0f, f1, 0.0f, false, new l(f, f1) {
            final float $max$inlined;
            final float $min$inlined;

            {
                this.$min$inlined = f;
                this.$max$inlined = f1;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("requiredWidthIn");
                j0.j(this.$min$inlined, n00.getProperties(), "min", n00).set("max", j.box-impl(this.$max$inlined));
            }
        }, 10, null)) : w0.then(new SizeElement(f, 0.0f, f1, 0.0f, false, InspectableValueKt.getNoInspectorInfo(), 10, null));
    }

    public static w requiredWidthIn-VpY3zN4$default(w w0, float f, float f1, int v, Object object0) {
        if((v & 1) != 0) {
            f = j.Companion.getUnspecified-D9Ej5fM();
        }
        if((v & 2) != 0) {
            f1 = j.Companion.getUnspecified-D9Ej5fM();
        }
        return SizeKt.requiredWidthIn-VpY3zN4(w0, f, f1);
    }

    // 去混淆评级： 低(20)
    public static final w size-3ABfNKs(w w0, float f) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? w0.then(new SizeElement(f, f, f, f, true, new l(f) {
            final float $size$inlined;

            {
                this.$size$inlined = f;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("size");
                n00.setValue(j.box-impl(this.$size$inlined));
            }
        }, null)) : w0.then(new SizeElement(f, f, f, f, true, InspectableValueKt.getNoInspectorInfo(), null));
    }

    public static final w size-6HolHcs(w w0, long v) {
        return SizeKt.size-VpY3zN4(w0, q.getWidth-D9Ej5fM(v), q.getHeight-D9Ej5fM(v));
    }

    // 去混淆评级： 低(20)
    public static final w size-VpY3zN4(w w0, float f, float f1) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? w0.then(new SizeElement(f, f1, f, f1, true, new l(f, f1) {
            final float $height$inlined;
            final float $width$inlined;

            {
                this.$width$inlined = f;
                this.$height$inlined = f1;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("size");
                j0.j(this.$width$inlined, n00.getProperties(), "width", n00).set("height", j.box-impl(this.$height$inlined));
            }
        }, null)) : w0.then(new SizeElement(f, f1, f, f1, true, InspectableValueKt.getNoInspectorInfo(), null));
    }

    // 去混淆评级： 低(20)
    public static final w sizeIn-qDBjuR0(w w0, float f, float f1, float f2, float f3) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? w0.then(new SizeElement(f, f1, f2, f3, true, new l(f, f1, f2, f3) {
            final float $maxHeight$inlined;
            final float $maxWidth$inlined;
            final float $minHeight$inlined;
            final float $minWidth$inlined;

            {
                this.$minWidth$inlined = f;
                this.$minHeight$inlined = f1;
                this.$maxWidth$inlined = f2;
                this.$maxHeight$inlined = f3;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("sizeIn");
                w1 w10 = j0.j(this.$minWidth$inlined, n00.getProperties(), "minWidth", n00);
                w1 w11 = j0.j(this.$minHeight$inlined, w10, "minHeight", n00);
                j0.j(this.$maxWidth$inlined, w11, "maxWidth", n00).set("maxHeight", j.box-impl(this.$maxHeight$inlined));
            }
        }, null)) : w0.then(new SizeElement(f, f1, f2, f3, true, InspectableValueKt.getNoInspectorInfo(), null));
    }

    public static w sizeIn-qDBjuR0$default(w w0, float f, float f1, float f2, float f3, int v, Object object0) {
        if((v & 1) != 0) {
            f = j.Companion.getUnspecified-D9Ej5fM();
        }
        if((v & 2) != 0) {
            f1 = j.Companion.getUnspecified-D9Ej5fM();
        }
        if((v & 4) != 0) {
            f2 = j.Companion.getUnspecified-D9Ej5fM();
        }
        if((v & 8) != 0) {
            f3 = j.Companion.getUnspecified-D9Ej5fM();
        }
        return SizeKt.sizeIn-qDBjuR0(w0, f, f1, f2, f3);
    }

    // 去混淆评级： 低(20)
    public static final w width-3ABfNKs(w w0, float f) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? w0.then(new SizeElement(f, 0.0f, f, 0.0f, true, new l(f) {
            final float $width$inlined;

            {
                this.$width$inlined = f;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("width");
                n00.setValue(j.box-impl(this.$width$inlined));
            }
        }, 10, null)) : w0.then(new SizeElement(f, 0.0f, f, 0.0f, true, InspectableValueKt.getNoInspectorInfo(), 10, null));
    }

    // 去混淆评级： 低(20)
    public static final w widthIn-VpY3zN4(w w0, float f, float f1) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? w0.then(new SizeElement(f, 0.0f, f1, 0.0f, true, new l(f, f1) {
            final float $max$inlined;
            final float $min$inlined;

            {
                this.$min$inlined = f;
                this.$max$inlined = f1;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("widthIn");
                j0.j(this.$min$inlined, n00.getProperties(), "min", n00).set("max", j.box-impl(this.$max$inlined));
            }
        }, 10, null)) : w0.then(new SizeElement(f, 0.0f, f1, 0.0f, true, InspectableValueKt.getNoInspectorInfo(), 10, null));
    }

    public static w widthIn-VpY3zN4$default(w w0, float f, float f1, int v, Object object0) {
        if((v & 1) != 0) {
            f = j.Companion.getUnspecified-D9Ej5fM();
        }
        if((v & 2) != 0) {
            f1 = j.Companion.getUnspecified-D9Ej5fM();
        }
        return SizeKt.widthIn-VpY3zN4(w0, f, f1);
    }

    public static final w wrapContentHeight(w w0, f f0, boolean z) {
        d d0 = g.Companion;
        if(A.areEqual(f0, d0.getCenterVertically()) && !z) {
            return w0.then(SizeKt.f);
        }
        return !A.areEqual(f0, d0.getTop()) || z ? w0.then(WrapContentElement.Companion.height(f0, z)) : w0.then(SizeKt.g);
    }

    public static w wrapContentHeight$default(w w0, f f0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            f0 = g.Companion.getCenterVertically();
        }
        if((v & 2) != 0) {
            z = false;
        }
        return SizeKt.wrapContentHeight(w0, f0, z);
    }

    public static final w wrapContentSize(w w0, g g0, boolean z) {
        d d0 = g.Companion;
        if(A.areEqual(g0, d0.getCenter()) && !z) {
            return w0.then(SizeKt.h);
        }
        return !A.areEqual(g0, d0.getTopStart()) || z ? w0.then(WrapContentElement.Companion.size(g0, z)) : w0.then(SizeKt.i);
    }

    public static w wrapContentSize$default(w w0, g g0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            g0 = g.Companion.getCenter();
        }
        if((v & 2) != 0) {
            z = false;
        }
        return SizeKt.wrapContentSize(w0, g0, z);
    }

    public static final w wrapContentWidth(w w0, e e0, boolean z) {
        d d0 = g.Companion;
        if(A.areEqual(e0, d0.getCenterHorizontally()) && !z) {
            return w0.then(SizeKt.d);
        }
        return !A.areEqual(e0, d0.getStart()) || z ? w0.then(WrapContentElement.Companion.width(e0, z)) : w0.then(SizeKt.e);
    }

    public static w wrapContentWidth$default(w w0, e e0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            e0 = g.Companion.getCenterHorizontally();
        }
        if((v & 2) != 0) {
            z = false;
        }
        return SizeKt.wrapContentWidth(w0, e0, z);
    }
}

