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

public abstract class LinearProgressIndicatorKt {
    public static final void LinearProgressIndicator(float f, y y0, a a0, a a1, o o0, int v, int v1) {
        int v2;
        o o1 = ((s)o0).startRestartGroup(-12096187);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(f) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(y0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= ((v1 & 4) != 0 || !((s)o1).changed(a0) ? 0x80 : 0x100);
        }
        if((v & 0xC00) == 0) {
            v2 |= ((v1 & 8) != 0 || !((s)o1).changed(a1) ? 0x400 : 0x800);
        }
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                if((v1 & 2) != 0) {
                    y0 = y.Companion;
                }
                if((v1 & 4) != 0) {
                    a0 = d0.INSTANCE.getIndicatorColorProvider();
                }
                if((v1 & 8) != 0) {
                    a1 = d0.INSTANCE.getBackgroundColorProvider();
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
            }
            ((s)o1).endDefaults();
            androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.1 linearProgressIndicatorKt$LinearProgressIndicator$10 = androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.1.INSTANCE;
            ((s)o1).startReplaceableGroup(0xBD7CCD0A);
            ((s)o1).startReplaceableGroup(0x7076B8D0);
            if(!(((s)o1).getApplier() instanceof b)) {
                k.invalidApplier();
            }
            ((s)o1).startNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(new U7.a(linearProgressIndicatorKt$LinearProgressIndicator$10) {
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
            Updater.set-impl(o2, y0, androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.2.1.INSTANCE);
            Updater.set-impl(o2, f, androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.2.2.INSTANCE);
            Updater.set-impl(o2, a0, androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.2.3.INSTANCE);
            Updater.set-impl(o2, a1, androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.2.4.INSTANCE);
            ((s)o1).endNode();
            ((s)o1).endReplaceableGroup();
            ((s)o1).endReplaceableGroup();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(f, y0, a0, a1, v, v1) {
                final int $$changed;
                final int $$default;
                final a $backgroundColor;
                final a $color;
                final y $modifier;
                final float $progress;

                {
                    this.$progress = f;
                    this.$modifier = y0;
                    this.$color = a0;
                    this.$backgroundColor = a1;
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
                    LinearProgressIndicatorKt.LinearProgressIndicator(this.$progress, this.$modifier, this.$color, this.$backgroundColor, o0, this.$$changed | 1, this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.1 extends FunctionReferenceImpl implements U7.a {
            public static final androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.1 INSTANCE;

            static {
                androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.1.INSTANCE = new androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.1();
            }

            public androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.1() {
                super(0, H.class, "<init>", "<init>()V", 0);
            }

            public final H invoke() {
                return new H();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/glance/appwidget/H;", "Landroidx/glance/y;", "it", "Lkotlin/L;", "invoke", "(Landroidx/glance/appwidget/H;Landroidx/glance/y;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.2.1 extends Lambda implements p {
            public static final androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.2.1 INSTANCE;

            static {
                androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.2.1.INSTANCE = new androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.2.1();
            }

            public androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.2.1() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((H)object0), ((y)object1));
                return L.INSTANCE;
            }

            public final void invoke(H h0, y y0) {
                h0.setModifier(y0);
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/glance/appwidget/H;", "", "it", "Lkotlin/L;", "invoke", "(Landroidx/glance/appwidget/H;F)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.2.2 extends Lambda implements p {
            public static final androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.2.2 INSTANCE;

            static {
                androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.2.2.INSTANCE = new androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.2.2();
            }

            public androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.2.2() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((H)object0), ((Number)object1).floatValue());
                return L.INSTANCE;
            }

            public final void invoke(H h0, float f) {
                h0.setProgress(f);
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/glance/appwidget/H;", "Lf1/a;", "it", "Lkotlin/L;", "invoke", "(Landroidx/glance/appwidget/H;Lf1/a;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.2.3 extends Lambda implements p {
            public static final androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.2.3 INSTANCE;

            static {
                androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.2.3.INSTANCE = new androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.2.3();
            }

            public androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.2.3() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((H)object0), ((a)object1));
                return L.INSTANCE;
            }

            public final void invoke(H h0, a a0) {
                h0.setColor(a0);
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/glance/appwidget/H;", "Lf1/a;", "it", "Lkotlin/L;", "invoke", "(Landroidx/glance/appwidget/H;Lf1/a;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.2.4 extends Lambda implements p {
            public static final androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.2.4 INSTANCE;

            static {
                androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.2.4.INSTANCE = new androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.2.4();
            }

            public androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.2.4() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((H)object0), ((a)object1));
                return L.INSTANCE;
            }

            public final void invoke(H h0, a a0) {
                h0.setBackgroundColor(a0);
            }
        }

    }

    public static final void LinearProgressIndicator(y y0, a a0, a a1, o o0, int v, int v1) {
        int v2;
        o o1 = ((s)o0).startRestartGroup(-1130088971);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(y0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= ((v1 & 2) != 0 || !((s)o1).changed(a0) ? 16 : 0x20);
        }
        if((v & 0x180) == 0) {
            v2 |= ((v1 & 4) != 0 || !((s)o1).changed(a1) ? 0x80 : 0x100);
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                if((v1 & 1) != 0) {
                    y0 = y.Companion;
                }
                if((v1 & 2) != 0) {
                    a0 = d0.INSTANCE.getIndicatorColorProvider();
                }
                if((v1 & 4) != 0) {
                    a1 = d0.INSTANCE.getBackgroundColorProvider();
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
            }
            ((s)o1).endDefaults();
            androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.4 linearProgressIndicatorKt$LinearProgressIndicator$40 = androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.4.INSTANCE;
            ((s)o1).startReplaceableGroup(0xBD7CCD0A);
            ((s)o1).startReplaceableGroup(0x7076B8D0);
            if(!(((s)o1).getApplier() instanceof b)) {
                k.invalidApplier();
            }
            ((s)o1).startNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(new U7.a(linearProgressIndicatorKt$LinearProgressIndicator$40) {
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
            Updater.set-impl(o2, y0, androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.5.1.INSTANCE);
            Updater.set-impl(o2, Boolean.TRUE, androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.5.2.INSTANCE);
            Updater.set-impl(o2, a0, androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.5.3.INSTANCE);
            Updater.set-impl(o2, a1, androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.5.4.INSTANCE);
            ((s)o1).endNode();
            ((s)o1).endReplaceableGroup();
            ((s)o1).endReplaceableGroup();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(y0, a0, a1, v, v1) {
                final int $$changed;
                final int $$default;
                final a $backgroundColor;
                final a $color;
                final y $modifier;

                {
                    this.$modifier = y0;
                    this.$color = a0;
                    this.$backgroundColor = a1;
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
                    LinearProgressIndicatorKt.LinearProgressIndicator(this.$modifier, this.$color, this.$backgroundColor, o0, this.$$changed | 1, this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.4 extends FunctionReferenceImpl implements U7.a {
            public static final androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.4 INSTANCE;

            static {
                androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.4.INSTANCE = new androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.4();
            }

            public androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.4() {
                super(0, H.class, "<init>", "<init>()V", 0);
            }

            public final H invoke() {
                return new H();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/glance/appwidget/H;", "Landroidx/glance/y;", "it", "Lkotlin/L;", "invoke", "(Landroidx/glance/appwidget/H;Landroidx/glance/y;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.5.1 extends Lambda implements p {
            public static final androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.5.1 INSTANCE;

            static {
                androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.5.1.INSTANCE = new androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.5.1();
            }

            public androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.5.1() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((H)object0), ((y)object1));
                return L.INSTANCE;
            }

            public final void invoke(H h0, y y0) {
                h0.setModifier(y0);
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/glance/appwidget/H;", "", "it", "Lkotlin/L;", "invoke", "(Landroidx/glance/appwidget/H;Z)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.5.2 extends Lambda implements p {
            public static final androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.5.2 INSTANCE;

            static {
                androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.5.2.INSTANCE = new androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.5.2();
            }

            public androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.5.2() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((H)object0), ((Boolean)object1).booleanValue());
                return L.INSTANCE;
            }

            public final void invoke(H h0, boolean z) {
                h0.setIndeterminate(z);
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/glance/appwidget/H;", "Lf1/a;", "it", "Lkotlin/L;", "invoke", "(Landroidx/glance/appwidget/H;Lf1/a;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.5.3 extends Lambda implements p {
            public static final androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.5.3 INSTANCE;

            static {
                androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.5.3.INSTANCE = new androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.5.3();
            }

            public androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.5.3() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((H)object0), ((a)object1));
                return L.INSTANCE;
            }

            public final void invoke(H h0, a a0) {
                h0.setColor(a0);
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/glance/appwidget/H;", "Lf1/a;", "it", "Lkotlin/L;", "invoke", "(Landroidx/glance/appwidget/H;Lf1/a;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.5.4 extends Lambda implements p {
            public static final androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.5.4 INSTANCE;

            static {
                androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.5.4.INSTANCE = new androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.5.4();
            }

            public androidx.glance.appwidget.LinearProgressIndicatorKt.LinearProgressIndicator.5.4() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((H)object0), ((a)object1));
                return L.INSTANCE;
            }

            public final void invoke(H h0, a a0) {
                h0.setBackgroundColor(a0);
            }
        }

    }
}

