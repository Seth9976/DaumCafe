package net.daum.android.cafe.activity.myfeed.subscribe.entity;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001A\u00020\tJ\u0006\u0010\n\u001A\u00020\tJ\u0006\u0010\u000B\u001A\u00020\tj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/activity/myfeed/subscribe/entity/FeedItemType;", "", "<init>", "(Ljava/lang/String;I)V", "KEYWORD", "HOTPLE", "BOARD", "FRIEND", "isKeyword", "", "isBoard", "isFriend", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class FeedItemType extends Enum {
    private static final a $ENTRIES;
    private static final FeedItemType[] $VALUES;
    public static final enum FeedItemType BOARD;
    public static final enum FeedItemType FRIEND;
    public static final enum FeedItemType HOTPLE;
    public static final enum FeedItemType KEYWORD;

    private static final FeedItemType[] $values() [...] // Inlined contents

    static {
        FeedItemType.KEYWORD = new FeedItemType("KEYWORD", 0);
        FeedItemType.HOTPLE = new FeedItemType("HOTPLE", 1);
        FeedItemType.BOARD = new FeedItemType("BOARD", 2);
        FeedItemType.FRIEND = new FeedItemType("FRIEND", 3);
        FeedItemType[] arr_feedItemType = {FeedItemType.KEYWORD, FeedItemType.HOTPLE, FeedItemType.BOARD, FeedItemType.FRIEND};
        FeedItemType.$VALUES = arr_feedItemType;
        A.checkNotNullParameter(arr_feedItemType, "entries");
        FeedItemType.$ENTRIES = new EnumEntriesList(arr_feedItemType);
    }

    private FeedItemType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return FeedItemType.$ENTRIES;
    }

    public final boolean isBoard() {
        return this == FeedItemType.BOARD;
    }

    public final boolean isFriend() {
        return this == FeedItemType.FRIEND;
    }

    public final boolean isKeyword() {
        return this == FeedItemType.KEYWORD;
    }

    public static FeedItemType valueOf(String s) {
        return (FeedItemType)Enum.valueOf(FeedItemType.class, s);
    }

    public static FeedItemType[] values() {
        return (FeedItemType[])FeedItemType.$VALUES.clone();
    }
}

