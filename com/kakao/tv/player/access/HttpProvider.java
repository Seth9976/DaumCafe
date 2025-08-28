package com.kakao.tv.player.access;

import U7.a;
import U7.p;
import com.kakao.tv.common.model.KatzError;
import com.kakao.tv.player.network.exception.KatzException;
import com.kakao.tv.player.network.request.base.Response;
import com.kakao.tv.player.network.request.http.HttpRequest;
import com.kakao.tv.player.utils.GsonFactory;
import com.kakao.tv.player.utils.PlayerLog;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.D;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.N;
import kotlinx.coroutines.Q0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.j;
import kotlinx.coroutines.l;
import kotlinx.coroutines.o1;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0007\u00A2\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001A\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001A\u00020\u0004H\u0016\u00A2\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001A\u00020\t\u00A2\u0006\u0004\b\n\u0010\u0003J1\u0010\u000E\u001A\u00020\t2\u0006\u0010\u000B\u001A\u00020\u00062\u0014\u0010\r\u001A\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\fH\u0086@\u00F8\u0001\u0000\u00A2\u0006\u0004\b\u000E\u0010\u000FJc\u0010\u0015\u001A\u00020\u0014\"\u0006\b\u0000\u0010\u0010\u0018\u0001*\u00020\u00112\u0014\b\u0004\u0010\u0012\u001A\u000E\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\f2\u0016\b\n\u0010\r\u001A\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\f2\u0014\b\u0004\u0010\u0013\u001A\u000E\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\fH\u0086\b\u00F8\u0001\u0001\u00A2\u0006\u0004\b\u0015\u0010\u0016JM\u0010\u0015\u001A\u00020\u0014\"\u0006\b\u0000\u0010\u0010\u0018\u0001*\u00020\u00112\u0014\b\u0004\u0010\u0012\u001A\u000E\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\f2\u0016\b\n\u0010\r\u001A\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\fH\u0086\b\u00F8\u0001\u0001\u00A2\u0006\u0004\b\u0015\u0010\u0017J\u0011\u0010\u0015\u001A\u00020\u0014*\u00020\u0011\u00A2\u0006\u0004\b\u0015\u0010\u0018J7\u0010\u0015\u001A\u00020\u0014*\u00020\u00112\f\u0010\u0012\u001A\b\u0012\u0004\u0012\u00020\t0\u00192\u0016\b\u0002\u0010\r\u001A\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\f\u00A2\u0006\u0004\b\u0015\u0010\u001AR\u0014\u0010\u001C\u001A\u00020\u001B8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u001C\u0010\u001DR\u001A\u0010\u001F\u001A\u00020\u001E8\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\b\u001F\u0010 \u001A\u0004\b!\u0010\"R\u0014\u0010&\u001A\u00020#8VX\u0096\u0004\u00A2\u0006\u0006\u001A\u0004\b$\u0010%\u0082\u0002\u000B\n\u0002\b\u0019\n\u0005\b\u009920\u0001\u00A8\u0006\'"}, d2 = {"Lcom/kakao/tv/player/access/HttpProvider;", "Lkotlinx/coroutines/V;", "<init>", "()V", "Lcom/kakao/tv/player/network/request/base/Response;", "response", "", "catchError", "(Lcom/kakao/tv/player/network/request/base/Response;)Ljava/lang/Throwable;", "Lkotlin/L;", "cancelAll", "e", "Lkotlin/Function1;", "onFailure", "onError", "(Ljava/lang/Throwable;LU7/l;Lkotlin/coroutines/d;)Ljava/lang/Object;", "T", "Lcom/kakao/tv/player/network/request/http/HttpRequest;", "onSuccess", "transfer", "Lkotlinx/coroutines/N0;", "execute", "(Lcom/kakao/tv/player/network/request/http/HttpRequest;LU7/l;LU7/l;LU7/l;)Lkotlinx/coroutines/N0;", "(Lcom/kakao/tv/player/network/request/http/HttpRequest;LU7/l;LU7/l;)Lkotlinx/coroutines/N0;", "(Lcom/kakao/tv/player/network/request/http/HttpRequest;)Lkotlinx/coroutines/N0;", "Lkotlin/Function0;", "(Lcom/kakao/tv/player/network/request/http/HttpRequest;LU7/a;LU7/l;)Lkotlinx/coroutines/N0;", "Lkotlinx/coroutines/D;", "job", "Lkotlinx/coroutines/D;", "Lkotlinx/coroutines/N;", "errorHandler", "Lkotlinx/coroutines/N;", "getErrorHandler", "()Lkotlinx/coroutines/N;", "Lkotlin/coroutines/m;", "getCoroutineContext", "()Lkotlin/coroutines/m;", "coroutineContext", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public abstract class HttpProvider implements V {
    private final N errorHandler;
    private final D job;

    public HttpProvider() {
        super();
        this.job = o1.SupervisorJob$default(null, 1, null);
        this.errorHandler = new N() {
            {
                super(l0);
            }

            @Override  // kotlinx.coroutines.N
            public void handleException(m m0, Throwable throwable0) {
            }
        };
    }

    public final void cancelAll() {
        Q0.cancelChildren$default(this.job, null, 1, null);
    }

    public Throwable catchError(Response response0) {
        A.checkNotNullParameter(response0, "response");
        KatzError katzError0 = (KatzError)GsonFactory.INSTANCE.getGsonForApi().fromJson(response0.getBodyString(), KatzError.class);
        return katzError0 != null ? new KatzException(response0.getStatusCode(), katzError0) : null;
    }

    public final N0 execute(HttpRequest httpRequest0) {
        A.checkNotNullParameter(httpRequest0, "$this$execute");
        return l.launch$default(this, null, null, new p(null) {
            final HttpRequest $this_execute;
            int label;

            {
                this.$this_execute = httpRequest0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                A.checkNotNullParameter(d0, "completion");
                return new com.kakao.tv.player.access.HttpProvider.execute.3(this.$this_execute, d0);
            }

            @Override  // U7.p
            public final Object invoke(Object object0, Object object1) {
                return ((com.kakao.tv.player.access.HttpProvider.execute.3)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                this.$this_execute.request();
                return L.INSTANCE;
            }
        }, 3, null);
    }

    public final N0 execute(HttpRequest httpRequest0, a a0, U7.l l0) {
        A.checkNotNullParameter(httpRequest0, "$this$execute");
        A.checkNotNullParameter(a0, "onSuccess");
        return l.launch$default(this, null, null, new p(httpRequest0, a0, l0, null) {
            final U7.l $onFailure;
            final a $onSuccess;
            final HttpRequest $this_execute;
            int label;

            {
                HttpProvider.this = httpProvider0;
                this.$this_execute = httpRequest0;
                this.$onSuccess = a0;
                this.$onFailure = l0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                A.checkNotNullParameter(d0, "completion");
                return new com.kakao.tv.player.access.HttpProvider.execute.4(HttpProvider.this, this.$this_execute, this.$onSuccess, this.$onFailure, d0);
            }

            @Override  // U7.p
            public final Object invoke(Object object0, Object object1) {
                return ((com.kakao.tv.player.access.HttpProvider.execute.4)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        try {
                            this.$this_execute.request();
                            com.kakao.tv.player.access.HttpProvider.execute.4.1 httpProvider$execute$4$10 = new p(null) {
                                int label;

                                {
                                    com.kakao.tv.player.access.HttpProvider.execute.4.this = httpProvider$execute$40;
                                    super(2, d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final d create(Object object0, d d0) {
                                    A.checkNotNullParameter(d0, "completion");
                                    return new com.kakao.tv.player.access.HttpProvider.execute.4.1(com.kakao.tv.player.access.HttpProvider.execute.4.this, d0);
                                }

                                @Override  // U7.p
                                public final Object invoke(Object object0, Object object1) {
                                    return ((com.kakao.tv.player.access.HttpProvider.execute.4.1)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    if(this.label != 0) {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                    r.throwOnFailure(object0);
                                    com.kakao.tv.player.access.HttpProvider.execute.4.this.$onSuccess.invoke();
                                    return L.INSTANCE;
                                }
                            };
                            this.label = 1;
                            if(j.withContext(j0.getMain(), httpProvider$execute$4$10, this) == object1) {
                                return object1;
                            }
                        }
                        catch(Exception exception0) {
                        label_14:
                            this.label = 2;
                            if(HttpProvider.this.onError(exception0, this.$onFailure, this) == object1) {
                                return object1;
                            }
                        }
                        return L.INSTANCE;
                    }
                    case 1: {
                        try {
                            r.throwOnFailure(object0);
                            return L.INSTANCE;
                        }
                        catch(Exception exception0) {
                            goto label_14;
                        }
                    }
                    case 2: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 3, null);
    }

    public final N0 execute(HttpRequest httpRequest0, U7.l l0, U7.l l1) {
        A.checkNotNullParameter(httpRequest0, "$this$execute");
        A.checkNotNullParameter(l0, "onSuccess");
        A.needClassReification();
        return l.launch$default(this, null, null, new p(httpRequest0, l0, l1, null) {
            final U7.l $onFailure;
            final U7.l $onSuccess;
            final HttpRequest $this_execute;
            Object L$0;
            int label;

            {
                HttpProvider.this = httpProvider0;
                this.$this_execute = httpRequest0;
                this.$onSuccess = l0;
                this.$onFailure = l1;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                A.checkNotNullParameter(d0, "completion");
                return new com.kakao.tv.player.access.HttpProvider.execute..inlined.execute.1(HttpProvider.this, this.$this_execute, this.$onSuccess, this.$onFailure, d0);
            }

            @Override  // U7.p
            public final Object invoke(Object object0, Object object1) {
                return ((com.kakao.tv.player.access.HttpProvider.execute..inlined.execute.1)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        try {
                            Response response0 = this.$this_execute.request();
                            if(response0.isSuccess()) {
                                com.google.gson.d d0 = GsonFactory.INSTANCE.getGsonForApi();
                                A.reifiedOperationMarker(4, "T");
                                com.kakao.tv.player.access.HttpProvider.execute..inlined.execute.1.1 httpProvider$execute$$inlined$execute$1$10 = new p(d0.fromJson(response0.getBodyString(), Object.class), null) {
                                    final Object $result;
                                    int label;

                                    {
                                        com.kakao.tv.player.access.HttpProvider.execute..inlined.execute.1.this = httpProvider$execute$$inlined$execute$10;
                                        this.$result = object0;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final d create(Object object0, d d0) {
                                        A.checkNotNullParameter(d0, "completion");
                                        return new com.kakao.tv.player.access.HttpProvider.execute..inlined.execute.1.1(com.kakao.tv.player.access.HttpProvider.execute..inlined.execute.1.this, this.$result, d0);
                                    }

                                    @Override  // U7.p
                                    public final Object invoke(Object object0, Object object1) {
                                        return ((com.kakao.tv.player.access.HttpProvider.execute..inlined.execute.1.1)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        if(this.label != 0) {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                        r.throwOnFailure(object0);
                                        com.kakao.tv.player.access.HttpProvider.execute..inlined.execute.1.this.$onSuccess.invoke(this.$result);
                                        return L.INSTANCE;
                                    }

                                    public final Object invokeSuspend$$forInline(Object object0) {
                                        com.kakao.tv.player.access.HttpProvider.execute..inlined.execute.1.this.$onSuccess.invoke(this.$result);
                                        return L.INSTANCE;
                                    }
                                };
                                this.label = 1;
                                if(j.withContext(j0.getMain(), httpProvider$execute$$inlined$execute$1$10, this) == object1) {
                                    return object1;
                                }
                            }
                            else {
                                Throwable throwable0 = HttpProvider.this.catchError(response0);
                                if(throwable0 == null) {
                                    PlayerLog.e(("invoke unhandled error response " + response0));
                                    return L.INSTANCE;
                                }
                                this.label = 2;
                                if(HttpProvider.this.onError(throwable0, this.$onFailure, this) == object1) {
                                    return object1;
                                }
                            }
                        }
                        catch(Exception exception0) {
                        label_24:
                            this.label = 3;
                            if(HttpProvider.this.onError(exception0, this.$onFailure, this) == object1) {
                                return object1;
                            }
                        }
                        return L.INSTANCE;
                    }
                    case 1: 
                    case 2: {
                        try {
                            r.throwOnFailure(object0);
                            return L.INSTANCE;
                        }
                        catch(Exception exception0) {
                            goto label_24;
                        }
                    }
                    case 3: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }

            public final Object invokeSuspend$$forInline(Object object0) {
                try {
                    Response response0 = this.$this_execute.request();
                    if(response0.isSuccess()) {
                        com.google.gson.d d0 = GsonFactory.INSTANCE.getGsonForApi();
                        A.reifiedOperationMarker(4, "T");
                        j.withContext(j0.getMain(), new com.kakao.tv.player.access.HttpProvider.execute..inlined.execute.1.1(this, d0.fromJson(response0.getBodyString(), Object.class), null), this);
                        return L.INSTANCE;
                    }
                    Throwable throwable0 = HttpProvider.this.catchError(response0);
                    if(throwable0 != null) {
                        HttpProvider.this.onError(throwable0, this.$onFailure, this);
                        return L.INSTANCE;
                    }
                    PlayerLog.e(("invoke unhandled error response " + response0));
                    return L.INSTANCE;
                }
                catch(Exception exception0) {
                }
                HttpProvider.this.onError(exception0, this.$onFailure, this);
                return L.INSTANCE;
            }
        }, 3, null);

        @O7.d(c = "com.kakao.tv.player.access.HttpProvider$execute$$inlined$execute$2", f = "HttpProvider.kt", i = {}, l = {49, 52, 56}, m = "invokeSuspend", n = {}, s = {})
        @Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001A\u00020\u0002\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u00020\u0001H\u008A@¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"T", "Lkotlinx/coroutines/V;", "Lkotlin/L;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "com/kakao/tv/player/access/HttpProvider$execute$1", "<anonymous>"}, k = 3, mv = {1, 4, 1})
        public final class com.kakao.tv.player.access.HttpProvider.execute..inlined.execute.2 extends SuspendLambda implements p {
            final U7.l $onFailure;
            final U7.l $onSuccess;
            final HttpRequest $this_execute;
            Object L$0;
            int label;

            public com.kakao.tv.player.access.HttpProvider.execute..inlined.execute.2(HttpProvider httpProvider0, HttpRequest httpRequest0, U7.l l0, U7.l l1, d d0) {
                HttpProvider.this = httpProvider0;
                this.$this_execute = httpRequest0;
                this.$onSuccess = l0;
                this.$onFailure = l1;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                A.checkNotNullParameter(d0, "completion");
                return new com.kakao.tv.player.access.HttpProvider.execute..inlined.execute.2(HttpProvider.this, this.$this_execute, this.$onSuccess, this.$onFailure, d0);
            }

            @Override  // U7.p
            public final Object invoke(Object object0, Object object1) {
                return ((com.kakao.tv.player.access.HttpProvider.execute..inlined.execute.2)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        try {
                            Response response0 = this.$this_execute.request();
                            if(response0.isSuccess()) {
                                com.google.gson.d d0 = GsonFactory.INSTANCE.getGsonForApi();
                                A.reifiedOperationMarker(4, "T");
                                com.kakao.tv.player.access.HttpProvider.execute..inlined.execute.2.1 httpProvider$execute$$inlined$execute$2$10 = new p(d0.fromJson(response0.getBodyString(), Object.class), null) {
                                    final Object $result;
                                    int label;

                                    {
                                        com.kakao.tv.player.access.HttpProvider.execute..inlined.execute.2.this = httpProvider$execute$$inlined$execute$20;
                                        this.$result = object0;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final d create(Object object0, d d0) {
                                        A.checkNotNullParameter(d0, "completion");
                                        return new com.kakao.tv.player.access.HttpProvider.execute..inlined.execute.2.1(com.kakao.tv.player.access.HttpProvider.execute..inlined.execute.2.this, this.$result, d0);
                                    }

                                    @Override  // U7.p
                                    public final Object invoke(Object object0, Object object1) {
                                        return ((com.kakao.tv.player.access.HttpProvider.execute..inlined.execute.2.1)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        if(this.label != 0) {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                        r.throwOnFailure(object0);
                                        com.kakao.tv.player.access.HttpProvider.execute..inlined.execute.2.this.$onSuccess.invoke(this.$result);
                                        return L.INSTANCE;
                                    }

                                    public final Object invokeSuspend$$forInline(Object object0) {
                                        com.kakao.tv.player.access.HttpProvider.execute..inlined.execute.2.this.$onSuccess.invoke(this.$result);
                                        return L.INSTANCE;
                                    }
                                };
                                this.label = 1;
                                if(j.withContext(j0.getMain(), httpProvider$execute$$inlined$execute$2$10, this) == object1) {
                                    return object1;
                                }
                            }
                            else {
                                Throwable throwable0 = HttpProvider.this.catchError(response0);
                                if(throwable0 == null) {
                                    PlayerLog.e(("invoke unhandled error response " + response0));
                                    return L.INSTANCE;
                                }
                                this.label = 2;
                                if(HttpProvider.this.onError(throwable0, this.$onFailure, this) == object1) {
                                    return object1;
                                }
                            }
                        }
                        catch(Exception exception0) {
                        label_24:
                            this.label = 3;
                            if(HttpProvider.this.onError(exception0, this.$onFailure, this) == object1) {
                                return object1;
                            }
                        }
                        return L.INSTANCE;
                    }
                    case 1: 
                    case 2: {
                        try {
                            r.throwOnFailure(object0);
                            return L.INSTANCE;
                        }
                        catch(Exception exception0) {
                            goto label_24;
                        }
                    }
                    case 3: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }

            public final Object invokeSuspend$$forInline(Object object0) {
                try {
                    Response response0 = this.$this_execute.request();
                    if(response0.isSuccess()) {
                        com.google.gson.d d0 = GsonFactory.INSTANCE.getGsonForApi();
                        A.reifiedOperationMarker(4, "T");
                        j.withContext(j0.getMain(), new com.kakao.tv.player.access.HttpProvider.execute..inlined.execute.2.1(this, d0.fromJson(response0.getBodyString(), Object.class), null), this);
                        return L.INSTANCE;
                    }
                    Throwable throwable0 = HttpProvider.this.catchError(response0);
                    if(throwable0 != null) {
                        HttpProvider.this.onError(throwable0, this.$onFailure, this);
                        return L.INSTANCE;
                    }
                    PlayerLog.e(("invoke unhandled error response " + response0));
                    return L.INSTANCE;
                }
                catch(Exception exception0) {
                }
                HttpProvider.this.onError(exception0, this.$onFailure, this);
                return L.INSTANCE;
            }
        }

    }

    public final N0 execute(HttpRequest httpRequest0, U7.l l0, U7.l l1, U7.l l2) {
        A.checkNotNullParameter(httpRequest0, "$this$execute");
        A.checkNotNullParameter(l0, "onSuccess");
        A.checkNotNullParameter(l2, "transfer");
        return l.launch$default(this, null, null, new p(httpRequest0, l2, l0, l1, null) {
            final U7.l $onFailure;
            final U7.l $onSuccess;
            final HttpRequest $this_execute;
            final U7.l $transfer;
            Object L$0;
            int label;

            {
                HttpProvider.this = httpProvider0;
                this.$this_execute = httpRequest0;
                this.$transfer = l0;
                this.$onSuccess = l1;
                this.$onFailure = l2;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                A.checkNotNullParameter(d0, "completion");
                return new com.kakao.tv.player.access.HttpProvider.execute.1(HttpProvider.this, this.$this_execute, this.$transfer, this.$onSuccess, this.$onFailure, d0);
            }

            @Override  // U7.p
            public final Object invoke(Object object0, Object object1) {
                return ((com.kakao.tv.player.access.HttpProvider.execute.1)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        try {
                            Response response0 = this.$this_execute.request();
                            if(response0.isSuccess()) {
                                com.kakao.tv.player.access.HttpProvider.execute.1.1 httpProvider$execute$1$10 = new p(this.$transfer.invoke(response0), null) {
                                    final Object $result;
                                    int label;

                                    {
                                        com.kakao.tv.player.access.HttpProvider.execute.1.this = httpProvider$execute$10;
                                        this.$result = object0;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final d create(Object object0, d d0) {
                                        A.checkNotNullParameter(d0, "completion");
                                        return new com.kakao.tv.player.access.HttpProvider.execute.1.1(com.kakao.tv.player.access.HttpProvider.execute.1.this, this.$result, d0);
                                    }

                                    @Override  // U7.p
                                    public final Object invoke(Object object0, Object object1) {
                                        return ((com.kakao.tv.player.access.HttpProvider.execute.1.1)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        if(this.label != 0) {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                        r.throwOnFailure(object0);
                                        com.kakao.tv.player.access.HttpProvider.execute.1.this.$onSuccess.invoke(this.$result);
                                        return L.INSTANCE;
                                    }

                                    public final Object invokeSuspend$$forInline(Object object0) {
                                        com.kakao.tv.player.access.HttpProvider.execute.1.this.$onSuccess.invoke(this.$result);
                                        return L.INSTANCE;
                                    }
                                };
                                this.label = 1;
                                if(j.withContext(j0.getMain(), httpProvider$execute$1$10, this) == object1) {
                                    return object1;
                                }
                            }
                            else {
                                Throwable throwable0 = HttpProvider.this.catchError(response0);
                                if(throwable0 == null) {
                                    PlayerLog.e(("invoke unhandled error response " + response0));
                                    return L.INSTANCE;
                                }
                                this.L$0 = response0;
                                this.label = 2;
                                if(HttpProvider.this.onError(throwable0, this.$onFailure, this) == object1) {
                                    return object1;
                                }
                            }
                            return L.INSTANCE;
                        }
                        catch(Exception exception0) {
                            goto label_24;
                        }
                    }
                    case 1: {
                        try {
                        label_21:
                            r.throwOnFailure(object0);
                            return L.INSTANCE;
                        }
                        catch(Exception exception0) {
                        label_24:
                            this.L$0 = null;
                            this.label = 3;
                            if(HttpProvider.this.onError(exception0, this.$onFailure, this) == object1) {
                                return object1;
                            }
                        }
                        return L.INSTANCE;
                    }
                    case 2: {
                        Response response1 = (Response)this.L$0;
                        goto label_21;
                    }
                    case 3: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }

            public final Object invokeSuspend$$forInline(Object object0) {
                try {
                    Response response0 = this.$this_execute.request();
                    if(response0.isSuccess()) {
                        j.withContext(j0.getMain(), new com.kakao.tv.player.access.HttpProvider.execute.1.1(this, this.$transfer.invoke(response0), null), this);
                        return L.INSTANCE;
                    }
                    Throwable throwable0 = HttpProvider.this.catchError(response0);
                    if(throwable0 != null) {
                        HttpProvider.this.onError(throwable0, this.$onFailure, this);
                        return L.INSTANCE;
                    }
                    PlayerLog.e(("invoke unhandled error response " + response0));
                    return L.INSTANCE;
                }
                catch(Exception exception0) {
                }
                HttpProvider.this.onError(exception0, this.$onFailure, this);
                return L.INSTANCE;
            }
        }, 3, null);
    }

    public static N0 execute$default(HttpProvider httpProvider0, HttpRequest httpRequest0, a a0, U7.l l0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: execute");
        }
        if((v & 2) != 0) {
            l0 = null;
        }
        return httpProvider0.execute(httpRequest0, a0, l0);
    }

    public static N0 execute$default(HttpProvider httpProvider0, HttpRequest httpRequest0, U7.l l0, U7.l l1, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: execute");
        }
        A.checkNotNullParameter(httpRequest0, "$this$execute");
        A.checkNotNullParameter(l0, "onSuccess");
        A.needClassReification();
        return l.launch$default(httpProvider0, null, null, new com.kakao.tv.player.access.HttpProvider.execute..inlined.execute.2(httpProvider0, httpRequest0, l0, ((v & 2) == 0 ? l1 : null), null), 3, null);
    }

    public static N0 execute$default(HttpProvider httpProvider0, HttpRequest httpRequest0, U7.l l0, U7.l l1, U7.l l2, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: execute");
        }
        A.checkNotNullParameter(httpRequest0, "$this$execute");
        A.checkNotNullParameter(l0, "onSuccess");
        A.checkNotNullParameter(l2, "transfer");
        return l.launch$default(httpProvider0, null, null, new com.kakao.tv.player.access.HttpProvider.execute.1(httpProvider0, httpRequest0, l2, l0, ((v & 2) == 0 ? l1 : null), null), 3, null);
    }

    @Override  // kotlinx.coroutines.V
    public m getCoroutineContext() {
        return j0.getIO().plus(this.job);
    }

    public N getErrorHandler() {
        return this.errorHandler;
    }

    public final Object onError(Throwable throwable0, U7.l l0, d d0) {
        this.getErrorHandler().handleException(this.getCoroutineContext(), throwable0);
        if(l0 != null) {
            Object object0 = j.withContext(j0.getMain(), new p(throwable0, null) {
                final Throwable $e;
                final U7.l $onFailure;
                int label;

                {
                    this.$onFailure = l0;
                    this.$e = throwable0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    A.checkNotNullParameter(d0, "completion");
                    return new com.kakao.tv.player.access.HttpProvider.onError.2(this.$onFailure, this.$e, d0);
                }

                @Override  // U7.p
                public final Object invoke(Object object0, Object object1) {
                    return ((com.kakao.tv.player.access.HttpProvider.onError.2)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    if(this.label != 0) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                    r.throwOnFailure(object0);
                    this.$onFailure.invoke(this.$e);
                    return L.INSTANCE;
                }
            }, d0);
            return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
        }
        return null == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? null : L.INSTANCE;
    }
}

