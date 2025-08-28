package androidx.glance.appwidget;

import U7.p;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.glance.b;
import androidx.glance.y;
import f1.a;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Lambda;

public abstract class CircularProgressIndicatorKt {
    public static final void CircularProgressIndicator(y y0, a a0, o o0, int v, int v1) {
        int v2;
        o o1 = ((s)o0).startRestartGroup(0xE0B2BF1D);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(y0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= ((v1 & 2) != 0 || !((s)o1).changed(a0) ? 16 : 0x20);
        }
        if((v2 & 19) != 18 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                if((v1 & 1) != 0) {
                    y0 = y.Companion;
                }
                if((v1 & 2) != 0) {
                    a0 = d0.INSTANCE.getIndicatorColorProvider();
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
            }
            ((s)o1).endDefaults();
            androidx.glance.appwidget.CircularProgressIndicatorKt.CircularProgressIndicator.1 circularProgressIndicatorKt$CircularProgressIndicator$10 = androidx.glance.appwidget.CircularProgressIndicatorKt.CircularProgressIndicator.1.INSTANCE;
            ((s)o1).startReplaceableGroup(0xBD7CCD0A);
            ((s)o1).startReplaceableGroup(0x7076B8D0);
            if(!(((s)o1).getApplier() instanceof b)) {
                k.invalidApplier();
            }
            ((s)o1).startNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(new U7.a(circularProgressIndicatorKt$CircularProgressIndicator$10) {
                    final U7.a $factory;

                    {
                        this.$factory = a0;
                        super(0);
                    }

                    @Override  // U7.a
                    public final Object invoke() {
                        return this.$factory.invoke();
                    }
                });
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            Updater.set-impl(o2, y0, androidx.glance.appwidget.CircularProgressIndicatorKt.CircularProgressIndicator.2.1.INSTANCE);
            Updater.set-impl(o2, a0, androidx.glance.appwidget.CircularProgressIndicatorKt.CircularProgressIndicator.2.2.INSTANCE);
            ((s)o1).endNode();
            ((s)o1).endReplaceableGroup();
            ((s)o1).endReplaceableGroup();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(y0, a0, v, v1) {
                final int $$changed;
                final int $$default;
                final a $color;
                final y $modifier;

                {
                    this.$modifier = y0;
                    this.$color = a0;
                    this.$$changed = v;
                    this.$$default = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    CircularProgressIndicatorKt.CircularProgressIndicator(this.$modifier, this.$color, o0, this.$$changed | 1, this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.glance.appwidget.CircularProgressIndicatorKt.CircularProgressIndicator.1 extends FunctionReferenceImpl implements U7.a {
            public static final androidx.glance.appwidget.CircularProgressIndicatorKt.CircularProgressIndicator.1 INSTANCE;

            static {
                androidx.glance.appwidget.CircularProgressIndicatorKt.CircularProgressIndicator.1.INSTANCE = new androidx.glance.appwidget.CircularProgressIndicatorKt.CircularProgressIndicator.1();
            }

            public androidx.glance.appwidget.CircularProgressIndicatorKt.CircularProgressIndicator.1() {
                super(0, F.class, "<init>", "<init>()V", 0);
            }

            public final F invoke() {
                return new F();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/glance/appwidget/F;", "Landroidx/glance/y;", "it", "Lkotlin/L;", "invoke", "(Landroidx/glance/appwidget/F;Landroidx/glance/y;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.glance.appwidget.CircularProgressIndicatorKt.CircularProgressIndicator.2.1 extends Lambda implements p {
            public static final androidx.glance.appwidget.CircularProgressIndicatorKt.CircularProgressIndicator.2.1 INSTANCE;

            static {
                androidx.glance.appwidget.CircularProgressIndicatorKt.CircularProgressIndicator.2.1.INSTANCE = new androidx.glance.appwidget.CircularProgressIndicatorKt.CircularProgressIndicator.2.1();
            }

            public androidx.glance.appwidget.CircularProgressIndicatorKt.CircularProgressIndicator.2.1() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((F)object0), ((y)object1));
                return L.INSTANCE;
            }

            public final void invoke(F f0, y y0) {
                f0.setModifier(y0);
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/glance/appwidget/F;", "Lf1/a;", "it", "Lkotlin/L;", "invoke", "(Landroidx/glance/appwidget/F;Lf1/a;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.glance.appwidget.CircularProgressIndicatorKt.CircularProgressIndicator.2.2 extends Lambda implements p {
            public static final androidx.glance.appwidget.CircularProgressIndicatorKt.CircularProgressIndicator.2.2 INSTANCE;

            static {
                androidx.glance.appwidget.CircularProgressIndicatorKt.CircularProgressIndicator.2.2.INSTANCE = new androidx.glance.appwidget.CircularProgressIndicatorKt.CircularProgressIndicator.2.2();
            }

            public androidx.glance.appwidget.CircularProgressIndicatorKt.CircularProgressIndicator.2.2() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((F)object0), ((a)object1));
                return L.INSTANCE;
            }

            public final void invoke(F f0, a a0) {
                f0.setColor(a0);
            }
        }

    }
}

