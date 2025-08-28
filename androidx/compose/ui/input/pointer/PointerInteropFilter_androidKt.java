package androidx.compose.ui.input.pointer;

import U7.l;
import U7.p;
import U7.q;
import android.view.MotionEvent;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.viewinterop.AndroidViewHolder;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.r;

public abstract class PointerInteropFilter_androidKt {
    public static final w motionEventSpy(w w0, l l0) {
        return Q.pointerInput(w0, l0, new p(l0, null) {
            final l $watcher;
            private Object L$0;
            int label;

            {
                this.$watcher = l0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.compose.ui.input.pointer.PointerInteropFilter_androidKt.motionEventSpy.1(this.$watcher, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(H h0, d d0) {
                return ((androidx.compose.ui.input.pointer.PointerInteropFilter_androidKt.motionEventSpy.1)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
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
                        h0.setInterceptOutOfBoundsChildEvents(true);
                        androidx.compose.ui.input.pointer.PointerInteropFilter_androidKt.motionEventSpy.1.1 pointerInteropFilter_androidKt$motionEventSpy$1$10 = new p(null) {
                            final l $watcher;
                            private Object L$0;
                            int label;

                            {
                                this.$watcher = l0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                d d1 = new androidx.compose.ui.input.pointer.PointerInteropFilter_androidKt.motionEventSpy.1.1(this.$watcher, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            public final Object invoke(c c0, d d0) {
                                return ((androidx.compose.ui.input.pointer.PointerInteropFilter_androidKt.motionEventSpy.1.1)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((c)object0), ((d)object1));
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                c c1;
                                c c0;
                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        c0 = (c)this.L$0;
                                        goto label_12;
                                    }
                                    case 1: {
                                        c1 = (c)this.L$0;
                                        r.throwOnFailure(object0);
                                        break;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                                while(true) {
                                    MotionEvent motionEvent0 = ((m)object0).getMotionEvent$ui_release();
                                    if(motionEvent0 != null) {
                                        this.$watcher.invoke(motionEvent0);
                                    }
                                    c0 = c1;
                                label_12:
                                    this.L$0 = c0;
                                    this.label = 1;
                                    Object object2 = ((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0).awaitPointerEvent(PointerEventPass.Initial, this);
                                    if(object2 == object1) {
                                        break;
                                    }
                                    c1 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0;
                                    object0 = object2;
                                }
                                return object1;
                            }
                        };
                        this.label = 1;
                        return h0.awaitPointerEventScope(pointerInteropFilter_androidKt$motionEventSpy$1$10, this) == object1 ? object1 : L.INSTANCE;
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

    // 去混淆评级： 低(20)
    public static final w pointerInteropFilter(w w0, P p0, l l0) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? n.composed(w0, new l(p0, l0) {
            final l $onTouchEvent$inlined;
            final P $requestDisallowInterceptTouchEvent$inlined;

            {
                this.$requestDisallowInterceptTouchEvent$inlined = p0;
                this.$onTouchEvent$inlined = l0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("pointerInteropFilter");
                n00.getProperties().set("requestDisallowInterceptTouchEvent", this.$requestDisallowInterceptTouchEvent$inlined);
                n00.getProperties().set("onTouchEvent", this.$onTouchEvent$inlined);
            }
        }, new q(l0, p0) {
            final l $onTouchEvent;
            final P $requestDisallowInterceptTouchEvent;

            {
                this.$onTouchEvent = l0;
                this.$requestDisallowInterceptTouchEvent = p0;
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(0x1650851B);
                Object object0 = ((s)o0).rememberedValue();
                if(object0 == o.Companion.getEmpty()) {
                    object0 = new I();
                    ((s)o0).updateRememberedValue(object0);
                }
                ((I)object0).setOnTouchEvent(this.$onTouchEvent);
                ((I)object0).setRequestDisallowInterceptTouchEvent(this.$requestDisallowInterceptTouchEvent);
                ((s)o0).endReplaceGroup();
                return (I)object0;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        }) : n.composed(w0, InspectableValueKt.getNoInspectorInfo(), new q(l0, p0) {
            final l $onTouchEvent;
            final P $requestDisallowInterceptTouchEvent;

            {
                this.$onTouchEvent = l0;
                this.$requestDisallowInterceptTouchEvent = p0;
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(0x1650851B);
                Object object0 = ((s)o0).rememberedValue();
                if(object0 == o.Companion.getEmpty()) {
                    object0 = new I();
                    ((s)o0).updateRememberedValue(object0);
                }
                ((I)object0).setOnTouchEvent(this.$onTouchEvent);
                ((I)object0).setRequestDisallowInterceptTouchEvent(this.$requestDisallowInterceptTouchEvent);
                ((s)o0).endReplaceGroup();
                return (I)object0;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        });
    }

    public static final w pointerInteropFilter(w w0, AndroidViewHolder androidViewHolder0) {
        I i0 = new I();
        i0.setOnTouchEvent(new l(androidViewHolder0) {
            final AndroidViewHolder $view;

            {
                this.$view = androidViewHolder0;
                super(1);
            }

            public final Boolean invoke(MotionEvent motionEvent0) {
                switch(motionEvent0.getActionMasked()) {
                    case 0: 
                    case 1: 
                    case 2: 
                    case 3: 
                    case 4: 
                    case 5: 
                    case 6: {
                        return Boolean.valueOf(this.$view.dispatchTouchEvent(motionEvent0));
                    }
                    default: {
                        return Boolean.valueOf(this.$view.dispatchGenericMotionEvent(motionEvent0));
                    }
                }
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((MotionEvent)object0));
            }
        });
        P p0 = new P();
        i0.setRequestDisallowInterceptTouchEvent(p0);
        androidViewHolder0.setOnRequestDisallowInterceptTouchEvent$ui_release(p0);
        return w0.then(i0);
    }

    public static w pointerInteropFilter$default(w w0, P p0, l l0, int v, Object object0) {
        if((v & 1) != 0) {
            p0 = null;
        }
        return PointerInteropFilter_androidKt.pointerInteropFilter(w0, p0, l0);
    }
}

