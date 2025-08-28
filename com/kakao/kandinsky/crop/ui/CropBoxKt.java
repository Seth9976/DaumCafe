package com.kakao.kandinsky.crop.ui;

import O.i;
import O.j;
import O.l;
import U7.a;
import U7.p;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.W0;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.d;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.input.pointer.H;
import androidx.compose.ui.input.pointer.Q;
import androidx.compose.ui.input.pointer.c;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import com.google.common.base.z;
import com.kakao.kandinsky.crop.contract.TouchCenterPoint;
import com.kakao.kandinsky.crop.contract.TouchCirclePoint;
import com.kakao.kandinsky.crop.contract.TouchDragPoint;
import com.kakao.kandinsky.crop.contract.TouchLinePoint;
import com.kakao.kandinsky.crop.contract.TouchPoint;
import com.kakao.kandinsky.designsystem.common.ModifierKt;
import com.kakao.kandinsky.designsystem.theme.ColorKt;
import com.kakao.kandinsky.designsystem.util.DpExtensionKt;
import com.kakao.kandinsky.gesture.GestureInteraction;
import com.kakao.kandinsky.gesture.GestureInteractionKt;
import com.kakao.kdtracker.KDTracker;
import g0.m;
import g0.q;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.r;

@Metadata(d1 = {"\u0000o\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003*\u0001+\u001A}\u0010\u0010\u001A\u00020\u00072\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0004\u001A\u00020\u00022\u0014\b\u0002\u0010\b\u001A\u000E\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0014\b\u0002\u0010\n\u001A\u000E\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00070\u00052\u0018\u0010\r\u001A\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00070\u000B2\f\u0010\u000F\u001A\b\u0012\u0004\u0012\u00020\u00070\u000EH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001A&\u0010\u0019\u001A\u00020\u0012*\u00020\u00122\u0006\u0010\u0014\u001A\u00020\u00132\u0006\u0010\u0016\u001A\u00020\u0015H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001A8\u0010#\u001A\u00020\u00072\u0006\u0010\u001B\u001A\u00020\u001A2\u0006\u0010\u001D\u001A\u00020\u001C2\u0006\u0010\u001F\u001A\u00020\u001E2\f\u0010 \u001A\b\u0012\u0004\u0012\u00020\u00070\u000EH\u0003ø\u0001\u0000¢\u0006\u0004\b!\u0010\"\u001A@\u0010(\u001A\u00020\u00072\u0006\u0010$\u001A\u00020\u00022\u0006\u0010\u001B\u001A\u00020\u001A2\u0006\u0010\u001D\u001A\u00020\u001C2\u0006\u0010\u001F\u001A\u00020%2\f\u0010 \u001A\b\u0012\u0004\u0012\u00020\u00070\u000EH\u0003ø\u0001\u0000¢\u0006\u0004\b&\u0010\'\u0082\u0002\u0007\n\u0005\b¡\u001E0\u0001¨\u0006-²\u0006\u000E\u0010*\u001A\u00020)8\n@\nX\u008A\u008E\u0002²\u0006\f\u0010,\u001A\u00020+8\nX\u008A\u0084\u0002"}, d2 = {"LO/l;", "cropRect", "", "showGuideLine", "enableDrag", "Lkotlin/Function1;", "", "Lkotlin/L;", "onZoom", "LO/i;", "onMove", "Lkotlin/Function2;", "Lcom/kakao/kandinsky/crop/contract/TouchDragPoint;", "onDrag", "Lkotlin/Function0;", "onFinishInteraction", "CropBox", "(LO/l;ZZLU7/l;LU7/l;LU7/p;LU7/a;Landroidx/compose/runtime/o;II)V", "Landroidx/compose/ui/w;", "Landroidx/compose/ui/graphics/b0;", "color", "Lg0/j;", "strokeWidth", "drawGuide-Hht5A8o", "(Landroidx/compose/ui/w;JF)Landroidx/compose/ui/w;", "drawGuide", "Lg0/m;", "rectOffset", "Lg0/q;", "rectSize", "Lcom/kakao/kandinsky/crop/contract/TouchCirclePoint;", "touchPoint", "onTouch", "DraggableCircle-_wj_83w", "(JJLcom/kakao/kandinsky/crop/contract/TouchCirclePoint;LU7/a;Landroidx/compose/runtime/o;I)V", "DraggableCircle", "dragEnabled", "Lcom/kakao/kandinsky/crop/contract/TouchLinePoint;", "DraggableLine-M_vNNqk", "(ZJJLcom/kakao/kandinsky/crop/contract/TouchLinePoint;LU7/a;Landroidx/compose/runtime/o;I)V", "DraggableLine", "Lcom/kakao/kandinsky/crop/contract/TouchPoint;", "selectedTouchPoint", "com/kakao/kandinsky/crop/ui/CropBoxKt$CropBox$gestureInteraction$2$1", "gestureInteraction", "crop_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class CropBoxKt {
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;
        public static final int[] $EnumSwitchMapping$1;

        static {
            int[] arr_v = new int[TouchCirclePoint.values().length];
            try {
                arr_v[TouchCirclePoint.TopLeft.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[TouchCirclePoint.TopRight.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[TouchCirclePoint.BottomRight.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[TouchCirclePoint.BottomLeft.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            WhenMappings.$EnumSwitchMapping$0 = arr_v;
            int[] arr_v1 = new int[TouchLinePoint.values().length];
            try {
                arr_v1[TouchLinePoint.Top.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v1[TouchLinePoint.Bottom.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v1[TouchLinePoint.Left.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v1[TouchLinePoint.Right.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            WhenMappings.$EnumSwitchMapping$1 = arr_v1;
        }
    }

    public static final void CropBox(l l0, boolean z, boolean z1, U7.l l1, U7.l l2, p p0, a a0, o o0, int v, int v1) {
        U7.l l5;
        U7.l l4;
        boolean z2;
        D0 d01;
        s s0;
        long v5;
        D0 d00;
        U7.l l3;
        int v2;
        A.checkNotNullParameter(l0, "cropRect");
        A.checkNotNullParameter(p0, "onDrag");
        A.checkNotNullParameter(a0, "onFinishInteraction");
        o o1 = ((s)o0).startRestartGroup(0x1D186FAC);
        if((v1 & 1) == 0) {
            v2 = (v & 14) == 0 ? (((s)o1).changed(l0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x70) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x380) == 0) {
            v2 |= (((s)o1).changed(z1) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
            l3 = l1;
        }
        else if((v & 0x1C00) == 0) {
            l3 = l1;
            v2 |= (((s)o1).changedInstance(l3) ? 0x800 : 0x400);
        }
        else {
            l3 = l1;
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
        }
        else if((0xE000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(l2) ? 0x4000 : 0x2000);
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
        }
        else if((0x70000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x20000 : 0x10000);
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0x180000;
        }
        else if((0x380000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x100000 : 0x80000);
        }
        if((0x2DB6DB & v2) != 0x92492 || !((s)o1).getSkipping()) {
            boolean z3 = (v1 & 4) == 0 ? z1 : true;
            if((v1 & 8) != 0) {
                l3 = com.kakao.kandinsky.crop.ui.CropBoxKt.CropBox.1.INSTANCE;
            }
            U7.l l6 = (v1 & 16) == 0 ? l2 : com.kakao.kandinsky.crop.ui.CropBoxKt.CropBox.2.INSTANCE;
            long v3 = DpExtensionKt.toDpSize-Pq9zytI(l0.getSize-NH-jbRc(), o1, 0);
            long v4 = DpExtensionKt.toDpOffset-9KIMszo(l0.getTopLeft-F1C5BW0(), o1, 0);
            ((s)o1).startReplaceGroup(0x1F81A5A0);
            Object object0 = ((s)o1).rememberedValue();
            n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = S1.mutableStateOf$default(TouchCenterPoint.Center, null, 2, null);
                ((s)o1).updateRememberedValue(object0);
            }
            ((s)o1).endReplaceGroup();
            ((s)o1).startReplaceGroup(0x1F81A600);
            Object object1 = ((s)o1).rememberedValue();
            if(object1 == n0.getEmpty()) {
                d00 = (D0)object0;
                v5 = v3;
                object1 = S1.mutableStateOf$default(new GestureInteraction(l3, l6, d00, p0, a0) {
                    final p $onDrag;
                    final a $onFinishInteraction;
                    final U7.l $onMove;
                    final U7.l $onZoom;
                    final D0 $selectedTouchPoint$delegate;

                    {
                        this.$onZoom = l0;
                        this.$onMove = l1;
                        this.$selectedTouchPoint$delegate = d00;
                        this.$onDrag = p0;
                        this.$onFinishInteraction = a0;
                        super();
                    }

                    @Override  // com.kakao.kandinsky.gesture.GestureInteraction
                    public void onDrag-k-4lQ0M(long v) {
                        TouchPoint touchPoint0 = CropBoxKt.access$CropBox$lambda$1(this.$selectedTouchPoint$delegate);
                        L l0 = null;
                        TouchDragPoint touchDragPoint0 = touchPoint0 instanceof TouchDragPoint ? ((TouchDragPoint)touchPoint0) : null;
                        if(touchDragPoint0 != null) {
                            i i0 = i.box-impl(v);
                            this.$onDrag.invoke(i0, touchDragPoint0);
                            l0 = L.INSTANCE;
                        }
                        if(l0 == null) {
                            i i1 = i.box-impl(v);
                            this.$onMove.invoke(i1);
                        }
                    }

                    @Override  // com.kakao.kandinsky.gesture.GestureInteraction
                    public void onFinish() {
                        CropBoxKt.access$CropBox$lambda$2(this.$selectedTouchPoint$delegate, TouchCenterPoint.Center);
                        this.$onFinishInteraction.invoke();
                    }

                    @Override  // com.kakao.kandinsky.gesture.GestureInteraction
                    public void onZoom-3MmeM6k(long v, float f) {
                        this.$onZoom.invoke(f);
                    }
                }, null, 2, null);
                s0 = (s)o1;
                s0.updateRememberedValue(object1);
            }
            else {
                d00 = (D0)object0;
                s0 = (s)o1;
                v5 = v3;
            }
            s0.endReplaceGroup();
            t t0 = w.Companion;
            w w0 = SizeKt.fillMaxSize$default(t0, 0.0f, 1, null);
            W0 w00 = W0.INSTANCE;
            int v6 = W0.$stable;
            w w1 = GestureInteractionKt.gesture(ModifierKt.dim-bw27NRU(w0, b0.copy-wmQWz5c$default(w00.getColorScheme(s0, v6).getScrim-0d7_KjU(), 0.8f, 0.0f, 0.0f, 0.0f, 14, null), l0), CropBoxKt.CropBox$lambda$4(((D0)object1)));
            d d0 = g.Companion;
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v7 = k.getCurrentCompositeKeyHash(s0, 0);
            F f0 = s0.getCurrentCompositionLocalMap();
            w w2 = androidx.compose.ui.n.materializeModifier(s0, w1);
            f f1 = androidx.compose.ui.node.g.Companion;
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
            p p1 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v7)) {
                z.w(v7, s0, v7, p1);
            }
            Updater.set-impl(s0, w2, f1.getSetModifier());
            BoxScopeInstance boxScopeInstance0 = BoxScopeInstance.INSTANCE;
            s0.startReplaceGroup(0xE8960DA);
            if(z) {
                BoxKt.Box(CropBoxKt.drawGuide-Hht5A8o(OffsetKt.offset-VpY3zN4(SizeKt.size-6HolHcs(boxScopeInstance0.align(t0, d0.getTopStart()), v5), m.getX-D9Ej5fM(v4), m.getY-D9Ej5fM(v4)), b0.copy-wmQWz5c$default(w00.getColorScheme(s0, v6).getSecondary-0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, null), 0.5f), s0, 0);
            }
            s0.endReplaceGroup();
            s0.startReplaceGroup(0xE896248);
            for(Object object2: TouchLinePoint.getEntries()) {
                TouchLinePoint touchLinePoint0 = (TouchLinePoint)object2;
                s0.startReplaceGroup(1428009192);
                boolean z4 = s0.changed(touchLinePoint0);
                Object object3 = s0.rememberedValue();
                if(z4 || object3 == o.Companion.getEmpty()) {
                    d01 = d00;
                    object3 = new a(touchLinePoint0, d01) {
                        final TouchLinePoint $it;
                        final D0 $selectedTouchPoint$delegate;

                        {
                            this.$it = touchLinePoint0;
                            this.$selectedTouchPoint$delegate = d00;
                            super(0);
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            this.invoke();
                            return L.INSTANCE;
                        }

                        public final void invoke() {
                            KDTracker.clickEvent$default(KDTracker.INSTANCE, "crop-tab", "crop-degree", null, null, 12, null);
                            CropBoxKt.access$CropBox$lambda$2(this.$selectedTouchPoint$delegate, this.$it);
                        }
                    };
                    s0.updateRememberedValue(object3);
                }
                else {
                    d01 = d00;
                }
                s0.endReplaceGroup();
                CropBoxKt.DraggableLine-M_vNNqk(z3, v4, v5, touchLinePoint0, ((a)object3), s0, v2 >> 6 & 14);
                d00 = d01;
            }
            s0.endReplaceGroup();
            s0.startReplaceGroup(0x1F81AC0E);
            if(z3) {
                for(Object object4: TouchCirclePoint.getEntries()) {
                    TouchCirclePoint touchCirclePoint0 = (TouchCirclePoint)object4;
                    s0.startReplaceGroup(1428009586);
                    boolean z5 = s0.changed(touchCirclePoint0);
                    Object object5 = s0.rememberedValue();
                    if(z5 || object5 == o.Companion.getEmpty()) {
                        object5 = new a(touchCirclePoint0, d00) {
                            final TouchCirclePoint $it;
                            final D0 $selectedTouchPoint$delegate;

                            {
                                this.$it = touchCirclePoint0;
                                this.$selectedTouchPoint$delegate = d00;
                                super(0);
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                this.invoke();
                                return L.INSTANCE;
                            }

                            public final void invoke() {
                                KDTracker.clickEvent$default(KDTracker.INSTANCE, "crop-tab", "crop-degree", null, null, 12, null);
                                CropBoxKt.access$CropBox$lambda$2(this.$selectedTouchPoint$delegate, this.$it);
                            }
                        };
                        s0.updateRememberedValue(object5);
                    }
                    s0.endReplaceGroup();
                    CropBoxKt.DraggableCircle-_wj_83w(v4, v5, touchCirclePoint0, ((a)object5), s0, 0);
                }
            }
            boolean z6 = !z.B(s0);
            l4 = l3;
            z2 = z3;
            l5 = l6;
        }
        else {
            ((s)o1).skipToGroupEnd();
            z2 = z1;
            l4 = l3;
            l5 = l2;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(l0, z, z2, l4, l5, p0, a0, v, v1) {
                final int $$changed;
                final int $$default;
                final l $cropRect;
                final boolean $enableDrag;
                final p $onDrag;
                final a $onFinishInteraction;
                final U7.l $onMove;
                final U7.l $onZoom;
                final boolean $showGuideLine;

                {
                    this.$cropRect = l0;
                    this.$showGuideLine = z;
                    this.$enableDrag = z1;
                    this.$onZoom = l1;
                    this.$onMove = l2;
                    this.$onDrag = p0;
                    this.$onFinishInteraction = a0;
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
                    CropBoxKt.CropBox(this.$cropRect, this.$showGuideLine, this.$enableDrag, this.$onZoom, this.$onMove, this.$onDrag, this.$onFinishInteraction, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class com.kakao.kandinsky.crop.ui.CropBoxKt.CropBox.1 extends Lambda implements U7.l {
            public static final com.kakao.kandinsky.crop.ui.CropBoxKt.CropBox.1 INSTANCE;

            static {
                com.kakao.kandinsky.crop.ui.CropBoxKt.CropBox.1.INSTANCE = new com.kakao.kandinsky.crop.ui.CropBoxKt.CropBox.1();
            }

            public com.kakao.kandinsky.crop.ui.CropBoxKt.CropBox.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Number)object0).floatValue());
                return L.INSTANCE;
            }

            public final void invoke(float f) {
            }
        }


        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class com.kakao.kandinsky.crop.ui.CropBoxKt.CropBox.2 extends Lambda implements U7.l {
            public static final com.kakao.kandinsky.crop.ui.CropBoxKt.CropBox.2 INSTANCE;

            static {
                com.kakao.kandinsky.crop.ui.CropBoxKt.CropBox.2.INSTANCE = new com.kakao.kandinsky.crop.ui.CropBoxKt.CropBox.2();
            }

            public com.kakao.kandinsky.crop.ui.CropBoxKt.CropBox.2() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke-k-4lQ0M(((i)object0).unbox-impl());
                return L.INSTANCE;
            }

            public final void invoke-k-4lQ0M(long v) {
            }
        }

    }

    private static final TouchPoint CropBox$lambda$1(D0 d00) {
        return (TouchPoint)d00.getValue();
    }

    private static final void CropBox$lambda$2(D0 d00, TouchPoint touchPoint0) {
        d00.setValue(touchPoint0);
    }

    private static final com.kakao.kandinsky.crop.ui.CropBoxKt.CropBox.gestureInteraction.2.1 CropBox$lambda$4(D0 d00) {
        return (com.kakao.kandinsky.crop.ui.CropBoxKt.CropBox.gestureInteraction.2.1)d00.getValue();
    }

    private static final void DraggableCircle-_wj_83w(long v, long v1, TouchCirclePoint touchCirclePoint0, a a0, o o0, int v2) {
        long v6;
        o o1 = ((s)o0).startRestartGroup(-1081370465);
        int v3 = (v2 & 14) == 0 ? (((s)o1).changed(v) ? 4 : 2) | v2 : v2;
        if((v2 & 0x70) == 0) {
            v3 |= (((s)o1).changed(v1) ? 0x20 : 16);
        }
        if((v2 & 0x380) == 0) {
            v3 |= (((s)o1).changed(touchCirclePoint0) ? 0x100 : 0x80);
        }
        if((v2 & 0x1C00) == 0) {
            v3 |= (((s)o1).changedInstance(a0) ? 0x800 : 0x400);
        }
        if((v3 & 5851) != 1170 || !((s)o1).getSkipping()) {
            long v4 = ColorKt.getShadow(W0.INSTANCE.getColorScheme(o1, W0.$stable));
            long v5 = W0.INSTANCE.getColorScheme(o1, W0.$stable).getOnBackground-0d7_KjU();
            switch(WhenMappings.$EnumSwitchMapping$0[touchCirclePoint0.ordinal()]) {
                case 1: {
                    v6 = v;
                    break;
                }
                case 2: {
                    v6 = g0.k.DpOffset-YgX7TsA(q.getWidth-D9Ej5fM(v1) + m.getX-D9Ej5fM(v), m.getY-D9Ej5fM(v));
                    break;
                }
                case 3: {
                    v6 = g0.k.DpOffset-YgX7TsA(q.getWidth-D9Ej5fM(v1) + m.getX-D9Ej5fM(v), q.getHeight-D9Ej5fM(v1) + m.getY-D9Ej5fM(v));
                    break;
                }
                case 4: {
                    v6 = g0.k.DpOffset-YgX7TsA(m.getX-D9Ej5fM(v), q.getHeight-D9Ej5fM(v1) + m.getY-D9Ej5fM(v));
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
            w w0 = OffsetKt.offset-VpY3zN4(SizeKt.size-3ABfNKs(w.Companion, 48.0f), m.getX-D9Ej5fM(v6) - 24.0f, m.getY-D9Ej5fM(v6) - 24.0f);
            ((s)o1).startReplaceGroup(0x2BFE6E7B);
            Object object0 = ((s)o1).rememberedValue();
            if((v3 & 0x1C00) == 0x800 || object0 == o.Companion.getEmpty()) {
                object0 = new p(a0, null) {
                    final a $onTouch;
                    private Object L$0;
                    int label;

                    {
                        this.$onTouch = a0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        kotlin.coroutines.d d1 = new com.kakao.kandinsky.crop.ui.CropBoxKt.DraggableCircle.1.1(this.$onTouch, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    public final Object invoke(H h0, kotlin.coroutines.d d0) {
                        return ((com.kakao.kandinsky.crop.ui.CropBoxKt.DraggableCircle.1.1)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((H)object0), ((kotlin.coroutines.d)object1));
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                H h0 = (H)this.L$0;
                                com.kakao.kandinsky.crop.ui.CropBoxKt.DraggableCircle.1.1.1 cropBoxKt$DraggableCircle$1$1$10 = new p(null) {
                                    final a $onTouch;
                                    private Object L$0;
                                    int label;

                                    {
                                        this.$onTouch = a0;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                        kotlin.coroutines.d d1 = new com.kakao.kandinsky.crop.ui.CropBoxKt.DraggableCircle.1.1.1(this.$onTouch, d0);
                                        d1.L$0 = object0;
                                        return d1;
                                    }

                                    public final Object invoke(c c0, kotlin.coroutines.d d0) {
                                        return ((com.kakao.kandinsky.crop.ui.CropBoxKt.DraggableCircle.1.1.1)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        return this.invoke(((c)object0), ((kotlin.coroutines.d)object1));
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                        switch(this.label) {
                                            case 0: {
                                                r.throwOnFailure(object0);
                                                this.label = 1;
                                                if(TapGestureDetectorKt.awaitFirstDown$default(((c)this.L$0), false, null, this, 3, null) == object1) {
                                                    return object1;
                                                }
                                                break;
                                            }
                                            case 1: {
                                                r.throwOnFailure(object0);
                                                break;
                                            }
                                            default: {
                                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                            }
                                        }
                                        this.$onTouch.invoke();
                                        return L.INSTANCE;
                                    }
                                };
                                this.label = 1;
                                return ForEachGestureKt.awaitEachGesture(h0, cropBoxKt$DraggableCircle$1$1$10, this) == object1 ? object1 : L.INSTANCE;
                            }
                            case 1: {
                                r.throwOnFailure(object0);
                                return L.INSTANCE;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                    }
                };
                ((s)o1).updateRememberedValue(object0);
            }
            ((s)o1).endReplaceGroup();
            w w1 = PaddingKt.padding-3ABfNKs(Q.pointerInput(w0, null, ((p)object0)), 14.0f);
            ((s)o1).startReplaceGroup(0x2BFE6F30);
            boolean z = ((s)o1).changed(v4);
            boolean z1 = ((s)o1).changed(v5);
            Object object1 = ((s)o1).rememberedValue();
            if((z | z1) != 0 || object1 == o.Companion.getEmpty()) {
                object1 = new U7.l(v4, v5) {
                    final long $borderColor;
                    final long $fillColor;

                    {
                        this.$borderColor = v;
                        this.$fillColor = v1;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((DrawScope)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(DrawScope drawScope0) {
                        A.checkNotNullParameter(drawScope0, "$this$drawBehind");
                        DrawScope.drawCircle-VaOC9Bg$default(drawScope0, this.$borderColor, 0.0f, 0L, 0.0f, null, null, 0, 0x7E, null);
                        float f = O.r.getMinDimension-impl(drawScope0.getSize-NH-jbRc());
                        float f1 = drawScope0.toPx-0680j_4(1.0f);
                        DrawScope.drawCircle-VaOC9Bg$default(drawScope0, this.$fillColor, f / 2.0f - f1, 0L, 0.0f, null, null, 0, 0x7C, null);
                    }
                };
                ((s)o1).updateRememberedValue(object1);
            }
            ((s)o1).endReplaceGroup();
            BoxKt.Box(androidx.compose.ui.draw.i.drawBehind(w1, ((U7.l)object1)), ((s)o1), 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(v, v1, touchCirclePoint0, a0, v2) {
                final int $$changed;
                final a $onTouch;
                final long $rectOffset;
                final long $rectSize;
                final TouchCirclePoint $touchPoint;

                {
                    this.$rectOffset = v;
                    this.$rectSize = v1;
                    this.$touchPoint = touchCirclePoint0;
                    this.$onTouch = a0;
                    this.$$changed = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    CropBoxKt.access$DraggableCircle-_wj_83w(this.$rectOffset, this.$rectSize, this.$touchPoint, this.$onTouch, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    private static final void DraggableLine-M_vNNqk(boolean z, long v, long v1, TouchLinePoint touchLinePoint0, a a0, o o0, int v2) {
        w w1;
        w w0;
        o o1 = ((s)o0).startRestartGroup(0x3706C103);
        int v3 = (v2 & 14) == 0 ? (((s)o1).changed(z) ? 4 : 2) | v2 : v2;
        if((v2 & 0x70) == 0) {
            v3 |= (((s)o1).changed(v) ? 0x20 : 16);
        }
        if((v2 & 0x380) == 0) {
            v3 |= (((s)o1).changed(v1) ? 0x100 : 0x80);
        }
        if((v2 & 0x1C00) == 0) {
            v3 |= (((s)o1).changed(touchLinePoint0) ? 0x800 : 0x400);
        }
        if((v2 & 0xE000) == 0) {
            v3 |= (((s)o1).changedInstance(a0) ? 0x4000 : 0x2000);
        }
        if((0xB6DB & v3) != 9362 || !((s)o1).getSkipping()) {
            int[] arr_v = WhenMappings.$EnumSwitchMapping$1;
            switch(arr_v[touchLinePoint0.ordinal()]) {
                case 1: {
                    w0 = OffsetKt.offset-VpY3zN4(w.Companion, m.getX-D9Ej5fM(v) - 1.0f, m.getY-D9Ej5fM(v) - 25.0f);
                    break;
                }
                case 2: {
                    w0 = OffsetKt.offset-VpY3zN4(w.Companion, m.getX-D9Ej5fM(v) - 1.0f, q.getHeight-D9Ej5fM(v1) + m.getY-D9Ej5fM(v) - 25.0f);
                    break;
                }
                case 3: {
                    w0 = OffsetKt.offset-VpY3zN4(w.Companion, m.getX-D9Ej5fM(v) - 25.0f, m.getY-D9Ej5fM(v) - 1.0f);
                    break;
                }
                case 4: {
                    w0 = OffsetKt.offset-VpY3zN4(w.Companion, q.getWidth-D9Ej5fM(v1) + m.getX-D9Ej5fM(v) - 25.0f, m.getY-D9Ej5fM(v) - 1.0f);
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
            switch(arr_v[touchLinePoint0.ordinal()]) {
                case 1: 
                case 2: {
                    w1 = SizeKt.size-VpY3zN4(w.Companion, q.getWidth-D9Ej5fM(v1) + 2.0f, 50.0f);
                    break;
                }
                case 3: 
                case 4: {
                    w1 = SizeKt.size-VpY3zN4(w.Companion, 50.0f, q.getHeight-D9Ej5fM(v1) + 2.0f);
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
            w w2 = w0.then(w1);
            Boolean boolean0 = Boolean.valueOf(z);
            ((s)o1).startReplaceGroup(0x354952F8);
            Object object0 = ((s)o1).rememberedValue();
            if((((0xE000 & v3) == 0x4000 ? 1 : 0) | ((v3 & 14) == 4 ? 1 : 0)) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new p(z, a0, null) {
                    final boolean $dragEnabled;
                    final a $onTouch;
                    private Object L$0;
                    int label;

                    {
                        this.$dragEnabled = z;
                        this.$onTouch = a0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        kotlin.coroutines.d d1 = new com.kakao.kandinsky.crop.ui.CropBoxKt.DraggableLine.modifier.1.1(this.$dragEnabled, this.$onTouch, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    public final Object invoke(H h0, kotlin.coroutines.d d0) {
                        return ((com.kakao.kandinsky.crop.ui.CropBoxKt.DraggableLine.modifier.1.1)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((H)object0), ((kotlin.coroutines.d)object1));
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                H h0 = (H)this.L$0;
                                if(!this.$dragEnabled) {
                                    return L.INSTANCE;
                                }
                                com.kakao.kandinsky.crop.ui.CropBoxKt.DraggableLine.modifier.1.1.1 cropBoxKt$DraggableLine$modifier$1$1$10 = new p(null) {
                                    final a $onTouch;
                                    private Object L$0;
                                    int label;

                                    {
                                        this.$onTouch = a0;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                        kotlin.coroutines.d d1 = new com.kakao.kandinsky.crop.ui.CropBoxKt.DraggableLine.modifier.1.1.1(this.$onTouch, d0);
                                        d1.L$0 = object0;
                                        return d1;
                                    }

                                    public final Object invoke(c c0, kotlin.coroutines.d d0) {
                                        return ((com.kakao.kandinsky.crop.ui.CropBoxKt.DraggableLine.modifier.1.1.1)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        return this.invoke(((c)object0), ((kotlin.coroutines.d)object1));
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                        switch(this.label) {
                                            case 0: {
                                                r.throwOnFailure(object0);
                                                this.label = 1;
                                                if(TapGestureDetectorKt.awaitFirstDown$default(((c)this.L$0), false, null, this, 3, null) == object1) {
                                                    return object1;
                                                }
                                                break;
                                            }
                                            case 1: {
                                                r.throwOnFailure(object0);
                                                break;
                                            }
                                            default: {
                                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                            }
                                        }
                                        this.$onTouch.invoke();
                                        return L.INSTANCE;
                                    }
                                };
                                this.label = 1;
                                return ForEachGestureKt.awaitEachGesture(h0, cropBoxKt$DraggableLine$modifier$1$1$10, this) == object1 ? object1 : L.INSTANCE;
                            }
                            case 1: {
                                r.throwOnFailure(object0);
                                return L.INSTANCE;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                    }
                };
                ((s)o1).updateRememberedValue(object0);
            }
            ((s)o1).endReplaceGroup();
            w w3 = Q.pointerInput(w2, boolean0, ((p)object0));
            long v4 = W0.INSTANCE.getColorScheme(((s)o1), W0.$stable).getOnBackground-0d7_KjU();
            ((s)o1).startReplaceGroup(0x354953FA);
            boolean z1 = ((s)o1).changed(v4);
            Object object1 = ((s)o1).rememberedValue();
            if(((v3 & 0x1C00) == 0x800 | z1) != 0 || object1 == o.Companion.getEmpty()) {
                object1 = new U7.l(touchLinePoint0, v4, 2.0f) {
                    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
                    public final class com.kakao.kandinsky.crop.ui.CropBoxKt.DraggableLine.1.1.WhenMappings {
                        public static final int[] $EnumSwitchMapping$0;

                        static {
                            int[] arr_v = new int[TouchLinePoint.values().length];
                            try {
                                arr_v[TouchLinePoint.Top.ordinal()] = 1;
                            }
                            catch(NoSuchFieldError unused_ex) {
                            }
                            try {
                                arr_v[TouchLinePoint.Bottom.ordinal()] = 2;
                            }
                            catch(NoSuchFieldError unused_ex) {
                            }
                            try {
                                arr_v[TouchLinePoint.Left.ordinal()] = 3;
                            }
                            catch(NoSuchFieldError unused_ex) {
                            }
                            try {
                                arr_v[TouchLinePoint.Right.ordinal()] = 4;
                            }
                            catch(NoSuchFieldError unused_ex) {
                            }
                            com.kakao.kandinsky.crop.ui.CropBoxKt.DraggableLine.1.1.WhenMappings.$EnumSwitchMapping$0 = arr_v;
                        }
                    }

                    final long $lineColor;
                    final float $lineRadius;
                    final TouchLinePoint $touchPoint;

                    {
                        this.$touchPoint = touchLinePoint0;
                        this.$lineColor = v;
                        this.$lineRadius = f;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((DrawScope)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(DrawScope drawScope0) {
                        long v1;
                        long v;
                        A.checkNotNullParameter(drawScope0, "$this$Canvas");
                        int[] arr_v = com.kakao.kandinsky.crop.ui.CropBoxKt.DraggableLine.1.1.WhenMappings.$EnumSwitchMapping$0;
                        switch(arr_v[this.$touchPoint.ordinal()]) {
                            case 1: 
                            case 2: {
                                v = j.Offset(0.0f, O.r.getHeight-impl(drawScope0.getSize-NH-jbRc()) / 2.0f);
                                break;
                            }
                            case 3: 
                            case 4: {
                                v = j.Offset(O.r.getWidth-impl(drawScope0.getSize-NH-jbRc()) / 2.0f, 0.0f);
                                break;
                            }
                            default: {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        switch(arr_v[this.$touchPoint.ordinal()]) {
                            case 1: 
                            case 2: {
                                v1 = j.Offset(O.r.getWidth-impl(drawScope0.getSize-NH-jbRc()), O.r.getHeight-impl(drawScope0.getSize-NH-jbRc()) / 2.0f);
                                break;
                            }
                            case 3: 
                            case 4: {
                                v1 = j.Offset(O.r.getWidth-impl(drawScope0.getSize-NH-jbRc()) / 2.0f, O.r.getHeight-impl(drawScope0.getSize-NH-jbRc()));
                                break;
                            }
                            default: {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        float f = drawScope0.toPx-0680j_4(this.$lineRadius);
                        DrawScope.drawLine-NGM6Ib0$default(drawScope0, this.$lineColor, v, v1, f, 0, null, 0.0f, null, 0, 0x1F0, null);
                    }
                };
                ((s)o1).updateRememberedValue(object1);
            }
            ((s)o1).endReplaceGroup();
            CanvasKt.Canvas(w3, ((U7.l)object1), ((s)o1), 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(z, v, v1, touchLinePoint0, a0, v2) {
                final int $$changed;
                final boolean $dragEnabled;
                final a $onTouch;
                final long $rectOffset;
                final long $rectSize;
                final TouchLinePoint $touchPoint;

                {
                    this.$dragEnabled = z;
                    this.$rectOffset = v;
                    this.$rectSize = v1;
                    this.$touchPoint = touchLinePoint0;
                    this.$onTouch = a0;
                    this.$$changed = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    CropBoxKt.access$DraggableLine-M_vNNqk(this.$dragEnabled, this.$rectOffset, this.$rectSize, this.$touchPoint, this.$onTouch, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final TouchPoint access$CropBox$lambda$1(D0 d00) {
        return CropBoxKt.CropBox$lambda$1(d00);
    }

    public static final void access$CropBox$lambda$2(D0 d00, TouchPoint touchPoint0) {
        CropBoxKt.CropBox$lambda$2(d00, touchPoint0);
    }

    public static final void access$DraggableCircle-_wj_83w(long v, long v1, TouchCirclePoint touchCirclePoint0, a a0, o o0, int v2) {
        CropBoxKt.DraggableCircle-_wj_83w(v, v1, touchCirclePoint0, a0, o0, v2);
    }

    public static final void access$DraggableLine-M_vNNqk(boolean z, long v, long v1, TouchLinePoint touchLinePoint0, a a0, o o0, int v2) {
        CropBoxKt.DraggableLine-M_vNNqk(z, v, v1, touchLinePoint0, a0, o0, v2);
    }

    private static final w drawGuide-Hht5A8o(w w0, long v, float f) {
        return androidx.compose.ui.draw.i.drawBehind(w0, new U7.l(f, v) {
            final long $color;
            final float $strokeWidth;

            {
                this.$strokeWidth = f;
                this.$color = v;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((DrawScope)object0));
                return L.INSTANCE;
            }

            public final void invoke(DrawScope drawScope0) {
                A.checkNotNullParameter(drawScope0, "$this$drawBehind");
                float f = drawScope0.toPx-0680j_4(this.$strokeWidth);
                long v = this.$color;
                for(int v1 = 0; v1 < 2; ++v1) {
                    float f1 = O.r.getHeight-impl(drawScope0.getSize-NH-jbRc()) * ((float)(v1 + 1)) / 3.0f;
                    DrawScope.drawLine-NGM6Ib0$default(drawScope0, v, j.Offset(0.0f, f1), j.Offset(O.r.getWidth-impl(drawScope0.getSize-NH-jbRc()), f1), f, 0, null, 0.0f, null, 0, 0x1F0, null);
                    float f2 = O.r.getWidth-impl(drawScope0.getSize-NH-jbRc()) * ((float)(v1 + 1)) / 3.0f;
                    DrawScope.drawLine-NGM6Ib0$default(drawScope0, v, j.Offset(f2, 0.0f), j.Offset(f2, O.r.getHeight-impl(drawScope0.getSize-NH-jbRc())), f, 0, null, 0.0f, null, 0, 0x1F0, null);
                }
            }
        });
    }
}

