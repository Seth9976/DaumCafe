package com.kakao.tv.common.model;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000E\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000F\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000B"}, d2 = {"Lcom/kakao/tv/common/model/ContentType;", "", "code", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getCode", "()Ljava/lang/String;", "MP4", "HLS", "DASH", "NPP", "kakaotv-common-release"}, k = 1, mv = {1, 4, 1})
public final class ContentType extends Enum {
    private static final ContentType[] $VALUES;
    public static final enum ContentType DASH;
    public static final enum ContentType HLS;
    public static final enum ContentType MP4;
    public static final enum ContentType NPP;
    private final String code;

    static {
        ContentType.MP4 = new ContentType("MP4", 0, "MP4");
        ContentType.HLS = new ContentType("HLS", 1, "HLS");
        ContentType.DASH = new ContentType("DASH", 2, "DASH");
        ContentType.NPP = new ContentType("NPP", 3, "NPP");
        ContentType.$VALUES = new ContentType[]{ContentType.MP4, ContentType.HLS, ContentType.DASH, ContentType.NPP};
    }

    private ContentType(String s, int v, String s1) {
        super(s, v);
        this.code = s1;
    }

    public final String getCode() {
        return this.code;
    }

    public static ContentType valueOf(String s) {
        return (ContentType)Enum.valueOf(ContentType.class, s);
    }

    public static ContentType[] values() {
        return (ContentType[])ContentType.$VALUES.clone();
    }
}

