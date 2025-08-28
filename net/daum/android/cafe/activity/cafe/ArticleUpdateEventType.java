package net.daum.android.cafe.activity.cafe;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lnet/daum/android/cafe/activity/cafe/ArticleUpdateEventType;", "", "<init>", "(Ljava/lang/String;I)V", "Update", "Remove", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ArticleUpdateEventType extends Enum {
    private static final a $ENTRIES;
    private static final ArticleUpdateEventType[] $VALUES;
    public static final enum ArticleUpdateEventType Remove;
    public static final enum ArticleUpdateEventType Update;

    private static final ArticleUpdateEventType[] $values() [...] // Inlined contents

    static {
        ArticleUpdateEventType.Update = new ArticleUpdateEventType("Update", 0);
        ArticleUpdateEventType.Remove = new ArticleUpdateEventType("Remove", 1);
        ArticleUpdateEventType[] arr_articleUpdateEventType = {ArticleUpdateEventType.Update, ArticleUpdateEventType.Remove};
        ArticleUpdateEventType.$VALUES = arr_articleUpdateEventType;
        A.checkNotNullParameter(arr_articleUpdateEventType, "entries");
        ArticleUpdateEventType.$ENTRIES = new EnumEntriesList(arr_articleUpdateEventType);
    }

    private ArticleUpdateEventType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return ArticleUpdateEventType.$ENTRIES;
    }

    public static ArticleUpdateEventType valueOf(String s) {
        return (ArticleUpdateEventType)Enum.valueOf(ArticleUpdateEventType.class, s);
    }

    public static ArticleUpdateEventType[] values() {
        return (ArticleUpdateEventType[])ArticleUpdateEventType.$VALUES.clone();
    }
}

