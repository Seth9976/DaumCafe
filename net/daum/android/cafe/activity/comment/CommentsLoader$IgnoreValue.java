package net.daum.android.cafe.activity.comment;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lnet/daum/android/cafe/activity/comment/CommentsLoader$IgnoreValue;", "", "<init>", "(Ljava/lang/String;I)V", "IGNORE_VALUE", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CommentsLoader.IgnoreValue extends Enum {
    private static final a $ENTRIES;
    private static final CommentsLoader.IgnoreValue[] $VALUES;
    public static final enum CommentsLoader.IgnoreValue IGNORE_VALUE;

    private static final CommentsLoader.IgnoreValue[] $values() [...] // Inlined contents

    static {
        CommentsLoader.IgnoreValue.IGNORE_VALUE = new CommentsLoader.IgnoreValue("IGNORE_VALUE", 0);
        CommentsLoader.IgnoreValue[] arr_commentsLoader$IgnoreValue = {CommentsLoader.IgnoreValue.IGNORE_VALUE};
        CommentsLoader.IgnoreValue.$VALUES = arr_commentsLoader$IgnoreValue;
        A.checkNotNullParameter(arr_commentsLoader$IgnoreValue, "entries");
        CommentsLoader.IgnoreValue.$ENTRIES = new EnumEntriesList(arr_commentsLoader$IgnoreValue);
    }

    private CommentsLoader.IgnoreValue(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return CommentsLoader.IgnoreValue.$ENTRIES;
    }

    public static CommentsLoader.IgnoreValue valueOf(String s) {
        return (CommentsLoader.IgnoreValue)Enum.valueOf(CommentsLoader.IgnoreValue.class, s);
    }

    public static CommentsLoader.IgnoreValue[] values() {
        return (CommentsLoader.IgnoreValue[])CommentsLoader.IgnoreValue.$VALUES.clone();
    }
}

