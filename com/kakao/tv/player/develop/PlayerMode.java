package com.kakao.tv.player.develop;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000F\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/kakao/tv/player/develop/PlayerMode;", "", "code", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getCode", "()Ljava/lang/String;", "NORMAL", "DEVELOP", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class PlayerMode extends Enum {
    private static final PlayerMode[] $VALUES;
    public static final enum PlayerMode DEVELOP;
    public static final enum PlayerMode NORMAL;
    private final String code;

    static {
        PlayerMode.NORMAL = new PlayerMode("NORMAL", 0, "NORMAL");
        PlayerMode.DEVELOP = new PlayerMode("DEVELOP", 1, "DEVELOP");
        PlayerMode.$VALUES = new PlayerMode[]{PlayerMode.NORMAL, PlayerMode.DEVELOP};
    }

    private PlayerMode(String s, int v, String s1) {
        super(s, v);
        this.code = s1;
    }

    public final String getCode() {
        return this.code;
    }

    public static PlayerMode valueOf(String s) {
        return (PlayerMode)Enum.valueOf(PlayerMode.class, s);
    }

    public static PlayerMode[] values() {
        return (PlayerMode[])PlayerMode.$VALUES.clone();
    }
}

