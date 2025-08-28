package me.saket.telephoto.zoomable.internal;

import O.i;
import U.e;
import U.f;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.animation.j0;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.gestures.TransformGestureDetectorKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.s;
import androidx.compose.ui.input.pointer.H;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.Q;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine;
import androidx.compose.ui.input.pointer.c;
import androidx.compose.ui.input.pointer.m;
import androidx.compose.ui.input.pointer.y;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.w;
import g0.J;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.channels.k;

public abstract class TransformableKt {
    public static final Object access$detectZoom(c c0, a2 a20, k k0, a2 a21, e e0, d d0) {
        float f17;
        float f16;
        int v25;
        int v24;
        int v22;
        float f12;
        e e4;
        int v19;
        int v17;
        boolean z;
        float f8;
        float f7;
        Object object3;
        Object object2;
        int v10;
        c c3;
        m m0;
        long v9;
        int v8;
        int v7;
        a2 a28;
        a2 a27;
        int v5;
        float f3;
        float f2;
        int v4;
        int v3;
        e e1;
        long v2;
        float f1;
        a2 a23;
        k k1;
        a2 a22;
        c c1;
        TransformableKt.detectZoom.1 transformableKt$detectZoom$10;
        if(d0 instanceof TransformableKt.detectZoom.1) {
            transformableKt$detectZoom$10 = (TransformableKt.detectZoom.1)d0;
            int v = transformableKt$detectZoom$10.label;
            if((v & 0x80000000) == 0) {
                transformableKt$detectZoom$10 = new TransformableKt.detectZoom.1(d0);
            }
            else {
                transformableKt$detectZoom$10.label = v ^ 0x80000000;
            }
        }
        else {
            transformableKt$detectZoom$10 = new TransformableKt.detectZoom.1(d0);
        }
        Object object0 = transformableKt$detectZoom$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(transformableKt$detectZoom$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                long v1 = i.Companion.getZero-F1C5BW0();
                c1 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0;
                float f = ((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c1).getViewConfiguration().getTouchSlop();
                transformableKt$detectZoom$10.L$0 = c1;
                a22 = a20;
                transformableKt$detectZoom$10.L$1 = a22;
                k1 = k0;
                transformableKt$detectZoom$10.L$2 = k1;
                a23 = a21;
                transformableKt$detectZoom$10.L$3 = a23;
                transformableKt$detectZoom$10.L$4 = e0;
                transformableKt$detectZoom$10.F$0 = 0.0f;
                transformableKt$detectZoom$10.F$1 = 1.0f;
                transformableKt$detectZoom$10.J$0 = v1;
                transformableKt$detectZoom$10.I$0 = 0;
                transformableKt$detectZoom$10.F$2 = f;
                transformableKt$detectZoom$10.I$1 = 0;
                transformableKt$detectZoom$10.label = 1;
                if(TapGestureDetectorKt.awaitFirstDown$default(c1, false, null, transformableKt$detectZoom$10, 2, null) == object1) {
                    return object1;
                }
                f1 = f;
                v2 = v1;
                e1 = e0;
                v3 = 0;
                v4 = 0;
                f2 = 1.0f;
                f3 = 0.0f;
                goto label_122;
            }
            case 1: {
                v3 = transformableKt$detectZoom$10.I$1;
                f1 = transformableKt$detectZoom$10.F$2;
                v4 = transformableKt$detectZoom$10.I$0;
                v2 = transformableKt$detectZoom$10.J$0;
                f2 = transformableKt$detectZoom$10.F$1;
                f3 = transformableKt$detectZoom$10.F$0;
                e1 = (e)transformableKt$detectZoom$10.L$4;
                a2 a24 = (a2)transformableKt$detectZoom$10.L$3;
                k1 = (k)transformableKt$detectZoom$10.L$2;
                a2 a25 = (a2)transformableKt$detectZoom$10.L$1;
                c1 = (c)transformableKt$detectZoom$10.L$0;
                r.throwOnFailure(object0);
                a23 = a24;
                a22 = a25;
                goto label_122;
            }
            case 2: {
                v5 = transformableKt$detectZoom$10.I$1;
                f1 = transformableKt$detectZoom$10.F$2;
                v4 = transformableKt$detectZoom$10.I$0;
                v2 = transformableKt$detectZoom$10.J$0;
                f2 = transformableKt$detectZoom$10.F$1;
                f3 = transformableKt$detectZoom$10.F$0;
                e1 = (e)transformableKt$detectZoom$10.L$4;
                a2 a26 = (a2)transformableKt$detectZoom$10.L$3;
                k1 = (k)transformableKt$detectZoom$10.L$2;
                a27 = (a2)transformableKt$detectZoom$10.L$1;
                c1 = (c)transformableKt$detectZoom$10.L$0;
                r.throwOnFailure(object0);
                a28 = a26;
                goto label_141;
            }
            case 3: {
                int v6 = transformableKt$detectZoom$10.I$2;
                v7 = transformableKt$detectZoom$10.I$1;
                float f4 = transformableKt$detectZoom$10.F$2;
                v8 = transformableKt$detectZoom$10.I$0;
                v9 = transformableKt$detectZoom$10.J$0;
                float f5 = transformableKt$detectZoom$10.F$1;
                float f6 = transformableKt$detectZoom$10.F$0;
                m0 = (m)transformableKt$detectZoom$10.L$5;
                e e2 = (e)transformableKt$detectZoom$10.L$4;
                a28 = (a2)transformableKt$detectZoom$10.L$3;
                k k2 = (k)transformableKt$detectZoom$10.L$2;
                a27 = (a2)transformableKt$detectZoom$10.L$1;
                c c2 = (c)transformableKt$detectZoom$10.L$0;
                r.throwOnFailure(object0);
                c3 = c2;
                v10 = v6;
                object2 = object0;
                object3 = object1;
                f7 = f5;
                f8 = f4;
                e1 = e2;
                f3 = f6;
                k1 = k2;
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    alab1:
        while(true) {
            List list0 = ((m)object2).getChanges();
            int v11 = list0.size();
            int v12 = 0;
            while(true) {
                if(v12 < v11) {
                    if(!((y)list0.get(v12)).isConsumed()) {
                        ++v12;
                        continue;
                    }
                    else if(v8 == 0) {
                        z = true;
                        break;
                    }
                }
                z = false;
                break;
            }
            if(v10 == 0 && !z) {
                List list1 = m0.getChanges();
                int v13 = list1.size();
                int v14 = 0;
                while(true) {
                    if(v14 >= v13) {
                        break;
                    }
                    if(!((y)list1.get(v14)).getPressed()) {
                        ++v14;
                        continue;
                    }
                    v3 = v7;
                    v4 = v8;
                    v2 = v9;
                    f2 = f7;
                    f1 = f8;
                    a22 = a27;
                    a23 = a28;
                    c1 = c3;
                    object1 = object3;
                label_122:
                    transformableKt$detectZoom$10.L$0 = c1;
                    transformableKt$detectZoom$10.L$1 = a22;
                    transformableKt$detectZoom$10.L$2 = k1;
                    transformableKt$detectZoom$10.L$3 = a23;
                    transformableKt$detectZoom$10.L$4 = e1;
                    transformableKt$detectZoom$10.L$5 = null;
                    transformableKt$detectZoom$10.F$0 = f3;
                    transformableKt$detectZoom$10.F$1 = f2;
                    transformableKt$detectZoom$10.J$0 = v2;
                    transformableKt$detectZoom$10.I$0 = v4;
                    transformableKt$detectZoom$10.F$2 = f1;
                    transformableKt$detectZoom$10.I$1 = v3;
                    transformableKt$detectZoom$10.label = 2;
                    Object object4 = c.awaitPointerEvent$default(c1, null, transformableKt$detectZoom$10, 1, null);
                    if(object4 == object1) {
                        break alab1;
                    }
                    object0 = object4;
                    a28 = a23;
                    v5 = v3;
                    a27 = a22;
                label_141:
                    float f9 = f3;
                    e e3 = e1;
                    List list2 = ((m)object0).getChanges();
                    int v15 = list2.size();
                    int v16 = 0;
                    while(true) {
                        v17 = 0;
                        if(v16 < v15) {
                            if(((y)list2.get(v16)).isConsumed()) {
                                v17 = 1;
                            }
                            else {
                                ++v16;
                                continue;
                            }
                        }
                        break;
                    }
                    if(v17 == 0) {
                        List list3 = ((m)object0).getChanges();
                        int v18 = list3.size();
                        v19 = 0;
                        for(int v20 = 0; v20 < v18; ++v20) {
                            f.addPointerInputChange(e3, ((y)list3.get(v20)));
                        }
                        float f10 = TransformGestureDetectorKt.calculateZoom(((m)object0));
                        float f11 = TransformGestureDetectorKt.calculateRotation(((m)object0));
                        e4 = e3;
                        long v21 = TransformGestureDetectorKt.calculatePan(((m)object0));
                        if(v4 == 0) {
                            f2 *= f10;
                            f9 += f11;
                            v2 = i.plus-MK-Hz9U(v2, v21);
                            f12 = f11;
                            float f13 = TransformGestureDetectorKt.calculateCentroidSize(((m)object0), false);
                            v22 = 0;
                            float f14 = Math.abs(3.141593f * f9 * f13 / 180.0f);
                            if(Math.abs(1.0f - f2) * f13 > f1 || f14 > f1 || i.getDistance-impl(v2) > f1 && ((Boolean)((l)a28.getValue()).invoke(i.box-impl(v21))).booleanValue()) {
                                int v23 = !((Boolean)a27.getValue()).booleanValue() || f14 >= f1 ? 0 : 1;
                                k1.trySend-JP2dKIU(n.INSTANCE);
                                v24 = v23;
                                v25 = 1;
                                goto label_185;
                            }
                        }
                        else {
                            f12 = f11;
                            v22 = v4;
                        }
                        v24 = v5;
                        v25 = v22;
                    label_185:
                        if(v25 == 0) {
                            f16 = f1;
                        }
                        else {
                            long v26 = TransformGestureDetectorKt.calculateCentroid(((m)object0), false);
                            float f15 = v24 == 0 ? f12 : 0.0f;
                            if(f15 != 0.0f) {
                                f16 = f1;
                                k1.trySend-JP2dKIU(new me.saket.telephoto.zoomable.internal.m(f10, v21, f15, v26, null));
                            }
                            else if(f10 == 1.0f) {
                                f16 = f1;
                                if(!i.equals-impl0(v21, i.Companion.getZero-F1C5BW0()) && ((Boolean)((l)a28.getValue()).invoke(i.box-impl(v21))).booleanValue()) {
                                    k1.trySend-JP2dKIU(new me.saket.telephoto.zoomable.internal.m(1.0f, v21, 0.0f, v26, null));
                                }
                            }
                            else {
                                f16 = f1;
                                k1.trySend-JP2dKIU(new me.saket.telephoto.zoomable.internal.m(f10, v21, 0.0f, v26, null));
                            }
                            List list4 = ((m)object0).getChanges();
                            int v27 = list4.size();
                            for(int v28 = 0; v28 < v27; ++v28) {
                                y y0 = (y)list4.get(v28);
                                if(androidx.compose.ui.input.pointer.n.positionChanged(y0)) {
                                    y0.consume();
                                }
                            }
                        }
                        v7 = v24;
                        f17 = f2;
                        v9 = v2;
                        v8 = v25;
                    }
                    else {
                        v19 = v17;
                        f16 = f1;
                        e4 = e3;
                        k1.trySend-JP2dKIU(new o(J.Companion.getZero-9UxMQ8M(), null));
                        v7 = v5;
                        f17 = f2;
                        v9 = v2;
                        v8 = v4;
                    }
                    transformableKt$detectZoom$10.L$0 = c1;
                    transformableKt$detectZoom$10.L$1 = a27;
                    transformableKt$detectZoom$10.L$2 = k1;
                    transformableKt$detectZoom$10.L$3 = a28;
                    transformableKt$detectZoom$10.L$4 = e4;
                    transformableKt$detectZoom$10.L$5 = (m)object0;
                    transformableKt$detectZoom$10.F$0 = f9;
                    transformableKt$detectZoom$10.F$1 = f17;
                    transformableKt$detectZoom$10.J$0 = v9;
                    transformableKt$detectZoom$10.I$0 = v8;
                    f8 = f16;
                    transformableKt$detectZoom$10.F$2 = f8;
                    transformableKt$detectZoom$10.I$1 = v7;
                    transformableKt$detectZoom$10.I$2 = v19;
                    transformableKt$detectZoom$10.label = 3;
                    object2 = ((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c1).awaitPointerEvent(PointerEventPass.Final, transformableKt$detectZoom$10);
                    object3 = object1;
                    if(object2 == object3) {
                        return object3;
                    }
                    c3 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c1;
                    m0 = (m)object0;
                    f7 = f17;
                    v10 = v19;
                    e1 = e4;
                    f3 = f9;
                    continue alab1;
                }
            }
            return L.INSTANCE;
        }
        return object1;
    }

    public static final w transformable(w w0, me.saket.telephoto.zoomable.internal.r r0, l l0, boolean z, l l1, boolean z1) {
        A.checkNotNullParameter(w0, "<this>");
        A.checkNotNullParameter(r0, "state");
        A.checkNotNullParameter(l0, "canPan");
        A.checkNotNullParameter(l1, "onTransformStopped");
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? androidx.compose.ui.n.composed(w0, new l(r0, l0, z1, z) {
            final l $canPan$inlined;
            final boolean $enabled$inlined;
            final boolean $lockRotationOnZoomPan$inlined;
            final me.saket.telephoto.zoomable.internal.r $state$inlined;

            {
                this.$state$inlined = r0;
                this.$canPan$inlined = l0;
                this.$enabled$inlined = z;
                this.$lockRotationOnZoomPan$inlined = z1;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                A.checkNotNullParameter(n00, "$this$null");
                n00.setName("transformable");
                n00.getProperties().set("state", this.$state$inlined);
                n00.getProperties().set("canPan", this.$canPan$inlined);
                j0.k(this.$enabled$inlined, n00.getProperties(), "enabled", n00).set("lockRotationOnZoomPan", Boolean.valueOf(this.$lockRotationOnZoomPan$inlined));
            }
        }, new q(z, l0, l1, z1, r0) {
            final l $canPan;
            final boolean $enabled;
            final boolean $lockRotationOnZoomPan;
            final l $onTransformStopped;
            final me.saket.telephoto.zoomable.internal.r $state;

            {
                this.$lockRotationOnZoomPan = z;
                this.$canPan = l0;
                this.$onTransformStopped = l1;
                this.$enabled = z1;
                this.$state = r0;
                super(3);
            }

            public final w invoke(w w0, androidx.compose.runtime.o o0, int v) {
                A.checkNotNullParameter(w0, "$this$composed");
                ((s)o0).startReplaceableGroup(0x35900363);
                a2 a20 = N1.rememberUpdatedState(Boolean.valueOf(this.$lockRotationOnZoomPan), ((s)o0), 0);
                a2 a21 = N1.rememberUpdatedState(this.$canPan, ((s)o0), 0);
                a2 a22 = N1.rememberUpdatedState(this.$onTransformStopped, ((s)o0), 0);
                ((s)o0).startReplaceableGroup(0xE2A708A4);
                Object object0 = ((s)o0).rememberedValue();
                androidx.compose.runtime.n n0 = androidx.compose.runtime.o.Companion;
                if(object0 == n0.getEmpty()) {
                    object0 = kotlinx.coroutines.channels.n.Channel$default(0x7FFFFFFF, null, null, 6, null);
                    ((s)o0).updateRememberedValue(object0);
                }
                ((s)o0).endReplaceableGroup();
                ((s)o0).startReplaceableGroup(0x47718A11);
                if(this.$enabled) {
                    me.saket.telephoto.zoomable.internal.TransformableKt.transformable.3.1 transformableKt$transformable$3$10 = new p(this.$state, a22, null) {
                        final k $channel;
                        final me.saket.telephoto.zoomable.internal.r $state;
                        final a2 $updatedOnGestureEnd;
                        private Object L$0;
                        Object L$1;
                        Object L$2;
                        int label;

                        {
                            this.$channel = k0;
                            this.$state = r0;
                            this.$updatedOnGestureEnd = a20;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final d create(Object object0, d d0) {
                            d d1 = new me.saket.telephoto.zoomable.internal.TransformableKt.transformable.3.1(this.$channel, this.$state, this.$updatedOnGestureEnd, d0);
                            d1.L$0 = object0;
                            return d1;
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((V)object0), ((d)object1));
                        }

                        public final Object invoke(V v0, d d0) {
                            return ((me.saket.telephoto.zoomable.internal.TransformableKt.transformable.3.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            Ref.ObjectRef ref$ObjectRef2;
                            V v1;
                            Ref.ObjectRef ref$ObjectRef1;
                            Ref.ObjectRef ref$ObjectRef0;
                            V v0;
                            Object object1 = a.getCOROUTINE_SUSPENDED();
                        alab1:
                            switch(this.label) {
                                case 0: {
                                    r.throwOnFailure(object0);
                                    v0 = (V)this.L$0;
                                    break;
                                }
                                case 1: {
                                    ref$ObjectRef0 = (Ref.ObjectRef)this.L$2;
                                    ref$ObjectRef1 = (Ref.ObjectRef)this.L$1;
                                    v1 = (V)this.L$0;
                                    r.throwOnFailure(object0);
                                    goto label_31;
                                }
                                case 2: {
                                    ref$ObjectRef2 = (Ref.ObjectRef)this.L$1;
                                    V v2 = (V)this.L$0;
                                    try {
                                        v0 = v2;
                                        r.throwOnFailure(object0);
                                        v0 = v2;
                                        while(true) {
                                        label_16:
                                            o o0 = ref$ObjectRef2.element instanceof o ? ((o)ref$ObjectRef2.element) : null;
                                            if(o0 != null) {
                                                ((l)this.$updatedOnGestureEnd.getValue()).invoke(J.box-impl(o0.getVelocity-9UxMQ8M()));
                                            }
                                            break alab1;
                                        }
                                    }
                                    catch(CancellationException unused_ex) {
                                        break;
                                    }
                                }
                                default: {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                            }
                        label_19:
                            if(W.isActive(v0)) {
                                ref$ObjectRef0 = new Ref.ObjectRef();
                                this.L$0 = v0;
                                this.L$1 = ref$ObjectRef0;
                                this.L$2 = ref$ObjectRef0;
                                this.label = 1;
                                Object object2 = this.$channel.receive(this);
                                if(object2 == object1) {
                                    return object1;
                                }
                                v1 = v0;
                                object0 = object2;
                                ref$ObjectRef1 = ref$ObjectRef0;
                            label_31:
                                ref$ObjectRef0.element = object0;
                                if(!(ref$ObjectRef1.element instanceof n)) {
                                    v0 = v1;
                                    goto label_19;
                                }
                                try {
                                    me.saket.telephoto.zoomable.internal.TransformableKt.transformable.3.1.1 transformableKt$transformable$3$1$10 = new p(this.$channel, null) {
                                        final k $channel;
                                        final Ref.ObjectRef $event;
                                        private Object L$0;
                                        Object L$1;
                                        int label;

                                        {
                                            this.$event = ref$ObjectRef0;
                                            this.$channel = k0;
                                            super(2, d0);
                                        }

                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final d create(Object object0, d d0) {
                                            d d1 = new me.saket.telephoto.zoomable.internal.TransformableKt.transformable.3.1.1(this.$event, this.$channel, d0);
                                            d1.L$0 = object0;
                                            return d1;
                                        }

                                        @Override  // U7.p
                                        public Object invoke(Object object0, Object object1) {
                                            return this.invoke(((me.saket.telephoto.zoomable.internal.q)object0), ((d)object1));
                                        }

                                        public final Object invoke(me.saket.telephoto.zoomable.internal.q q0, d d0) {
                                            return ((me.saket.telephoto.zoomable.internal.TransformableKt.transformable.3.1.1)this.create(q0, d0)).invokeSuspend(L.INSTANCE);
                                        }

                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object object0) {
                                            Ref.ObjectRef ref$ObjectRef0;
                                            me.saket.telephoto.zoomable.internal.q q0;
                                            Object object1 = a.getCOROUTINE_SUSPENDED();
                                            switch(this.label) {
                                                case 0: {
                                                    r.throwOnFailure(object0);
                                                    q0 = (me.saket.telephoto.zoomable.internal.q)this.L$0;
                                                    goto label_10;
                                                }
                                                case 1: {
                                                    ref$ObjectRef0 = (Ref.ObjectRef)this.L$1;
                                                    q0 = (me.saket.telephoto.zoomable.internal.q)this.L$0;
                                                    r.throwOnFailure(object0);
                                                    break;
                                                }
                                                default: {
                                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                }
                                            }
                                            while(true) {
                                                ref$ObjectRef0.element = object0;
                                            label_10:
                                                Object object2 = this.$event.element;
                                                if(object2 instanceof o) {
                                                    break;
                                                }
                                                me.saket.telephoto.zoomable.internal.m m0 = object2 instanceof me.saket.telephoto.zoomable.internal.m ? ((me.saket.telephoto.zoomable.internal.m)object2) : null;
                                                if(m0 != null) {
                                                    ((me.saket.telephoto.zoomable.internal.a)q0).transformBy-0DeBYlg(m0.getZoomChange(), m0.getPanChange-F1C5BW0(), m0.getRotationChange(), m0.getCentroid-F1C5BW0());
                                                }
                                                ref$ObjectRef0 = this.$event;
                                                this.L$0 = q0;
                                                this.L$1 = ref$ObjectRef0;
                                                this.label = 1;
                                                object0 = this.$channel.receive(this);
                                                if(object0 != object1) {
                                                    continue;
                                                }
                                                return object1;
                                            }
                                            return L.INSTANCE;
                                        }
                                    };
                                    this.L$0 = v1;
                                    this.L$1 = ref$ObjectRef1;
                                    this.L$2 = null;
                                    this.label = 2;
                                    if(((DefaultTransformableState)this.$state).transform(MutatePriority.UserInput, transformableKt$transformable$3$1$10, this) == object1) {
                                        return object1;
                                    }
                                    try {
                                        ref$ObjectRef2 = ref$ObjectRef1;
                                        v0 = v1;
                                        goto label_16;
                                    }
                                    catch(CancellationException unused_ex) {
                                        goto label_19;
                                    }
                                }
                                catch(CancellationException unused_ex) {
                                    v0 = v1;
                                    goto label_19;
                                }
                            }
                            return L.INSTANCE;
                        }
                    };
                    EffectsKt.LaunchedEffect(this.$state, transformableKt$transformable$3$10, ((s)o0), 0x40);
                }
                ((s)o0).endReplaceableGroup();
                ((s)o0).startReplaceableGroup(0xE2A708A4);
                Object object1 = ((s)o0).rememberedValue();
                if(object1 == n0.getEmpty()) {
                    object1 = new p(((k)object0), a21, null) {
                        final k $channel;
                        final a2 $updatePanZoomLock;
                        final a2 $updatedCanPan;
                        private Object L$0;
                        int label;

                        {
                            this.$updatePanZoomLock = a20;
                            this.$channel = k0;
                            this.$updatedCanPan = a21;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final d create(Object object0, d d0) {
                            d d1 = new me.saket.telephoto.zoomable.internal.TransformableKt.transformable.3.block.1.1(this.$updatePanZoomLock, this.$channel, this.$updatedCanPan, d0);
                            d1.L$0 = object0;
                            return d1;
                        }

                        public final Object invoke(H h0, d d0) {
                            return ((me.saket.telephoto.zoomable.internal.TransformableKt.transformable.3.block.1.1)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((H)object0), ((d)object1));
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            Object object1 = a.getCOROUTINE_SUSPENDED();
                            switch(this.label) {
                                case 0: {
                                    r.throwOnFailure(object0);
                                    me.saket.telephoto.zoomable.internal.TransformableKt.transformable.3.block.1.1.1 transformableKt$transformable$3$block$1$1$10 = new p(this.$updatePanZoomLock, this.$channel, this.$updatedCanPan, null) {
                                        final H $$this$null;
                                        final k $channel;
                                        final a2 $updatePanZoomLock;
                                        final a2 $updatedCanPan;
                                        private Object L$0;
                                        int label;

                                        {
                                            this.$$this$null = h0;
                                            this.$updatePanZoomLock = a20;
                                            this.$channel = k0;
                                            this.$updatedCanPan = a21;
                                            super(2, d0);
                                        }

                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final d create(Object object0, d d0) {
                                            d d1 = new me.saket.telephoto.zoomable.internal.TransformableKt.transformable.3.block.1.1.1(this.$$this$null, this.$updatePanZoomLock, this.$channel, this.$updatedCanPan, d0);
                                            d1.L$0 = object0;
                                            return d1;
                                        }

                                        @Override  // U7.p
                                        public Object invoke(Object object0, Object object1) {
                                            return this.invoke(((V)object0), ((d)object1));
                                        }

                                        public final Object invoke(V v0, d d0) {
                                            return ((me.saket.telephoto.zoomable.internal.TransformableKt.transformable.3.block.1.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                        }

                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object object0) {
                                            Object object1 = a.getCOROUTINE_SUSPENDED();
                                            switch(this.label) {
                                                case 0: {
                                                    r.throwOnFailure(object0);
                                                    me.saket.telephoto.zoomable.internal.TransformableKt.transformable.3.block.1.1.1.1 transformableKt$transformable$3$block$1$1$1$10 = new p(this.$channel, this.$updatedCanPan, ((V)this.L$0), null) {
                                                        final V $$this$coroutineScope;
                                                        final k $channel;
                                                        final a2 $updatePanZoomLock;
                                                        final a2 $updatedCanPan;
                                                        int I$0;
                                                        private Object L$0;
                                                        int label;

                                                        {
                                                            this.$updatePanZoomLock = a20;
                                                            this.$channel = k0;
                                                            this.$updatedCanPan = a21;
                                                            this.$$this$coroutineScope = v0;
                                                            super(2, d0);
                                                        }

                                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                        public final d create(Object object0, d d0) {
                                                            d d1 = new me.saket.telephoto.zoomable.internal.TransformableKt.transformable.3.block.1.1.1.1(this.$updatePanZoomLock, this.$channel, this.$updatedCanPan, this.$$this$coroutineScope, d0);
                                                            d1.L$0 = object0;
                                                            return d1;
                                                        }

                                                        public final Object invoke(c c0, d d0) {
                                                            return ((me.saket.telephoto.zoomable.internal.TransformableKt.transformable.3.block.1.1.1.1)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
                                                        }

                                                        @Override  // U7.p
                                                        public Object invoke(Object object0, Object object1) {
                                                            return this.invoke(((c)object0), ((d)object1));
                                                        }

                                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                        public final Object invokeSuspend(Object object0) {
                                                            o o0;
                                                            k k0;
                                                            int v1;
                                                            Throwable throwable1;
                                                            e e0;
                                                            Object object1 = a.getCOROUTINE_SUSPENDED();
                                                            int v = 1;
                                                            switch(this.label) {
                                                                case 0: {
                                                                    r.throwOnFailure(object0);
                                                                    c c0 = (c)this.L$0;
                                                                    e0 = new e();
                                                                    try {
                                                                        this.L$0 = e0;
                                                                        this.I$0 = 0;
                                                                        this.label = 1;
                                                                        if(TransformableKt.access$detectZoom(c0, this.$updatePanZoomLock, this.$channel, this.$updatedCanPan, e0, this) == object1) {
                                                                            return object1;
                                                                        }
                                                                        v1 = 0;
                                                                        break;
                                                                    }
                                                                    catch(CancellationException cancellationException0) {
                                                                        goto label_24;
                                                                    }
                                                                    catch(Throwable throwable0) {
                                                                    }
                                                                    v = 0;
                                                                    throwable1 = throwable0;
                                                                    goto label_33;
                                                                }
                                                                case 1: {
                                                                    v1 = this.I$0;
                                                                    e0 = (e)this.L$0;
                                                                    try {
                                                                        r.throwOnFailure(object0);
                                                                        break;
                                                                    }
                                                                    catch(CancellationException cancellationException0) {
                                                                        try {
                                                                        label_24:
                                                                            if(!W.isActive(this.$$this$coroutineScope)) {
                                                                                throw cancellationException0;
                                                                            }
                                                                        }
                                                                        catch(Throwable throwable1) {
                                                                            goto label_33;
                                                                        }
                                                                        k0 = this.$channel;
                                                                        o0 = new o(J.Companion.getZero-9UxMQ8M(), null);
                                                                        k0.trySend-JP2dKIU(o0);
                                                                        return L.INSTANCE;
                                                                    }
                                                                    catch(Throwable throwable1) {
                                                                        v = v1;
                                                                    }
                                                                label_33:
                                                                    o o1 = new o((v == 0 ? e0.calculateVelocity-9UxMQ8M() : J.Companion.getZero-9UxMQ8M()), null);
                                                                    this.$channel.trySend-JP2dKIU(o1);
                                                                    throw throwable1;
                                                                }
                                                                default: {
                                                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                                }
                                                            }
                                                            long v2 = v1 == 0 ? e0.calculateVelocity-9UxMQ8M() : J.Companion.getZero-9UxMQ8M();
                                                            k0 = this.$channel;
                                                            o0 = new o(v2, null);
                                                            k0.trySend-JP2dKIU(o0);
                                                            return L.INSTANCE;
                                                        }
                                                    };
                                                    this.label = 1;
                                                    return ForEachGestureKt.awaitEachGesture(this.$$this$null, transformableKt$transformable$3$block$1$1$1$10, this) == object1 ? object1 : L.INSTANCE;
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
                                    this.label = 1;
                                    return W.coroutineScope(transformableKt$transformable$3$block$1$1$10, this) == object1 ? object1 : L.INSTANCE;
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
                    ((s)o0).updateRememberedValue(object1);
                }
                ((s)o0).endReplaceableGroup();
                w w1 = this.$enabled ? Q.pointerInput(w.Companion, L.INSTANCE, ((p)object1)) : w.Companion;
                ((s)o0).endReplaceableGroup();
                return w1;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((androidx.compose.runtime.o)object1), ((Number)object2).intValue());
            }
        }) : androidx.compose.ui.n.composed(w0, InspectableValueKt.getNoInspectorInfo(), new q(z, l0, l1, z1, r0) {
            final l $canPan;
            final boolean $enabled;
            final boolean $lockRotationOnZoomPan;
            final l $onTransformStopped;
            final me.saket.telephoto.zoomable.internal.r $state;

            {
                this.$lockRotationOnZoomPan = z;
                this.$canPan = l0;
                this.$onTransformStopped = l1;
                this.$enabled = z1;
                this.$state = r0;
                super(3);
            }

            public final w invoke(w w0, androidx.compose.runtime.o o0, int v) {
                A.checkNotNullParameter(w0, "$this$composed");
                ((s)o0).startReplaceableGroup(0x35900363);
                a2 a20 = N1.rememberUpdatedState(Boolean.valueOf(this.$lockRotationOnZoomPan), ((s)o0), 0);
                a2 a21 = N1.rememberUpdatedState(this.$canPan, ((s)o0), 0);
                a2 a22 = N1.rememberUpdatedState(this.$onTransformStopped, ((s)o0), 0);
                ((s)o0).startReplaceableGroup(0xE2A708A4);
                Object object0 = ((s)o0).rememberedValue();
                androidx.compose.runtime.n n0 = androidx.compose.runtime.o.Companion;
                if(object0 == n0.getEmpty()) {
                    object0 = kotlinx.coroutines.channels.n.Channel$default(0x7FFFFFFF, null, null, 6, null);
                    ((s)o0).updateRememberedValue(object0);
                }
                ((s)o0).endReplaceableGroup();
                ((s)o0).startReplaceableGroup(0x47718A11);
                if(this.$enabled) {
                    me.saket.telephoto.zoomable.internal.TransformableKt.transformable.3.1 transformableKt$transformable$3$10 = new p(this.$state, a22, null) {
                        final k $channel;
                        final me.saket.telephoto.zoomable.internal.r $state;
                        final a2 $updatedOnGestureEnd;
                        private Object L$0;
                        Object L$1;
                        Object L$2;
                        int label;

                        {
                            this.$channel = k0;
                            this.$state = r0;
                            this.$updatedOnGestureEnd = a20;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final d create(Object object0, d d0) {
                            d d1 = new me.saket.telephoto.zoomable.internal.TransformableKt.transformable.3.1(this.$channel, this.$state, this.$updatedOnGestureEnd, d0);
                            d1.L$0 = object0;
                            return d1;
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((V)object0), ((d)object1));
                        }

                        public final Object invoke(V v0, d d0) {
                            return ((me.saket.telephoto.zoomable.internal.TransformableKt.transformable.3.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            Ref.ObjectRef ref$ObjectRef2;
                            V v1;
                            Ref.ObjectRef ref$ObjectRef1;
                            Ref.ObjectRef ref$ObjectRef0;
                            V v0;
                            Object object1 = a.getCOROUTINE_SUSPENDED();
                        alab1:
                            switch(this.label) {
                                case 0: {
                                    r.throwOnFailure(object0);
                                    v0 = (V)this.L$0;
                                    break;
                                }
                                case 1: {
                                    ref$ObjectRef0 = (Ref.ObjectRef)this.L$2;
                                    ref$ObjectRef1 = (Ref.ObjectRef)this.L$1;
                                    v1 = (V)this.L$0;
                                    r.throwOnFailure(object0);
                                    goto label_31;
                                }
                                case 2: {
                                    ref$ObjectRef2 = (Ref.ObjectRef)this.L$1;
                                    V v2 = (V)this.L$0;
                                    try {
                                        v0 = v2;
                                        r.throwOnFailure(object0);
                                        v0 = v2;
                                        while(true) {
                                        label_16:
                                            o o0 = ref$ObjectRef2.element instanceof o ? ((o)ref$ObjectRef2.element) : null;
                                            if(o0 != null) {
                                                ((l)this.$updatedOnGestureEnd.getValue()).invoke(J.box-impl(o0.getVelocity-9UxMQ8M()));
                                            }
                                            break alab1;
                                        }
                                    }
                                    catch(CancellationException unused_ex) {
                                        break;
                                    }
                                }
                                default: {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                            }
                        label_19:
                            if(W.isActive(v0)) {
                                ref$ObjectRef0 = new Ref.ObjectRef();
                                this.L$0 = v0;
                                this.L$1 = ref$ObjectRef0;
                                this.L$2 = ref$ObjectRef0;
                                this.label = 1;
                                Object object2 = this.$channel.receive(this);
                                if(object2 == object1) {
                                    return object1;
                                }
                                v1 = v0;
                                object0 = object2;
                                ref$ObjectRef1 = ref$ObjectRef0;
                            label_31:
                                ref$ObjectRef0.element = object0;
                                if(!(ref$ObjectRef1.element instanceof n)) {
                                    v0 = v1;
                                    goto label_19;
                                }
                                try {
                                    me.saket.telephoto.zoomable.internal.TransformableKt.transformable.3.1.1 transformableKt$transformable$3$1$10 = new p(this.$channel, null) {
                                        final k $channel;
                                        final Ref.ObjectRef $event;
                                        private Object L$0;
                                        Object L$1;
                                        int label;

                                        {
                                            this.$event = ref$ObjectRef0;
                                            this.$channel = k0;
                                            super(2, d0);
                                        }

                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final d create(Object object0, d d0) {
                                            d d1 = new me.saket.telephoto.zoomable.internal.TransformableKt.transformable.3.1.1(this.$event, this.$channel, d0);
                                            d1.L$0 = object0;
                                            return d1;
                                        }

                                        @Override  // U7.p
                                        public Object invoke(Object object0, Object object1) {
                                            return this.invoke(((me.saket.telephoto.zoomable.internal.q)object0), ((d)object1));
                                        }

                                        public final Object invoke(me.saket.telephoto.zoomable.internal.q q0, d d0) {
                                            return ((me.saket.telephoto.zoomable.internal.TransformableKt.transformable.3.1.1)this.create(q0, d0)).invokeSuspend(L.INSTANCE);
                                        }

                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object object0) {
                                            Ref.ObjectRef ref$ObjectRef0;
                                            me.saket.telephoto.zoomable.internal.q q0;
                                            Object object1 = a.getCOROUTINE_SUSPENDED();
                                            switch(this.label) {
                                                case 0: {
                                                    r.throwOnFailure(object0);
                                                    q0 = (me.saket.telephoto.zoomable.internal.q)this.L$0;
                                                    goto label_10;
                                                }
                                                case 1: {
                                                    ref$ObjectRef0 = (Ref.ObjectRef)this.L$1;
                                                    q0 = (me.saket.telephoto.zoomable.internal.q)this.L$0;
                                                    r.throwOnFailure(object0);
                                                    break;
                                                }
                                                default: {
                                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                }
                                            }
                                            while(true) {
                                                ref$ObjectRef0.element = object0;
                                            label_10:
                                                Object object2 = this.$event.element;
                                                if(object2 instanceof o) {
                                                    break;
                                                }
                                                me.saket.telephoto.zoomable.internal.m m0 = object2 instanceof me.saket.telephoto.zoomable.internal.m ? ((me.saket.telephoto.zoomable.internal.m)object2) : null;
                                                if(m0 != null) {
                                                    ((me.saket.telephoto.zoomable.internal.a)q0).transformBy-0DeBYlg(m0.getZoomChange(), m0.getPanChange-F1C5BW0(), m0.getRotationChange(), m0.getCentroid-F1C5BW0());
                                                }
                                                ref$ObjectRef0 = this.$event;
                                                this.L$0 = q0;
                                                this.L$1 = ref$ObjectRef0;
                                                this.label = 1;
                                                object0 = this.$channel.receive(this);
                                                if(object0 != object1) {
                                                    continue;
                                                }
                                                return object1;
                                            }
                                            return L.INSTANCE;
                                        }
                                    };
                                    this.L$0 = v1;
                                    this.L$1 = ref$ObjectRef1;
                                    this.L$2 = null;
                                    this.label = 2;
                                    if(((DefaultTransformableState)this.$state).transform(MutatePriority.UserInput, transformableKt$transformable$3$1$10, this) == object1) {
                                        return object1;
                                    }
                                    try {
                                        ref$ObjectRef2 = ref$ObjectRef1;
                                        v0 = v1;
                                        goto label_16;
                                    }
                                    catch(CancellationException unused_ex) {
                                        goto label_19;
                                    }
                                }
                                catch(CancellationException unused_ex) {
                                    v0 = v1;
                                    goto label_19;
                                }
                            }
                            return L.INSTANCE;
                        }
                    };
                    EffectsKt.LaunchedEffect(this.$state, transformableKt$transformable$3$10, ((s)o0), 0x40);
                }
                ((s)o0).endReplaceableGroup();
                ((s)o0).startReplaceableGroup(0xE2A708A4);
                Object object1 = ((s)o0).rememberedValue();
                if(object1 == n0.getEmpty()) {
                    object1 = new p(((k)object0), a21, null) {
                        final k $channel;
                        final a2 $updatePanZoomLock;
                        final a2 $updatedCanPan;
                        private Object L$0;
                        int label;

                        {
                            this.$updatePanZoomLock = a20;
                            this.$channel = k0;
                            this.$updatedCanPan = a21;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final d create(Object object0, d d0) {
                            d d1 = new me.saket.telephoto.zoomable.internal.TransformableKt.transformable.3.block.1.1(this.$updatePanZoomLock, this.$channel, this.$updatedCanPan, d0);
                            d1.L$0 = object0;
                            return d1;
                        }

                        public final Object invoke(H h0, d d0) {
                            return ((me.saket.telephoto.zoomable.internal.TransformableKt.transformable.3.block.1.1)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((H)object0), ((d)object1));
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            Object object1 = a.getCOROUTINE_SUSPENDED();
                            switch(this.label) {
                                case 0: {
                                    r.throwOnFailure(object0);
                                    me.saket.telephoto.zoomable.internal.TransformableKt.transformable.3.block.1.1.1 transformableKt$transformable$3$block$1$1$10 = new p(this.$updatePanZoomLock, this.$channel, this.$updatedCanPan, null) {
                                        final H $$this$null;
                                        final k $channel;
                                        final a2 $updatePanZoomLock;
                                        final a2 $updatedCanPan;
                                        private Object L$0;
                                        int label;

                                        {
                                            this.$$this$null = h0;
                                            this.$updatePanZoomLock = a20;
                                            this.$channel = k0;
                                            this.$updatedCanPan = a21;
                                            super(2, d0);
                                        }

                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final d create(Object object0, d d0) {
                                            d d1 = new me.saket.telephoto.zoomable.internal.TransformableKt.transformable.3.block.1.1.1(this.$$this$null, this.$updatePanZoomLock, this.$channel, this.$updatedCanPan, d0);
                                            d1.L$0 = object0;
                                            return d1;
                                        }

                                        @Override  // U7.p
                                        public Object invoke(Object object0, Object object1) {
                                            return this.invoke(((V)object0), ((d)object1));
                                        }

                                        public final Object invoke(V v0, d d0) {
                                            return ((me.saket.telephoto.zoomable.internal.TransformableKt.transformable.3.block.1.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                        }

                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object object0) {
                                            Object object1 = a.getCOROUTINE_SUSPENDED();
                                            switch(this.label) {
                                                case 0: {
                                                    r.throwOnFailure(object0);
                                                    me.saket.telephoto.zoomable.internal.TransformableKt.transformable.3.block.1.1.1.1 transformableKt$transformable$3$block$1$1$1$10 = new p(this.$channel, this.$updatedCanPan, ((V)this.L$0), null) {
                                                        final V $$this$coroutineScope;
                                                        final k $channel;
                                                        final a2 $updatePanZoomLock;
                                                        final a2 $updatedCanPan;
                                                        int I$0;
                                                        private Object L$0;
                                                        int label;

                                                        {
                                                            this.$updatePanZoomLock = a20;
                                                            this.$channel = k0;
                                                            this.$updatedCanPan = a21;
                                                            this.$$this$coroutineScope = v0;
                                                            super(2, d0);
                                                        }

                                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                        public final d create(Object object0, d d0) {
                                                            d d1 = new me.saket.telephoto.zoomable.internal.TransformableKt.transformable.3.block.1.1.1.1(this.$updatePanZoomLock, this.$channel, this.$updatedCanPan, this.$$this$coroutineScope, d0);
                                                            d1.L$0 = object0;
                                                            return d1;
                                                        }

                                                        public final Object invoke(c c0, d d0) {
                                                            return ((me.saket.telephoto.zoomable.internal.TransformableKt.transformable.3.block.1.1.1.1)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
                                                        }

                                                        @Override  // U7.p
                                                        public Object invoke(Object object0, Object object1) {
                                                            return this.invoke(((c)object0), ((d)object1));
                                                        }

                                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                        public final Object invokeSuspend(Object object0) {
                                                            o o0;
                                                            k k0;
                                                            int v1;
                                                            Throwable throwable1;
                                                            e e0;
                                                            Object object1 = a.getCOROUTINE_SUSPENDED();
                                                            int v = 1;
                                                            switch(this.label) {
                                                                case 0: {
                                                                    r.throwOnFailure(object0);
                                                                    c c0 = (c)this.L$0;
                                                                    e0 = new e();
                                                                    try {
                                                                        this.L$0 = e0;
                                                                        this.I$0 = 0;
                                                                        this.label = 1;
                                                                        if(TransformableKt.access$detectZoom(c0, this.$updatePanZoomLock, this.$channel, this.$updatedCanPan, e0, this) == object1) {
                                                                            return object1;
                                                                        }
                                                                        v1 = 0;
                                                                        break;
                                                                    }
                                                                    catch(CancellationException cancellationException0) {
                                                                        goto label_24;
                                                                    }
                                                                    catch(Throwable throwable0) {
                                                                    }
                                                                    v = 0;
                                                                    throwable1 = throwable0;
                                                                    goto label_33;
                                                                }
                                                                case 1: {
                                                                    v1 = this.I$0;
                                                                    e0 = (e)this.L$0;
                                                                    try {
                                                                        r.throwOnFailure(object0);
                                                                        break;
                                                                    }
                                                                    catch(CancellationException cancellationException0) {
                                                                        try {
                                                                        label_24:
                                                                            if(!W.isActive(this.$$this$coroutineScope)) {
                                                                                throw cancellationException0;
                                                                            }
                                                                        }
                                                                        catch(Throwable throwable1) {
                                                                            goto label_33;
                                                                        }
                                                                        k0 = this.$channel;
                                                                        o0 = new o(J.Companion.getZero-9UxMQ8M(), null);
                                                                        k0.trySend-JP2dKIU(o0);
                                                                        return L.INSTANCE;
                                                                    }
                                                                    catch(Throwable throwable1) {
                                                                        v = v1;
                                                                    }
                                                                label_33:
                                                                    o o1 = new o((v == 0 ? e0.calculateVelocity-9UxMQ8M() : J.Companion.getZero-9UxMQ8M()), null);
                                                                    this.$channel.trySend-JP2dKIU(o1);
                                                                    throw throwable1;
                                                                }
                                                                default: {
                                                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                                }
                                                            }
                                                            long v2 = v1 == 0 ? e0.calculateVelocity-9UxMQ8M() : J.Companion.getZero-9UxMQ8M();
                                                            k0 = this.$channel;
                                                            o0 = new o(v2, null);
                                                            k0.trySend-JP2dKIU(o0);
                                                            return L.INSTANCE;
                                                        }
                                                    };
                                                    this.label = 1;
                                                    return ForEachGestureKt.awaitEachGesture(this.$$this$null, transformableKt$transformable$3$block$1$1$1$10, this) == object1 ? object1 : L.INSTANCE;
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
                                    this.label = 1;
                                    return W.coroutineScope(transformableKt$transformable$3$block$1$1$10, this) == object1 ? object1 : L.INSTANCE;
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
                    ((s)o0).updateRememberedValue(object1);
                }
                ((s)o0).endReplaceableGroup();
                w w1 = this.$enabled ? Q.pointerInput(w.Companion, L.INSTANCE, ((p)object1)) : w.Companion;
                ((s)o0).endReplaceableGroup();
                return w1;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((androidx.compose.runtime.o)object1), ((Number)object2).intValue());
            }
        });
    }

    public static w transformable$default(w w0, me.saket.telephoto.zoomable.internal.r r0, l l0, boolean z, l l1, boolean z1, int v, Object object0) {
        if((v & 4) != 0) {
            z = false;
        }
        if((v & 8) != 0) {
            l1 = me.saket.telephoto.zoomable.internal.TransformableKt.transformable.1.INSTANCE;
        }
        if((v & 16) != 0) {
            z1 = true;
        }
        return TransformableKt.transformable(w0, r0, l0, z, l1, z1);

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lg0/J;", "it", "Lkotlin/L;", "invoke-TH1AsA0", "(J)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class me.saket.telephoto.zoomable.internal.TransformableKt.transformable.1 extends Lambda implements l {
            public static final me.saket.telephoto.zoomable.internal.TransformableKt.transformable.1 INSTANCE;

            static {
                me.saket.telephoto.zoomable.internal.TransformableKt.transformable.1.INSTANCE = new me.saket.telephoto.zoomable.internal.TransformableKt.transformable.1();
            }

            public me.saket.telephoto.zoomable.internal.TransformableKt.transformable.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke-TH1AsA0(((J)object0).unbox-impl());
                return L.INSTANCE;
            }

            public final void invoke-TH1AsA0(long v) {
            }
        }

    }
}

