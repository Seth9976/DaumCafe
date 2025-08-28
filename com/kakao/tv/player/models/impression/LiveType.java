package com.kakao.tv.player.models.impression;

import android.text.TextUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000E\n\u0002\b\b\b\u0086\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u000F\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000B"}, d2 = {"Lcom/kakao/tv/player/models/impression/LiveType;", "", "code", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getCode", "()Ljava/lang/String;", "STREAMING", "LINEAR", "LIVE_TYPE_UNKNOWN", "Companion", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class LiveType extends Enum {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001A\u00020\u00042\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/tv/player/models/impression/LiveType$Companion;", "", "()V", "convert", "Lcom/kakao/tv/player/models/impression/LiveType;", "value", "", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final LiveType convert(String s) {
            if(TextUtils.isEmpty(s)) {
                return LiveType.LIVE_TYPE_UNKNOWN;
            }
            LiveType[] arr_liveType = LiveType.values();
            for(int v = 0; v < arr_liveType.length; ++v) {
                LiveType liveType0 = arr_liveType[v];
                if(A.areEqual(liveType0.getCode(), s)) {
                    return liveType0;
                }
            }
            return LiveType.LIVE_TYPE_UNKNOWN;
        }
    }

    private static final LiveType[] $VALUES;
    public static final Companion Companion;
    public static final enum LiveType LINEAR;
    public static final enum LiveType LIVE_TYPE_UNKNOWN;
    public static final enum LiveType STREAMING;
    private final String code;

    static {
        LiveType.STREAMING = new LiveType("STREAMING", 0, "STREAMING");
        LiveType.LINEAR = new LiveType("LINEAR", 1, "LINEAR");
        LiveType.LIVE_TYPE_UNKNOWN = new LiveType("LIVE_TYPE_UNKNOWN", 2, "LIVE_TYPE_UNKNOWN");
        LiveType.$VALUES = new LiveType[]{LiveType.STREAMING, LiveType.LINEAR, LiveType.LIVE_TYPE_UNKNOWN};
        LiveType.Companion = new Companion(null);
    }

    private LiveType(String s, int v, String s1) {
        super(s, v);
        this.code = s1;
    }

    public final String getCode() {
        return this.code;
    }

    public static LiveType valueOf(String s) {
        return (LiveType)Enum.valueOf(LiveType.class, s);
    }

    public static LiveType[] values() {
        return (LiveType[])LiveType.$VALUES.clone();
    }
}

