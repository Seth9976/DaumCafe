package androidx.compose.foundation.gestures;

import O.i;
import U7.p;
import U7.r;
import androidx.compose.ui.input.pointer.H;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine;
import androidx.compose.ui.input.pointer.c;
import androidx.compose.ui.input.pointer.m;
import androidx.compose.ui.input.pointer.n;
import androidx.compose.ui.input.pointer.y;
import java.util.List;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;

public abstract class TransformGestureDetectorKt {
    public static final float a(long v) {
        return i.getX-impl(v) == 0.0f && i.getY-impl(v) == 0.0f ? 0.0f : -((float)Math.atan2(i.getX-impl(v), i.getY-impl(v))) * 180.0f / 3.141593f;
    }

    public static final long calculateCentroid(m m0, boolean z) {
        long v = i.Companion.getZero-F1C5BW0();
        List list0 = m0.getChanges();
        int v1 = list0.size();
        int v3 = 0;
        for(int v2 = 0; v2 < v1; ++v2) {
            y y0 = (y)list0.get(v2);
            if(y0.getPressed() && y0.getPreviousPressed()) {
                v = i.plus-MK-Hz9U(v, (z ? y0.getPosition-F1C5BW0() : y0.getPreviousPosition-F1C5BW0()));
                ++v3;
            }
        }
        return v3 == 0 ? i.Companion.getUnspecified-F1C5BW0() : i.div-tuRUvjQ(v, ((float)v3));
    }

