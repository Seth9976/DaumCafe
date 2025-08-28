package com.kakao.kandinsky.gesture;

import O.i;
import U7.p;
import androidx.compose.foundation.gestures.TransformGestureDetectorKt;
import androidx.compose.ui.input.pointer.H;
import androidx.compose.ui.input.pointer.Q;
import androidx.compose.ui.input.pointer.c;
import androidx.compose.ui.input.pointer.m;
import androidx.compose.ui.input.pointer.y;
import androidx.compose.ui.w;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001A\u0019\u0010\u0003\u001A\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/w;", "Lcom/kakao/kandinsky/gesture/GestureInteraction;", "interaction", "gesture", "(Landroidx/compose/ui/w;Lcom/kakao/kandinsky/gesture/GestureInteraction;)Landroidx/compose/ui/w;", "gesture_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class GestureInteractionKt {
    public static final w gesture(w w0, GestureInteraction gestureInteraction0) {
        A.checkNotNullParameter(w0, "<this>");
        A.checkNotNullParameter(gestureInteraction0, "interaction");
        return Q.pointerInput(Q.pointerInput(w0, gestureInteraction0, new p(gestureInteraction0, null) {
            final GestureInteraction $interaction;
            private Object L$0;
            int label;

            {
                this.$interaction = gestureInteraction0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new com.kakao.kandinsky.gesture.GestureInteractionKt.gesture.1(this.$interaction, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(H h0, d d0) {
                return ((com.kakao.kandinsky.gesture.GestureInteractionKt.gesture.1)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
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
                        H h0 = (H)this.L$0;
                        com.kakao.kandinsky.gesture.GestureInteractionKt.gesture.1.1 gestureInteractionKt$gesture$1$10 = new p(null) {
                            final GestureInteraction $interaction;
                            private Object L$0;
                            int label;

                            {
                                this.$interaction = gestureInteraction0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                d d1 = new com.kakao.kandinsky.gesture.GestureInteractionKt.gesture.1.1(this.$interaction, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            public final Object invoke(c c0, d d0) {
                                return ((com.kakao.kandinsky.gesture.GestureInteractionKt.gesture.1.1)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((c)object0), ((d)object1));
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                c c0;
                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        c0 = (c)this.L$0;
                                        goto label_17;
                                    }
                                    case 1: {
                                        c0 = (c)this.L$0;
                                        r.throwOnFailure(object0);
                                        break;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                                do {
                                    List list0 = ((m)object0).getChanges();
                                    int v = list0.size();
                                    int v1 = 0;
                                    while(true) {
                                        if(v1 < v) {
                                            if(((y)list0.get(v1)).getPressed()) {
                                                break;
                                            }
                                            else {
                                                ++v1;
                                                continue;
                                            }
                                        }
                                        this.$interaction.onFinish();
                                        break;
                                    }
                                label_17:
                                    this.L$0 = c0;
                                    this.label = 1;
                                    object0 = c.awaitPointerEvent$default(c0, null, this, 1, null);
                                }
                                while(object0 != object1);
                                return object1;
                            }
                        };
                        this.label = 1;
                        return h0.awaitPointerEventScope(gestureInteractionKt$gesture$1$10, this) == object1 ? object1 : L.INSTANCE;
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
        }), gestureInteraction0, new p(gestureInteraction0, null) {
            final GestureInteraction $interaction;
            private Object L$0;
            int label;

            {
                this.$interaction = gestureInteraction0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new com.kakao.kandinsky.gesture.GestureInteractionKt.gesture.2(this.$interaction, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(H h0, d d0) {
                return ((com.kakao.kandinsky.gesture.GestureInteractionKt.gesture.2)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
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
                        H h0 = (H)this.L$0;
                        com.kakao.kandinsky.gesture.GestureInteractionKt.gesture.2.1 gestureInteractionKt$gesture$2$10 = new U7.r() {
                            final GestureInteraction $interaction;

                            {
                                this.$interaction = gestureInteraction0;
                                super(4);
                            }

                            @Override  // U7.r
                            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                                this.invoke-jyLRC_s(((i)object0).unbox-impl(), ((i)object1).unbox-impl(), ((Number)object2).floatValue(), ((Number)object3).floatValue());
                                return L.INSTANCE;
                            }

                            public final void invoke-jyLRC_s(long v, long v1, float f, float f1) {
                                if(f == 1.0f) {
                                    this.$interaction.onDrag-k-4lQ0M(v1);
                                    return;
                                }
                                this.$interaction.onZoom-3MmeM6k(v, f);
                            }
                        };
                        this.label = 1;
                        return TransformGestureDetectorKt.detectTransformGestures$default(h0, false, gestureInteractionKt$gesture$2$10, this, 1, null) == object1 ? object1 : L.INSTANCE;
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
        });
    }
}

