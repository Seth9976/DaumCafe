package com.kakao.tv.player.utils;

import com.google.gson.d;
import kotlin.Metadata;
import kotlin.l;
import kotlin.n;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001B\u0010\t\u001A\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001A\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/kakao/tv/player/utils/GsonFactory;", "", "<init>", "()V", "Lcom/google/gson/d;", "gsonForApi$delegate", "Lkotlin/l;", "getGsonForApi", "()Lcom/google/gson/d;", "gsonForApi", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class GsonFactory {
    public static final GsonFactory INSTANCE;
    private static final l gsonForApi$delegate;

    static {
        GsonFactory.INSTANCE = new GsonFactory();
        GsonFactory.gsonForApi$delegate = n.lazy(GsonFactory.gsonForApi.2.INSTANCE);
    }

    private GsonFactory() {
        super();
    }

    public final d getGsonForApi() {
        return (d)GsonFactory.gsonForApi$delegate.getValue();
    }
}