    public static long calculateCentroid$default(m m0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            z = true;
        }
        return TransformGestureDetectorKt.calculateCentroid(m0, z);
    }

    public static final float calculateCentroidSize(m m0, boolean z) {
        long v = TransformGestureDetectorKt.calculateCentroid(m0, z);
        float f = 0.0f;
        if(i.equals-impl0(v, i.Companion.getUnspecified-F1C5BW0())) {
            return 0.0f;
        }
        List list0 = m0.getChanges();
        int v1 = list0.size();
        int v3 = 0;
        for(int v2 = 0; v2 < v1; ++v2) {
            y y0 = (y)list0.get(v2);
            if(y0.getPressed() && y0.getPreviousPressed()) {
                ++v3;
                f = i.getDistance-impl(i.minus-MK-Hz9U((z ? y0.getPosition-F1C5BW0() : y0.getPreviousPosition-F1C5BW0()), v)) + f;
            }
        }
        return f / ((float)v3);
    }

    public static float calculateCentroidSize$default(m m0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            z = true;
        }
        return TransformGestureDetectorKt.calculateCentroidSize(m0, z);
    }

    public static final long calculatePan(m m0) {
        long v = TransformGestureDetectorKt.calculateCentroid(m0, true);
        return i.equals-impl0(v, i.Companion.getUnspecified-F1C5BW0()) ? i.Companion.getZero-F1C5BW0() : i.minus-MK-Hz9U(v, TransformGestureDetectorKt.calculateCentroid(m0, false));
    }

    public static final float calculateRotation(m m0) {
        List list0 = m0.getChanges();
        int v = list0.size();
        int v3 = 0;
        for(int v2 = 0; true; ++v2) {
            int v4 = 1;
            if(v2 >= v) {
                break;
            }
            y y0 = (y)list0.get(v2);
            if(!y0.getPreviousPressed() || !y0.getPressed()) {
                v4 = 0;
            }
            v3 += v4;
        }
        if(v3 < 2) {
            return 0.0f;
        }
        long v5 = TransformGestureDetectorKt.calculateCentroid(m0, true);
        long v6 = TransformGestureDetectorKt.calculateCentroid(m0, false);
        List list1 = m0.getChanges();
        int v7 = list1.size();
        float f = 0.0f;
        float f1 = 0.0f;
        for(int v1 = 0; v1 < v7; ++v1) {
            y y1 = (y)list1.get(v1);
            if(y1.getPressed() && y1.getPreviousPressed()) {
                long v8 = i.minus-MK-Hz9U(y1.getPreviousPosition-F1C5BW0(), v6);
                long v9 = i.minus-MK-Hz9U(y1.getPosition-F1C5BW0(), v5);
                float f2 = TransformGestureDetectorKt.a(v9) - TransformGestureDetectorKt.a(v8);
                float f3 = i.getDistance-impl(i.plus-MK-Hz9U(v9, v8));
                if(Float.compare(f2, 180.0f) > 0) {
                    f2 -= 360.0f;
                }
                else if(f2 < -180.0f) {
                    f2 += 360.0f;
                }
                f1 += f2 * (f3 / 2.0f);
                f += f3 / 2.0f;
            }
        }
        return f == 0.0f ? 0.0f : f1 / f;
    }

    public static final float calculateZoom(m m0) {
        float f = TransformGestureDetectorKt.calculateCentroidSize(m0, true);
        float f1 = TransformGestureDetectorKt.calculateCentroidSize(m0, false);
        return f != 0.0f && f1 != 0.0f ? f / f1 : 1.0f;
    }

    public static final Object detectTransformGestures(H h0, boolean z, r r0, d d0) {
        Object object0 = ForEachGestureKt.awaitEachGesture(h0, new p(z, r0, null) {
            final r $onGesture;
            final boolean $panZoomLock;
            float F$0;
            float F$1;
            float F$2;
            int I$0;
            int I$1;
            long J$0;
            private Object L$0;
            int label;

            {
                this.$panZoomLock = z;
                this.$onGesture = r0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.compose.foundation.gestures.TransformGestureDetectorKt.detectTransformGestures.2(this.$panZoomLock, this.$onGesture, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(c c0, d d0) {
                return ((androidx.compose.foundation.gestures.TransformGestureDetectorKt.detectTransformGestures.2)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((c)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                float f8;
                int v9;
                int v8;
                int v7;
                Object object2;
                float f3;
                float f2;
                c c1;
                long v3;
                int v2;
                int v1;
                float f1;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        c c0 = (c)this.L$0;
                        long v = i.Companion.getZero-F1C5BW0();
                        float f = ((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0).getViewConfiguration().getTouchSlop();
                        this.L$0 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0;
                        this.F$0 = 0.0f;
                        this.F$1 = 1.0f;
                        this.J$0 = v;
                        this.I$0 = 0;
                        this.F$2 = f;
                        this.I$1 = 0;
                        this.label = 1;
                        if(TapGestureDetectorKt.awaitFirstDown$default(((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0), false, null, this, 2, null) == object1) {
                            return object1;
                        }
                        f1 = 1.0f;
                        v1 = 0;
                        v2 = 0;
                        v3 = v;
                        c1 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0;
                        f2 = f;
                        f3 = 0.0f;
                        goto label_112;
                    }
                    case 1: {
                        v1 = this.I$1;
                        f2 = this.F$2;
                        v2 = this.I$0;
                        v3 = this.J$0;
                        f1 = this.F$1;
                        f3 = this.F$0;
                        c1 = (c)this.L$0;
                        kotlin.r.throwOnFailure(object0);
                        goto label_112;
                    }
                    case 2: {
                        v1 = this.I$1;
                        f2 = this.F$2;
                        v2 = this.I$0;
                        v3 = this.J$0;
                        f1 = this.F$1;
                        f3 = this.F$0;
                        c1 = (c)this.L$0;
                        kotlin.r.throwOnFailure(object0);
                        object2 = object0;
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            alab1:
                while(true) {
                    List list0 = ((m)object2).getChanges();
                    int v4 = list0.size();
                    int v5 = 0;
                    while(true) {
                        boolean z = false;
                        if(v5 < v4) {
                            if(((y)list0.get(v5)).isConsumed()) {
                                z = true;
                            }
                            else {
                                ++v5;
                                continue;
                            }
                        }
                        break;
                    }
                    if(z) {
                        f8 = f2;
                    }
                    else {
                        float f4 = TransformGestureDetectorKt.calculateZoom(((m)object2));
                        float f5 = TransformGestureDetectorKt.calculateRotation(((m)object2));
                        long v6 = TransformGestureDetectorKt.calculatePan(((m)object2));
                        if(v2 == 0) {
                            f1 *= f4;
                            f3 += f5;
                            v3 = i.plus-MK-Hz9U(v3, v6);
                            v7 = v1;
                            float f6 = TransformGestureDetectorKt.calculateCentroidSize(((m)object2), false);
                            v8 = 0;
                            float f7 = Math.abs(3.141593f * f3 * f6 / 180.0f);
                            if(Math.abs(1.0f - f1) * f6 > f2 || f7 > f2 || i.getDistance-impl(v3) > f2) {
                                v9 = !this.$panZoomLock || f7 >= f2 ? 0 : 1;
                                v8 = 1;
                                goto label_73;
                            }
                        }
                        else {
                            v7 = v1;
                            v8 = v2;
                        }
                        v9 = v7;
                    label_73:
                        if(v8 == 0) {
                            f8 = f2;
                        }
                        else {
                            long v10 = TransformGestureDetectorKt.calculateCentroid(((m)object2), false);
                            if(v9 != 0) {
                                f5 = 0.0f;
                            }
                            if(f5 != 0.0f) {
                                f8 = f2;
                            label_85:
                                i i0 = i.box-impl(v10);
                                i i1 = i.box-impl(v6);
                                this.$onGesture.invoke(i0, i1, O7.a.boxFloat(f4), O7.a.boxFloat(f5));
                            }
                            else if(f4 == 1.0f) {
                                f8 = f2;
                                if(!i.equals-impl0(v6, i.Companion.getZero-F1C5BW0())) {
                                    goto label_85;
                                }
                            }
                            else {
                                f8 = f2;
                                goto label_85;
                            }
                            List list1 = ((m)object2).getChanges();
                            int v11 = list1.size();
                            for(int v12 = 0; v12 < v11; ++v12) {
                                y y0 = (y)list1.get(v12);
                                if(n.positionChanged(y0)) {
                                    y0.consume();
                                }
                            }
                        }
                        v1 = v9;
                        v2 = v8;
                    }
                    if(z) {
                        break;
                    }
                    List list2 = ((m)object2).getChanges();
                    int v13 = list2.size();
                    int v14 = 0;
                    while(true) {
                        if(v14 >= v13) {
                            break;
                        }
                        if(!((y)list2.get(v14)).getPressed()) {
                            ++v14;
                            continue;
                        }
                        f2 = f8;
                    label_112:
                        this.L$0 = c1;
                        this.F$0 = f3;
                        this.F$1 = f1;
                        this.J$0 = v3;
                        this.I$0 = v2;
                        this.F$2 = f2;
                        this.I$1 = v1;
                        this.label = 2;
                        object2 = c.awaitPointerEvent$default(c1, null, this, 1, null);
                        if(object2 != object1) {
                            continue alab1;
                        }
                        return object1;
                    }
                    break;
                }
                return L.INSTANCE;
            }
        }, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static Object detectTransformGestures$default(H h0, boolean z, r r0, d d0, int v, Object object0) {
        if((v & 1) != 0) {
            z = false;
        }
        return TransformGestureDetectorKt.detectTransformGestures(h0, z, r0, d0);
    }
}

