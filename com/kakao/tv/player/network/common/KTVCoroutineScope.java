package com.kakao.tv.player.network.common;

import kotlin.Metadata;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;
import kotlinx.coroutines.N;
import kotlinx.coroutines.Q0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.j0;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0007\u001A\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\tR\u0014\u0010\r\u001A\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\u000B\u0010\f¨\u0006\u000E"}, d2 = {"Lcom/kakao/tv/player/network/common/KTVCoroutineScope;", "Lkotlinx/coroutines/V;", "Lkotlinx/coroutines/L;", "dispatcher", "<init>", "(Lkotlinx/coroutines/L;)V", "Lkotlinx/coroutines/D;", "job", "Lkotlinx/coroutines/D;", "Lkotlinx/coroutines/L;", "Lkotlin/coroutines/m;", "getCoroutineContext", "()Lkotlin/coroutines/m;", "coroutineContext", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class KTVCoroutineScope implements V {
    private final L dispatcher;
    private final D job;

    public KTVCoroutineScope() {
        this(null, 1, null);
    }

    public KTVCoroutineScope(L l0) {
        A.checkNotNullParameter(l0, "dispatcher");
        super();
        this.dispatcher = l0;
        this.job = Q0.Job$default(null, 1, null);
    }

    public KTVCoroutineScope(L l0, int v, s s0) {
        if((v & 1) != 0) {
            l0 = j0.getMain();
        }
        this(l0);
    }

    @Override  // kotlinx.coroutines.V
    public m getCoroutineContext() {
        return this.dispatcher.plus(this.job).plus(new N() {
            {
                super(l0);
            }

            @Override  // kotlinx.coroutines.N
            public void handleException(m m0, Throwable throwable0) {
            }
        });
    }
}

