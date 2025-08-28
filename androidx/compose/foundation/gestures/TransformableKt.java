package androidx.compose.foundation.gestures;

import O.i;
import U7.l;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine;
import androidx.compose.ui.input.pointer.c;
import androidx.compose.ui.input.pointer.m;
import androidx.compose.ui.input.pointer.n;
import androidx.compose.ui.input.pointer.y;
import androidx.compose.ui.w;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.Lambda;
import kotlin.r;
import kotlinx.coroutines.channels.k;

public abstract class TransformableKt {
    public static final Object access$detectZoom(c c0, boolean z, k k0, l l0, d d0) {
        float f14;
        long v21;
        int v20;
        int v19;
        float f11;
        int v17;
        TransformableKt.detectZoom.1 transformableKt$detectZoom$11;
        int v16;
        boolean z7;
        Object object2;
        int v9;
        float f7;
        m m1;
        k k5;
        boolean z6;
        float f6;
        long v8;
        int v7;
        float f4;
        int v6;
        boolean z4;
        l l4;
        float f3;
        float f2;
        int v4;
        int v3;
        long v2;
        float f1;
        boolean z1;
        l l1;
        k k1;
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
                k1 = k0;
                transformableKt$detectZoom$10.L$1 = k1;
                l1 = l0;
                transformableKt$detectZoom$10.L$2 = l1;
                z1 = z;
                transformableKt$detectZoom$10.Z$0 = z1;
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
                v3 = 0;
                v4 = 0;
                f2 = 1.0f;
                f3 = 0.0f;
                goto label_117;
            }
            case 1: {
                v3 = transformableKt$detectZoom$10.I$1;
                f1 = transformableKt$detectZoom$10.F$2;
                v4 = transformableKt$detectZoom$10.I$0;
                v2 = transformableKt$detectZoom$10.J$0;
                f2 = transformableKt$detectZoom$10.F$1;
                f3 = transformableKt$detectZoom$10.F$0;
                boolean z2 = transformableKt$detectZoom$10.Z$0;
                l l2 = (l)transformableKt$detectZoom$10.L$2;
                k k2 = (k)transformableKt$detectZoom$10.L$1;
                c1 = (c)transformableKt$detectZoom$10.L$0;
                r.throwOnFailure(object0);
                z1 = z2;
                l1 = l2;
                k1 = k2;
                goto label_117;
            }
            case 2: {
                v3 = transformableKt$detectZoom$10.I$1;
                f1 = transformableKt$detectZoom$10.F$2;
                v4 = transformableKt$detectZoom$10.I$0;
                v2 = transformableKt$detectZoom$10.J$0;
                f2 = transformableKt$detectZoom$10.F$1;
                f3 = transformableKt$detectZoom$10.F$0;
                boolean z3 = transformableKt$detectZoom$10.Z$0;
                l l3 = (l)transformableKt$detectZoom$10.L$2;
                k k3 = (k)transformableKt$detectZoom$10.L$1;
                c1 = (c)transformableKt$detectZoom$10.L$0;
                r.throwOnFailure(object0);
                l4 = l3;
                k1 = k3;
                z4 = z3;
                goto label_133;
            }
            case 3: {
                int v5 = transformableKt$detectZoom$10.I$2;
                v6 = transformableKt$detectZoom$10.I$1;
                f4 = transformableKt$detectZoom$10.F$2;
                v7 = transformableKt$detectZoom$10.I$0;
                v8 = transformableKt$detectZoom$10.J$0;
                float f5 = transformableKt$detectZoom$10.F$1;
                f6 = transformableKt$detectZoom$10.F$0;
                boolean z5 = transformableKt$detectZoom$10.Z$0;
                m m0 = (m)transformableKt$detectZoom$10.L$3;
                l4 = (l)transformableKt$detectZoom$10.L$2;
                k k4 = (k)transformableKt$detectZoom$10.L$1;
                c1 = (c)transformableKt$detectZoom$10.L$0;
                r.throwOnFailure(object0);
                z6 = z5;
                k5 = k4;
                m1 = m0;
                f7 = f5;
                v9 = v5;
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
            int v10 = list0.size();
            int v11 = 0;
            while(true) {
                if(v11 < v10) {
                    if(!((y)list0.get(v11)).isConsumed()) {
                        ++v11;
                        continue;
                    }
                    else if(v7 == 0) {
                        z7 = true;
                        break;
                    }
                }
                z7 = false;
                break;
            }
            if(v9 == 0 && !z7) {
                List list1 = m1.getChanges();
                int v12 = list1.size();
                int v13 = 0;
                while(true) {
                    if(v13 >= v12) {
                        break;
                    }
                    if(!((y)list1.get(v13)).getPressed()) {
                        ++v13;
                        continue;
                    }
                    v3 = v6;
                    f1 = f4;
                    v4 = v7;
                    v2 = v8;
                    f2 = f7;
                    f3 = f6;
                    k1 = k5;
                    l1 = l4;
                    z1 = z6;
                label_117:
                    transformableKt$detectZoom$10.L$0 = c1;
                    transformableKt$detectZoom$10.L$1 = k1;
                    transformableKt$detectZoom$10.L$2 = l1;
                    transformableKt$detectZoom$10.L$3 = null;
                    transformableKt$detectZoom$10.Z$0 = z1;
                    transformableKt$detectZoom$10.F$0 = f3;
                    transformableKt$detectZoom$10.F$1 = f2;
                    transformableKt$detectZoom$10.J$0 = v2;
                    transformableKt$detectZoom$10.I$0 = v4;
                    transformableKt$detectZoom$10.F$2 = f1;
                    transformableKt$detectZoom$10.I$1 = v3;
                    transformableKt$detectZoom$10.label = 2;
                    object0 = c.awaitPointerEvent$default(c1, null, transformableKt$detectZoom$10, 1, null);
                    if(object0 == object1) {
                        break alab1;
                    }
                    l4 = l1;
                    z4 = z1;
                label_133:
                    List list2 = ((m)object0).getChanges();
                    int v14 = list2.size();
                    int v15 = 0;
                    while(true) {
                        v16 = 0;
                        if(v15 < v14) {
                            if(((y)list2.get(v15)).isConsumed()) {
                                v16 = 1;
                            }
                            else {
                                ++v15;
                                continue;
                            }
                        }
                        break;
                    }
                    if(v16 == 0) {
                        float f8 = TransformGestureDetectorKt.calculateZoom(((m)object0));
                        float f9 = TransformGestureDetectorKt.calculateRotation(((m)object0));
                        transformableKt$detectZoom$11 = transformableKt$detectZoom$10;
                        v17 = 0;
                        long v18 = TransformGestureDetectorKt.calculatePan(((m)object0));
                        if(v4 == 0) {
                            f2 *= f8;
                            f3 += f9;
                            v2 = i.plus-MK-Hz9U(v2, v18);
                            float f10 = TransformGestureDetectorKt.calculateCentroidSize(((m)object0), false);
                            f11 = f9;
                            float f12 = Math.abs(3.141593f * f3 * f10 / 180.0f);
                            if(Math.abs(1.0f - f2) * f10 > f1 || f12 > f1 || i.getDistance-impl(v2) > f1 && ((Boolean)l4.invoke(i.box-impl(v18))).booleanValue()) {
                                v19 = !z4 || f12 >= f1 ? 0 : 1;
                                k1.trySend-JP2dKIU(Z.INSTANCE);
                                v4 = 1;
                            }
                            else {
                                v19 = v3;
                            }
                        }
                        else {
                            f11 = f9;
                            v19 = v3;
                        }
                        if(v4 == 0) {
                            v20 = 0;
                            v21 = v2;
                        }
                        else {
                            float f13 = v19 == 0 ? f11 : 0.0f;
                            if(f13 != 0.0f) {
                                v20 = v4;
                                v21 = v2;
                                k1.trySend-JP2dKIU(new Y(f8, v18, f13, null));
                            }
                            else if(f8 == 1.0f) {
                                v20 = v4;
                                v21 = v2;
                                if(!i.equals-impl0(v18, i.Companion.getZero-F1C5BW0()) && ((Boolean)l4.invoke(i.box-impl(v18))).booleanValue()) {
                                    k1.trySend-JP2dKIU(new Y(1.0f, v18, 0.0f, null));
                                }
                            }
                            else {
                                v20 = v4;
                                v21 = v2;
                                k1.trySend-JP2dKIU(new Y(f8, v18, 0.0f, null));
                            }
                            List list3 = ((m)object0).getChanges();
                            int v22 = list3.size();
                            for(int v23 = 0; v23 < v22; ++v23) {
                                y y0 = (y)list3.get(v23);
                                if(n.positionChanged(y0)) {
                                    y0.consume();
                                }
                            }
                        }
                        v7 = v20;
                        f14 = f2;
                        v8 = v21;
                    }
                    else {
                        transformableKt$detectZoom$11 = transformableKt$detectZoom$10;
                        v17 = v16;
                        k1.trySend-JP2dKIU(a0.INSTANCE);
                        v19 = v3;
                        f14 = f2;
                        v8 = v2;
                        v7 = v4;
                    }
                    transformableKt$detectZoom$11.L$0 = c1;
                    transformableKt$detectZoom$11.L$1 = k1;
                    transformableKt$detectZoom$11.L$2 = l4;
                    transformableKt$detectZoom$11.L$3 = (m)object0;
                    transformableKt$detectZoom$11.Z$0 = z4;
                    transformableKt$detectZoom$11.F$0 = f3;
                    transformableKt$detectZoom$11.F$1 = f14;
                    transformableKt$detectZoom$11.J$0 = v8;
                    transformableKt$detectZoom$11.I$0 = v7;
                    transformableKt$detectZoom$11.F$2 = f1;
                    transformableKt$detectZoom$11.I$1 = v19;
                    v9 = v17;
                    transformableKt$detectZoom$11.I$2 = v9;
                    transformableKt$detectZoom$11.label = 3;
                    c1 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c1;
                    object2 = ((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c1).awaitPointerEvent(PointerEventPass.Final, transformableKt$detectZoom$11);
                    if(object2 == object1) {
                        break alab1;
                    }
                    z6 = z4;
                    k5 = k1;
                    f6 = f3;
                    f7 = f14;
                    transformableKt$detectZoom$10 = transformableKt$detectZoom$11;
                    f4 = f1;
                    v6 = v19;
                    m1 = (m)object0;
                    continue alab1;
                }
            }
            return L.INSTANCE;
        }
        return object1;
    }

