package com.kakao.tv.player.view.models;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/kakao/tv/player/view/models/AlertType;", "", "(Ljava/lang/String;I)V", "PASSWORD_LIVE", "TVING_TV", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class AlertType extends Enum {
    private static final AlertType[] $VALUES;
    public static final enum AlertType PASSWORD_LIVE;
    public static final enum AlertType TVING_TV;

    static {
        AlertType.PASSWORD_LIVE = new AlertType("PASSWORD_LIVE", 0);
        AlertType.TVING_TV = new AlertType("TVING_TV", 1);
        AlertType.$VALUES = new AlertType[]{AlertType.PASSWORD_LIVE, AlertType.TVING_TV};
    }

    private AlertType(String s, int v) {
        super(s, v);
    }

    public static AlertType valueOf(String s) {
        return (AlertType)Enum.valueOf(AlertType.class, s);
    }

    public static AlertType[] values() {
        return (AlertType[])AlertType.$VALUES.clone();
    }
}

