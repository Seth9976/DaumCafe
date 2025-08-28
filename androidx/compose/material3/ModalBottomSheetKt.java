package androidx.compose.material3;

import B.e;
import U7.a;
import U7.p;
import U7.q;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.E0;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.gestures.D;
import androidx.compose.foundation.gestures.DraggableKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.C;
import androidx.compose.foundation.layout.H;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.layout.p1;
import androidx.compose.material3.internal.AnchoredDraggableKt;
import androidx.compose.material3.internal.AnchoredDraggableState;
import androidx.compose.material3.internal.E;
import androidx.compose.material3.internal.v;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.K1;
import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.graphics.x0;
import androidx.compose.ui.input.pointer.Q;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.w;
import com.google.common.base.z;
import g0.c;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.r;
import kotlin.t;
import kotlinx.coroutines.V;
import kotlinx.coroutines.l;

public abstract class ModalBottomSheetKt {
    public static final float a;
    public static final float b;
    public static final long c;

    static {
        ModalBottomSheetKt.a = 48.0f;
        ModalBottomSheetKt.b = 24.0f;
        ModalBottomSheetKt.c = K1.TransformOrigin(0.5f, 0.0f);
    }

    public static final void ModalBottomSheet-dYc4hso(a a0, w w0, SheetState sheetState0, float f, w1 w10, long v, long v1, float f1, long v2, p p0, p p1, i1 i10, q q0, o o0, int v3, int v4, int v5) {
        long v12;
        float f3;
        long v11;
        float f2;
        w w2;
        SheetState sheetState1;
        i1 i11;
        p p3;
        p p2;
        long v10;
        w1 w11;
        long v23;
        boolean z;
        float f7;
        p p5;
        float f5;
        w1 w12;
        int v17;
        float f4;
        int v16;
        i1 i12;
        p p4;
        long v15;
        long v14;
        long v13;
        SheetState sheetState2;
        p p7;
        long v20;
        long v19;
        long v18;
        SheetState sheetState4;
        w1 w14;
        w1 w13;
        SheetState sheetState3;
        w w4;
        int v8;
        int v7;
        w w1;
        int v6;
        o o1 = ((s)o0).startRestartGroup(0x7F1EB8B9);
        if((v5 & 1) == 0) {
            v6 = (v3 & 6) == 0 ? (((s)o1).changedInstance(a0) ? 4 : 2) | v3 : v3;
        }
        else {
            v6 = v3 | 6;
        }
        if((v5 & 2) != 0) {
            v6 |= 0x30;
            w1 = w0;
        }
        else if((v3 & 0x30) == 0) {
            w1 = w0;
            v6 |= (((s)o1).changed(w1) ? 0x20 : 16);
        }
        else {
            w1 = w0;
        }
        if((v3 & 0x180) == 0) {
            v6 |= ((v5 & 4) != 0 || !((s)o1).changed(sheetState0) ? 0x80 : 0x100);
        }
        if((v5 & 8) != 0) {
            v6 |= 0xC00;
        }
        else if((v3 & 0xC00) == 0) {
            v6 |= (((s)o1).changed(f) ? 0x800 : 0x400);
        }
        if((v3 & 0x6000) == 0) {
            v6 |= ((v5 & 16) != 0 || !((s)o1).changed(w10) ? 0x2000 : 0x4000);
        }
        if((0x30000 & v3) == 0) {
            if((v5 & 0x20) == 0) {
                v7 = v5 & 2;
                v8 = ((s)o1).changed(v) ? 0x20000 : 0x10000;
            }
            else {
                v7 = v5 & 2;
                v8 = 0x10000;
            }
            v6 |= v8;
        }
        else {
            v7 = v5 & 2;
        }
        if((0x180000 & v3) == 0) {
            v6 |= ((v5 & 0x40) != 0 || !((s)o1).changed(v1) ? 0x80000 : 0x100000);
        }
        if((v5 & 0x80) != 0) {
            v6 |= 0xC00000;
        }
        else if((0xC00000 & v3) == 0) {
            v6 |= (((s)o1).changed(f1) ? 0x800000 : 0x400000);
        }
        if((0x6000000 & v3) == 0) {
            v6 |= ((v5 & 0x100) != 0 || !((s)o1).changed(v2) ? 0x2000000 : 0x4000000);
        }
        if((v5 & 0x200) != 0) {
            v6 |= 0x30000000;
        }
        else if((0x30000000 & v3) == 0) {
            v6 |= (((s)o1).changedInstance(p0) ? 0x20000000 : 0x10000000);
        }
        int v9 = (v4 & 6) == 0 ? ((v5 & 0x400) != 0 || !((s)o1).changedInstance(p1) ? 2 : 4) | v4 : v4;
        if((v5 & 0x800) != 0) {
            v9 |= 0x30;
        }
        else if((v4 & 0x30) == 0) {
            v9 |= (((s)o1).changed(i10) ? 0x20 : 16);
        }
        if((v5 & 0x1000) != 0) {
            v9 |= 0x180;
        }
        else if((v4 & 0x180) == 0) {
            v9 |= (((s)o1).changedInstance(q0) ? 0x100 : 0x80);
        }
        if((306783379 & v6) != 306783378 || (v9 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            s s0 = (s)o1;
            s0.startDefaults();
            if((v3 & 1) == 0 || s0.getDefaultsInvalid()) {
                w w3 = v7 == 0 ? w1 : w.Companion;
                if((v5 & 4) == 0) {
                    w4 = w3;
                    sheetState3 = sheetState0;
                }
                else {
                    w4 = w3;
                    sheetState3 = ModalBottomSheetKt.rememberModalBottomSheetState(false, null, s0, 0, 3);
                    v6 &= -897;
                }
                f4 = (v5 & 8) == 0 ? f : BottomSheetDefaults.INSTANCE.getSheetMaxWidth-D9Ej5fM();
                if((v5 & 16) == 0) {
                    w13 = w10;
                }
                else {
                    w13 = BottomSheetDefaults.INSTANCE.getExpandedShape(s0, 6);
                    v6 &= 0xFFFF1FFF;
                }
                if((v5 & 0x20) == 0) {
                    w14 = w13;
                    sheetState4 = sheetState3;
                    v18 = v;
                }
                else {
                    v6 &= 0xFFF8FFFF;
                    w14 = w13;
                    sheetState4 = sheetState3;
                    v18 = BottomSheetDefaults.INSTANCE.getContainerColor(s0, 6);
                }
                if((v5 & 0x40) == 0) {
                    v19 = v1;
                }
                else {
                    v19 = I.contentColorFor-ek8zF_U(v18, s0, v6 >> 15 & 14);
                    v6 &= 0xFFC7FFFF;
                }
                float f6 = (v5 & 0x80) == 0 ? f1 : 0.0f;
                if((v5 & 0x100) == 0) {
                    v20 = v2;
                }
                else {
                    v20 = BottomSheetDefaults.INSTANCE.getScrimColor(s0, 6);
                    v6 &= 0xF1FFFFFF;
                }
                p p6 = (v5 & 0x200) == 0 ? p0 : P.INSTANCE.getLambda-1$material3_release();
                if((v5 & 0x400) == 0) {
                    p7 = p1;
                }
                else {
                    p7 = androidx.compose.material3.ModalBottomSheetKt.ModalBottomSheet.1.INSTANCE;
                    v9 &= -15;
                }
                if((v5 & 0x800) == 0) {
                    sheetState2 = sheetState4;
                    i12 = i10;
                    v16 = v6;
                    p4 = p7;
                    f5 = f6;
                    v17 = v9;
                    v15 = v20;
                }
                else {
                    i12 = b1.INSTANCE.getProperties();
                    v16 = v6;
                    p4 = p7;
                    f5 = f6;
                    v17 = v9;
                    v15 = v20;
                    sheetState2 = sheetState4;
                }
                w12 = w14;
                p5 = p6;
                v13 = v18;
                v14 = v19;
                w1 = w4;
            }
            else {
                s0.skipToGroupEnd();
                if((v5 & 4) != 0) {
                    v6 &= -897;
                }
                if((v5 & 16) != 0) {
                    v6 &= 0xFFFF1FFF;
                }
                if((v5 & 0x20) != 0) {
                    v6 &= 0xFFF8FFFF;
                }
                if((v5 & 0x40) != 0) {
                    v6 &= 0xFFC7FFFF;
                }
                if((v5 & 0x100) != 0) {
                    v6 &= 0xF1FFFFFF;
                }
                if((v5 & 0x400) != 0) {
                    v9 &= -15;
                }
                sheetState2 = sheetState0;
                v13 = v;
                v14 = v1;
                v15 = v2;
                p4 = p1;
                i12 = i10;
                v16 = v6;
                f4 = f;
                v17 = v9;
                w12 = w10;
                f5 = f1;
                p5 = p0;
            }
            s0.endDefaults();
            Object object0 = s0.rememberedValue();
            n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = e.f(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, s0), s0);
            }
            V v21 = ((androidx.compose.runtime.I)object0).getCoroutineScope();
            int v22 = v16 & 0x380 ^ 0x180;
            if(v22 <= 0x100 || !s0.changed(sheetState2)) {
                f7 = f5;
                z = (v16 & 0x180) == 0x100;
            }
            else {
                f7 = f5;
                z = true;
            }
            boolean z1 = s0.changedInstance(v21);
            Object object1 = s0.rememberedValue();
            if((((v16 & 14) == 4 ? 1 : 0) | (z | z1)) != 0 || object1 == n0.getEmpty()) {
                object1 = new a(sheetState2, v21, a0) {
                    final a $onDismissRequest;
                    final V $scope;
                    final SheetState $sheetState;

                    {
                        this.$sheetState = sheetState0;
                        this.$scope = v0;
                        this.$onDismissRequest = a0;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        if(((Boolean)this.$sheetState.getAnchoredDraggableState$material3_release().getConfirmValueChange$material3_release().invoke(SheetValue.Hidden)).booleanValue()) {
                            androidx.compose.material3.ModalBottomSheetKt.ModalBottomSheet.animateToDismiss.1.1.1 modalBottomSheetKt$ModalBottomSheet$animateToDismiss$1$1$10 = new p(null) {
                                final SheetState $sheetState;
                                int label;

                                {
                                    this.$sheetState = sheetState0;
                                    super(2, d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final d create(Object object0, d d0) {
                                    return new androidx.compose.material3.ModalBottomSheetKt.ModalBottomSheet.animateToDismiss.1.1.1(this.$sheetState, d0);
                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    return this.invoke(((V)object0), ((d)object1));
                                }

                                public final Object invoke(V v0, d d0) {
                                    return ((androidx.compose.material3.ModalBottomSheetKt.ModalBottomSheet.animateToDismiss.1.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                    switch(this.label) {
                                        case 0: {
                                            r.throwOnFailure(object0);
                                            this.label = 1;
                                            return this.$sheetState.hide(this) == object1 ? object1 : L.INSTANCE;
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
                            l.launch$default(this.$scope, null, null, modalBottomSheetKt$ModalBottomSheet$animateToDismiss$1$1$10, 3, null).invokeOnCompletion(new U7.l(this.$onDismissRequest) {
                                final a $onDismissRequest;
                                final SheetState $sheetState;

                                {
                                    this.$sheetState = sheetState0;
                                    this.$onDismissRequest = a0;
                                    super(1);
                                }

                                @Override  // U7.l
                                public Object invoke(Object object0) {
                                    this.invoke(((Throwable)object0));
                                    return L.INSTANCE;
                                }

                                public final void invoke(Throwable throwable0) {
                                    if(!this.$sheetState.isVisible()) {
                                        this.$onDismissRequest.invoke();
                                    }
                                }
                            });
                        }
                    }
                };
                s0.updateRememberedValue(object1);
            }
            boolean z2 = s0.changedInstance(v21);
            boolean z3 = v22 > 0x100 && s0.changed(sheetState2) || (v16 & 0x180) == 0x100;
            Object object2 = s0.rememberedValue();
            if((z2 | z3 | ((v16 & 14) == 4 ? 1 : 0)) != 0 || object2 == n0.getEmpty()) {
                object2 = new U7.l(v21, sheetState2, a0) {
                    final a $onDismissRequest;
                    final V $scope;
                    final SheetState $sheetState;

                    {
                        this.$scope = v0;
                        this.$sheetState = sheetState0;
                        this.$onDismissRequest = a0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((Number)object0).floatValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(float f) {
                        androidx.compose.material3.ModalBottomSheetKt.ModalBottomSheet.settleToDismiss.1.1.1 modalBottomSheetKt$ModalBottomSheet$settleToDismiss$1$1$10 = new p(f, null) {
                            final float $it;
                            final SheetState $sheetState;
                            int label;

                            {
                                this.$sheetState = sheetState0;
                                this.$it = f;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                return new androidx.compose.material3.ModalBottomSheetKt.ModalBottomSheet.settleToDismiss.1.1.1(this.$sheetState, this.$it, d0);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((V)object0), ((d)object1));
                            }

                            public final Object invoke(V v0, d d0) {
                                return ((androidx.compose.material3.ModalBottomSheetKt.ModalBottomSheet.settleToDismiss.1.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        this.label = 1;
                                        return this.$sheetState.settle$material3_release(this.$it, this) == object1 ? object1 : L.INSTANCE;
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
                        l.launch$default(this.$scope, null, null, modalBottomSheetKt$ModalBottomSheet$settleToDismiss$1$1$10, 3, null).invokeOnCompletion(new U7.l(this.$onDismissRequest) {
                            final a $onDismissRequest;
                            final SheetState $sheetState;

                            {
                                this.$sheetState = sheetState0;
                                this.$onDismissRequest = a0;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((Throwable)object0));
                                return L.INSTANCE;
                            }

                            public final void invoke(Throwable throwable0) {
                                if(!this.$sheetState.isVisible()) {
                                    this.$onDismissRequest.invoke();
                                }
                            }
                        });
                    }
                };
                s0.updateRememberedValue(object2);
            }
            Object object3 = s0.rememberedValue();
            if(object3 == n0.getEmpty()) {
                v23 = v13;
                object3 = androidx.compose.animation.core.a.Animatable$default(0.0f, 0.0f, 2, null);
                s0.updateRememberedValue(object3);
            }
            else {
                v23 = v13;
            }
            boolean z4 = v22 > 0x100 && s0.changed(sheetState2) || (v16 & 0x180) == 0x100;
            boolean z5 = s0.changedInstance(v21);
            boolean z6 = s0.changedInstance(((Animatable)object3));
            Object object4 = s0.rememberedValue();
            if((z4 | z5 | z6 | ((v16 & 14) == 4 ? 1 : 0)) != 0 || object4 == n0.getEmpty()) {
                object4 = new a(sheetState2, v21, ((Animatable)object3), a0) {
                    final a $onDismissRequest;
                    final Animatable $predictiveBackProgress;
                    final V $scope;
                    final SheetState $sheetState;

                    {
                        this.$sheetState = sheetState0;
                        this.$scope = v0;
                        this.$predictiveBackProgress = animatable0;
                        this.$onDismissRequest = a0;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        if(this.$sheetState.getCurrentValue() == SheetValue.Expanded && this.$sheetState.getHasPartiallyExpandedState()) {
                            androidx.compose.material3.ModalBottomSheetKt.ModalBottomSheet.2.1.1 modalBottomSheetKt$ModalBottomSheet$2$1$10 = new p(null) {
                                final Animatable $predictiveBackProgress;
                                int label;

                                {
                                    this.$predictiveBackProgress = animatable0;
                                    super(2, d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final d create(Object object0, d d0) {
                                    return new androidx.compose.material3.ModalBottomSheetKt.ModalBottomSheet.2.1.1(this.$predictiveBackProgress, d0);
                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    return this.invoke(((V)object0), ((d)object1));
                                }

                                public final Object invoke(V v0, d d0) {
                                    return ((androidx.compose.material3.ModalBottomSheetKt.ModalBottomSheet.2.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                    switch(this.label) {
                                        case 0: {
                                            r.throwOnFailure(object0);
                                            this.label = 1;
                                            return Animatable.animateTo$default(this.$predictiveBackProgress, O7.a.boxFloat(0.0f), null, null, null, this, 14, null) == object1 ? object1 : L.INSTANCE;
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
                            l.launch$default(this.$scope, null, null, modalBottomSheetKt$ModalBottomSheet$2$1$10, 3, null);
                            androidx.compose.material3.ModalBottomSheetKt.ModalBottomSheet.2.1.2 modalBottomSheetKt$ModalBottomSheet$2$1$20 = new p(null) {
                                final SheetState $sheetState;
                                int label;

                                {
                                    this.$sheetState = sheetState0;
                                    super(2, d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final d create(Object object0, d d0) {
                                    return new androidx.compose.material3.ModalBottomSheetKt.ModalBottomSheet.2.1.2(this.$sheetState, d0);
                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    return this.invoke(((V)object0), ((d)object1));
                                }

                                public final Object invoke(V v0, d d0) {
                                    return ((androidx.compose.material3.ModalBottomSheetKt.ModalBottomSheet.2.1.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                    switch(this.label) {
                                        case 0: {
                                            r.throwOnFailure(object0);
                                            this.label = 1;
                                            return this.$sheetState.partialExpand(this) == object1 ? object1 : L.INSTANCE;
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
                            l.launch$default(this.$scope, null, null, modalBottomSheetKt$ModalBottomSheet$2$1$20, 3, null);
                            return;
                        }
                        androidx.compose.material3.ModalBottomSheetKt.ModalBottomSheet.2.1.3 modalBottomSheetKt$ModalBottomSheet$2$1$30 = new p(null) {
                            final SheetState $sheetState;
                            int label;

                            {
                                this.$sheetState = sheetState0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                return new androidx.compose.material3.ModalBottomSheetKt.ModalBottomSheet.2.1.3(this.$sheetState, d0);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((V)object0), ((d)object1));
                            }

                            public final Object invoke(V v0, d d0) {
                                return ((androidx.compose.material3.ModalBottomSheetKt.ModalBottomSheet.2.1.3)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        this.label = 1;
                                        return this.$sheetState.hide(this) == object1 ? object1 : L.INSTANCE;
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
                        l.launch$default(this.$scope, null, null, modalBottomSheetKt$ModalBottomSheet$2$1$30, 3, null).invokeOnCompletion(new U7.l() {
                            final a $onDismissRequest;

                            {
                                this.$onDismissRequest = a0;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((Throwable)object0));
                                return L.INSTANCE;
                            }

                            public final void invoke(Throwable throwable0) {
                                this.$onDismissRequest.invoke();
                            }
                        });
                    }
                };
                s0.updateRememberedValue(object4);
            }
            ModalBottomSheet_androidKt.ModalBottomSheetDialog(((a)object4), i12, ((Animatable)object3), b.rememberComposableLambda(-314673510, true, new p(v15, ((a)object1), sheetState2, ((Animatable)object3), v21, ((U7.l)object2), w1, f4, w12, v23, v14, f7, p5, p4, q0) {
                final a $animateToDismiss;
                final long $containerColor;
                final q $content;
                final long $contentColor;
                final p $contentWindowInsets;
                final p $dragHandle;
                final w $modifier;
                final Animatable $predictiveBackProgress;
                final V $scope;
                final long $scrimColor;
                final U7.l $settleToDismiss;
                final w1 $shape;
                final float $sheetMaxWidth;
                final SheetState $sheetState;
                final float $tonalElevation;

                {
                    this.$scrimColor = v;
                    this.$animateToDismiss = a0;
                    this.$sheetState = sheetState0;
                    this.$predictiveBackProgress = animatable0;
                    this.$scope = v1;
                    this.$settleToDismiss = l0;
                    this.$modifier = w0;
                    this.$sheetMaxWidth = f;
                    this.$shape = w10;
                    this.$containerColor = v2;
                    this.$contentColor = v3;
                    this.$tonalElevation = f1;
                    this.$dragHandle = p0;
                    this.$contentWindowInsets = p1;
                    this.$content = q0;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    q q1;
                    if((v & 3) == 2 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    w w0 = androidx.compose.ui.semantics.q.semantics$default(WindowInsetsPadding_androidKt.imePadding(SizeKt.fillMaxSize$default(w.Companion, 0.0f, 1, null)), false, androidx.compose.material3.ModalBottomSheetKt.ModalBottomSheet.3.1.INSTANCE, 1, null);
                    long v1 = this.$scrimColor;
                    a a0 = this.$animateToDismiss;
                    SheetState sheetState0 = this.$sheetState;
                    U7.l l0 = this.$settleToDismiss;
                    Animatable animatable0 = this.$predictiveBackProgress;
                    long v2 = this.$containerColor;
                    w w1 = this.$modifier;
                    V v3 = this.$scope;
                    long v4 = this.$contentColor;
                    p p0 = this.$contentWindowInsets;
                    p p1 = this.$dragHandle;
                    q q0 = this.$content;
                    n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
                    float f = this.$tonalElevation;
                    int v5 = k.getCurrentCompositeKeyHash(o0, 0);
                    F f1 = ((s)o0).getCurrentCompositionLocalMap();
                    w w2 = androidx.compose.ui.n.materializeModifier(((s)o0), w0);
                    w1 w10 = this.$shape;
                    f f2 = androidx.compose.ui.node.g.Companion;
                    float f3 = this.$sheetMaxWidth;
                    a a1 = f2.getConstructor();
                    if(((s)o0).getApplier() == null) {
                        k.invalidApplier();
                    }
                    ((s)o0).startReusableNode();
                    if(((s)o0).getInserting()) {
                        ((s)o0).createNode(a1);
                    }
                    else {
                        ((s)o0).useNode();
                    }
                    o o1 = Updater.constructor-impl(((s)o0));
                    p p2 = z.e(f2, o1, n00, o1, f1);
                    if(((s)o1).getInserting()) {
                        q1 = q0;
                        z.w(v5, ((s)o1), v5, p2);
                    }
                    else {
                        q1 = q0;
                        if(!A.areEqual(((s)o1).rememberedValue(), v5)) {
                            z.w(v5, ((s)o1), v5, p2);
                        }
                    }
                    Updater.set-impl(((s)o1), w2, f2.getSetModifier());
                    ModalBottomSheetKt.access$Scrim-3J-VO9M(v1, a0, sheetState0.getTargetValue() != SheetValue.Hidden, ((s)o0), 0);
                    ModalBottomSheetKt.ModalBottomSheetContent-IQkwcL4(BoxScopeInstance.INSTANCE, animatable0, v3, a0, l0, w1, sheetState0, f3, w10, v2, v4, f, p1, p0, q1, ((s)o0), 6 | Animatable.$stable << 3, 0, 0);
                    ((s)o0).endNode();

                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/semantics/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                    final class androidx.compose.material3.ModalBottomSheetKt.ModalBottomSheet.3.1 extends Lambda implements U7.l {
                        public static final androidx.compose.material3.ModalBottomSheetKt.ModalBottomSheet.3.1 INSTANCE;

                        static {
                            androidx.compose.material3.ModalBottomSheetKt.ModalBottomSheet.3.1.INSTANCE = new androidx.compose.material3.ModalBottomSheetKt.ModalBottomSheet.3.1();
                        }

                        public androidx.compose.material3.ModalBottomSheetKt.ModalBottomSheet.3.1() {
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((androidx.compose.ui.semantics.w)object0));
                            return L.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.semantics.w w0) {
                            SemanticsPropertiesKt.setTraversalGroup(w0, true);
                        }
                    }

                }
            }, s0, 54), s0, v17 & 0x70 | 0xC00 | Animatable.$stable << 6);
            if(sheetState2.getHasExpandedState()) {
                boolean z7 = v22 > 0x100 && s0.changed(sheetState2) || (v16 & 0x180) == 0x100;
                Object object5 = s0.rememberedValue();
                if(z7 || object5 == n0.getEmpty()) {
                    object5 = new p(sheetState2, null) {
                        final SheetState $sheetState;
                        int label;

                        {
                            this.$sheetState = sheetState0;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final d create(Object object0, d d0) {
                            return new androidx.compose.material3.ModalBottomSheetKt.ModalBottomSheet.4.1(this.$sheetState, d0);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((V)object0), ((d)object1));
                        }

                        public final Object invoke(V v0, d d0) {
                            return ((androidx.compose.material3.ModalBottomSheetKt.ModalBottomSheet.4.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                            switch(this.label) {
                                case 0: {
                                    r.throwOnFailure(object0);
                                    this.label = 1;
                                    return this.$sheetState.show(this) == object1 ? object1 : L.INSTANCE;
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
                    s0.updateRememberedValue(object5);
                }
                EffectsKt.LaunchedEffect(sheetState2, ((p)object5), s0, v16 >> 6 & 14);
            }
            p2 = p5;
            v10 = v14;
            v11 = v23;
            f2 = f4;
            p3 = p4;
            v12 = v15;
            i11 = i12;
            w11 = w12;
            sheetState1 = sheetState2;
            w2 = w1;
            f3 = f7;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w11 = w10;
            v10 = v1;
            p2 = p0;
            p3 = p1;
            i11 = i10;
            sheetState1 = sheetState0;
            w2 = w1;
            f2 = f;
            v11 = v;
            f3 = f1;
            v12 = v2;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, w2, sheetState1, f2, w11, v11, v10, f3, v12, p2, p3, i11, q0, v3, v4, v5) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final long $containerColor;
                final q $content;
                final long $contentColor;
                final p $contentWindowInsets;
                final p $dragHandle;
                final w $modifier;
                final a $onDismissRequest;
                final i1 $properties;
                final long $scrimColor;
                final w1 $shape;
                final float $sheetMaxWidth;
                final SheetState $sheetState;
                final float $tonalElevation;

                {
                    this.$onDismissRequest = a0;
                    this.$modifier = w0;
                    this.$sheetState = sheetState0;
                    this.$sheetMaxWidth = f;
                    this.$shape = w10;
                    this.$containerColor = v;
                    this.$contentColor = v1;
                    this.$tonalElevation = f1;
                    this.$scrimColor = v2;
                    this.$dragHandle = p0;
                    this.$contentWindowInsets = p1;
                    this.$properties = i10;
                    this.$content = q0;
                    this.$$changed = v3;
                    this.$$changed1 = v4;
                    this.$$default = v5;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    ModalBottomSheetKt.ModalBottomSheet-dYc4hso(this.$onDismissRequest, this.$modifier, this.$sheetState, this.$sheetMaxWidth, this.$shape, this.$containerColor, this.$contentColor, this.$tonalElevation, this.$scrimColor, this.$dragHandle, this.$contentWindowInsets, this.$properties, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.material3.ModalBottomSheetKt.ModalBottomSheet.1 extends Lambda implements p {
            public static final androidx.compose.material3.ModalBottomSheetKt.ModalBottomSheet.1 INSTANCE;

            static {
                androidx.compose.material3.ModalBottomSheetKt.ModalBottomSheet.1.INSTANCE = new androidx.compose.material3.ModalBottomSheetKt.ModalBottomSheet.1();
            }

            public androidx.compose.material3.ModalBottomSheetKt.ModalBottomSheet.1() {
                super(2);
            }

            public final p1 invoke(o o0, int v) {
                ((s)o0).startReplaceGroup(0x37C7584);
                p1 p10 = BottomSheetDefaults.INSTANCE.getWindowInsets(((s)o0), 6);
                ((s)o0).endReplaceGroup();
                return p10;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((o)object0), ((Number)object1).intValue());
            }
        }

    }

    public static final void ModalBottomSheetContent-IQkwcL4(C c0, Animatable animatable0, V v0, a a0, U7.l l0, w w0, SheetState sheetState0, float f, w1 w10, long v1, long v2, float f1, p p0, p p1, q q0, o o0, int v3, int v4, int v5) {
        long v11;
        SheetState sheetState1;
        float f4;
        p p3;
        p p2;
        float f3;
        long v10;
        w1 w11;
        w w1;
        boolean z1;
        long v17;
        boolean z;
        float f8;
        float f5;
        w w2;
        int v15;
        int v14;
        p p4;
        long v13;
        long v12;
        w1 w12;
        SheetState sheetState2;
        SheetState sheetState4;
        w1 w13;
        SheetState sheetState3;
        int v8;
        float f2;
        int v7;
        o o1 = ((s)o0).startRestartGroup(0x9C0B9CED);
        int v6 = 4;
        if((v5 & 0x80000000) == 0) {
            v7 = (v3 & 6) == 0 ? (((s)o1).changed(c0) ? 4 : 2) | v3 : v3;
        }
        else {
            v7 = v3 | 6;
        }
        if((v5 & 1) != 0) {
            v7 |= 0x30;
        }
        else if((v3 & 0x30) == 0) {
            v7 |= (((v3 & 0x40) == 0 ? ((s)o1).changed(animatable0) : ((s)o1).changedInstance(animatable0)) ? 0x20 : 16);
        }
        if((v5 & 2) != 0) {
            v7 |= 0x180;
        }
        else if((v3 & 0x180) == 0) {
            v7 |= (((s)o1).changedInstance(v0) ? 0x100 : 0x80);
        }
        if((v5 & 4) != 0) {
            v7 |= 0xC00;
        }
        else if((v3 & 0xC00) == 0) {
            v7 |= (((s)o1).changedInstance(a0) ? 0x800 : 0x400);
        }
        if((v5 & 8) != 0) {
            v7 |= 0x6000;
        }
        else if((v3 & 0x6000) == 0) {
            v7 |= (((s)o1).changedInstance(l0) ? 0x4000 : 0x2000);
        }
        if((v5 & 16) != 0) {
            v7 |= 0x30000;
        }
        else if((0x30000 & v3) == 0) {
            v7 |= (((s)o1).changed(w0) ? 0x20000 : 0x10000);
        }
        if((v3 & 0x180000) == 0) {
            v7 |= ((v5 & 0x20) != 0 || !((s)o1).changed(sheetState0) ? 0x80000 : 0x100000);
        }
        if((v5 & 0x40) != 0) {
            v7 |= 0xC00000;
            f2 = f;
        }
        else if((v3 & 0xC00000) == 0) {
            f2 = f;
            v7 |= (((s)o1).changed(f2) ? 0x800000 : 0x400000);
        }
        else {
            f2 = f;
        }
        if((0x6000000 & v3) == 0) {
            v7 |= ((v5 & 0x80) != 0 || !((s)o1).changed(w10) ? 0x2000000 : 0x4000000);
        }
        if((0x30000000 & v3) == 0) {
            v7 |= ((v5 & 0x100) != 0 || !((s)o1).changed(v1) ? 0x10000000 : 0x20000000);
        }
        if((v4 & 6) == 0) {
            if((v5 & 0x200) != 0 || !((s)o1).changed(v2)) {
                v6 = 2;
            }
            v8 = v4 | v6;
        }
        else {
            v8 = v4;
        }
        if((v5 & 0x400) != 0) {
            v8 |= 0x30;
        }
        else if((v4 & 0x30) == 0) {
            v8 |= (((s)o1).changed(f1) ? 0x20 : 16);
        }
        if((v5 & 0x800) != 0) {
            v8 |= 0x180;
        }
        else if((v4 & 0x180) == 0) {
            v8 |= (((s)o1).changedInstance(p0) ? 0x100 : 0x80);
        }
        if((v4 & 0xC00) == 0) {
            v8 |= ((v5 & 0x1000) != 0 || !((s)o1).changedInstance(p1) ? 0x400 : 0x800);
        }
        int v9 = 0x2000;
        if((v5 & 0x2000) != 0) {
            v8 |= 0x6000;
        }
        else if((v4 & 0x6000) == 0) {
            if(((s)o1).changedInstance(q0)) {
                v9 = 0x4000;
            }
            v8 |= v9;
        }
        if((306783379 & v7) != 306783378 || (v8 & 9363) != 9362 || !((s)o1).getSkipping()) {
            s s0 = (s)o1;
            s0.startDefaults();
            if((v3 & 1) == 0 || s0.getDefaultsInvalid()) {
                w w3 = (v5 & 16) == 0 ? w0 : w.Companion;
                if((v5 & 0x20) == 0) {
                    sheetState3 = sheetState0;
                }
                else {
                    sheetState3 = ModalBottomSheetKt.rememberModalBottomSheetState(false, null, s0, 0, 3);
                    v7 &= 0xFFC7FFFF;
                }
                float f6 = (v5 & 0x40) == 0 ? f : BottomSheetDefaults.INSTANCE.getSheetMaxWidth-D9Ej5fM();
                if((0x80 & v5) == 0) {
                    w13 = w10;
                }
                else {
                    w13 = BottomSheetDefaults.INSTANCE.getExpandedShape(s0, 6);
                    v7 &= 0xF1FFFFFF;
                }
                if((0x100 & v5) == 0) {
                    sheetState4 = sheetState3;
                    v12 = v1;
                }
                else {
                    sheetState4 = sheetState3;
                    v12 = BottomSheetDefaults.INSTANCE.getContainerColor(s0, 6);
                    v7 &= 0x8FFFFFFF;
                }
                if((v5 & 0x200) == 0) {
                    v13 = v2;
                }
                else {
                    v13 = I.contentColorFor-ek8zF_U(v12, s0, v7 >> 27 & 14);
                    v8 &= -15;
                }
                float f7 = (v5 & 0x400) == 0 ? f1 : BottomSheetDefaults.INSTANCE.getElevation-D9Ej5fM();
                p p5 = (v5 & 0x800) == 0 ? p0 : P.INSTANCE.getLambda-2$material3_release();
                if((v5 & 0x1000) == 0) {
                    p3 = p1;
                    v14 = v8;
                    p4 = p5;
                    v15 = v7;
                    w12 = w13;
                    w2 = w3;
                    f2 = f6;
                    f5 = f7;
                    sheetState2 = sheetState4;
                }
                else {
                    v14 = v8 & 0xFFFFE3FF;
                    v15 = v7;
                    p3 = androidx.compose.material3.ModalBottomSheetKt.ModalBottomSheetContent.1.INSTANCE;
                    w2 = w3;
                    f5 = f7;
                    p4 = p5;
                    w12 = w13;
                    sheetState2 = sheetState4;
                    f2 = f6;
                }
            }
            else {
                s0.skipToGroupEnd();
                if((v5 & 0x20) != 0) {
                    v7 &= 0xFFC7FFFF;
                }
                if((0x80 & v5) != 0) {
                    v7 &= 0xF1FFFFFF;
                }
                if((0x100 & v5) != 0) {
                    v7 &= 0x8FFFFFFF;
                }
                if((v5 & 0x200) != 0) {
                    v8 &= -15;
                }
                if((v5 & 0x1000) != 0) {
                    v8 &= 0xFFFFE3FF;
                }
                sheetState2 = sheetState0;
                w12 = w10;
                v12 = v1;
                v13 = v2;
                p4 = p0;
                p3 = p1;
                v14 = v8;
                v15 = v7;
                w2 = w0;
                f5 = f1;
            }
            s0.endDefaults();
            String s1 = androidx.compose.material3.internal.P.getString-2EP1pXo(G1.m3c_bottom_sheet_pane_title, s0, 0);
            w w4 = SizeKt.fillMaxWidth$default(SizeKt.widthIn-VpY3zN4$default(c0.align(w2, g.Companion.getTopCenter()), 0.0f, f2, 1, null), 0.0f, 1, null);
            int v16 = 0x380000 & v15 ^ 0x180000;
            if(v16 > 0x100000 && s0.changed(sheetState2)) {
                f8 = f2;
                z = true;
            }
            else {
                f8 = f2;
                z = (v15 & 0x180000) == 0x100000;
            }
            Object object0 = s0.rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = SheetDefaultsKt.ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection(sheetState2, Orientation.Vertical, l0);
                s0.updateRememberedValue(object0);
            }
            w w5 = androidx.compose.ui.input.nestedscroll.b.nestedScroll$default(w4, ((androidx.compose.ui.input.nestedscroll.a)object0), null, 2, null);
            AnchoredDraggableState anchoredDraggableState0 = sheetState2.getAnchoredDraggableState$material3_release();
            Orientation orientation0 = Orientation.Vertical;
            if(v16 > 0x100000 && s0.changed(sheetState2)) {
                v17 = v12;
                z1 = true;
            }
            else {
                v17 = v12;
                z1 = (v15 & 0x180000) == 0x100000;
            }
            Object object1 = s0.rememberedValue();
            if(z1 || object1 == o.Companion.getEmpty()) {
                object1 = new p(sheetState2) {
                    final SheetState $sheetState;

                    {
                        this.$sheetState = sheetState0;
                        super(2);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke-GpV2Q24(((g0.A)object0).unbox-impl(), ((c)object1).unbox-impl());
                    }

                    public final Pair invoke-GpV2Q24(long v, long v1) {
                        v v2 = AnchoredDraggableKt.DraggableAnchors(new U7.l(v, this.$sheetState) {
                            final float $fullHeight;
                            final long $sheetSize;
                            final SheetState $sheetState;

                            {
                                this.$fullHeight = f;
                                this.$sheetSize = v;
                                this.$sheetState = sheetState0;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((androidx.compose.material3.internal.w)object0));
                                return L.INSTANCE;
                            }

                            public final void invoke(androidx.compose.material3.internal.w w0) {
                                w0.at(SheetValue.Hidden, this.$fullHeight);
                                if(((float)g0.A.getHeight-impl(this.$sheetSize)) > this.$fullHeight / 2.0f && !this.$sheetState.getSkipPartiallyExpanded$material3_release()) {
                                    w0.at(SheetValue.PartiallyExpanded, this.$fullHeight / 2.0f);
                                }
                                if(g0.A.getHeight-impl(this.$sheetSize) != 0) {
                                    w0.at(SheetValue.Expanded, Math.max(0.0f, this.$fullHeight - ((float)g0.A.getHeight-impl(this.$sheetSize))));
                                }
                            }
                        });
                        switch(h1.$EnumSwitchMapping$0[((SheetValue)this.$sheetState.getAnchoredDraggableState$material3_release().getTargetValue()).ordinal()]) {
                            case 1: {
                                return t.to(v2, SheetValue.Hidden);
                            }
                            case 2: 
                            case 3: {
                                SheetValue sheetValue0 = SheetValue.PartiallyExpanded;
                                if(!((E)v2).hasAnchorFor(sheetValue0)) {
                                    return ((E)v2).hasAnchorFor(SheetValue.Expanded) ? t.to(v2, SheetValue.Expanded) : t.to(v2, SheetValue.Hidden);
                                }
                                return t.to(v2, sheetValue0);
                            }
                            default: {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                    }
                };
                s0.updateRememberedValue(object1);
            }
            w w6 = AnchoredDraggableKt.draggableAnchors(w5, anchoredDraggableState0, orientation0, ((p)object1));
            D d0 = sheetState2.getAnchoredDraggableState$material3_release().getDraggableState$material3_release();
            boolean z2 = sheetState2.isVisible();
            boolean z3 = sheetState2.getAnchoredDraggableState$material3_release().isAnimationRunning();
            Object object2 = s0.rememberedValue();
            if((0xE000 & v15) == 0x4000 || object2 == o.Companion.getEmpty()) {
                object2 = new q(l0, null) {
                    final U7.l $settleToDismiss;
                    float F$0;
                    int label;

                    {
                        this.$settleToDismiss = l0;
                        super(3, d0);
                    }

                    @Override  // U7.q
                    public Object invoke(Object object0, Object object1, Object object2) {
                        return this.invoke(((V)object0), ((Number)object1).floatValue(), ((d)object2));
                    }

                    public final Object invoke(V v0, float f, d d0) {
                        androidx.compose.material3.ModalBottomSheetKt.ModalBottomSheetContent.4.1 modalBottomSheetKt$ModalBottomSheetContent$4$10 = new androidx.compose.material3.ModalBottomSheetKt.ModalBottomSheetContent.4.1(this.$settleToDismiss, d0);
                        modalBottomSheetKt$ModalBottomSheetContent$4$10.F$0 = f;
                        return modalBottomSheetKt$ModalBottomSheetContent$4$10.invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        this.$settleToDismiss.invoke(O7.a.boxFloat(this.F$0));
                        return L.INSTANCE;
                    }
                };
                s0.updateRememberedValue(object2);
            }
            w w7 = DraggableKt.draggable$default(w6, d0, orientation0, z2, null, z3, null, ((q)object2), false, 0xA8, null);
            boolean z4 = s0.changed(s1);
            Object object3 = s0.rememberedValue();
            if(z4 || object3 == o.Companion.getEmpty()) {
                object3 = new U7.l(s1) {
                    final String $bottomSheetPaneTitle;

                    {
                        this.$bottomSheetPaneTitle = s;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((androidx.compose.ui.semantics.w)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.semantics.w w0) {
                        SemanticsPropertiesKt.setPaneTitle(w0, this.$bottomSheetPaneTitle);
                        SemanticsPropertiesKt.setTraversalIndex(w0, 0.0f);
                    }
                };
                s0.updateRememberedValue(object3);
            }
            int v18 = 0;
            w w8 = androidx.compose.ui.semantics.q.semantics$default(w7, false, ((U7.l)object3), 1, null);
            int v19 = (v16 <= 0x100000 || !s0.changed(sheetState2)) && (0x180000 & v15) != 0x100000 ? 0 : 1;
            if((v15 & 0x70) == 0x20 || (v15 & 0x40) != 0 && s0.changedInstance(animatable0)) {
                v18 = 1;
            }
            Object object4 = s0.rememberedValue();
            if((v19 | v18) != 0 || object4 == o.Companion.getEmpty()) {
                object4 = new U7.l(sheetState2, animatable0) {
                    final Animatable $predictiveBackProgress;
                    final SheetState $sheetState;

                    {
                        this.$sheetState = sheetState0;
                        this.$predictiveBackProgress = animatable0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((x0)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(x0 x00) {
                        float f = this.$sheetState.getAnchoredDraggableState$material3_release().getOffset();
                        float f1 = O.r.getHeight-impl(((q1)x00).getSize-NH-jbRc());
                        if(!Float.isNaN(f) && !Float.isNaN(f1) && f1 != 0.0f) {
                            float f2 = ((Number)this.$predictiveBackProgress.getValue()).floatValue();
                            ((q1)x00).setScaleX(ModalBottomSheetKt.access$calculatePredictiveBackScaleX(((q1)x00), f2));
                            ((q1)x00).setScaleY(ModalBottomSheetKt.access$calculatePredictiveBackScaleY(((q1)x00), f2));
                            ((q1)x00).setTransformOrigin-__ExYCQ(K1.TransformOrigin(0.5f, (f + f1) / f1));
                        }
                    }
                };
                s0.updateRememberedValue(object4);
            }
            SurfaceKt.Surface-T9BRK9s(w0.graphicsLayer(w8, ((U7.l)object4)), w12, v17, v13, f5, 0.0f, null, b.rememberComposableLambda(0xD6B6B608, true, new p(p3, animatable0, p4, sheetState2, a0, v0, q0) {
                final a $animateToDismiss;
                final q $content;
                final p $contentWindowInsets;
                final p $dragHandle;
                final Animatable $predictiveBackProgress;
                final V $scope;
                final SheetState $sheetState;

                {
                    this.$contentWindowInsets = p0;
                    this.$predictiveBackProgress = animatable0;
                    this.$dragHandle = p1;
                    this.$sheetState = sheetState0;
                    this.$animateToDismiss = a0;
                    this.$scope = v0;
                    this.$content = q0;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    f f2;
                    if((v & 3) == 2 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    androidx.compose.ui.t t0 = w.Companion;
                    w w0 = WindowInsetsPaddingKt.windowInsetsPadding(SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null), ((p1)this.$contentWindowInsets.invoke(o0, 0)));
                    s s0 = (s)o0;
                    boolean z = s0.changedInstance(this.$predictiveBackProgress);
                    Animatable animatable0 = this.$predictiveBackProgress;
                    Object object0 = s0.rememberedValue();
                    if(z || object0 == o.Companion.getEmpty()) {
                        object0 = new U7.l() {
                            final Animatable $predictiveBackProgress;

                            {
                                this.$predictiveBackProgress = animatable0;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((x0)object0));
                                return L.INSTANCE;
                            }

                            public final void invoke(x0 x00) {
                                float f = ((Number)this.$predictiveBackProgress.getValue()).floatValue();
                                float f1 = ModalBottomSheetKt.access$calculatePredictiveBackScaleX(x00, f);
                                float f2 = ModalBottomSheetKt.access$calculatePredictiveBackScaleY(x00, f);
                                ((q1)x00).setScaleY((f2 == 0.0f ? 1.0f : f1 / f2));
                                ((q1)x00).setTransformOrigin-__ExYCQ(ModalBottomSheetKt.access$getPredictiveBackChildTransformOrigin$p());
                            }
                        };
                        s0.updateRememberedValue(object0);
                    }
                    w w1 = w0.graphicsLayer(w0, ((U7.l)object0));
                    p p0 = this.$dragHandle;
                    SheetState sheetState0 = this.$sheetState;
                    a a0 = this.$animateToDismiss;
                    V v1 = this.$scope;
                    q q0 = this.$content;
                    androidx.compose.ui.d d0 = g.Companion;
                    n0 n00 = androidx.compose.foundation.layout.F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), d0.getStart(), s0, 0);
                    int v2 = k.getCurrentCompositeKeyHash(s0, 0);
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
                    if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v2)) {
                        z.w(v2, s0, v2, p1);
                    }
                    Updater.set-impl(s0, w2, f1.getSetModifier());
                    H h0 = H.INSTANCE;
                    s0.startReplaceGroup(-1636564008);
                    if(p0 != null) {
                        String s1 = androidx.compose.material3.internal.P.getString-2EP1pXo(G1.m3c_bottom_sheet_collapse_description, s0, 0);
                        String s2 = androidx.compose.material3.internal.P.getString-2EP1pXo(G1.m3c_bottom_sheet_dismiss_description, s0, 0);
                        String s3 = androidx.compose.material3.internal.P.getString-2EP1pXo(G1.m3c_bottom_sheet_expand_description, s0, 0);
                        w w3 = h0.align(t0, d0.getCenterHorizontally());
                        boolean z1 = s0.changed(sheetState0);
                        boolean z2 = s0.changed(s2);
                        boolean z3 = s0.changed(a0);
                        boolean z4 = s0.changed(s3);
                        boolean z5 = s0.changedInstance(v1);
                        boolean z6 = s0.changed(s1);
                        Object object1 = s0.rememberedValue();
                        if((z1 | z2 | z3 | z4 | z5 | z6) != 0 || object1 == o.Companion.getEmpty()) {
                            f2 = f1;
                            object1 = new U7.l(s2, s3, s1, a0, v1) {
                                final a $animateToDismiss;
                                final String $collapseActionLabel;
                                final String $dismissActionLabel;
                                final String $expandActionLabel;
                                final V $scope;
                                final SheetState $sheetState;

                                {
                                    this.$sheetState = sheetState0;
                                    this.$dismissActionLabel = s;
                                    this.$expandActionLabel = s1;
                                    this.$collapseActionLabel = s2;
                                    this.$animateToDismiss = a0;
                                    this.$scope = v0;
                                    super(1);
                                }

                                @Override  // U7.l
                                public Object invoke(Object object0) {
                                    this.invoke(((androidx.compose.ui.semantics.w)object0));
                                    return L.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.semantics.w w0) {
                                    SheetState sheetState0 = this.$sheetState;
                                    String s = this.$expandActionLabel;
                                    String s1 = this.$collapseActionLabel;
                                    V v0 = this.$scope;
                                    androidx.compose.material3.ModalBottomSheetKt.ModalBottomSheetContent.7.2.1.1.1.1 modalBottomSheetKt$ModalBottomSheetContent$7$2$1$1$1$10 = new a() {
                                        final a $animateToDismiss;

                                        {
                                            this.$animateToDismiss = a0;
                                            super(0);
                                        }

                                        public final Boolean invoke() {
                                            this.$animateToDismiss.invoke();
                                            return true;
                                        }

                                        @Override  // U7.a
                                        public Object invoke() {
                                            return this.invoke();
                                        }
                                    };
                                    SemanticsPropertiesKt.dismiss(w0, this.$dismissActionLabel, modalBottomSheetKt$ModalBottomSheetContent$7$2$1$1$1$10);
                                    if(sheetState0.getCurrentValue() == SheetValue.PartiallyExpanded) {
                                        SemanticsPropertiesKt.expand(w0, s, new a(v0, sheetState0) {
                                            final V $scope;
                                            final SheetState $sheetState;
                                            final SheetState $this_with;

                                            {
                                                this.$this_with = sheetState0;
                                                this.$scope = v0;
                                                this.$sheetState = sheetState1;
                                                super(0);
                                            }

                                            public final Boolean invoke() {
                                                if(((Boolean)this.$this_with.getAnchoredDraggableState$material3_release().getConfirmValueChange$material3_release().invoke(SheetValue.Expanded)).booleanValue()) {
                                                    androidx.compose.material3.ModalBottomSheetKt.ModalBottomSheetContent.7.2.1.1.1.2.1 modalBottomSheetKt$ModalBottomSheetContent$7$2$1$1$1$2$10 = new p(null) {
                                                        final SheetState $sheetState;
                                                        int label;

                                                        {
                                                            this.$sheetState = sheetState0;
                                                            super(2, d0);
                                                        }

                                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                        public final d create(Object object0, d d0) {
                                                            return new androidx.compose.material3.ModalBottomSheetKt.ModalBottomSheetContent.7.2.1.1.1.2.1(this.$sheetState, d0);
                                                        }

                                                        @Override  // U7.p
                                                        public Object invoke(Object object0, Object object1) {
                                                            return this.invoke(((V)object0), ((d)object1));
                                                        }

                                                        public final Object invoke(V v0, d d0) {
                                                            return ((androidx.compose.material3.ModalBottomSheetKt.ModalBottomSheetContent.7.2.1.1.1.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                                        }

                                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                        public final Object invokeSuspend(Object object0) {
                                                            Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                                            switch(this.label) {
                                                                case 0: {
                                                                    r.throwOnFailure(object0);
                                                                    this.label = 1;
                                                                    return this.$sheetState.expand(this) == object1 ? object1 : L.INSTANCE;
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
                                                    l.launch$default(this.$scope, null, null, modalBottomSheetKt$ModalBottomSheetContent$7$2$1$1$1$2$10, 3, null);
                                                }
                                                return true;
                                            }

                                            @Override  // U7.a
                                            public Object invoke() {
                                                return this.invoke();
                                            }
                                        });
                                        return;
                                    }
                                    if(sheetState0.getHasPartiallyExpandedState()) {
                                        SemanticsPropertiesKt.collapse(w0, s1, new a(v0) {
                                            final V $scope;
                                            final SheetState $this_with;

                                            {
                                                this.$this_with = sheetState0;
                                                this.$scope = v0;
                                                super(0);
                                            }

                                            public final Boolean invoke() {
                                                if(((Boolean)this.$this_with.getAnchoredDraggableState$material3_release().getConfirmValueChange$material3_release().invoke(SheetValue.PartiallyExpanded)).booleanValue()) {
                                                    androidx.compose.material3.ModalBottomSheetKt.ModalBottomSheetContent.7.2.1.1.1.3.1 modalBottomSheetKt$ModalBottomSheetContent$7$2$1$1$1$3$10 = new p(null) {
                                                        final SheetState $this_with;
                                                        int label;

                                                        {
                                                            this.$this_with = sheetState0;
                                                            super(2, d0);
                                                        }

                                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                        public final d create(Object object0, d d0) {
                                                            return new androidx.compose.material3.ModalBottomSheetKt.ModalBottomSheetContent.7.2.1.1.1.3.1(this.$this_with, d0);
                                                        }

                                                        @Override  // U7.p
                                                        public Object invoke(Object object0, Object object1) {
                                                            return this.invoke(((V)object0), ((d)object1));
                                                        }

                                                        public final Object invoke(V v0, d d0) {
                                                            return ((androidx.compose.material3.ModalBottomSheetKt.ModalBottomSheetContent.7.2.1.1.1.3.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                                        }

                                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                        public final Object invokeSuspend(Object object0) {
                                                            Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                                            switch(this.label) {
                                                                case 0: {
                                                                    r.throwOnFailure(object0);
                                                                    this.label = 1;
                                                                    return this.$this_with.partialExpand(this) == object1 ? object1 : L.INSTANCE;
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
                                                    l.launch$default(this.$scope, null, null, modalBottomSheetKt$ModalBottomSheetContent$7$2$1$1$1$3$10, 3, null);
                                                }
                                                return true;
                                            }

                                            @Override  // U7.a
                                            public Object invoke() {
                                                return this.invoke();
                                            }
                                        });
                                    }
                                }
                            };
                            s0.updateRememberedValue(object1);
                        }
                        else {
                            f2 = f1;
                        }
                        w w4 = androidx.compose.ui.semantics.q.semantics(w3, true, ((U7.l)object1));
                        n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
                        int v3 = k.getCurrentCompositeKeyHash(s0, 0);
                        F f3 = s0.getCurrentCompositionLocalMap();
                        w w5 = androidx.compose.ui.n.materializeModifier(s0, w4);
                        a a2 = f2.getConstructor();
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
                        p p2 = z.e(f2, s0, n01, s0, f3);
                        if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
                            z.w(v3, s0, v3, p2);
                        }
                        p0.invoke(s0, e.g(f2, s0, w5, 0));
                        s0.endNode();
                    }
                    s0.endReplaceGroup();
                    q0.invoke(h0, s0, 6);
                    s0.endNode();
                }
            }, s0, 54), s0, v15 >> 21 & 0x380 | (v15 >> 21 & 0x70 | 0xC00000) | v14 << 9 & 0x1C00 | v14 << 9 & 0xE000, 0x60);
            f3 = f5;
            sheetState1 = sheetState2;
            w11 = w12;
            p2 = p4;
            v11 = v13;
            w1 = w2;
            f4 = f8;
            v10 = v17;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            w11 = w10;
            v10 = v1;
            f3 = f1;
            p2 = p0;
            p3 = p1;
            f4 = f2;
            sheetState1 = sheetState0;
            v11 = v2;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(c0, animatable0, v0, a0, l0, w1, sheetState1, f4, w11, v10, v11, f3, p2, p3, q0, v3, v4, v5) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final a $animateToDismiss;
                final long $containerColor;
                final q $content;
                final long $contentColor;
                final p $contentWindowInsets;
                final p $dragHandle;
                final w $modifier;
                final Animatable $predictiveBackProgress;
                final V $scope;
                final U7.l $settleToDismiss;
                final w1 $shape;
                final float $sheetMaxWidth;
                final SheetState $sheetState;
                final C $this_ModalBottomSheetContent;
                final float $tonalElevation;

                {
                    this.$this_ModalBottomSheetContent = c0;
                    this.$predictiveBackProgress = animatable0;
                    this.$scope = v0;
                    this.$animateToDismiss = a0;
                    this.$settleToDismiss = l0;
                    this.$modifier = w0;
                    this.$sheetState = sheetState0;
                    this.$sheetMaxWidth = f;
                    this.$shape = w10;
                    this.$containerColor = v1;
                    this.$contentColor = v2;
                    this.$tonalElevation = f1;
                    this.$dragHandle = p0;
                    this.$contentWindowInsets = p1;
                    this.$content = q0;
                    this.$$changed = v3;
                    this.$$changed1 = v4;
                    this.$$default = v5;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    ModalBottomSheetKt.ModalBottomSheetContent-IQkwcL4(this.$this_ModalBottomSheetContent, this.$predictiveBackProgress, this.$scope, this.$animateToDismiss, this.$settleToDismiss, this.$modifier, this.$sheetState, this.$sheetMaxWidth, this.$shape, this.$containerColor, this.$contentColor, this.$tonalElevation, this.$dragHandle, this.$contentWindowInsets, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.material3.ModalBottomSheetKt.ModalBottomSheetContent.1 extends Lambda implements p {
            public static final androidx.compose.material3.ModalBottomSheetKt.ModalBottomSheetContent.1 INSTANCE;

            static {
                androidx.compose.material3.ModalBottomSheetKt.ModalBottomSheetContent.1.INSTANCE = new androidx.compose.material3.ModalBottomSheetKt.ModalBottomSheetContent.1();
            }

            public androidx.compose.material3.ModalBottomSheetKt.ModalBottomSheetContent.1() {
                super(2);
            }

            public final p1 invoke(o o0, int v) {
                ((s)o0).startReplaceGroup(-11444670);
                p1 p10 = BottomSheetDefaults.INSTANCE.getWindowInsets(((s)o0), 6);
                ((s)o0).endReplaceGroup();
                return p10;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((o)object0), ((Number)object1).intValue());
            }
        }

    }

    public static final void access$Scrim-3J-VO9M(long v, a a0, boolean z, o o0, int v1) {
        w w1;
        o o1 = ((s)o0).startRestartGroup(0x38BC6405);
        int v2 = (v1 & 6) == 0 ? (((s)o1).changed(v) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) == 0x92 && ((s)o1).getSkipping()) {
            ((s)o1).skipToGroupEnd();
        }
        else if(v != 16L) {
            a2 a20 = AnimateAsStateKt.animateFloatAsState((z ? 1.0f : 0.0f), new E0(0, 0, null, 7, null), 0.0f, null, null, o1, 0x30, 28);
            String s = androidx.compose.material3.internal.P.getString-2EP1pXo(androidx.compose.ui.C.close_sheet, o1, 0);
            ((s)o1).startReplaceGroup(0x959115B2);
            boolean z1 = true;
            if(z) {
                androidx.compose.ui.t t0 = w.Companion;
                Object object0 = ((s)o1).rememberedValue();
                if((v2 & 0x70) == 0x20 || object0 == o.Companion.getEmpty()) {
                    object0 = new ModalBottomSheetKt.Scrim.dismissSheet.1.1(a0, null);
                    ((s)o1).updateRememberedValue(object0);
                }
                w w0 = Q.pointerInput(t0, a0, ((p)object0));
                boolean z2 = ((s)o1).changed(s);
                Object object1 = ((s)o1).rememberedValue();
                if((z2 | (v2 & 0x70) == 0x20) != 0 || object1 == o.Companion.getEmpty()) {
                    object1 = new ModalBottomSheetKt.Scrim.dismissSheet.2.1(s, a0);
                    ((s)o1).updateRememberedValue(object1);
                }
                w1 = androidx.compose.ui.semantics.q.semantics(w0, true, ((U7.l)object1));
            }
            else {
                w1 = w.Companion;
            }
            ((s)o1).endReplaceGroup();
            w w2 = SizeKt.fillMaxSize$default(w.Companion, 0.0f, 1, null).then(w1);
            if((v2 & 14) != 4) {
                z1 = false;
            }
            boolean z3 = ((s)o1).changed(a20);
            Object object2 = ((s)o1).rememberedValue();
            if((z3 | z1) != 0 || object2 == o.Companion.getEmpty()) {
                object2 = new ModalBottomSheetKt.Scrim.1.1(v, a20);
                ((s)o1).updateRememberedValue(object2);
            }
            CanvasKt.Canvas(w2, ((U7.l)object2), ((s)o1), 0);
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new ModalBottomSheetKt.Scrim.2(v, a0, z, v1));
        }
    }

    public static final float access$Scrim_3J_VO9M$lambda$10(a2 a20) {
        return ((Number)a20.getValue()).floatValue();
    }

    public static final float access$calculatePredictiveBackScaleX(x0 x00, float f) {
        float f1 = O.r.getWidth-impl(((q1)x00).getSize-NH-jbRc());
        return Float.isNaN(f1) || f1 == 0.0f ? 1.0f : 1.0f - i0.b.lerp(0.0f, Math.min(((q1)x00).toPx-0680j_4(ModalBottomSheetKt.a), f1), f) / f1;
    }

    public static final float access$calculatePredictiveBackScaleY(x0 x00, float f) {
        float f1 = O.r.getHeight-impl(((q1)x00).getSize-NH-jbRc());
        return Float.isNaN(f1) || f1 == 0.0f ? 1.0f : 1.0f - i0.b.lerp(0.0f, Math.min(((q1)x00).toPx-0680j_4(ModalBottomSheetKt.b), f1), f) / f1;
    }

    public static final long access$getPredictiveBackChildTransformOrigin$p() {
        return ModalBottomSheetKt.c;
    }

    public static final SheetState rememberModalBottomSheetState(boolean z, U7.l l0, o o0, int v, int v1) {
        if((v1 & 1) != 0) {
            z = false;
        }
        if((v1 & 2) != 0) {
            l0 = androidx.compose.material3.ModalBottomSheetKt.rememberModalBottomSheetState.1.INSTANCE;
        }
        return SheetDefaultsKt.rememberSheetState(z, l0, SheetValue.Hidden, false, o0, v & 14 | 0x180 | v & 0x70, 8);

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.material3.ModalBottomSheetKt.rememberModalBottomSheetState.1 extends Lambda implements U7.l {
            public static final androidx.compose.material3.ModalBottomSheetKt.rememberModalBottomSheetState.1 INSTANCE;

            static {
                androidx.compose.material3.ModalBottomSheetKt.rememberModalBottomSheetState.1.INSTANCE = new androidx.compose.material3.ModalBottomSheetKt.rememberModalBottomSheetState.1();
            }

            public androidx.compose.material3.ModalBottomSheetKt.rememberModalBottomSheetState.1() {
                super(1);
            }

            public final Boolean invoke(SheetValue sheetValue0) {
                return true;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((SheetValue)object0));
            }
        }

    }
}

