package com.kakao.emoticon.controller;

import U7.l;
import U7.p;
import com.kakao.emoticon.net.b;
import com.kakao.emoticon.net.c;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.A0;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.N;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.t1;

public final class EmoticonLoadLauncher {
    public static final EmoticonLoadLauncher INSTANCE;
    public static final V a;
    public static final A0 b;
    public static N0 c;

    static {
        EmoticonLoadLauncher.INSTANCE = new EmoticonLoadLauncher();  // 初始化器: Ljava/lang/Object;-><init>()V
        EmoticonLoadLauncher.a = W.CoroutineScope(j0.getMain());
        EmoticonLoadLauncher.b = t1.newSingleThreadContext("config");
    }

    public final Object a(p p0, Exception exception0, ContinuationImpl continuationImpl0) {
        EmoticonLoadLauncher.onFailure.1 emoticonLoadLauncher$onFailure$10;
        if(continuationImpl0 instanceof EmoticonLoadLauncher.onFailure.1) {
            emoticonLoadLauncher$onFailure$10 = (EmoticonLoadLauncher.onFailure.1)continuationImpl0;
            int v = emoticonLoadLauncher$onFailure$10.label;
            if((v & 0x80000000) == 0) {
                emoticonLoadLauncher$onFailure$10 = new EmoticonLoadLauncher.onFailure.1(this, continuationImpl0);
            }
            else {
                emoticonLoadLauncher$onFailure$10.label = v ^ 0x80000000;
            }
        }
        else {
            emoticonLoadLauncher$onFailure$10 = new EmoticonLoadLauncher.onFailure.1(this, continuationImpl0);
        }
        Object object0 = emoticonLoadLauncher$onFailure$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(emoticonLoadLauncher$onFailure$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    b b0 = c.INSTANCE.createErrorFromException(exception0);
                    if(p0 != null) {
                        emoticonLoadLauncher$onFailure$10.L$0 = this;
                        emoticonLoadLauncher$onFailure$10.L$1 = p0;
                        emoticonLoadLauncher$onFailure$10.L$2 = exception0;
                        emoticonLoadLauncher$onFailure$10.L$3 = b0;
                        emoticonLoadLauncher$onFailure$10.label = 1;
                        if(p0.invoke(b0, emoticonLoadLauncher$onFailure$10) == object1) {
                            return object1;
                        }
                    }
                }
                catch(Exception unused_ex) {
                }
                return L.INSTANCE;
            }
            case 1: {
                b b1 = (b)emoticonLoadLauncher$onFailure$10.L$3;
                Exception exception1 = (Exception)emoticonLoadLauncher$onFailure$10.L$2;
                p p1 = (p)emoticonLoadLauncher$onFailure$10.L$1;
                EmoticonLoadLauncher emoticonLoadLauncher0 = (EmoticonLoadLauncher)emoticonLoadLauncher$onFailure$10.L$0;
                try {
                    r.throwOnFailure(object0);
                }
                catch(Exception unused_ex) {
                }
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public static final N0 access$getConfigJob$p(EmoticonLoadLauncher emoticonLoadLauncher0) {
        return EmoticonLoadLauncher.c;
    }

    public static final void access$setConfigJob$p(EmoticonLoadLauncher emoticonLoadLauncher0, N0 n00) {
        EmoticonLoadLauncher.c = n00;
    }

    public final N0 launch(l l0, p p0, p p1, l l1) {
        A.checkNotNullParameter(l0, "task");
        A.checkNotNullParameter(p0, "successBlock");
        if(!EmoticonManager.INSTANCE.isValidEmoticonConfig() && (EmoticonLoadLauncher.c == null || !EmoticonLoadLauncher.c.isActive())) {
            com.kakao.emoticon.controller.a a0 = new com.kakao.emoticon.controller.a(N.Key);
            EmoticonLoadLauncher.c = kotlinx.coroutines.l.launch$default(W.CoroutineScope(EmoticonLoadLauncher.b.plus(a0)), null, null, new EmoticonLoadLauncher.requestEmoticonConfigIfNeed.2(null), 3, null);
        }
        com.kakao.emoticon.controller.EmoticonLoadLauncher.launch.1 emoticonLoadLauncher$launch$10 = new p(l0, p0, l1, null) {
            final p $failBlock;
            final l $finishBlock;
            final p $successBlock;
            final l $task;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;
            private V p$;

            {
                this.$failBlock = p0;
                this.$task = l0;
                this.$successBlock = p1;
                this.$finishBlock = l1;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                A.checkNotNullParameter(d0, "completion");
                d d1 = new com.kakao.emoticon.controller.EmoticonLoadLauncher.launch.1(this.$failBlock, this.$task, this.$successBlock, this.$finishBlock, d0);
                d1.p$ = (V)object0;
                return d1;
            }

            @Override  // U7.p
            public final Object invoke(Object object0, Object object1) {
                return ((com.kakao.emoticon.controller.EmoticonLoadLauncher.launch.1)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                V v3;
                Object object4;
                Object object3;
                Object object2;
                V v2;
                V v1;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        v1 = this.p$;
                        N0 n00 = EmoticonLoadLauncher.access$getConfigJob$p(EmoticonLoadLauncher.INSTANCE);
                        if(n00 != null) {
                            this.L$0 = v1;
                            this.label = 1;
                            if(n00.join(this) == object1) {
                                return object1;
                            }
                        }
                        goto label_16;
                    }
                    case 1: {
                        v1 = (V)this.L$0;
                        r.throwOnFailure(object0);
                    label_16:
                        EmoticonLoadLauncher emoticonLoadLauncher0 = EmoticonLoadLauncher.INSTANCE;
                        N0 n01 = EmoticonLoadLauncher.access$getConfigJob$p(emoticonLoadLauncher0);
                        if(n01 != null && n01.isCancelled()) {
                            Exception exception0 = new Exception("configException");
                            this.L$0 = v1;
                            this.label = 2;
                            if(emoticonLoadLauncher0.a(this.$failBlock, exception0, this) == object1) {
                                return object1;
                            }
                        }
                        goto label_26;
                    }
                    case 2: {
                        v1 = (V)this.L$0;
                        r.throwOnFailure(object0);
                        try {
                        label_26:
                            this.L$0 = v1;
                            this.label = 3;
                            object0 = this.$task.invoke(this);
                            if(object0 == object1) {
                                return object1;
                            }
                            goto label_44;
                        }
                        catch(Exception exception1) {
                            goto label_35;
                        }
                        return object1;
                    }
                    case 3: {
                        v1 = (V)this.L$0;
                        try {
                            r.throwOnFailure(object0);
                            goto label_44;
                        }
                        catch(Exception exception1) {
                        label_35:
                            this.L$0 = v1;
                            this.L$1 = exception1;
                            this.label = 4;
                            if(EmoticonLoadLauncher.INSTANCE.a(this.$failBlock, exception1, this) == object1) {
                                return object1;
                            }
                            goto label_43;
                        }
                    }
                    case 4: {
                        Exception exception2 = (Exception)this.L$1;
                        v1 = (V)this.L$0;
                        r.throwOnFailure(object0);
                    label_43:
                        object0 = null;
                    label_44:
                        v2 = v1;
                        object2 = object0;
                        if(object2 != null) {
                            try {
                                this.L$0 = v2;
                                this.L$1 = object2;
                                this.L$2 = object2;
                                this.label = 5;
                                if(this.$successBlock.invoke(object2, this) == object1) {
                                    return object1;
                                }
                            }
                            catch(Exception exception3) {
                                object3 = object2;
                                goto label_67;
                            }
                            object4 = object2;
                            object2 = object4;
                            break;
                        }
                        break;
                    }
                    case 5: {
                        Object object5 = this.L$2;
                        object4 = this.L$1;
                        v2 = (V)this.L$0;
                        try {
                            r.throwOnFailure(object0);
                            object2 = object4;
                            break;
                        }
                        catch(Exception exception3) {
                            object3 = object5;
                            object2 = object4;
                        }
                    label_67:
                        this.L$0 = v2;
                        this.L$1 = object2;
                        this.L$2 = object3;
                        this.L$3 = exception3;
                        this.label = 6;
                        if(EmoticonLoadLauncher.INSTANCE.a(this.$failBlock, exception3, this) == object1) {
                            return object1;
                        }
                        v3 = v2;
                        v2 = v3;
                        break;
                    }
                    case 6: {
                        Exception exception4 = (Exception)this.L$3;
                        object2 = this.L$1;
                        v3 = (V)this.L$0;
                        r.throwOnFailure(object0);
                        v2 = v3;
                        break;
                    }
                    case 7: {
                        V v0 = (V)this.L$0;
                        try {
                            r.throwOnFailure(object0);
                        }
                        catch(Exception unused_ex) {
                        }
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                try {
                    l l0 = this.$finishBlock;
                    if(l0 == null) {
                        return L.INSTANCE;
                    }
                    this.L$0 = v2;
                    this.L$1 = object2;
                    this.label = 7;
                    return l0.invoke(this) != object1 ? L.INSTANCE : object1;
                }
                catch(Exception unused_ex) {
                    return L.INSTANCE;
                }
            }
        };
        return kotlinx.coroutines.l.launch$default(EmoticonLoadLauncher.a, null, null, emoticonLoadLauncher$launch$10, 3, null);
    }

    public static N0 launch$default(EmoticonLoadLauncher emoticonLoadLauncher0, l l0, p p0, p p1, l l1, int v, Object object0) {
        if((v & 4) != 0) {
            p1 = null;
        }
        if((v & 8) != 0) {
            l1 = null;
        }
        return emoticonLoadLauncher0.launch(l0, p0, p1, l1);
    }
}

