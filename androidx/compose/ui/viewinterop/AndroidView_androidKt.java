package androidx.compose.ui.viewinterop;

import U7.a;
import U7.l;
import android.content.Context;
import android.view.View;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.saveable.h;
import androidx.compose.runtime.u1;
import androidx.compose.runtime.v;
import androidx.compose.ui.n;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.g;
import androidx.compose.ui.node.m1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.w;
import androidx.lifecycle.compose.p;
import com.google.common.base.z;
import g0.e;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public abstract class AndroidView_androidKt {
    public static final l a;

    static {
        AndroidView_androidKt.a = AndroidView_androidKt.NoOpUpdate.1.INSTANCE;
    }

    public static final void AndroidView(l l0, w w0, l l1, l l2, l l3, o o0, int v, int v1) {
        w w1;
        l l6;
        l l5;
        l l4;
        int v2;
        o o1 = ((s)o0).startRestartGroup(-180024211);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changedInstance(l0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
            l4 = l1;
        }
        else if((v & 0x180) == 0) {
            l4 = l1;
            v2 |= (((s)o1).changedInstance(l4) ? 0x100 : 0x80);
        }
        else {
            l4 = l1;
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
            l5 = l2;
        }
        else if((v & 0xC00) == 0) {
            l5 = l2;
            v2 |= (((s)o1).changedInstance(l5) ? 0x800 : 0x400);
        }
        else {
            l5 = l2;
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
            l6 = l3;
        }
        else if((v & 0x6000) == 0) {
            l6 = l3;
            v2 |= (((s)o1).changedInstance(l6) ? 0x4000 : 0x2000);
        }
        else {
            l6 = l3;
        }
        if((v2 & 9363) != 9362 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 2) == 0 ? w0 : w.Companion;
            if((v1 & 4) != 0) {
                l4 = null;
            }
            l l7 = AndroidView_androidKt.a;
            if((v1 & 8) != 0) {
                l5 = l7;
            }
            if((v1 & 16) != 0) {
                l6 = l7;
            }
            int v3 = k.getCurrentCompositeKeyHash(o1, 0);
            w w3 = n.materializeModifier(o1, f.focusInteropModifier(w2));
            s s0 = (s)o1;
            Object object0 = s0.consume(CompositionLocalsKt.getLocalDensity());
            Object object1 = s0.consume(CompositionLocalsKt.getLocalLayoutDirection());
            F f0 = s0.getCurrentCompositionLocalMap();
            Object object2 = s0.consume(p.getLocalLifecycleOwner());
            Object object3 = s0.consume(AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner());
            if(l4 == null) {
                s0.startReplaceGroup(0x24486EF9);
                a a1 = AndroidView_androidKt.a(l0, s0, v2 & 14);
                if(!(s0.getApplier() instanceof m1)) {
                    k.invalidApplier();
                }
                s0.startNode();
                if(s0.getInserting()) {
                    s0.createNode(a1);
                }
                else {
                    s0.useNode();
                }
                AndroidView_androidKt.b(s0, w3, v3, ((e)object0), ((androidx.lifecycle.F)object2), ((androidx.savedstate.k)object3), ((LayoutDirection)object1), f0);
                Updater.set-impl(s0, l6, androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.3.1.INSTANCE);
                Updater.set-impl(s0, l5, androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.3.2.INSTANCE);
            }
            else {
                s0.startReplaceGroup(607871394);
                a a0 = AndroidView_androidKt.a(l0, s0, v2 & 14);
                if(!(s0.getApplier() instanceof m1)) {
                    k.invalidApplier();
                }
                s0.startReusableNode();
                if(s0.getInserting()) {
                    s0.createNode(a0);
                }
                else {
                    s0.useNode();
                }
                AndroidView_androidKt.b(s0, w3, v3, ((e)object0), ((androidx.lifecycle.F)object2), ((androidx.savedstate.k)object3), ((LayoutDirection)object1), f0);
                Updater.set-impl(s0, l4, androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.2.1.INSTANCE);
                Updater.set-impl(s0, l6, androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.2.2.INSTANCE);
                Updater.set-impl(s0, l5, androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.2.3.INSTANCE);
            }
            s0.endNode();
            s0.endReplaceGroup();
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new U7.p(l0, w1, l4, l5, l6, v, v1) {
                final int $$changed;
                final int $$default;
                final l $factory;
                final w $modifier;
                final l $onRelease;
                final l $onReset;
                final l $update;

                {
                    this.$factory = l0;
                    this.$modifier = w0;
                    this.$onReset = l1;
                    this.$onRelease = l2;
                    this.$update = l3;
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
                    AndroidView_androidKt.AndroidView(this.$factory, this.$modifier, this.$onReset, this.$onRelease, this.$update, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\b\u001A\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0012\u0010\u0005\u001A\u000E\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroid/view/View;", "T", "Landroidx/compose/ui/node/LayoutNode;", "Lkotlin/Function1;", "Lkotlin/L;", "it", "invoke", "(Landroidx/compose/ui/node/LayoutNode;LU7/l;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.2.1 extends Lambda implements U7.p {
            public static final androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.2.1 INSTANCE;

            static {
                androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.2.1.INSTANCE = new androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.2.1();
            }

            public androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.2.1() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((LayoutNode)object0), ((l)object1));
                return L.INSTANCE;
            }

            public final void invoke(LayoutNode layoutNode0, l l0) {
                AndroidView_androidKt.access$requireViewFactoryHolder(layoutNode0).setResetBlock(l0);
            }
        }


        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\b\u001A\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0012\u0010\u0005\u001A\u000E\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroid/view/View;", "T", "Landroidx/compose/ui/node/LayoutNode;", "Lkotlin/Function1;", "Lkotlin/L;", "it", "invoke", "(Landroidx/compose/ui/node/LayoutNode;LU7/l;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.2.2 extends Lambda implements U7.p {
            public static final androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.2.2 INSTANCE;

            static {
                androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.2.2.INSTANCE = new androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.2.2();
            }

            public androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.2.2() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((LayoutNode)object0), ((l)object1));
                return L.INSTANCE;
            }

            public final void invoke(LayoutNode layoutNode0, l l0) {
                AndroidView_androidKt.access$requireViewFactoryHolder(layoutNode0).setUpdateBlock(l0);
            }
        }


        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\b\u001A\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0012\u0010\u0005\u001A\u000E\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroid/view/View;", "T", "Landroidx/compose/ui/node/LayoutNode;", "Lkotlin/Function1;", "Lkotlin/L;", "it", "invoke", "(Landroidx/compose/ui/node/LayoutNode;LU7/l;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.2.3 extends Lambda implements U7.p {
            public static final androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.2.3 INSTANCE;

            static {
                androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.2.3.INSTANCE = new androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.2.3();
            }

            public androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.2.3() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((LayoutNode)object0), ((l)object1));
                return L.INSTANCE;
            }

            public final void invoke(LayoutNode layoutNode0, l l0) {
                AndroidView_androidKt.access$requireViewFactoryHolder(layoutNode0).setReleaseBlock(l0);
            }
        }


        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\b\u001A\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0012\u0010\u0005\u001A\u000E\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroid/view/View;", "T", "Landroidx/compose/ui/node/LayoutNode;", "Lkotlin/Function1;", "Lkotlin/L;", "it", "invoke", "(Landroidx/compose/ui/node/LayoutNode;LU7/l;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.3.1 extends Lambda implements U7.p {
            public static final androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.3.1 INSTANCE;

            static {
                androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.3.1.INSTANCE = new androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.3.1();
            }

            public androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.3.1() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((LayoutNode)object0), ((l)object1));
                return L.INSTANCE;
            }

            public final void invoke(LayoutNode layoutNode0, l l0) {
                AndroidView_androidKt.access$requireViewFactoryHolder(layoutNode0).setUpdateBlock(l0);
            }
        }


        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\b\u001A\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0012\u0010\u0005\u001A\u000E\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroid/view/View;", "T", "Landroidx/compose/ui/node/LayoutNode;", "Lkotlin/Function1;", "Lkotlin/L;", "it", "invoke", "(Landroidx/compose/ui/node/LayoutNode;LU7/l;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.3.2 extends Lambda implements U7.p {
            public static final androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.3.2 INSTANCE;

            static {
                androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.3.2.INSTANCE = new androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.3.2();
            }

            public androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.3.2() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((LayoutNode)object0), ((l)object1));
                return L.INSTANCE;
            }

            public final void invoke(LayoutNode layoutNode0, l l0) {
                AndroidView_androidKt.access$requireViewFactoryHolder(layoutNode0).setReleaseBlock(l0);
            }
        }

    }

    public static final void AndroidView(l l0, w w0, l l1, o o0, int v, int v1) {
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x95ADE287);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changedInstance(l0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(l1) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            if((v1 & 2) != 0) {
                w0 = w.Companion;
            }
            l l2 = AndroidView_androidKt.a;
            if((v1 & 4) != 0) {
                l1 = l2;
            }
            AndroidView_androidKt.AndroidView(l0, w0, null, l2, l1, o1, v2 & 14 | 0xC00 | v2 & 0x70 | v2 << 6 & 0xE000, 4);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new U7.p(l0, w0, l1, v, v1) {
                final int $$changed;
                final int $$default;
                final l $factory;
                final w $modifier;
                final l $update;

                {
                    this.$factory = l0;
                    this.$modifier = w0;
                    this.$update = l1;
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
                    AndroidView_androidKt.AndroidView(this.$factory, this.$modifier, this.$update, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final a a(l l0, s s0, int v) {
        boolean z = false;
        int v1 = k.getCurrentCompositeKeyHash(s0, 0);
        Object object0 = s0.consume(AndroidCompositionLocals_androidKt.getLocalContext());
        v v2 = k.rememberCompositionContext(s0, 0);
        Object object1 = s0.consume(h.getLocalSaveableStateRegistry());
        Object object2 = s0.consume(AndroidCompositionLocals_androidKt.getLocalView());
        boolean z1 = s0.changedInstance(((Context)object0));
        if((v & 14 ^ 6) > 4 && s0.changed(l0) || (v & 6) == 4) {
            z = true;
        }
        boolean z2 = s0.changedInstance(v2);
        boolean z3 = s0.changedInstance(((androidx.compose.runtime.saveable.e)object1));
        boolean z4 = s0.changed(v1);
        boolean z5 = s0.changedInstance(((View)object2));
        Object object3 = s0.rememberedValue();
        if((z1 | z | z2 | z3 | z4 | z5) != 0 || object3 == o.Companion.getEmpty()) {
            object3 = new AndroidView_androidKt.createAndroidViewNodeFactory.1.1(((Context)object0), l0, v2, ((androidx.compose.runtime.saveable.e)object1), v1, ((View)object2));
            s0.updateRememberedValue(object3);
        }
        return (a)object3;
    }

    public static final ViewFactoryHolder access$requireViewFactoryHolder(LayoutNode layoutNode0) {
        AndroidViewHolder androidViewHolder0 = layoutNode0.getInteropViewFactoryHolder$ui_release();
        if(androidViewHolder0 == null) {
            throw androidx.compose.ui.contentcapture.a.y("Required value was null.");
        }
        return (ViewFactoryHolder)androidViewHolder0;
    }

    public static final void b(o o0, w w0, int v, e e0, androidx.lifecycle.F f0, androidx.savedstate.k k0, LayoutDirection layoutDirection0, F f1) {
        Updater.set-impl(o0, f1, g.Companion.getSetResolvedCompositionLocals());
        Updater.set-impl(o0, w0, AndroidView_androidKt.updateViewHolderParams.1.INSTANCE);
        Updater.set-impl(o0, e0, AndroidView_androidKt.updateViewHolderParams.2.INSTANCE);
        Updater.set-impl(o0, f0, AndroidView_androidKt.updateViewHolderParams.3.INSTANCE);
        Updater.set-impl(o0, k0, AndroidView_androidKt.updateViewHolderParams.4.INSTANCE);
        Updater.set-impl(o0, layoutDirection0, AndroidView_androidKt.updateViewHolderParams.5.INSTANCE);
        U7.p p0 = g.Companion.getSetCompositeKeyHash();
        if(((s)o0).getInserting() || !A.areEqual(((s)o0).rememberedValue(), v)) {
            z.w(v, ((s)o0), v, p0);
        }
    }

    public static final l getNoOpUpdate() {
        return AndroidView_androidKt.a;
    }
}

