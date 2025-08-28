package com.kakao.tv.player.access.provider;

import O7.d;
import U7.l;
import U7.p;
import com.kakao.tv.player.access.HttpProvider;
import com.kakao.tv.player.network.request.base.Response;
import com.kakao.tv.player.network.request.http.HttpRequest;
import com.kakao.tv.player.utils.GsonFactory;
import com.kakao.tv.player.utils.PlayerLog;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.j;

@d(c = "com.kakao.tv.player.access.provider.NewKlimtProvider$execute$$inlined$execute$1", f = "HttpProvider.kt", i = {}, l = {49, 52, 56}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001A\u00020\u0002\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u00020\u0001H\u008A@¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"T", "Lkotlinx/coroutines/V;", "Lkotlin/L;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "com/kakao/tv/player/access/HttpProvider$execute$1", "<anonymous>"}, k = 3, mv = {1, 4, 1})
public final class NewKlimtProvider.execute..inlined.execute.1 extends SuspendLambda implements p {
    final l $onFailure;
    final l $onSuccess;
    final HttpRequest $this_execute;
    Object L$0;
    int label;

    public NewKlimtProvider.execute..inlined.execute.1(HttpProvider httpProvider0, HttpRequest httpRequest0, l l0, l l1, kotlin.coroutines.d d0) {
        HttpProvider.this = httpProvider0;
        this.$this_execute = httpRequest0;
        this.$onSuccess = l0;
        this.$onFailure = l1;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        A.checkNotNullParameter(d0, "completion");
        return new NewKlimtProvider.execute..inlined.execute.1(HttpProvider.this, this.$this_execute, this.$onSuccess, this.$onFailure, d0);
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        return ((NewKlimtProvider.execute..inlined.execute.1)this.create(object0, ((kotlin.coroutines.d)object1))).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    Response response0 = this.$this_execute.request();
                    if(response0.isSuccess()) {
                        com.google.gson.d d0 = GsonFactory.INSTANCE.getGsonForApi();
                        A.reifiedOperationMarker(4, "T");
                        com.kakao.tv.player.access.provider.NewKlimtProvider.execute..inlined.execute.1.1 newKlimtProvider$execute$$inlined$execute$1$10 = new p(d0.fromJson(response0.getBodyString(), Object.class), null) {
                            final Object $result;
                            int label;

                            {
                                NewKlimtProvider.execute..inlined.execute.1.this = newKlimtProvider$execute$$inlined$execute$10;
                                this.$result = object0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                A.checkNotNullParameter(d0, "completion");
                                return new com.kakao.tv.player.access.provider.NewKlimtProvider.execute..inlined.execute.1.1(NewKlimtProvider.execute..inlined.execute.1.this, this.$result, d0);
                            }

                            @Override  // U7.p
                            public final Object invoke(Object object0, Object object1) {
                                return ((com.kakao.tv.player.access.provider.NewKlimtProvider.execute..inlined.execute.1.1)this.create(object0, ((kotlin.coroutines.d)object1))).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                if(this.label != 0) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                                r.throwOnFailure(object0);
                                NewKlimtProvider.execute..inlined.execute.1.this.$onSuccess.invoke(this.$result);
                                return L.INSTANCE;
                            }

                            public final Object invokeSuspend$$forInline(Object object0) {
                                NewKlimtProvider.execute..inlined.execute.1.this.$onSuccess.invoke(this.$result);
                                return L.INSTANCE;
                            }
                        };
                        this.label = 1;
                        if(j.withContext(j0.getMain(), newKlimtProvider$execute$$inlined$execute$1$10, this) == object1) {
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
                j.withContext(j0.getMain(), new com.kakao.tv.player.access.provider.NewKlimtProvider.execute..inlined.execute.1.1(this, d0.fromJson(response0.getBodyString(), Object.class), null), this);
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

