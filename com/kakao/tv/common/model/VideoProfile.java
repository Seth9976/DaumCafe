package com.kakao.tv.common.model;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\u0001\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0015B\u001F\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0003¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fj\u0002\b\rj\u0002\b\u000Ej\u0002\b\u000Fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0016"}, d2 = {"Lcom/kakao/tv/common/model/VideoProfile;", "", "code", "", "standardResolution", "", "label", "(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getLabel", "getStandardResolution", "()I", "LOW", "BASE", "MAIN", "HIGH", "HIGH4", "SUPER", "ULTRA", "AUTO", "Companion", "kakaotv-common-release"}, k = 1, mv = {1, 4, 1})
public final class VideoProfile extends Enum {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\b\u001A\u00020\u00042\u0006\u0010\t\u001A\u00020\nH\u0007R\u001C\u0010\u0003\u001A\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000E\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001A\u0004\b\u0006\u0010\u0007¨\u0006\u000B"}, d2 = {"Lcom/kakao/tv/common/model/VideoProfile$Companion;", "", "()V", "DEFAULT", "Lcom/kakao/tv/common/model/VideoProfile;", "getDEFAULT$annotations", "getDEFAULT", "()Lcom/kakao/tv/common/model/VideoProfile;", "convert", "value", "", "kakaotv-common-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final VideoProfile convert(String s) {
            A.checkNotNullParameter(s, "value");
            VideoProfile[] arr_videoProfile = VideoProfile.values();
            for(int v = 0; v < arr_videoProfile.length; ++v) {
                VideoProfile videoProfile0 = arr_videoProfile[v];
                if(A.areEqual(videoProfile0.getCode(), s)) {
                    return videoProfile0;
                }
            }
            return VideoProfile.MAIN;
        }

        public final VideoProfile getDEFAULT() {
            return VideoProfile.DEFAULT;
        }

        public static void getDEFAULT$annotations() {
        }
    }

    private static final VideoProfile[] $VALUES;
    public static final enum VideoProfile AUTO;
    public static final enum VideoProfile BASE;
    public static final Companion Companion;
    private static final VideoProfile DEFAULT;
    public static final enum VideoProfile HIGH;
    public static final enum VideoProfile HIGH4;
    public static final enum VideoProfile LOW;
    public static final enum VideoProfile MAIN;
    public static final enum VideoProfile SUPER;
    public static final enum VideoProfile ULTRA;
    private final String code;
    private final String label;
    private final int standardResolution;

    static {
        VideoProfile.LOW = new VideoProfile("LOW", 0, "LOW", 0x18F60, "240P");
        VideoProfile.BASE = new VideoProfile("BASE", 1, "BASE", 230400, "360P");
        VideoProfile.MAIN = new VideoProfile("MAIN", 2, "MAIN", 0x54600, "480P");
        VideoProfile.HIGH = new VideoProfile("HIGH", 3, "HIGH", 0xE1000, "720P HD");
        VideoProfile.HIGH4 = new VideoProfile("HIGH4", 4, "HIGH4", 0x1FA400, "1080P HD");
        VideoProfile.SUPER = new VideoProfile("SUPER", 5, "SUPER", 0x384000, "1440P HD");
        VideoProfile.ULTRA = new VideoProfile("ULTRA", 6, "ULTRA", 0x7E9000, "2160P 4K");
        VideoProfile.AUTO = new VideoProfile("AUTO", 7, "AUTO", 0, "Auto");
        VideoProfile.$VALUES = new VideoProfile[]{VideoProfile.LOW, VideoProfile.BASE, VideoProfile.MAIN, VideoProfile.HIGH, VideoProfile.HIGH4, VideoProfile.SUPER, VideoProfile.ULTRA, VideoProfile.AUTO};
        VideoProfile.Companion = new Companion(null);
        VideoProfile.DEFAULT = VideoProfile.MAIN;
    }

    private VideoProfile(String s, int v, String s1, int v1, String s2) {
        super(s, v);
        this.code = s1;
        this.standardResolution = v1;
        this.label = s2;
    }

    public static final VideoProfile convert(String s) {
        return VideoProfile.Companion.convert(s);
    }

    public final String getCode() {
        return this.code;
    }

    public static final VideoProfile getDEFAULT() {
        return VideoProfile.DEFAULT;
    }

    public final String getLabel() {
        return this.label;
    }

    public final int getStandardResolution() {
        return this.standardResolution;
    }

    public static VideoProfile valueOf(String s) {
        return (VideoProfile)Enum.valueOf(VideoProfile.class, s);
    }

    public static VideoProfile[] values() {
        return (VideoProfile[])VideoProfile.$VALUES.clone();
    }
}

