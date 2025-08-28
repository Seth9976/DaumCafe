package net.daum.android.cafe.activity.myfeed.subscribe.entity;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001A\u00020\u0007j\u0002\b\u0004j\u0002\b\u0005¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/activity/myfeed/subscribe/entity/ArticleType;", "", "<init>", "(Ljava/lang/String;I)V", "ARTICLE", "MEMO", "isArticle", "", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ArticleType extends Enum {
    private static final a $ENTRIES;
    private static final ArticleType[] $VALUES;
    public static final enum ArticleType ARTICLE;
    public static final qa.a Companion;
    public static final enum ArticleType MEMO;

    private static final ArticleType[] $values() [...] // Inlined contents

    static {
        ArticleType.ARTICLE = new ArticleType("ARTICLE", 0);
        ArticleType.MEMO = new ArticleType("MEMO", 1);
        ArticleType[] arr_articleType = {ArticleType.ARTICLE, ArticleType.MEMO};
        ArticleType.$VALUES = arr_articleType;
        A.checkNotNullParameter(arr_articleType, "entries");
        ArticleType.$ENTRIES = new EnumEntriesList(arr_articleType);
        ArticleType.Companion = new qa.a(null);
    }

    private ArticleType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return ArticleType.$ENTRIES;
    }

    public final boolean isArticle() {
        return this == ArticleType.ARTICLE;
    }

    public static ArticleType valueOf(String s) {
        return (ArticleType)Enum.valueOf(ArticleType.class, s);
    }

    public static ArticleType[] values() {
        return (ArticleType[])ArticleType.$VALUES.clone();
    }
}

