package com.kakao.tv.player.common.delegate;

import U7.p;
import com.kakao.tv.player.network.request.http.HttpRequest;
import com.kakao.tv.player.network.url.UrlBuilder;
import com.kakao.tv.player.utils.PlayerLog;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.D0;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.l;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0005\u001A\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001A\u00020\u000B2\b\u0010\n\u001A\u0004\u0018\u00010\t¢\u0006\u0004\b\u0007\u0010\fJ\u0015\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u000E\u001A\u00020\r¢\u0006\u0004\b\u0007\u0010\u000F¨\u0006\u0010"}, d2 = {"Lcom/kakao/tv/player/common/delegate/Tracker;", "", "<init>", "()V", "Lcom/kakao/tv/player/network/request/http/HttpRequest;", "httpRequest", "Lkotlinx/coroutines/N0;", "send", "(Lcom/kakao/tv/player/network/request/http/HttpRequest;)Lkotlinx/coroutines/N0;", "", "url", "Lkotlin/L;", "(Ljava/lang/String;)V", "Lcom/kakao/tv/player/common/delegate/TrackingEvent;", "event", "(Lcom/kakao/tv/player/common/delegate/TrackingEvent;)Lkotlinx/coroutines/N0;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class Tracker {
    public static final Tracker INSTANCE;

    static {
        Tracker.INSTANCE = new Tracker();
    }

    private Tracker() {
        super();
    }

    private final N0 send(HttpRequest httpRequest0) {
        com.kakao.tv.player.common.delegate.Tracker.send.1 tracker$send$10 = new p(null) {
            final HttpRequest $httpRequest;
            int label;

            {
                this.$httpRequest = httpRequest0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                A.checkNotNullParameter(d0, "completion");
                return new com.kakao.tv.player.common.delegate.Tracker.send.1(this.$httpRequest, d0);
            }

            @Override  // U7.p
            public final Object invoke(Object object0, Object object1) {
                return ((com.kakao.tv.player.common.delegate.Tracker.send.1)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                try {
                    this.$httpRequest.request();
                }
                catch(Exception exception0) {
                    PlayerLog.e(exception0);
                }
                return L.INSTANCE;
            }
        };
        return l.launch$default(D0.INSTANCE, j0.getIO(), null, tracker$send$10, 2, null);
    }

    public final N0 send(TrackingEvent trackingEvent0) {
        A.checkNotNullParameter(trackingEvent0, "event");
        return this.send(trackingEvent0.toRequest());
    }

    public final void send(String s) {
        if(s != null) {
            String s1 = UrlBuilder.Companion.builder().host(s).build().toUriString();
            this.send(HttpRequest.Companion.builder(s1).method("GET").build());
        }
    }
}

