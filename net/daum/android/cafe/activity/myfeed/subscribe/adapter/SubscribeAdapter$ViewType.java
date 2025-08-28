package net.daum.android.cafe.activity.myfeed.subscribe.adapter;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import oa.c;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/activity/myfeed/subscribe/adapter/SubscribeAdapter$ViewType;", "", "<init>", "(Ljava/lang/String;I)V", "CONTENT", "AD", "AD_PLACEHOLDER", "POPULAR", "POPULAR_PLACEHOLDER", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SubscribeAdapter.ViewType extends Enum {
    private static final a $ENTRIES;
    private static final SubscribeAdapter.ViewType[] $VALUES;
    public static final enum SubscribeAdapter.ViewType AD;
    public static final enum SubscribeAdapter.ViewType AD_PLACEHOLDER;
    public static final enum SubscribeAdapter.ViewType CONTENT;
    public static final c Companion;
    public static final enum SubscribeAdapter.ViewType POPULAR;
    public static final enum SubscribeAdapter.ViewType POPULAR_PLACEHOLDER;

    private static final SubscribeAdapter.ViewType[] $values() [...] // Inlined contents

    static {
        SubscribeAdapter.ViewType.CONTENT = new SubscribeAdapter.ViewType("CONTENT", 0);
        SubscribeAdapter.ViewType.AD = new SubscribeAdapter.ViewType("AD", 1);
        SubscribeAdapter.ViewType.AD_PLACEHOLDER = new SubscribeAdapter.ViewType("AD_PLACEHOLDER", 2);
        SubscribeAdapter.ViewType.POPULAR = new SubscribeAdapter.ViewType("POPULAR", 3);
        SubscribeAdapter.ViewType.POPULAR_PLACEHOLDER = new SubscribeAdapter.ViewType("POPULAR_PLACEHOLDER", 4);
        SubscribeAdapter.ViewType[] arr_subscribeAdapter$ViewType = {SubscribeAdapter.ViewType.CONTENT, SubscribeAdapter.ViewType.AD, SubscribeAdapter.ViewType.AD_PLACEHOLDER, SubscribeAdapter.ViewType.POPULAR, SubscribeAdapter.ViewType.POPULAR_PLACEHOLDER};
        SubscribeAdapter.ViewType.$VALUES = arr_subscribeAdapter$ViewType;
        A.checkNotNullParameter(arr_subscribeAdapter$ViewType, "entries");
        SubscribeAdapter.ViewType.$ENTRIES = new EnumEntriesList(arr_subscribeAdapter$ViewType);
        SubscribeAdapter.ViewType.Companion = new c(null);
    }

    private SubscribeAdapter.ViewType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return SubscribeAdapter.ViewType.$ENTRIES;
    }

    public static SubscribeAdapter.ViewType valueOf(String s) {
        return (SubscribeAdapter.ViewType)Enum.valueOf(SubscribeAdapter.ViewType.class, s);
    }

    public static SubscribeAdapter.ViewType[] values() {
        return (SubscribeAdapter.ViewType[])SubscribeAdapter.ViewType.$VALUES.clone();
    }
}