    public static final w transformable(w w0, d0 d00, l l0, boolean z, boolean z1) {
        return w0.then(new TransformableElement(d00, l0, z, z1));
    }

    public static final w transformable(w w0, d0 d00, boolean z, boolean z1) {
        return TransformableKt.transformable(w0, d00, androidx.compose.foundation.gestures.TransformableKt.transformable.1.INSTANCE, z, z1);

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LO/i;", "it", "", "invoke-k-4lQ0M", "(J)Ljava/lang/Boolean;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.foundation.gestures.TransformableKt.transformable.1 extends Lambda implements l {
            public static final androidx.compose.foundation.gestures.TransformableKt.transformable.1 INSTANCE;

            static {
                androidx.compose.foundation.gestures.TransformableKt.transformable.1.INSTANCE = new androidx.compose.foundation.gestures.TransformableKt.transformable.1();
            }

            public androidx.compose.foundation.gestures.TransformableKt.transformable.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke-k-4lQ0M(((i)object0).unbox-impl());
            }

            public final Boolean invoke-k-4lQ0M(long v) {
                return true;
            }
        }

    }

    public static w transformable$default(w w0, d0 d00, l l0, boolean z, boolean z1, int v, Object object0) {
        if((v & 4) != 0) {
            z = false;
        }
        if((v & 8) != 0) {
            z1 = true;
        }
        return TransformableKt.transformable(w0, d00, l0, z, z1);
    }

    public static w transformable$default(w w0, d0 d00, boolean z, boolean z1, int v, Object object0) {
        if((v & 2) != 0) {
            z = false;
        }
        if((v & 4) != 0) {
            z1 = true;
        }
        return TransformableKt.transformable(w0, d00, z, z1);
    }
}

