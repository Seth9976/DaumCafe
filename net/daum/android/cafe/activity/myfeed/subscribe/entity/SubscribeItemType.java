package net.daum.android.cafe.activity.myfeed.subscribe.entity;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import qa.n;
import qa.o;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001A\u00020\u000Bj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\r"}, d2 = {"Lnet/daum/android/cafe/activity/myfeed/subscribe/entity/SubscribeItemType;", "", "<init>", "(Ljava/lang/String;I)V", "FEED_BOARD", "FEED_USER", "FEED_KEYWORD", "FEED_HOTARTICLE", "AD", "POPULAR_ARTICLE", "toFeedItemType", "Lnet/daum/android/cafe/activity/myfeed/subscribe/entity/FeedItemType;", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SubscribeItemType extends Enum {
    private static final a $ENTRIES;
    private static final SubscribeItemType[] $VALUES;
    public static final enum SubscribeItemType AD;
    public static final n Companion;
    public static final enum SubscribeItemType FEED_BOARD;
    public static final enum SubscribeItemType FEED_HOTARTICLE;
    public static final enum SubscribeItemType FEED_KEYWORD;
    public static final enum SubscribeItemType FEED_USER;
    public static final enum SubscribeItemType POPULAR_ARTICLE;

    private static final SubscribeItemType[] $values() [...] // Inlined contents

    static {
        SubscribeItemType.FEED_BOARD = new SubscribeItemType("FEED_BOARD", 0);
        SubscribeItemType.FEED_USER = new SubscribeItemType("FEED_USER", 1);
        SubscribeItemType.FEED_KEYWORD = new SubscribeItemType("FEED_KEYWORD", 2);
        SubscribeItemType.FEED_HOTARTICLE = new SubscribeItemType("FEED_HOTARTICLE", 3);
        SubscribeItemType.AD = new SubscribeItemType("AD", 4);
        SubscribeItemType.POPULAR_ARTICLE = new SubscribeItemType("POPULAR_ARTICLE", 5);
        SubscribeItemType[] arr_subscribeItemType = {SubscribeItemType.FEED_BOARD, SubscribeItemType.FEED_USER, SubscribeItemType.FEED_KEYWORD, SubscribeItemType.FEED_HOTARTICLE, SubscribeItemType.AD, SubscribeItemType.POPULAR_ARTICLE};
        SubscribeItemType.$VALUES = arr_subscribeItemType;
        A.checkNotNullParameter(arr_subscribeItemType, "entries");
        SubscribeItemType.$ENTRIES = new EnumEntriesList(arr_subscribeItemType);
        SubscribeItemType.Companion = new n(null);
    }

    private SubscribeItemType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return SubscribeItemType.$ENTRIES;
    }

    public final FeedItemType toFeedItemType() {
        switch(o.$EnumSwitchMapping$0[this.ordinal()]) {
            case 1: {
                return FeedItemType.BOARD;
            }
            case 2: {
                return FeedItemType.FRIEND;
            }
            case 3: {
                return FeedItemType.KEYWORD;
            }
            case 4: {
                return FeedItemType.HOTPLE;
            }
            default: {
                return FeedItemType.BOARD;
            }
        }
    }

    public static SubscribeItemType valueOf(String s) {
        return (SubscribeItemType)Enum.valueOf(SubscribeItemType.class, s);
    }

    public static SubscribeItemType[] values() {
        return (SubscribeItemType[])SubscribeItemType.$VALUES.clone();
    }
}

