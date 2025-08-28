package net.daum.android.cafe.activity.comment.menu;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\n\u0002\u0010\u000B\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001A\u00020\u000BJ\u0006\u0010\f\u001A\u00020\u000BJ\u0006\u0010\r\u001A\u00020\u000BJ\u0006\u0010\u000E\u001A\u00020\u000Bj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000F"}, d2 = {"Lnet/daum/android/cafe/activity/comment/menu/CommentMenuOpenType;", "", "<init>", "(Ljava/lang/String;I)V", "ARTICLE_VIEW", "POPULAR_ARTICLE_VIEW", "SEARCH_ARTICLE_VIEW", "COMMENT_VIEW", "POPULAR_COMMENT_VIEW", "SEARCH_COMMENT_VIEW", "isArticleView", "", "isPopular", "isSearchArticleView", "isComment", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CommentMenuOpenType extends Enum {
    private static final a $ENTRIES;
    private static final CommentMenuOpenType[] $VALUES;
    public static final enum CommentMenuOpenType ARTICLE_VIEW;
    public static final enum CommentMenuOpenType COMMENT_VIEW;
    public static final enum CommentMenuOpenType POPULAR_ARTICLE_VIEW;
    public static final enum CommentMenuOpenType POPULAR_COMMENT_VIEW;
    public static final enum CommentMenuOpenType SEARCH_ARTICLE_VIEW;
    public static final enum CommentMenuOpenType SEARCH_COMMENT_VIEW;

    private static final CommentMenuOpenType[] $values() [...] // Inlined contents

    static {
        CommentMenuOpenType.ARTICLE_VIEW = new CommentMenuOpenType("ARTICLE_VIEW", 0);
        CommentMenuOpenType.POPULAR_ARTICLE_VIEW = new CommentMenuOpenType("POPULAR_ARTICLE_VIEW", 1);
        CommentMenuOpenType.SEARCH_ARTICLE_VIEW = new CommentMenuOpenType("SEARCH_ARTICLE_VIEW", 2);
        CommentMenuOpenType.COMMENT_VIEW = new CommentMenuOpenType("COMMENT_VIEW", 3);
        CommentMenuOpenType.POPULAR_COMMENT_VIEW = new CommentMenuOpenType("POPULAR_COMMENT_VIEW", 4);
        CommentMenuOpenType.SEARCH_COMMENT_VIEW = new CommentMenuOpenType("SEARCH_COMMENT_VIEW", 5);
        CommentMenuOpenType[] arr_commentMenuOpenType = {CommentMenuOpenType.ARTICLE_VIEW, CommentMenuOpenType.POPULAR_ARTICLE_VIEW, CommentMenuOpenType.SEARCH_ARTICLE_VIEW, CommentMenuOpenType.COMMENT_VIEW, CommentMenuOpenType.POPULAR_COMMENT_VIEW, CommentMenuOpenType.SEARCH_COMMENT_VIEW};
        CommentMenuOpenType.$VALUES = arr_commentMenuOpenType;
        A.checkNotNullParameter(arr_commentMenuOpenType, "entries");
        CommentMenuOpenType.$ENTRIES = new EnumEntriesList(arr_commentMenuOpenType);
    }

    private CommentMenuOpenType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return CommentMenuOpenType.$ENTRIES;
    }

    public final boolean isArticleView() {
        return this == CommentMenuOpenType.ARTICLE_VIEW;
    }

    public final boolean isComment() {
        return this == CommentMenuOpenType.COMMENT_VIEW || this == CommentMenuOpenType.POPULAR_COMMENT_VIEW || this == CommentMenuOpenType.SEARCH_COMMENT_VIEW;
    }

    public final boolean isPopular() {
        return this == CommentMenuOpenType.POPULAR_ARTICLE_VIEW || this == CommentMenuOpenType.POPULAR_COMMENT_VIEW;
    }

    public final boolean isSearchArticleView() {
        return this == CommentMenuOpenType.SEARCH_ARTICLE_VIEW;
    }

    public static CommentMenuOpenType valueOf(String s) {
        return (CommentMenuOpenType)Enum.valueOf(CommentMenuOpenType.class, s);
    }

    public static CommentMenuOpenType[] values() {
        return (CommentMenuOpenType[])CommentMenuOpenType.$VALUES.clone();
    }
}

