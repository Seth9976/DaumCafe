package net.daum.android.cafe.extension;

import U7.l;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;
import kotlinx.coroutines.sync.b;

public final class SuspendLazyKt.suspendLazy.1 implements SuspendLazy {
    public final Ref.ObjectRef b;
    public final Ref.ObjectRef c;
    public final b d;

    public SuspendLazyKt.suspendLazy.1(Ref.ObjectRef ref$ObjectRef0, Ref.ObjectRef ref$ObjectRef1, b b0) {
        super();
        this.b = ref$ObjectRef0;
        this.c = ref$ObjectRef1;
        this.d = b0;
    }

    @Override  // net.daum.android.cafe.extension.SuspendLazy
    public Object invoke(Object object0) {
        return this.invoke(((d)object0));
    }

    public Object invoke(d d0) {
        Object object2;
        Ref.ObjectRef ref$ObjectRef6;
        Ref.ObjectRef ref$ObjectRef5;
        Ref.ObjectRef ref$ObjectRef4;
        b b2;
        int v1;
        Ref.ObjectRef ref$ObjectRef3;
        Ref.ObjectRef ref$ObjectRef2;
        b b0;
        net.daum.android.cafe.extension.SuspendLazyKt.suspendLazy.1.invoke.1 suspendLazyKt$suspendLazy$1$invoke$10;
        if(d0 instanceof net.daum.android.cafe.extension.SuspendLazyKt.suspendLazy.1.invoke.1) {
            suspendLazyKt$suspendLazy$1$invoke$10 = (net.daum.android.cafe.extension.SuspendLazyKt.suspendLazy.1.invoke.1)d0;
            int v = suspendLazyKt$suspendLazy$1$invoke$10.label;
            if((v & 0x80000000) == 0) {
                suspendLazyKt$suspendLazy$1$invoke$10 = new ContinuationImpl(d0) {
                    int I$0;
                    int I$1;
                    int I$2;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    int label;
                    Object result;

                    {
                        SuspendLazyKt.suspendLazy.1.this = suspendLazyKt$suspendLazy$10;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return SuspendLazyKt.suspendLazy.1.this.invoke(this);
                    }
                };
            }
            else {
                suspendLazyKt$suspendLazy$1$invoke$10.label = v ^ 0x80000000;
            }
        }
        else {
            suspendLazyKt$suspendLazy$1$invoke$10 = new ContinuationImpl(d0) {
                int I$0;
                int I$1;
                int I$2;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                int label;
                Object result;

                {
                    SuspendLazyKt.suspendLazy.1.this = suspendLazyKt$suspendLazy$10;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return SuspendLazyKt.suspendLazy.1.this.invoke(this);
                }
            };
        }
        Object object0 = suspendLazyKt$suspendLazy$1$invoke$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(suspendLazyKt$suspendLazy$1$invoke$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                Ref.ObjectRef ref$ObjectRef0 = this.b;
                Ref.ObjectRef ref$ObjectRef1 = this.c;
                if(ref$ObjectRef0.element == null) {
                    return ref$ObjectRef1.element;
                }
                b0 = this.d;
                suspendLazyKt$suspendLazy$1$invoke$10.L$0 = b0;
                suspendLazyKt$suspendLazy$1$invoke$10.L$1 = ref$ObjectRef0;
                suspendLazyKt$suspendLazy$1$invoke$10.L$2 = ref$ObjectRef1;
                suspendLazyKt$suspendLazy$1$invoke$10.I$0 = 0;
                suspendLazyKt$suspendLazy$1$invoke$10.label = 1;
                if(b0.lock(null, suspendLazyKt$suspendLazy$1$invoke$10) == object1) {
                    return object1;
                }
                ref$ObjectRef2 = ref$ObjectRef1;
                ref$ObjectRef3 = ref$ObjectRef0;
                v1 = 0;
                goto label_37;
            }
            case 1: {
                int v2 = suspendLazyKt$suspendLazy$1$invoke$10.I$0;
                ref$ObjectRef2 = (Ref.ObjectRef)suspendLazyKt$suspendLazy$1$invoke$10.L$2;
                ref$ObjectRef3 = (Ref.ObjectRef)suspendLazyKt$suspendLazy$1$invoke$10.L$1;
                b b1 = (b)suspendLazyKt$suspendLazy$1$invoke$10.L$0;
                r.throwOnFailure(object0);
                v1 = v2;
                b0 = b1;
                try {
                label_37:
                    l l0 = (l)ref$ObjectRef3.element;
                    if(l0 == null) {
                        b2 = b0;
                        object2 = ref$ObjectRef2.element;
                        goto label_76;
                    }
                    else {
                        suspendLazyKt$suspendLazy$1$invoke$10.L$0 = b0;
                        suspendLazyKt$suspendLazy$1$invoke$10.L$1 = ref$ObjectRef3;
                        suspendLazyKt$suspendLazy$1$invoke$10.L$2 = ref$ObjectRef2;
                        suspendLazyKt$suspendLazy$1$invoke$10.L$3 = null;
                        suspendLazyKt$suspendLazy$1$invoke$10.L$4 = ref$ObjectRef2;
                        suspendLazyKt$suspendLazy$1$invoke$10.I$0 = v1;
                        suspendLazyKt$suspendLazy$1$invoke$10.I$1 = 0;
                        suspendLazyKt$suspendLazy$1$invoke$10.I$2 = 0;
                        suspendLazyKt$suspendLazy$1$invoke$10.label = 2;
                        object0 = l0.invoke(suspendLazyKt$suspendLazy$1$invoke$10);
                        goto label_53;
                    }
                    object2 = ref$ObjectRef2.element;
                    goto label_76;
                }
                catch(Throwable throwable0) {
                    try {
                        b2 = b0;
                        break;
                    label_53:
                        if(object0 == object1) {
                            return object1;
                        }
                        b2 = b0;
                        ref$ObjectRef4 = ref$ObjectRef2;
                        ref$ObjectRef5 = ref$ObjectRef4;
                        ref$ObjectRef6 = ref$ObjectRef3;
                        goto label_68;
                    }
                    catch(Throwable throwable0) {
                        break;
                    }
                }
            }
            case 2: {
                ref$ObjectRef4 = (Ref.ObjectRef)suspendLazyKt$suspendLazy$1$invoke$10.L$4;
                l l1 = (l)suspendLazyKt$suspendLazy$1$invoke$10.L$3;
                ref$ObjectRef5 = (Ref.ObjectRef)suspendLazyKt$suspendLazy$1$invoke$10.L$2;
                ref$ObjectRef6 = (Ref.ObjectRef)suspendLazyKt$suspendLazy$1$invoke$10.L$1;
                b2 = (b)suspendLazyKt$suspendLazy$1$invoke$10.L$0;
                try {
                    r.throwOnFailure(object0);
                label_68:
                    ref$ObjectRef4.element = object0;
                    ref$ObjectRef6.element = null;
                    ref$ObjectRef2 = ref$ObjectRef5;
                    object2 = ref$ObjectRef2.element;
                    goto label_76;
                }
                catch(Throwable throwable0) {
                }
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        b2.unlock(null);
        throw throwable0;
    label_76:
        b2.unlock(null);
        return object2;
    }

    @Override  // net.daum.android.cafe.extension.SuspendLazy
    public boolean isInitialized() {
        return this.b.element == null;
    }

    @Override  // net.daum.android.cafe.extension.SuspendLazy
    public Object reset(l l0, d d0) {
        net.daum.android.cafe.extension.SuspendLazyKt.suspendLazy.1.reset.1 suspendLazyKt$suspendLazy$1$reset$10;
        if(d0 instanceof net.daum.android.cafe.extension.SuspendLazyKt.suspendLazy.1.reset.1) {
            suspendLazyKt$suspendLazy$1$reset$10 = (net.daum.android.cafe.extension.SuspendLazyKt.suspendLazy.1.reset.1)d0;
            int v = suspendLazyKt$suspendLazy$1$reset$10.label;
            if((v & 0x80000000) == 0) {
                suspendLazyKt$suspendLazy$1$reset$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        SuspendLazyKt.suspendLazy.1.this = suspendLazyKt$suspendLazy$10;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return SuspendLazyKt.suspendLazy.1.this.reset(null, this);
                    }
                };
            }
            else {
                suspendLazyKt$suspendLazy$1$reset$10.label = v ^ 0x80000000;
            }
        }
        else {
            suspendLazyKt$suspendLazy$1$reset$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    SuspendLazyKt.suspendLazy.1.this = suspendLazyKt$suspendLazy$10;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return SuspendLazyKt.suspendLazy.1.this.reset(null, this);
                }
            };
        }
        Object object0 = suspendLazyKt$suspendLazy$1$reset$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(suspendLazyKt$suspendLazy$1$reset$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                suspendLazyKt$suspendLazy$1$reset$10.L$0 = null;
                suspendLazyKt$suspendLazy$1$reset$10.label = 1;
                object0 = l0.invoke(suspendLazyKt$suspendLazy$1$reset$10);
                if(object0 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                l l1 = (l)suspendLazyKt$suspendLazy$1$reset$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(this.b.element == null && object0 != null) {
            this.c.element = object0;
        }
        return L.INSTANCE;
    }
}

