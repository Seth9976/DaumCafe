package com.kakao.keditor.media;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000F\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/kakao/keditor/media/VideoHost;", "", "host", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getHost", "()Ljava/lang/String;", "YouTube", "KakaoTv", "Vimeo", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class VideoHost extends Enum {
    private static final a $ENTRIES;
    private static final VideoHost[] $VALUES;
    public static final enum VideoHost KakaoTv;
    public static final enum VideoHost Vimeo;
    public static final enum VideoHost YouTube;
    private final String host;

    private static final VideoHost[] $values() [...] // Inlined contents

    static {
        VideoHost.YouTube = new VideoHost("YouTube", 0, "youtube");
        VideoHost.KakaoTv = new VideoHost("KakaoTv", 1, "kakaotv");
        VideoHost.Vimeo = new VideoHost("Vimeo", 2, "vimeo");
        VideoHost[] arr_videoHost = {VideoHost.YouTube, VideoHost.KakaoTv, VideoHost.Vimeo};
        VideoHost.$VALUES = arr_videoHost;
        A.checkNotNullParameter(arr_videoHost, "entries");
        VideoHost.$ENTRIES = new EnumEntriesList(arr_videoHost);
    }

    private VideoHost(String s, int v, String s1) {
        super(s, v);
        this.host = s1;
    }

    public static a getEntries() {
        return VideoHost.$ENTRIES;
    }

    public final String getHost() {
        return this.host;
    }

    public static VideoHost valueOf(String s) {
        return (VideoHost)Enum.valueOf(VideoHost.class, s);
    }

    public static VideoHost[] values() {
        return (VideoHost[])VideoHost.$VALUES.clone();
    }
}

