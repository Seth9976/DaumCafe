package androidx.compose.foundation.text.input.internal.selection;

import U7.a;
import U7.p;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.ui.input.pointer.H;
import androidx.compose.ui.input.pointer.m;
import androidx.compose.ui.input.pointer.x;
import androidx.compose.ui.input.pointer.y;
import java.util.List;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.r;

public abstract class PressDownGestureKt {
    public static final Object detectPressDownGesture(H h0, c c0, a a0, d d0) {
        Object object0 = ForEachGestureKt.awaitEachGesture(h0, new p(c0, a0, null) {
            final c $onDown;
            final a $onUp;
            private Object L$0;
            Object L$1;
            int label;

            {
                this.$onDown = c0;
                this.$onUp = a0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.compose.foundation.text.input.internal.selection.PressDownGestureKt.detectPressDownGesture.2(this.$onDown, this.$onUp, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(androidx.compose.ui.input.pointer.c c0, d d0) {
                return ((androidx.compose.foundation.text.input.internal.selection.PressDownGestureKt.detectPressDownGesture.2)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((androidx.compose.ui.input.pointer.c)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                y y0;
                androidx.compose.ui.input.pointer.c c1;
                androidx.compose.ui.input.pointer.c c0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        c0 = (androidx.compose.ui.input.pointer.c)this.L$0;
                        this.L$0 = c0;
                        this.label = 1;
                        object0 = TapGestureDetectorKt.awaitFirstDown$default(c0, false, null, this, 2, null);
                        if(object0 == object1) {
                            return object1;
                        }
                        goto label_12;
                    }
                    case 1: {
                        c0 = (androidx.compose.ui.input.pointer.c)this.L$0;
                        r.throwOnFailure(object0);
                    label_12:
                        ((o)this.$onDown).onEvent-k-4lQ0M(((y)object0).getPosition-F1C5BW0());
                        if(this.$onUp != null) {
                            c1 = c0;
                            y0 = (y)object0;
                            goto label_28;
                        }
                        break;
                    }
                    case 2: {
                        y0 = (y)this.L$1;
                        c1 = (androidx.compose.ui.input.pointer.c)this.L$0;
                        r.throwOnFailure(object0);
                    alab1:
                        while(true) {
                            List list0 = ((m)object0).getChanges();
                            int v = list0.size();
                            int v1 = 0;
                            while(true) {
                                if(v1 >= v) {
                                    break alab1;
                                }
                                y y1 = (y)list0.get(v1);
                                if(!x.equals-impl0(y1.getId-J3iCeTQ(), y0.getId-J3iCeTQ()) || !y1.getPressed()) {
                                    ++v1;
                                    continue;
                                }
                            label_28:
                                this.L$0 = c1;
                                this.L$1 = y0;
                                this.label = 2;
                                object0 = androidx.compose.ui.input.pointer.c.awaitPointerEvent$default(c1, null, this, 1, null);
                                if(object0 != object1) {
                                    break;
                                }
                                return object1;
                            }
                        }
                        this.$onUp.invoke();
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                return L.INSTANCE;
            }
        }, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static Object detectPressDownGesture$default(H h0, c c0, a a0, d d0, int v, Object object0) {
        if((v & 2) != 0) {
            a0 = null;
        }
        return PressDownGestureKt.detectPressDownGesture(h0, c0, a0, d0);
    }
}

