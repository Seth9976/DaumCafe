package com.kakao.tv.ad.model;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u001A\b\u0086\u0001\u0018\u0000 \u001C2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001CB\u000F\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000Bj\u0002\b\fj\u0002\b\rj\u0002\b\u000Ej\u0002\b\u000Fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001Aj\u0002\b\u001B¨\u0006\u001D"}, d2 = {"Lcom/kakao/tv/ad/model/TrackingEventType;", "", "code", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getCode", "()Ljava/lang/String;", "CREATIVE_VIEW", "START", "FIRST_QUARTILE", "MIDPOINT", "THIRD_QUARTILE", "COMPLETE", "MUTE", "UN_MUTE", "PAUSE", "REWIND", "RESUME", "FULLSCREEN", "EXIT_FULLSCREEN", "EXPAND", "COLLAPSE", "ACCEPT_INVITATION_LINEAR", "CLOSE_LINEAR", "SKIP", "PROGRESS", "THIRTY_SECONDS", "TRACKING_EVENTS_TYPE_UNKNOWN", "Companion", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
public final class TrackingEventType extends Enum {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001A\u00020\u00042\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/kakao/tv/ad/model/TrackingEventType$Companion;", "", "()V", "convert", "Lcom/kakao/tv/ad/model/TrackingEventType;", "value", "", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final TrackingEventType convert(String s) {
            TrackingEventType[] arr_trackingEventType = TrackingEventType.values();
            for(int v = 0; v < arr_trackingEventType.length; ++v) {
                TrackingEventType trackingEventType0 = arr_trackingEventType[v];
                if(A.areEqual(trackingEventType0.getCode(), s)) {
                    return trackingEventType0;
                }
            }
            return TrackingEventType.TRACKING_EVENTS_TYPE_UNKNOWN;
        }
    }

    private static final TrackingEventType[] $VALUES;
    public static final enum TrackingEventType ACCEPT_INVITATION_LINEAR;
    public static final enum TrackingEventType CLOSE_LINEAR;
    public static final enum TrackingEventType COLLAPSE;
    public static final enum TrackingEventType COMPLETE;
    public static final enum TrackingEventType CREATIVE_VIEW;
    public static final Companion Companion;
    public static final enum TrackingEventType EXIT_FULLSCREEN;
    public static final enum TrackingEventType EXPAND;
    public static final enum TrackingEventType FIRST_QUARTILE;
    public static final enum TrackingEventType FULLSCREEN;
    public static final enum TrackingEventType MIDPOINT;
    public static final enum TrackingEventType MUTE;
    public static final enum TrackingEventType PAUSE;
    public static final enum TrackingEventType PROGRESS;
    public static final enum TrackingEventType RESUME;
    public static final enum TrackingEventType REWIND;
    public static final enum TrackingEventType SKIP;
    public static final enum TrackingEventType START;
    public static final enum TrackingEventType THIRD_QUARTILE;
    public static final enum TrackingEventType THIRTY_SECONDS;
    public static final enum TrackingEventType TRACKING_EVENTS_TYPE_UNKNOWN;
    public static final enum TrackingEventType UN_MUTE;
    private final String code;

    static {
        TrackingEventType.CREATIVE_VIEW = new TrackingEventType("CREATIVE_VIEW", 0, "creativeView");
        TrackingEventType.START = new TrackingEventType("START", 1, "start");
        TrackingEventType.FIRST_QUARTILE = new TrackingEventType("FIRST_QUARTILE", 2, "firstQuartile");
        TrackingEventType.MIDPOINT = new TrackingEventType("MIDPOINT", 3, "midpoint");
        TrackingEventType.THIRD_QUARTILE = new TrackingEventType("THIRD_QUARTILE", 4, "thirdQuartile");
        TrackingEventType.COMPLETE = new TrackingEventType("COMPLETE", 5, "complete");
        TrackingEventType.MUTE = new TrackingEventType("MUTE", 6, "mute");
        TrackingEventType.UN_MUTE = new TrackingEventType("UN_MUTE", 7, "unmute");
        TrackingEventType.PAUSE = new TrackingEventType("PAUSE", 8, "pause");
        TrackingEventType.REWIND = new TrackingEventType("REWIND", 9, "rewind");
        TrackingEventType.RESUME = new TrackingEventType("RESUME", 10, "resume");
        TrackingEventType.FULLSCREEN = new TrackingEventType("FULLSCREEN", 11, "fullscreen");
        TrackingEventType.EXIT_FULLSCREEN = new TrackingEventType("EXIT_FULLSCREEN", 12, "exitFullscreen");
        TrackingEventType.EXPAND = new TrackingEventType("EXPAND", 13, "expand");
        TrackingEventType.COLLAPSE = new TrackingEventType("COLLAPSE", 14, "collapse");
        TrackingEventType.ACCEPT_INVITATION_LINEAR = new TrackingEventType("ACCEPT_INVITATION_LINEAR", 15, "acceptInvitationLinear");
        TrackingEventType.CLOSE_LINEAR = new TrackingEventType("CLOSE_LINEAR", 16, "closeLinear");
        TrackingEventType.SKIP = new TrackingEventType("SKIP", 17, "skip");
        TrackingEventType.PROGRESS = new TrackingEventType("PROGRESS", 18, "progress");
        TrackingEventType.THIRTY_SECONDS = new TrackingEventType("THIRTY_SECONDS", 19, "thirtySeconds");
        TrackingEventType.TRACKING_EVENTS_TYPE_UNKNOWN = new TrackingEventType("TRACKING_EVENTS_TYPE_UNKNOWN", 20, "TRACKING_EVENTS_TYPE_UNKNOWN");
        TrackingEventType.$VALUES = new TrackingEventType[]{TrackingEventType.CREATIVE_VIEW, TrackingEventType.START, TrackingEventType.FIRST_QUARTILE, TrackingEventType.MIDPOINT, TrackingEventType.THIRD_QUARTILE, TrackingEventType.COMPLETE, TrackingEventType.MUTE, TrackingEventType.UN_MUTE, TrackingEventType.PAUSE, TrackingEventType.REWIND, TrackingEventType.RESUME, TrackingEventType.FULLSCREEN, TrackingEventType.EXIT_FULLSCREEN, TrackingEventType.EXPAND, TrackingEventType.COLLAPSE, TrackingEventType.ACCEPT_INVITATION_LINEAR, TrackingEventType.CLOSE_LINEAR, TrackingEventType.SKIP, TrackingEventType.PROGRESS, TrackingEventType.THIRTY_SECONDS, TrackingEventType.TRACKING_EVENTS_TYPE_UNKNOWN};
        TrackingEventType.Companion = new Companion(null);
    }

    private TrackingEventType(String s, int v, String s1) {
        super(s, v);
        this.code = s1;
    }

    public static final TrackingEventType convert(String s) {
        return TrackingEventType.Companion.convert(s);
    }

    public final String getCode() {
        return this.code;
    }

    public static TrackingEventType valueOf(String s) {
        return (TrackingEventType)Enum.valueOf(TrackingEventType.class, s);
    }

    public static TrackingEventType[] values() {
        return (TrackingEventType[])TrackingEventType.$VALUES.clone();
    }
}

