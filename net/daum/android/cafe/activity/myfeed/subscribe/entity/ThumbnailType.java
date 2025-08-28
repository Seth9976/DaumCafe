package net.daum.android.cafe.activity.myfeed.subscribe.entity;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import qa.p;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001A\u00020\tj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\u000B"}, d2 = {"Lnet/daum/android/cafe/activity/myfeed/subscribe/entity/ThumbnailType;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "IMAGE", "GIF", "VIDEO", "isGifOrVideo", "", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ThumbnailType extends Enum {
    private static final a $ENTRIES;
    private static final ThumbnailType[] $VALUES;
    public static final p Companion;
    public static final enum ThumbnailType GIF;
    public static final enum ThumbnailType IMAGE;
    public static final enum ThumbnailType NONE;
    public static final enum ThumbnailType VIDEO;

    private static final ThumbnailType[] $values() [...] // Inlined contents

    static {
        ThumbnailType.NONE = new ThumbnailType("NONE", 0);
        ThumbnailType.IMAGE = new ThumbnailType("IMAGE", 1);
        ThumbnailType.GIF = new ThumbnailType("GIF", 2);
        ThumbnailType.VIDEO = new ThumbnailType("VIDEO", 3);
        ThumbnailType[] arr_thumbnailType = {ThumbnailType.NONE, ThumbnailType.IMAGE, ThumbnailType.GIF, ThumbnailType.VIDEO};
        ThumbnailType.$VALUES = arr_thumbnailType;
        A.checkNotNullParameter(arr_thumbnailType, "entries");
        ThumbnailType.$ENTRIES = new EnumEntriesList(arr_thumbnailType);
        ThumbnailType.Companion = new p(null);
    }

    private ThumbnailType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return ThumbnailType.$ENTRIES;
    }

    public final boolean isGifOrVideo() {
        return this == ThumbnailType.GIF || this == ThumbnailType.VIDEO;
    }

    public static ThumbnailType valueOf(String s) {
        return (ThumbnailType)Enum.valueOf(ThumbnailType.class, s);
    }

    public static ThumbnailType[] values() {
        return (ThumbnailType[])ThumbnailType.$VALUES.clone();
    }
}

