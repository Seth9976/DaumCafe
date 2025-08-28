package androidx.glance;

import U7.a;
import U7.l;
import U7.p;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.glance.layout.j;
import androidx.glance.semantics.SemanticsConfiguration;
import androidx.glance.semantics.b;
import androidx.glance.semantics.c;
import androidx.glance.semantics.d;
import androidx.glance.semantics.e;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Lambda;

public abstract class ImageKt {
    public static final void Image-GCr5PR4(B b0, String s, y y0, int v, k k0, o o0, int v1, int v2) {
        y y2;
        int v4;
        y y1;
        int v3;
        o o1 = ((s)o0).startRestartGroup(0x1D5027F3);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(b0) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
            y1 = y0;
        }
        else if((v1 & 0x180) == 0) {
            y1 = y0;
            v3 |= (((s)o1).changed(y1) ? 0x100 : 0x80);
        }
        else {
            y1 = y0;
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
            v4 = v;
        }
        else if((v1 & 0xC00) == 0) {
            v4 = v;
            v3 |= (((s)o1).changed(v4) ? 0x800 : 0x400);
        }
        else {
            v4 = v;
        }
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
        }
        else if((v1 & 0x6000) == 0) {
            v3 |= (((s)o1).changed(k0) ? 0x4000 : 0x2000);
        }
        if((v3 & 9363) != 9362 || !((s)o1).getSkipping()) {
            if((v2 & 4) != 0) {
                y1 = y.Companion;
            }
            if((v2 & 8) != 0) {
                v4 = j.Companion.getFit-Ae3V0ko();
            }
            if((v2 & 16) != 0) {
                k0 = null;
            }
            ((s)o1).startReplaceableGroup(0x81591AB);
            if(s == null) {
                y2 = y1;
            }
            else {
                ((s)o1).startReplaceableGroup(135633130);
                boolean z = ((s)o1).changed(s);
                Object object0 = ((s)o1).rememberedValue();
                if(z || object0 == o.Companion.getEmpty()) {
                    object0 = new l(s) {
                        final String $contentDescription;

                        {
                            this.$contentDescription = s;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((e)object0));
                            return L.INSTANCE;
                        }

                        public final void invoke(e e0) {
                            d.setContentDescription(e0, this.$contentDescription);
                        }
                    };
                    ((s)o1).updateRememberedValue(object0);
                }
                ((s)o1).endReplaceableGroup();
                y2 = b.semantics(y1, ((l)object0));
            }
            ((s)o1).endReplaceableGroup();
            androidx.glance.ImageKt.Image.1 imageKt$Image$10 = androidx.glance.ImageKt.Image.1.INSTANCE;
            ((s)o1).startReplaceableGroup(0xBD7CCD0A);
            ((s)o1).startReplaceableGroup(0x7076B8D0);
            if(!(((s)o1).getApplier() instanceof androidx.glance.b)) {
                androidx.compose.runtime.k.invalidApplier();
            }
            ((s)o1).startNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(new GlanceNodeKt.GlanceNode..inlined.ComposeNode.1(imageKt$Image$10));
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            Updater.set-impl(o2, b0, androidx.glance.ImageKt.Image.2.1.INSTANCE);
            Updater.set-impl(o2, y2, androidx.glance.ImageKt.Image.2.2.INSTANCE);
            Updater.set-impl(o2, j.box-impl(v4), androidx.glance.ImageKt.Image.2.3.INSTANCE);
            Updater.set-impl(o2, k0, androidx.glance.ImageKt.Image.2.4.INSTANCE);
            ((s)o1).endNode();
            ((s)o1).endReplaceableGroup();
            ((s)o1).endReplaceableGroup();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(b0, s, y1, v4, k0, v1, v2) {
                final int $$changed;
                final int $$default;
                final k $colorFilter;
                final String $contentDescription;
                final int $contentScale;
                final y $modifier;
                final B $provider;

                {
                    this.$provider = b0;
                    this.$contentDescription = s;
                    this.$modifier = y0;
                    this.$contentScale = v;
                    this.$colorFilter = k0;
                    this.$$changed = v1;
                    this.$$default = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    ImageKt.Image-GCr5PR4(this.$provider, this.$contentDescription, this.$modifier, this.$contentScale, this.$colorFilter, o0, this.$$changed | 1, this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.glance.ImageKt.Image.1 extends FunctionReferenceImpl implements a {
            public static final androidx.glance.ImageKt.Image.1 INSTANCE;

            static {
                androidx.glance.ImageKt.Image.1.INSTANCE = new androidx.glance.ImageKt.Image.1();
            }

            public androidx.glance.ImageKt.Image.1() {
                super(0, q.class, "<init>", "<init>()V", 0);
            }

            public final q invoke() {
                return new q();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/glance/q;", "Landroidx/glance/B;", "it", "Lkotlin/L;", "invoke", "(Landroidx/glance/q;Landroidx/glance/B;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.glance.ImageKt.Image.2.1 extends Lambda implements p {
            public static final androidx.glance.ImageKt.Image.2.1 INSTANCE;

            static {
                androidx.glance.ImageKt.Image.2.1.INSTANCE = new androidx.glance.ImageKt.Image.2.1();
            }

            public androidx.glance.ImageKt.Image.2.1() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((q)object0), ((B)object1));
                return L.INSTANCE;
            }

            public final void invoke(q q0, B b0) {
                q0.setProvider(b0);
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/glance/q;", "Landroidx/glance/y;", "it", "Lkotlin/L;", "invoke", "(Landroidx/glance/q;Landroidx/glance/y;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.glance.ImageKt.Image.2.2 extends Lambda implements p {
            public static final androidx.glance.ImageKt.Image.2.2 INSTANCE;

            static {
                androidx.glance.ImageKt.Image.2.2.INSTANCE = new androidx.glance.ImageKt.Image.2.2();
            }

            public androidx.glance.ImageKt.Image.2.2() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((q)object0), ((y)object1));
                return L.INSTANCE;
            }

            public final void invoke(q q0, y y0) {
                q0.setModifier(y0);
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/glance/q;", "Landroidx/glance/layout/j;", "it", "Lkotlin/L;", "invoke-5YttGEI", "(Landroidx/glance/q;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.glance.ImageKt.Image.2.3 extends Lambda implements p {
            public static final androidx.glance.ImageKt.Image.2.3 INSTANCE;

            static {
                androidx.glance.ImageKt.Image.2.3.INSTANCE = new androidx.glance.ImageKt.Image.2.3();
            }

            public androidx.glance.ImageKt.Image.2.3() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke-5YttGEI(((q)object0), ((j)object1).unbox-impl());
                return L.INSTANCE;
            }

            public final void invoke-5YttGEI(q q0, int v) {
                q0.setContentScale-HwT0Evw(v);
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001A\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/glance/q;", "Landroidx/glance/k;", "it", "Lkotlin/L;", "invoke", "(Landroidx/glance/q;Landroidx/glance/k;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.glance.ImageKt.Image.2.4 extends Lambda implements p {
            public static final androidx.glance.ImageKt.Image.2.4 INSTANCE;

            static {
                androidx.glance.ImageKt.Image.2.4.INSTANCE = new androidx.glance.ImageKt.Image.2.4();
            }

            public androidx.glance.ImageKt.Image.2.4() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((q)object0), ((k)object1));
                return L.INSTANCE;
            }

            public final void invoke(q q0, k k0) {
                q0.setColorFilterParams((k0 == null ? null : k0.getColorFilterParams()));
            }
        }

    }

    public static final B ImageProvider(int v) {
        return new androidx.glance.a(v);
    }

    public static final B ImageProvider(Bitmap bitmap0) {
        return new g(bitmap0);
    }

    public static final B ImageProvider(Icon icon0) {
        return new A(icon0);
    }

    public static final boolean isDecorative(q q0) {
        String s = null;
        androidx.glance.semantics.a a0 = (androidx.glance.semantics.a)q0.getModifier().foldIn(null, androidx.glance.ImageKt.isDecorative..inlined.findModifier.1.INSTANCE);
        SemanticsConfiguration semanticsConfiguration0 = a0 == null ? null : a0.getConfiguration();
        if(semanticsConfiguration0 != null) {
            List list0 = (List)semanticsConfiguration0.getOrNull(c.INSTANCE.getContentDescription());
            if(list0 != null) {
                s = (String)list0.get(0);
            }
        }
        return s == null || s.length() == 0;

        @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0010\u0007\u001A\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u00012\b\u0010\u0001\u001A\u0004\u0018\u00018\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"T", "acc", "Landroidx/glance/x;", "cur", "invoke", "(Ljava/lang/Object;Landroidx/glance/x;)Ljava/lang/Object;", "androidx/glance/UtilsKt$findModifier$1", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        public final class androidx.glance.ImageKt.isDecorative..inlined.findModifier.1 extends Lambda implements p {
            public static final androidx.glance.ImageKt.isDecorative..inlined.findModifier.1 INSTANCE;

            static {
                androidx.glance.ImageKt.isDecorative..inlined.findModifier.1.INSTANCE = new androidx.glance.ImageKt.isDecorative..inlined.findModifier.1();
            }

            public androidx.glance.ImageKt.isDecorative..inlined.findModifier.1() {
                super(2);
            }

            public final Object invoke(Object object0, x x0) {
                return x0 instanceof androidx.glance.semantics.a ? x0 : object0;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(object0, ((x)object1));
            }
        }

    }
}

