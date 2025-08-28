package androidx.compose.foundation.contextmenu;

import U7.l;
import U7.p;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.ui.input.pointer.H;
import androidx.compose.ui.input.pointer.Q;
import androidx.compose.ui.input.pointer.c;
import androidx.compose.ui.input.pointer.m;
import androidx.compose.ui.input.pointer.n;
import androidx.compose.ui.input.pointer.q;
import androidx.compose.ui.input.pointer.y;
import androidx.compose.ui.w;
import java.util.List;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.r;

public abstract class ContextMenuGestures_androidKt {
    public static final Object access$awaitFirstRightClickDown(c c0, d d0) {
        ContextMenuGestures_androidKt.awaitFirstRightClickDown.1 contextMenuGestures_androidKt$awaitFirstRightClickDown$10;
        if(d0 instanceof ContextMenuGestures_androidKt.awaitFirstRightClickDown.1) {
            contextMenuGestures_androidKt$awaitFirstRightClickDown$10 = (ContextMenuGestures_androidKt.awaitFirstRightClickDown.1)d0;
            int v = contextMenuGestures_androidKt$awaitFirstRightClickDown$10.label;
            if((v & 0x80000000) == 0) {
                contextMenuGestures_androidKt$awaitFirstRightClickDown$10 = new ContextMenuGestures_androidKt.awaitFirstRightClickDown.1(d0);
            }
            else {
                contextMenuGestures_androidKt$awaitFirstRightClickDown$10.label = v ^ 0x80000000;
            }
        }
        else {
            contextMenuGestures_androidKt$awaitFirstRightClickDown$10 = new ContextMenuGestures_androidKt.awaitFirstRightClickDown.1(d0);
        }
        Object object0 = contextMenuGestures_androidKt$awaitFirstRightClickDown$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(contextMenuGestures_androidKt$awaitFirstRightClickDown$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                goto label_26;
            }
            case 1: {
                c0 = (c)contextMenuGestures_androidKt$awaitFirstRightClickDown$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        do {
            if(q.isSecondaryPressed-aHzCx-E(((m)object0).getButtons-ry648PA())) {
                List list0 = ((m)object0).getChanges();
                int v1 = list0.size();
                int v2 = 0;
                while(v2 < v1) {
                    if(!n.changedToDown(((y)list0.get(v2)))) {
                        goto label_26;
                    }
                    ++v2;
                }
                return ((m)object0).getChanges().get(0);
            }
        label_26:
            contextMenuGestures_androidKt$awaitFirstRightClickDown$10.L$0 = c0;
            contextMenuGestures_androidKt$awaitFirstRightClickDown$10.label = 1;
            object0 = c.awaitPointerEvent$default(c0, null, contextMenuGestures_androidKt$awaitFirstRightClickDown$10, 1, null);
        }
        while(object0 != object1);
        return object1;
    }

    public static final w contextMenuGestures(w w0, i i0) {
        androidx.compose.foundation.contextmenu.ContextMenuGestures_androidKt.contextMenuGestures.1 contextMenuGestures_androidKt$contextMenuGestures$10 = new p(i0, null) {
            final i $state;
            private Object L$0;
            int label;

            {
                this.$state = i0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.compose.foundation.contextmenu.ContextMenuGestures_androidKt.contextMenuGestures.1(this.$state, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(H h0, d d0) {
                return ((androidx.compose.foundation.contextmenu.ContextMenuGestures_androidKt.contextMenuGestures.1)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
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
                        androidx.compose.foundation.contextmenu.ContextMenuGestures_androidKt.contextMenuGestures.1.1 contextMenuGestures_androidKt$contextMenuGestures$1$10 = new l() {
                            final i $state;

                            {
                                this.$state = i0;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke-k-4lQ0M(((O.i)object0).unbox-impl());
                                return L.INSTANCE;
                            }

                            public final void invoke-k-4lQ0M(long v) {
                                g g0 = new g(v, null);
                                this.$state.setStatus(g0);
                            }
                        };
                        this.label = 1;
                        return ContextMenuGestures_androidKt.onRightClickDown(h0, contextMenuGestures_androidKt$contextMenuGestures$1$10, this) == object1 ? object1 : L.INSTANCE;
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
        return Q.pointerInput(w0, b.INSTANCE, contextMenuGestures_androidKt$contextMenuGestures$10);
    }

    public static final Object onRightClickDown(H h0, l l0, d d0) {
        Object object0 = ForEachGestureKt.awaitEachGesture(h0, new p(l0, null) {
            final l $onDown;
            private Object L$0;
            int label;

            {
                this.$onDown = l0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.compose.foundation.contextmenu.ContextMenuGestures_androidKt.onRightClickDown.2(this.$onDown, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(c c0, d d0) {
                return ((androidx.compose.foundation.contextmenu.ContextMenuGestures_androidKt.onRightClickDown.2)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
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
                        this.L$0 = c0;
                        this.label = 1;
                        object0 = ContextMenuGestures_androidKt.access$awaitFirstRightClickDown(c0, this);
                        if(object0 == object1) {
                            return object1;
                        }
                        goto label_12;
                    }
                    case 1: {
                        c0 = (c)this.L$0;
                        r.throwOnFailure(object0);
                    label_12:
                        ((y)object0).consume();
                        O.i i0 = O.i.box-impl(((y)object0).getPosition-F1C5BW0());
                        this.$onDown.invoke(i0);
                        this.L$0 = null;
                        this.label = 2;
                        object0 = TapGestureDetectorKt.waitForUpOrCancellation$default(c0, null, this, 1, null);
                        if(object0 == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 2: {
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                if(((y)object0) != null) {
                    ((y)object0).consume();
                }
                return L.INSTANCE;
            }
        }, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

