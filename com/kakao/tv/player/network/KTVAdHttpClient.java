package com.kakao.tv.player.network;

import U7.p;
import com.kakao.tv.ad.exception.KTVAdXmlException;
import com.kakao.tv.ad.http.AdResponse;
import com.kakao.tv.ad.http.HttpClient.Callback;
import com.kakao.tv.ad.http.HttpClient;
import com.kakao.tv.ad.http.HttpParameter;
import com.kakao.tv.player.access.HttpProvider;
import com.kakao.tv.player.network.request.base.Response;
import com.kakao.tv.player.network.request.http.HttpRequest.Builder;
import com.kakao.tv.player.network.request.http.HttpRequest;
import com.kakao.tv.player.utils.PlayerLog;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.j;
import kotlinx.coroutines.l;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001A\u00020\u00072\u0006\u0010\u0006\u001A\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000B\u001A\u0004\u0018\u00010\n2\u0006\u0010\u0006\u001A\u00020\u0005H\u0016¢\u0006\u0004\b\u000B\u0010\fJ\'\u0010\u0014\u001A\u00020\u00132\u0006\u0010\u000E\u001A\u00020\r2\u0006\u0010\u0010\u001A\u00020\u000F2\u0006\u0010\u0012\u001A\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0017\u001A\u00020\u00132\u0006\u0010\u000E\u001A\u00020\r2\u0006\u0010\u0010\u001A\u00020\u000F2\u0006\u0010\u0016\u001A\u00020\r2\u0006\u0010\u0012\u001A\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/kakao/tv/player/network/KTVAdHttpClient;", "Lcom/kakao/tv/player/access/HttpProvider;", "Lcom/kakao/tv/ad/http/HttpClient;", "<init>", "()V", "Lcom/kakao/tv/player/network/request/base/Response;", "response", "Lcom/kakao/tv/ad/http/AdResponse;", "transferResponse", "(Lcom/kakao/tv/player/network/request/base/Response;)Lcom/kakao/tv/ad/http/AdResponse;", "", "catchError", "(Lcom/kakao/tv/player/network/request/base/Response;)Ljava/lang/Throwable;", "", "url", "Lcom/kakao/tv/ad/http/HttpParameter;", "param", "Lcom/kakao/tv/ad/http/HttpClient$Callback;", "callback", "Lkotlin/L;", "get", "(Ljava/lang/String;Lcom/kakao/tv/ad/http/HttpParameter;Lcom/kakao/tv/ad/http/HttpClient$Callback;)V", "body", "post", "(Ljava/lang/String;Lcom/kakao/tv/ad/http/HttpParameter;Ljava/lang/String;Lcom/kakao/tv/ad/http/HttpClient$Callback;)V", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class KTVAdHttpClient extends HttpProvider implements HttpClient {
    public KTVAdHttpClient() {
        super();
    }

    @Override  // com.kakao.tv.player.access.HttpProvider
    public Throwable catchError(Response response0) {
        A.checkNotNullParameter(response0, "response");
        return response0.getRequest().isXml() ? new KTVAdXmlException(response0.getStatusCode(), response0.getBodyString()) : super.catchError(response0);
    }

    @Override  // com.kakao.tv.ad.http.HttpClient
    public void get(String s, HttpParameter httpParameter0, Callback httpClient$Callback0) {
        A.checkNotNullParameter(s, "url");
        A.checkNotNullParameter(httpParameter0, "param");
        A.checkNotNullParameter(httpClient$Callback0, "callback");
        l.launch$default(this, null, null, new p(new Builder(s).connectTimeout(httpParameter0.getConnectTimeout()).readTimeout(httpParameter0.getReadTimeout()).headers(httpParameter0.getHeaders()).build(), new U7.l() {
            {
                super(1, httpClient$Callback0, Callback.class, "onError", "onError(Ljava/lang/Throwable;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
                A.checkNotNullParameter(throwable0, "p1");
                ((Callback)this.receiver).onError(throwable0);
            }
        }, null, this, httpClient$Callback0) {
            final U7.l $onFailure;
            final HttpRequest $this_execute;
            Object L$0;
            int label;
            final KTVAdHttpClient receiver$0$inlined;
            final Callback receiver$0$inlined$1;

            {
                HttpProvider.this = httpProvider0;
                this.$this_execute = httpRequest0;
                this.$onFailure = l0;
                this.receiver$0$inlined = kTVAdHttpClient0;
                this.receiver$0$inlined$1 = httpClient$Callback0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                A.checkNotNullParameter(d0, "completion");
                return new com.kakao.tv.player.network.KTVAdHttpClient.get..inlined.execute.1(HttpProvider.this, this.$this_execute, this.$onFailure, d0, this.receiver$0$inlined, this.receiver$0$inlined$1);
            }

            @Override  // U7.p
            public final Object invoke(Object object0, Object object1) {
                return ((com.kakao.tv.player.network.KTVAdHttpClient.get..inlined.execute.1)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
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
                                com.kakao.tv.player.network.KTVAdHttpClient.get..inlined.execute.1.1 kTVAdHttpClient$get$$inlined$execute$1$10 = new p(this.receiver$0$inlined.transferResponse(response0), null) {
                                    final Object $result;
                                    int label;

                                    {
                                        com.kakao.tv.player.network.KTVAdHttpClient.get..inlined.execute.1.this = kTVAdHttpClient$get$$inlined$execute$10;
                                        this.$result = object0;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final d create(Object object0, d d0) {
                                        A.checkNotNullParameter(d0, "completion");
                                        return new com.kakao.tv.player.network.KTVAdHttpClient.get..inlined.execute.1.1(com.kakao.tv.player.network.KTVAdHttpClient.get..inlined.execute.1.this, this.$result, d0);
                                    }

                                    @Override  // U7.p
                                    public final Object invoke(Object object0, Object object1) {
                                        return ((com.kakao.tv.player.network.KTVAdHttpClient.get..inlined.execute.1.1)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        if(this.label != 0) {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                        r.throwOnFailure(object0);
                                        com.kakao.tv.player.network.KTVAdHttpClient.get..inlined.execute.1.this.receiver$0$inlined$1.onResponse(((AdResponse)this.$result));
                                        return L.INSTANCE;
                                    }
                                };
                                this.label = 1;
                                if(j.withContext(j0.getMain(), kTVAdHttpClient$get$$inlined$execute$1$10, this) == object1) {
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
                        label_22:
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
                            goto label_22;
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
        }, 3, null);
    }

    @Override  // com.kakao.tv.ad.http.HttpClient
    public void post(String s, HttpParameter httpParameter0, String s1, Callback httpClient$Callback0) {
        A.checkNotNullParameter(s, "url");
        A.checkNotNullParameter(httpParameter0, "param");
        A.checkNotNullParameter(s1, "body");
        A.checkNotNullParameter(httpClient$Callback0, "callback");
        l.launch$default(this, null, null, new p(new Builder(s).connectTimeout(httpParameter0.getConnectTimeout()).readTimeout(httpParameter0.getReadTimeout()).headers(httpParameter0.getHeaders()).bodyString(s1).method("POST").build(), new U7.l() {
            {
                super(1, httpClient$Callback0, Callback.class, "onError", "onError(Ljava/lang/Throwable;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
                A.checkNotNullParameter(throwable0, "p1");
                ((Callback)this.receiver).onError(throwable0);
            }
        }, null, this, httpClient$Callback0) {
            final U7.l $onFailure;
            final HttpRequest $this_execute;
            Object L$0;
            int label;
            final KTVAdHttpClient receiver$0$inlined;
            final Callback receiver$0$inlined$1;

            {
                HttpProvider.this = httpProvider0;
                this.$this_execute = httpRequest0;
                this.$onFailure = l0;
                this.receiver$0$inlined = kTVAdHttpClient0;
                this.receiver$0$inlined$1 = httpClient$Callback0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                A.checkNotNullParameter(d0, "completion");
                return new com.kakao.tv.player.network.KTVAdHttpClient.post..inlined.execute.1(HttpProvider.this, this.$this_execute, this.$onFailure, d0, this.receiver$0$inlined, this.receiver$0$inlined$1);
            }

            @Override  // U7.p
            public final Object invoke(Object object0, Object object1) {
                return ((com.kakao.tv.player.network.KTVAdHttpClient.post..inlined.execute.1)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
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
                                com.kakao.tv.player.network.KTVAdHttpClient.post..inlined.execute.1.1 kTVAdHttpClient$post$$inlined$execute$1$10 = new p(this.receiver$0$inlined.transferResponse(response0), null) {
                                    final Object $result;
                                    int label;

                                    {
                                        com.kakao.tv.player.network.KTVAdHttpClient.post..inlined.execute.1.this = kTVAdHttpClient$post$$inlined$execute$10;
                                        this.$result = object0;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final d create(Object object0, d d0) {
                                        A.checkNotNullParameter(d0, "completion");
                                        return new com.kakao.tv.player.network.KTVAdHttpClient.post..inlined.execute.1.1(com.kakao.tv.player.network.KTVAdHttpClient.post..inlined.execute.1.this, this.$result, d0);
                                    }

                                    @Override  // U7.p
                                    public final Object invoke(Object object0, Object object1) {
                                        return ((com.kakao.tv.player.network.KTVAdHttpClient.post..inlined.execute.1.1)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        if(this.label != 0) {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                        r.throwOnFailure(object0);
                                        com.kakao.tv.player.network.KTVAdHttpClient.post..inlined.execute.1.this.receiver$0$inlined$1.onResponse(((AdResponse)this.$result));
                                        return L.INSTANCE;
                                    }
                                };
                                this.label = 1;
                                if(j.withContext(j0.getMain(), kTVAdHttpClient$post$$inlined$execute$1$10, this) == object1) {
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
                        label_22:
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
                            goto label_22;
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
        }, 3, null);
    }

    private final AdResponse transferResponse(Response response0) {
        return new AdResponse(response0.getRequestHeader(), response0.getStatusCode(), response0.getBodyString());
    }
}

