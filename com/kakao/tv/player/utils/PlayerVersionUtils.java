package com.kakao.tv.player.utils;

import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001A\u00020\u0004H\u0007J\b\u0010\u0005\u001A\u00020\u0004H\u0007J\b\u0010\u0006\u001A\u00020\u0004H\u0007J\b\u0010\u0007\u001A\u00020\u0004H\u0007¨\u0006\b"}, d2 = {"Lcom/kakao/tv/player/utils/PlayerVersionUtils;", "", "()V", "hasMarshmallow", "", "hasNougat", "hasOreo", "hasPie", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class PlayerVersionUtils {
    public static final PlayerVersionUtils INSTANCE;

    static {
        PlayerVersionUtils.INSTANCE = new PlayerVersionUtils();
    }

    private PlayerVersionUtils() {
        super();
    }

    public static final boolean hasMarshmallow() {
        return true;
    }

    public static final boolean hasNougat() {
        return true;
    }

    public static final boolean hasOreo() {
        return true;
    }

    public static final boolean hasPie() {
        return true;
    }
}

