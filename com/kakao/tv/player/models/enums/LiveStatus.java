package com.kakao.tv.player.models.enums;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000E\n\u0002\b\t\b\u0086\u0001\u0018\u0000 \u000B2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000BB\u000F\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/kakao/tv/player/models/enums/LiveStatus;", "", "code", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getCode", "()Ljava/lang/String;", "ONAIR", "FINISHED", "VIOLATION", "LIVE_STATUS_UNKNOWN", "Companion", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class LiveStatus extends Enum {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001A\u00020\u00042\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/tv/player/models/enums/LiveStatus$Companion;", "", "()V", "convert", "Lcom/kakao/tv/player/models/enums/LiveStatus;", "value", "", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final LiveStatus convert(String s) {
            if(s != null && s.length() != 0) {
                LiveStatus[] arr_liveStatus = LiveStatus.values();
                for(int v = 0; v < arr_liveStatus.length; ++v) {
                    LiveStatus liveStatus0 = arr_liveStatus[v];
                    if(A.areEqual(liveStatus0.getCode(), s)) {
                        return liveStatus0;
                    }
                }
            }
            return LiveStatus.LIVE_STATUS_UNKNOWN;
        }
    }

    private static final LiveStatus[] $VALUES;
    public static final Companion Companion;
    public static final enum LiveStatus FINISHED;
    public static final enum LiveStatus LIVE_STATUS_UNKNOWN;
    public static final enum LiveStatus ONAIR;
    public static final enum LiveStatus VIOLATION;
    private final String code;

    static {
        LiveStatus.ONAIR = new LiveStatus("ONAIR", 0, "ONAIR");
        LiveStatus.FINISHED = new LiveStatus("FINISHED", 1, "FINISHED");
        LiveStatus.VIOLATION = new LiveStatus("VIOLATION", 2, "VIOLATION");
        LiveStatus.LIVE_STATUS_UNKNOWN = new LiveStatus("LIVE_STATUS_UNKNOWN", 3, "LIVE_STATUS_UNKNOWN");
        LiveStatus.$VALUES = new LiveStatus[]{LiveStatus.ONAIR, LiveStatus.FINISHED, LiveStatus.VIOLATION, LiveStatus.LIVE_STATUS_UNKNOWN};
        LiveStatus.Companion = new Companion(null);
    }

    private LiveStatus(String s, int v, String s1) {
        super(s, v);
        this.code = s1;
    }

    public final String getCode() {
        return this.code;
    }

    public static LiveStatus valueOf(String s) {
        return (LiveStatus)Enum.valueOf(LiveStatus.class, s);
    }

    public static LiveStatus[] values() {
        return (LiveStatus[])LiveStatus.$VALUES.clone();
    }
}

