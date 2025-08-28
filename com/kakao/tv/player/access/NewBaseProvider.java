package com.kakao.tv.player.access;

import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0012\u0010\u0003\u001A\u00020\u0004X¤\u0004¢\u0006\u0006\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/tv/player/access/NewBaseProvider;", "Lcom/kakao/tv/player/access/HttpProvider;", "()V", "hostName", "", "getHostName", "()Ljava/lang/String;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public abstract class NewBaseProvider extends HttpProvider {
    public NewBaseProvider() {
        super();
    }

    public abstract String getHostName();
}

