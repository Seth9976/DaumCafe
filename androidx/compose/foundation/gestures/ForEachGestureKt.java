package androidx.compose.foundation.gestures;

import U7.p;
import androidx.compose.ui.input.pointer.H;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine;
import androidx.compose.ui.input.pointer.c;
import androidx.compose.ui.input.pointer.m;
import androidx.compose.ui.input.pointer.y;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.f;
import kotlin.r;
import kotlinx.coroutines.Q0;

public abstract class ForEachGestureKt {
    public static final boolean allPointersUp(c c0) {
        List list0 = ((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0).getCurrentEvent().getChanges();
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            if(((y)list0.get(v1)).getPressed()) {
                return 0;
            }
        }
        return 1;
    }

    public static final Object awaitAllPointersUp(H h0, d d0) {
        Object object0 = h0.awaitPointerEventScope(new p(null) {
            private Object L$0;
            int label;

            {
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.compose.foundation.gestures.ForEachGestureKt.awaitAllPointersUp.2(d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(c c0, d d0) {
                return ((androidx.compose.foundation.gestures.ForEachGestureKt.awaitAllPointersUp.2)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((c)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return ForEachGestureKt.awaitAllPointersUp(((c)this.L$0), this) == object1 ? object1 : L.INSTANCE;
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
        }, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static final Object awaitAllPointersUp(c c0, d d0) {
        androidx.compose.foundation.gestures.ForEachGestureKt.awaitAllPointersUp.3 forEachGestureKt$awaitAllPointersUp$30;
        if(d0 instanceof androidx.compose.foundation.gestures.ForEachGestureKt.awaitAllPointersUp.3) {
            forEachGestureKt$awaitAllPointersUp$30 = (androidx.compose.foundation.gestures.ForEachGestureKt.awaitAllPointersUp.3)d0;
            int v = forEachGestureKt$awaitAllPointersUp$30.label;
            if((v & 0x80000000) == 0) {
                forEachGestureKt$awaitAllPointersUp$30 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return ForEachGestureKt.awaitAllPointersUp(null, this);
                    }
                };
            }
            else {
                forEachGestureKt$awaitAllPointersUp$30.label = v ^ 0x80000000;
            }
        }
        else {
            forEachGestureKt$awaitAllPointersUp$30 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return ForEachGestureKt.awaitAllPointersUp(null, this);
                }
            };
        }
        Object object0 = forEachGestureKt$awaitAllPointersUp$30.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(forEachGestureKt$awaitAllPointersUp$30.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(!ForEachGestureKt.allPointersUp(c0)) {
                    goto label_25;
                }
                return L.INSTANCE;
            }
            case 1: {
                c0 = (c)forEachGestureKt$awaitAllPointersUp$30.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    alab1:
        while(true) {
            List list0 = ((m)object0).getChanges();
            int v1 = list0.size();
            int v2 = 0;
            while(true) {
                if(v2 >= v1) {
                    break alab1;
                }
                if(!((y)list0.get(v2)).getPressed()) {
                    ++v2;
                    continue;
                }
            label_25:
                forEachGestureKt$awaitAllPointersUp$30.L$0 = c0;
                forEachGestureKt$awaitAllPointersUp$30.label = 1;
                c0 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0;
                object0 = ((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0).awaitPointerEvent(PointerEventPass.Final, forEachGestureKt$awaitAllPointersUp$30);
                if(object0 != object1) {
                    break;
                }
                return object1;
            }
        }
        return L.INSTANCE;
    }

    public static final Object awaitEachGesture(H h0, p p0, d d0) {
        Object object0 = h0.awaitPointerEventScope(new p(d0.getContext(), p0, null) {
            final p $block;
            final kotlin.coroutines.m $currentContext;
            private Object L$0;
            int label;

            {
                this.$currentContext = m0;
                this.$block = p0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.compose.foundation.gestures.ForEachGestureKt.awaitEachGesture.2(this.$currentContext, this.$block, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(c c0, d d0) {
                return ((androidx.compose.foundation.gestures.ForEachGestureKt.awaitEachGesture.2)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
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
                        goto label_15;
                    }
                    case 1: {
                        c1 = (c)this.L$0;
                        try {
                            r.throwOnFailure(object0);
                            goto label_26;
                        }
                        catch(CancellationException cancellationException0) {
                            goto label_31;
                        }
                    }
                    case 2: {
                        c1 = (c)this.L$0;
                        try {
                            r.throwOnFailure(object0);
                            break;
                        }
                        catch(CancellationException cancellationException0) {
                            goto label_31;
                        }
                    }
                    case 3: {
                        c1 = (c)this.L$0;
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                do {
                    while(true) {
                        c0 = c1;
                    label_15:
                        if(!Q0.isActive(this.$currentContext)) {
                            return L.INSTANCE;
                        }
                        try {
                            this.L$0 = c0;
                            this.label = 1;
                            if(this.$block.invoke(c0, this) == object1) {
                                return object1;
                            }
                        }
                        catch(CancellationException cancellationException1) {
                            c1 = c0;
                            cancellationException0 = cancellationException1;
                            break;
                        }
                        c1 = c0;
                        try {
                        label_26:
                            this.L$0 = c1;
                            this.label = 2;
                            if(ForEachGestureKt.awaitAllPointersUp(c1, this) != object1) {
                                continue;
                            }
                            return object1;
                        }
                        catch(CancellationException cancellationException0) {
                        }
                        break;
                    }
                label_31:
                    if(!Q0.isActive(this.$currentContext)) {
                        throw cancellationException0;
                    }
                    this.L$0 = c1;
                    this.label = 3;
                }
                while(ForEachGestureKt.awaitAllPointersUp(c1, this) != object1);
                return object1;
            }
        }, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @f
    public static final Object forEachGesture(H h0, p p0, d d0) {
        H h1;
        kotlin.coroutines.m m1;
        kotlin.coroutines.m m0;
        androidx.compose.foundation.gestures.ForEachGestureKt.forEachGesture.1 forEachGestureKt$forEachGesture$10;
        if(d0 instanceof androidx.compose.foundation.gestures.ForEachGestureKt.forEachGesture.1) {
            forEachGestureKt$forEachGesture$10 = (androidx.compose.foundation.gestures.ForEachGestureKt.forEachGesture.1)d0;
            int v = forEachGestureKt$forEachGesture$10.label;
            if((v & 0x80000000) == 0) {
                forEachGestureKt$forEachGesture$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return ForEachGestureKt.forEachGesture(null, null, this);
                    }
                };
            }
            else {
                forEachGestureKt$forEachGesture$10.label = v ^ 0x80000000;
            }
        }
        else {
            forEachGestureKt$forEachGesture$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return ForEachGestureKt.forEachGesture(null, null, this);
                }
            };
        }
        Object object0 = forEachGestureKt$forEachGesture$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(forEachGestureKt$forEachGesture$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                m0 = forEachGestureKt$forEachGesture$10.getContext();
                goto label_32;
            }
            case 1: {
                m1 = (kotlin.coroutines.m)forEachGestureKt$forEachGesture$10.L$2;
                p0 = (p)forEachGestureKt$forEachGesture$10.L$1;
                h1 = (H)forEachGestureKt$forEachGesture$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    goto label_47;
                }
                catch(CancellationException cancellationException0) {
                    goto label_54;
                }
            }
            case 2: {
                m1 = (kotlin.coroutines.m)forEachGestureKt$forEachGesture$10.L$2;
                p0 = (p)forEachGestureKt$forEachGesture$10.L$1;
                h1 = (H)forEachGestureKt$forEachGesture$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    break;
                }
                catch(CancellationException cancellationException0) {
                    goto label_54;
                }
            }
            case 3: {
                m1 = (kotlin.coroutines.m)forEachGestureKt$forEachGesture$10.L$2;
                p0 = (p)forEachGestureKt$forEachGesture$10.L$1;
                h1 = (H)forEachGestureKt$forEachGesture$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        do {
            while(true) {
                m0 = m1;
                h0 = h1;
            label_32:
                if(!Q0.isActive(m0)) {
                    return L.INSTANCE;
                }
                try {
                    forEachGestureKt$forEachGesture$10.L$0 = h0;
                    forEachGestureKt$forEachGesture$10.L$1 = p0;
                    forEachGestureKt$forEachGesture$10.L$2 = m0;
                    forEachGestureKt$forEachGesture$10.label = 1;
                    if(p0.invoke(h0, forEachGestureKt$forEachGesture$10) == object1) {
                        return object1;
                    }
                }
                catch(CancellationException cancellationException1) {
                    h1 = h0;
                    m1 = m0;
                    cancellationException0 = cancellationException1;
                    break;
                }
                h1 = h0;
                m1 = m0;
                try {
                label_47:
                    forEachGestureKt$forEachGesture$10.L$0 = h1;
                    forEachGestureKt$forEachGesture$10.L$1 = p0;
                    forEachGestureKt$forEachGesture$10.L$2 = m1;
                    forEachGestureKt$forEachGesture$10.label = 2;
                    if(ForEachGestureKt.awaitAllPointersUp(h1, forEachGestureKt$forEachGesture$10) != object1) {
                        continue;
                    }
                    return object1;
                }
                catch(CancellationException cancellationException0) {
                }
                break;
            }
        label_54:
            if(!Q0.isActive(m1)) {
                throw cancellationException0;
            }
            forEachGestureKt$forEachGesture$10.L$0 = h1;
            forEachGestureKt$forEachGesture$10.L$1 = p0;
            forEachGestureKt$forEachGesture$10.L$2 = m1;
            forEachGestureKt$forEachGesture$10.label = 3;
        }
        while(ForEachGestureKt.awaitAllPointersUp(h1, forEachGestureKt$forEachGesture$10) != object1);
        return object1;
    }
}

