package androidx.compose.foundation.text;

import O.i;
import U7.p;
import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.ui.input.pointer.H;
import androidx.compose.ui.input.pointer.y;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.r;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.l;

public abstract class LongPressTextDragObserverKt {
    public static final Object access$detectDragGesturesWithObserver(H h0, P p0, d d0) {
        Object object0 = DragGestureDetectorKt.detectDragGestures(h0, new LongPressTextDragObserverKt.detectDragGesturesWithObserver.2(p0), new LongPressTextDragObserverKt.detectDragGesturesWithObserver.3(p0), new LongPressTextDragObserverKt.detectDragGesturesWithObserver.4(p0), new LongPressTextDragObserverKt.detectDragGesturesWithObserver.5(p0), d0);
        return object0 != a.getCOROUTINE_SUSPENDED() ? L.INSTANCE : object0;
    }

    public static final Object access$detectPreDragGesturesWithObserver(H h0, P p0, d d0) {
        Object object0 = ForEachGestureKt.awaitEachGesture(h0, new LongPressTextDragObserverKt.detectPreDragGesturesWithObserver.2(p0, null), d0);
        return object0 != a.getCOROUTINE_SUSPENDED() ? L.INSTANCE : object0;
    }

    public static final Object detectDownAndDragGesturesWithObserver(H h0, P p0, d d0) {
        Object object0 = W.coroutineScope(new p(h0, p0, null) {
            final P $observer;
            final H $this_detectDownAndDragGesturesWithObserver;
            private Object L$0;
            int label;

            {
                this.$this_detectDownAndDragGesturesWithObserver = h0;
                this.$observer = p0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.compose.foundation.text.LongPressTextDragObserverKt.detectDownAndDragGesturesWithObserver.2(this.$this_detectDownAndDragGesturesWithObserver, this.$observer, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.compose.foundation.text.LongPressTextDragObserverKt.detectDownAndDragGesturesWithObserver.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                V v0 = (V)this.L$0;
                androidx.compose.foundation.text.LongPressTextDragObserverKt.detectDownAndDragGesturesWithObserver.2.1 longPressTextDragObserverKt$detectDownAndDragGesturesWithObserver$2$10 = new p(this.$observer, null) {
                    final P $observer;
                    final H $this_detectDownAndDragGesturesWithObserver;
                    int label;

                    {
                        this.$this_detectDownAndDragGesturesWithObserver = h0;
                        this.$observer = p0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new androidx.compose.foundation.text.LongPressTextDragObserverKt.detectDownAndDragGesturesWithObserver.2.1(this.$this_detectDownAndDragGesturesWithObserver, this.$observer, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((androidx.compose.foundation.text.LongPressTextDragObserverKt.detectDownAndDragGesturesWithObserver.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                this.label = 1;
                                return LongPressTextDragObserverKt.access$detectPreDragGesturesWithObserver(this.$this_detectDownAndDragGesturesWithObserver, this.$observer, this) == object1 ? object1 : L.INSTANCE;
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
                l.launch$default(v0, null, CoroutineStart.UNDISPATCHED, longPressTextDragObserverKt$detectDownAndDragGesturesWithObserver$2$10, 1, null);
                androidx.compose.foundation.text.LongPressTextDragObserverKt.detectDownAndDragGesturesWithObserver.2.2 longPressTextDragObserverKt$detectDownAndDragGesturesWithObserver$2$20 = new p(this.$observer, null) {
                    final P $observer;
                    final H $this_detectDownAndDragGesturesWithObserver;
                    int label;

                    {
                        this.$this_detectDownAndDragGesturesWithObserver = h0;
                        this.$observer = p0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new androidx.compose.foundation.text.LongPressTextDragObserverKt.detectDownAndDragGesturesWithObserver.2.2(this.$this_detectDownAndDragGesturesWithObserver, this.$observer, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((androidx.compose.foundation.text.LongPressTextDragObserverKt.detectDownAndDragGesturesWithObserver.2.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                this.label = 1;
                                return LongPressTextDragObserverKt.access$detectDragGesturesWithObserver(this.$this_detectDownAndDragGesturesWithObserver, this.$observer, this) == object1 ? object1 : L.INSTANCE;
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
                return l.launch$default(v0, null, CoroutineStart.UNDISPATCHED, longPressTextDragObserverKt$detectDownAndDragGesturesWithObserver$2$20, 1, null);
            }
        }, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static final Object detectDragGesturesAfterLongPressWithObserver(H h0, P p0, d d0) {
        Object object0 = DragGestureDetectorKt.detectDragGesturesAfterLongPress(h0, new U7.l(p0) {
            final P $observer;

            {
                this.$observer = p0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke-k-4lQ0M(((i)object0).unbox-impl());
                return L.INSTANCE;
            }

            public final void invoke-k-4lQ0M(long v) {
                this.$observer.onStart-k-4lQ0M(v);
            }
        }, new U7.a(p0) {
            final P $observer;

            {
                this.$observer = p0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                this.$observer.onStop();
            }
        }, new U7.a(p0) {
            final P $observer;

            {
                this.$observer = p0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                this.$observer.onCancel();
            }
        }, new p(p0) {
            final P $observer;

            {
                this.$observer = p0;
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke-Uv8p0NA(((y)object0), ((i)object1).unbox-impl());
                return L.INSTANCE;
            }

            public final void invoke-Uv8p0NA(y y0, long v) {
                this.$observer.onDrag-k-4lQ0M(v);
            }
        }, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

