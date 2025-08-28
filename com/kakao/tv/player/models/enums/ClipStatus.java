package com.kakao.tv.player.models.enums;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000E\n\u0002\b\f\b\u0086\u0001\u0018\u0000 \u000E2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000EB\u000F\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000Bj\u0002\b\fj\u0002\b\r¨\u0006\u000F"}, d2 = {"Lcom/kakao/tv/player/models/enums/ClipStatus;", "", "code", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getCode", "()Ljava/lang/String;", "ENCODING", "FAILED_ENCODING", "AVAILABLE", "VIOLATION", "DELETED", "DELETED_TEMPORARY", "CLIP_STATUS_UNKNOWN", "Companion", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class ClipStatus extends Enum {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001A\u00020\u00042\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/tv/player/models/enums/ClipStatus$Companion;", "", "()V", "convert", "Lcom/kakao/tv/player/models/enums/ClipStatus;", "value", "", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final ClipStatus convert(String s) {
            if(s != null && s.length() != 0) {
                ClipStatus[] arr_clipStatus = ClipStatus.values();
                for(int v = 0; v < arr_clipStatus.length; ++v) {
                    ClipStatus clipStatus0 = arr_clipStatus[v];
                    if(A.areEqual(clipStatus0.getCode(), s)) {
                        return clipStatus0;
                    }
                }
            }
            return ClipStatus.CLIP_STATUS_UNKNOWN;
        }
    }

    private static final ClipStatus[] $VALUES;
    public static final enum ClipStatus AVAILABLE;
    public static final enum ClipStatus CLIP_STATUS_UNKNOWN;
    public static final Companion Companion;
    public static final enum ClipStatus DELETED;
    public static final enum ClipStatus DELETED_TEMPORARY;
    public static final enum ClipStatus ENCODING;
    public static final enum ClipStatus FAILED_ENCODING;
    public static final enum ClipStatus VIOLATION;
    private final String code;

    static {
        ClipStatus.ENCODING = new ClipStatus("ENCODING", 0, "ENCODING");
        ClipStatus.FAILED_ENCODING = new ClipStatus("FAILED_ENCODING", 1, "FAILED_ENCODING");
        ClipStatus.AVAILABLE = new ClipStatus("AVAILABLE", 2, "AVAILABLE");
        ClipStatus.VIOLATION = new ClipStatus("VIOLATION", 3, "VIOLATION");
        ClipStatus.DELETED = new ClipStatus("DELETED", 4, "DELETED");
        ClipStatus.DELETED_TEMPORARY = new ClipStatus("DELETED_TEMPORARY", 5, "DELETED_TEMPORARY");
        ClipStatus.CLIP_STATUS_UNKNOWN = new ClipStatus("CLIP_STATUS_UNKNOWN", 6, "CLIP_STATUS_UNKNOWN");
        ClipStatus.$VALUES = new ClipStatus[]{ClipStatus.ENCODING, ClipStatus.FAILED_ENCODING, ClipStatus.AVAILABLE, ClipStatus.VIOLATION, ClipStatus.DELETED, ClipStatus.DELETED_TEMPORARY, ClipStatus.CLIP_STATUS_UNKNOWN};
        ClipStatus.Companion = new Companion(null);
    }

    private ClipStatus(String s, int v, String s1) {
        super(s, v);
        this.code = s1;
    }

    public final String getCode() {
        return this.code;
    }

    public static ClipStatus valueOf(String s) {
        return (ClipStatus)Enum.valueOf(ClipStatus.class, s);
    }

    public static ClipStatus[] values() {
        return (ClipStatus[])ClipStatus.$VALUES.clone();
    }
}

