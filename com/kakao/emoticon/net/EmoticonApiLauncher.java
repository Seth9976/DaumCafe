package com.kakao.emoticon.net;

import U7.l;
import U7.p;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.j0;

public final class EmoticonApiLauncher {
    public static final EmoticonApiLauncher INSTANCE;
    public static final V a;

    static {
        EmoticonApiLauncher.INSTANCE = new EmoticonApiLauncher();  // 初始化器: Ljava/lang/Object;-><init>()V
        EmoticonApiLauncher.a = W.CoroutineScope(j0.getMain());
    }

    public final Object a(p p0, Exception exception0, ContinuationImpl continuationImpl0) {
        EmoticonApiLauncher.onFailure.1 emoticonApiLauncher$onFailure$10;
        if(continuationImpl0 instanceof EmoticonApiLauncher.onFailure.1) {
            emoticonApiLauncher$onFailure$10 = (EmoticonApiLauncher.onFailure.1)continuationImpl0;
            int v = emoticonApiLauncher$onFailure$10.label;
            if((v & 0x80000000) == 0) {
                emoticonApiLauncher$onFailure$10 = new EmoticonApiLauncher.onFailure.1(this, continuationImpl0);
            }
            else {
                emoticonApiLauncher$onFailure$10.label = v ^ 0x80000000;
            }
        }
        else {
            emoticonApiLauncher$onFailure$10 = new EmoticonApiLauncher.onFailure.1(this, continuationImpl0);
        }
        Object object0 = emoticonApiLauncher$onFailure$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(emoticonApiLauncher$onFailure$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    b b0 = c.INSTANCE.createErrorFromException(exception0);
                    if(p0 != null) {
                        emoticonApiLauncher$onFailure$10.L$0 = this;
                        emoticonApiLauncher$onFailure$10.L$1 = p0;
                        emoticonApiLauncher$onFailure$10.L$2 = exception0;
                        emoticonApiLauncher$onFailure$10.L$3 = b0;
                        emoticonApiLauncher$onFailure$10.label = 1;
                        if(p0.invoke(b0, emoticonApiLauncher$onFailure$10) == object1) {
                            return object1;
                        }
                    }
                }
                catch(Exception unused_ex) {
                }
                return L.INSTANCE;
            }
            case 1: {
                b b1 = (b)emoticonApiLauncher$onFailure$10.L$3;
                Exception exception1 = (Exception)emoticonApiLauncher$onFailure$10.L$2;
                p p1 = (p)emoticonApiLauncher$onFailure$10.L$1;
                EmoticonApiLauncher emoticonApiLauncher0 = (EmoticonApiLauncher)emoticonApiLauncher$onFailure$10.L$0;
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

    public final N0 launchMain(l l0, p p0, p p1, l l1) {
        A.checkNotNullParameter(l0, "api");
        A.checkNotNullParameter(p0, "successBlock");
        com.kakao.emoticon.net.EmoticonApiLauncher.launchMain.1 emoticonApiLauncher$launchMain$10 = new p(p1, p0, l1, null) {
            final l $api;
            final p $failBlock;
            final l $finishBlock;
            final p $successBlock;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;
            private V p$;

            {
                this.$api = l0;
                this.$failBlock = p0;
                this.$successBlock = p1;
                this.$finishBlock = l1;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                A.checkNotNullParameter(d0, "completion");
                d d1 = new com.kakao.emoticon.net.EmoticonApiLauncher.launchMain.1(this.$api, this.$failBlock, this.$successBlock, this.$finishBlock, d0);
                d1.p$ = (V)object0;
                return d1;
            }

            @Override  // U7.p
            public final Object invoke(Object object0, Object object1) {
                return ((com.kakao.emoticon.net.EmoticonApiLauncher.launchMain.1)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                V v1;
                Object object2;
                Object object5;
                V v2;
                V v3;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        v3 = this.p$;
                        try {
                            this.L$0 = v3;
                            this.label = 1;
                            object0 = this.$api.invoke(this);
                        }
                        catch(Exception exception3) {
                        label_36:
                            this.L$0 = v3;
                            this.L$1 = exception3;
                            this.label = 2;
                            if(EmoticonApiLauncher.INSTANCE.a(this.$failBlock, exception3, this) == object1) {
                                return object1;
                            }
                            object0 = null;
                            goto label_45;
                        }
                        if(object0 == object1) {
                            return object1;
                        }
                    label_45:
                        v2 = v3;
                        object2 = object0;
                        if(object2 != null) {
                            try {
                                this.L$0 = v2;
                                this.L$1 = object2;
                                this.L$2 = object2;
                                this.label = 3;
                                if(this.$successBlock.invoke(object2, this) == object1) {
                                    return object1;
                                }
                                break;
                            }
                            catch(Exception exception1) {
                                object5 = object2;
                            }
                        label_56:
                            this.L$0 = v2;
                            this.L$1 = object2;
                            this.L$2 = object5;
                            this.L$3 = exception1;
                            this.label = 4;
                            if(EmoticonApiLauncher.INSTANCE.a(this.$failBlock, exception1, this) == object1) {
                                return object1;
                            }
                            v1 = v2;
                            v2 = v1;
                            break;
                        }
                        break;
                    }
                    case 1: {
                        v3 = (V)this.L$0;
                        try {
                            r.throwOnFailure(object0);
                            goto label_45;
                        }
                        catch(Exception exception3) {
                            goto label_36;
                        }
                    }
                    case 2: {
                        Exception exception2 = (Exception)this.L$1;
                        v3 = (V)this.L$0;
                        r.throwOnFailure(object0);
                        object0 = null;
                        goto label_45;
                    }
                    case 3: {
                        Object object3 = this.L$2;
                        Object object4 = this.L$1;
                        v2 = (V)this.L$0;
                        try {
                            r.throwOnFailure(object0);
                        }
                        catch(Exception exception1) {
                            object5 = object3;
                            object2 = object4;
                            goto label_56;
                        }
                        object2 = object4;
                        break;
                    }
                    case 4: {
                        Exception exception0 = (Exception)this.L$3;
                        object2 = this.L$1;
                        v1 = (V)this.L$0;
                        r.throwOnFailure(object0);
                        v2 = v1;
                        break;
                    }
                    case 5: {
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
                    this.label = 5;
                    return l0.invoke(this) != object1 ? L.INSTANCE : object1;
                }
                catch(Exception unused_ex) {
                    return L.INSTANCE;
                }
            }
        };
        return kotlinx.coroutines.l.launch$default(EmoticonApiLauncher.a, null, null, emoticonApiLauncher$launchMain$10, 3, null);
    }

    public static N0 launchMain$default(EmoticonApiLauncher emoticonApiLauncher0, l l0, p p0, p p1, l l1, int v, Object object0) {
        if((v & 4) != 0) {
            p1 = null;
        }
        if((v & 8) != 0) {
            l1 = null;
        }
        return emoticonApiLauncher0.launchMain(l0, p0, p1, l1);
    }
}

