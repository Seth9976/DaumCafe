package androidx.compose.material3;

import U7.a;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.material3.internal.AnchoredDraggableKt;
import androidx.compose.material3.internal.AnchoredDraggableState;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.i;
import androidx.compose.runtime.u1;
import androidx.compose.ui.d;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.t;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.w;
import com.google.common.base.z;
import g0.c;
import g0.e;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public abstract class SwipeToDismissBoxKt {
    public static final float a;

    static {
        SwipeToDismissBoxKt.a = 125.0f;
    }

    public static final void SwipeToDismissBox(SwipeToDismissBoxState swipeToDismissBoxState0, q q0, w w0, boolean z, boolean z1, boolean z2, q q1, o o0, int v, int v1) {
        boolean z7;
        boolean z6;
        w w2;
        t t1;
        boolean z5;
        boolean z4;
        boolean z3;
        w w1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0xE80128AD);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(swipeToDismissBoxState0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
            w1 = w0;
        }
        else if((v & 0x180) == 0) {
            w1 = w0;
            v2 |= (((s)o1).changed(w1) ? 0x100 : 0x80);
        }
        else {
            w1 = w0;
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
            z3 = z;
        }
        else if((v & 0xC00) == 0) {
            z3 = z;
            v2 |= (((s)o1).changed(z3) ? 0x800 : 0x400);
        }
        else {
            z3 = z;
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
            z4 = z1;
        }
        else if((v & 0x6000) == 0) {
            z4 = z1;
            v2 |= (((s)o1).changed(z4) ? 0x4000 : 0x2000);
        }
        else {
            z4 = z1;
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
            z5 = z2;
        }
        else if((v & 0x30000) == 0) {
            z5 = z2;
            v2 |= (((s)o1).changed(z5) ? 0x20000 : 0x10000);
        }
        else {
            z5 = z2;
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0x180000;
        }
        else if((v & 0x180000) == 0) {
            v2 |= (((s)o1).changedInstance(q1) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v2) != 0x92492 || !((s)o1).getSkipping()) {
            if((v1 & 4) != 0) {
                w1 = w.Companion;
            }
            if((v1 & 8) != 0) {
                z3 = true;
            }
            if((v1 & 16) != 0) {
                z4 = true;
            }
            if((v1 & 0x20) != 0) {
                z5 = true;
            }
            s s0 = (s)o1;
            boolean z8 = s0.consume(CompositionLocalsKt.getLocalLayoutDirection()) == LayoutDirection.Rtl;
            Orientation orientation0 = Orientation.Horizontal;
            w w3 = AnchoredDraggableKt.anchoredDraggable$default(w1, swipeToDismissBoxState0.getAnchoredDraggableState$material3_release(), orientation0, z5 && swipeToDismissBoxState0.getCurrentValue() == SwipeToDismissBoxValue.Settled, false, null, 24, null);
            d d0 = g.Companion;
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), true);
            int v3 = k.getCurrentCompositeKeyHash(s0, 0);
            F f0 = s0.getCurrentCompositionLocalMap();
            w w4 = n.materializeModifier(s0, w3);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
            if(s0.getApplier() == null) {
                k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a0);
            }
            else {
                s0.useNode();
            }
            p p0 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
                z.w(v3, s0, v3, p0);
            }
            Updater.set-impl(s0, w4, f1.getSetModifier());
            t t0 = w.Companion;
            w w5 = BoxScopeInstance.INSTANCE.matchParentSize(t0);
            n0 n01 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), d0.getTop(), s0, 0);
            int v4 = k.getCurrentCompositeKeyHash(s0, 0);
            F f2 = s0.getCurrentCompositionLocalMap();
            w w6 = n.materializeModifier(s0, w5);
            Arrangement arrangement0 = Arrangement.INSTANCE;
            a a1 = f1.getConstructor();
            if(s0.getApplier() == null) {
                k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a1);
            }
            else {
                s0.useNode();
            }
            p p1 = z.e(f1, s0, n01, s0, f2);
            if(s0.getInserting()) {
                t1 = t0;
                z.w(v4, s0, v4, p1);
            }
            else {
                t1 = t0;
                if(!A.areEqual(s0.rememberedValue(), v4)) {
                    z.w(v4, s0, v4, p1);
                }
            }
            Updater.set-impl(s0, w6, f1.getSetModifier());
            Y0 y00 = Y0.INSTANCE;
            q0.invoke(y00, s0, ((int)((v2 << 6 & 0x1C00) >> 6 & 0x70 | 6)));
            s0.endNode();
            AnchoredDraggableState anchoredDraggableState0 = swipeToDismissBoxState0.getAnchoredDraggableState$material3_release();
            boolean z9 = s0.changed(z8);
            Object object0 = s0.rememberedValue();
            if(((v2 & 0x1C00) == 0x800 | z9 | ((0xE000 & v2) == 0x4000 ? 1 : 0) | ((v2 & 14) == 4 ? 1 : 0)) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new p(swipeToDismissBoxState0, z3, z8, z4) {
                    final boolean $enableDismissFromEndToStart;
                    final boolean $enableDismissFromStartToEnd;
                    final boolean $isRtl;
                    final SwipeToDismissBoxState $state;

                    {
                        this.$state = swipeToDismissBoxState0;
                        this.$enableDismissFromStartToEnd = z;
                        this.$isRtl = z1;
                        this.$enableDismissFromEndToStart = z2;
                        super(2);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke-GpV2Q24(((g0.A)object0).unbox-impl(), ((c)object1).unbox-impl());
                    }

                    public final Pair invoke-GpV2Q24(long v, long v1) {
                        return kotlin.t.to(AnchoredDraggableKt.DraggableAnchors(new l(this.$isRtl, ((float)g0.A.getWidth-impl(v)), this.$enableDismissFromEndToStart) {
                            final boolean $enableDismissFromEndToStart;
                            final boolean $enableDismissFromStartToEnd;
                            final boolean $isRtl;
                            final float $width;

                            {
                                this.$enableDismissFromStartToEnd = z;
                                this.$isRtl = z1;
                                this.$width = f;
                                this.$enableDismissFromEndToStart = z2;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((androidx.compose.material3.internal.w)object0));
                                return L.INSTANCE;
                            }

                            public final void invoke(androidx.compose.material3.internal.w w0) {
                                w0.at(SwipeToDismissBoxValue.Settled, 0.0f);
                                if(this.$enableDismissFromStartToEnd) {
                                    w0.at(SwipeToDismissBoxValue.StartToEnd, (this.$isRtl ? -this.$width : this.$width));
                                }
                                if(this.$enableDismissFromEndToStart) {
                                    w0.at(SwipeToDismissBoxValue.EndToStart, (this.$isRtl ? this.$width : -this.$width));
                                }
                            }
                        }), this.$state.getTargetValue());
                    }
                };
                s0.updateRememberedValue(object0);
            }
            w w7 = AnchoredDraggableKt.draggableAnchors(t1, anchoredDraggableState0, orientation0, ((p)object0));
            n0 n02 = W0.rowMeasurePolicy(arrangement0.getStart(), d0.getTop(), s0, 0);
            int v5 = k.getCurrentCompositeKeyHash(s0, 0);
            F f3 = s0.getCurrentCompositionLocalMap();
            w w8 = n.materializeModifier(s0, w7);
            a a2 = f1.getConstructor();
            if(s0.getApplier() == null) {
                k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a2);
            }
            else {
                s0.useNode();
            }
            p p2 = z.e(f1, s0, n02, s0, f3);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v5)) {
                z.w(v5, s0, v5, p2);
            }
            Updater.set-impl(s0, w8, f1.getSetModifier());
            q1.invoke(y00, s0, ((int)((v2 >> 9 & 0x1C00) >> 6 & 0x70 | 6)));
            s0.endNode();
            s0.endNode();
            z6 = z5;
            z7 = z3;
            w2 = w1;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w2 = w1;
            z6 = z5;
            z7 = z3;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(swipeToDismissBoxState0, q0, w2, z7, z4, z6, q1, v, v1) {
                final int $$changed;
                final int $$default;
                final q $backgroundContent;
                final q $content;
                final boolean $enableDismissFromEndToStart;
                final boolean $enableDismissFromStartToEnd;
                final boolean $gesturesEnabled;
                final w $modifier;
                final SwipeToDismissBoxState $state;

                {
                    this.$state = swipeToDismissBoxState0;
                    this.$backgroundContent = q0;
                    this.$modifier = w0;
                    this.$enableDismissFromStartToEnd = z;
                    this.$enableDismissFromEndToStart = z1;
                    this.$gesturesEnabled = z2;
                    this.$content = q1;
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
                    SwipeToDismissBoxKt.SwipeToDismissBox(this.$state, this.$backgroundContent, this.$modifier, this.$enableDismissFromStartToEnd, this.$enableDismissFromEndToStart, this.$gesturesEnabled, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final SwipeToDismissBoxState rememberSwipeToDismissBoxState(SwipeToDismissBoxValue swipeToDismissBoxValue0, l l0, l l1, o o0, int v, int v1) {
        if((v1 & 1) != 0) {
            swipeToDismissBoxValue0 = SwipeToDismissBoxValue.Settled;
        }
        if((v1 & 2) != 0) {
            l0 = androidx.compose.material3.SwipeToDismissBoxKt.rememberSwipeToDismissBoxState.1.INSTANCE;
        }
        if((v1 & 4) != 0) {
            l1 = SwipeToDismissBoxDefaults.INSTANCE.getPositionalThreshold(o0, 6);
        }
        e e0 = (e)((s)o0).consume(CompositionLocalsKt.getLocalDensity());
        int v2 = 0;
        i i0 = SwipeToDismissBoxState.Companion.Saver(l0, l1, e0);
        boolean z = (6 ^ v & 14) > 4 && ((s)o0).changed(swipeToDismissBoxValue0) || (v & 6) == 4;
        boolean z1 = ((s)o0).changed(e0);
        int v3 = ((v & 0x70 ^ 0x30) <= 0x20 || !((s)o0).changed(l0)) && (v & 0x30) != 0x20 ? 0 : 1;
        if((v & 0x380 ^ 0x180) > 0x100 && ((s)o0).changed(l1) || (v & 0x180) == 0x100) {
            v2 = 1;
        }
        Object object0 = ((s)o0).rememberedValue();
        if((z | z1 | v3 | v2) != 0 || object0 == o.Companion.getEmpty()) {
            object0 = new a(swipeToDismissBoxValue0, e0, l0, l1) {
                final l $confirmValueChange;
                final e $density;
                final SwipeToDismissBoxValue $initialValue;
                final l $positionalThreshold;

                {
                    this.$initialValue = swipeToDismissBoxValue0;
                    this.$density = e0;
                    this.$confirmValueChange = l0;
                    this.$positionalThreshold = l1;
                    super(0);
                }

                public final SwipeToDismissBoxState invoke() {
                    return new SwipeToDismissBoxState(this.$initialValue, this.$density, this.$confirmValueChange, this.$positionalThreshold);
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }
            };
            ((s)o0).updateRememberedValue(object0);
        }
        return (SwipeToDismissBoxState)RememberSaveableKt.rememberSaveable(new Object[0], i0, null, ((a)object0), ((s)o0), 0, 4);

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.material3.SwipeToDismissBoxKt.rememberSwipeToDismissBoxState.1 extends Lambda implements l {
            public static final androidx.compose.material3.SwipeToDismissBoxKt.rememberSwipeToDismissBoxState.1 INSTANCE;

            static {
                androidx.compose.material3.SwipeToDismissBoxKt.rememberSwipeToDismissBoxState.1.INSTANCE = new androidx.compose.material3.SwipeToDismissBoxKt.rememberSwipeToDismissBoxState.1();
            }

            public androidx.compose.material3.SwipeToDismissBoxKt.rememberSwipeToDismissBoxState.1() {
                super(1);
            }

            public final Boolean invoke(SwipeToDismissBoxValue swipeToDismissBoxValue0) {
                return true;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((SwipeToDismissBoxValue)object0));
            }
        }

    }
}

