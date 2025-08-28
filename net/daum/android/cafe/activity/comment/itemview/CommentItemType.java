package net.daum.android.cafe.activity.comment.itemview;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lnet/daum/android/cafe/activity/comment/itemview/CommentItemType;", "", "<init>", "(Ljava/lang/String;I)V", "COMMENT", "BLOCK", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CommentItemType extends Enum {
    private static final a $ENTRIES;
    private static final CommentItemType[] $VALUES;
    public static final enum CommentItemType BLOCK;
    public static final enum CommentItemType COMMENT;

    private static final CommentItemType[] $values() [...] // Inlined contents

    static {
        CommentItemType.COMMENT = new CommentItemType("COMMENT", 0);
        CommentItemType.BLOCK = new CommentItemType("BLOCK", 1);
        CommentItemType[] arr_commentItemType = {CommentItemType.COMMENT, CommentItemType.BLOCK};
        CommentItemType.$VALUES = arr_commentItemType;
        A.checkNotNullParameter(arr_commentItemType, "entries");
        CommentItemType.$ENTRIES = new EnumEntriesList(arr_commentItemType);
    }

    private CommentItemType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return CommentItemType.$ENTRIES;
    }

    public static CommentItemType valueOf(String s) {
        return (CommentItemType)Enum.valueOf(CommentItemType.class, s);
    }

    public static CommentItemType[] values() {
        return (CommentItemType[])CommentItemType.$VALUES.clone();
    }
}

