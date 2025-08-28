package net.daum.android.cafe.activity.notice.cafeaction.adapter;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/activity/notice/cafeaction/adapter/NoticeCafeItemType;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "NEW_ARTICLE", "ACTIVITY", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class NoticeCafeItemType extends Enum {
    private static final a $ENTRIES;
    private static final NoticeCafeItemType[] $VALUES;
    public static final enum NoticeCafeItemType ACTIVITY;
    public static final enum NoticeCafeItemType NEW_ARTICLE;
    private final String key;

    private static final NoticeCafeItemType[] $values() [...] // Inlined contents

    static {
        NoticeCafeItemType.NEW_ARTICLE = new NoticeCafeItemType("NEW_ARTICLE", 0, "newarticle");
        NoticeCafeItemType.ACTIVITY = new NoticeCafeItemType("ACTIVITY", 1, "activity");
        NoticeCafeItemType[] arr_noticeCafeItemType = {NoticeCafeItemType.NEW_ARTICLE, NoticeCafeItemType.ACTIVITY};
        NoticeCafeItemType.$VALUES = arr_noticeCafeItemType;
        A.checkNotNullParameter(arr_noticeCafeItemType, "entries");
        NoticeCafeItemType.$ENTRIES = new EnumEntriesList(arr_noticeCafeItemType);
    }

    private NoticeCafeItemType(String s, int v, String s1) {
        super(s, v);
        this.key = s1;
    }

    public static a getEntries() {
        return NoticeCafeItemType.$ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }

    public static NoticeCafeItemType valueOf(String s) {
        return (NoticeCafeItemType)Enum.valueOf(NoticeCafeItemType.class, s);
    }

    public static NoticeCafeItemType[] values() {
        return (NoticeCafeItemType[])NoticeCafeItemType.$VALUES.clone();
    }
}

