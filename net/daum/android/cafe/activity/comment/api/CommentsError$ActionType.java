package net.daum.android.cafe.activity.comment.api;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/activity/comment/api/CommentsError$ActionType;", "", "<init>", "(Ljava/lang/String;I)V", "BACK", "REFRESH", "JOin", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CommentsError.ActionType extends Enum {
    private static final a $ENTRIES;
    private static final CommentsError.ActionType[] $VALUES;
    public static final enum CommentsError.ActionType BACK;
    public static final enum CommentsError.ActionType JOin;
    public static final enum CommentsError.ActionType REFRESH;

    private static final CommentsError.ActionType[] $values() [...] // Inlined contents

    static {
        CommentsError.ActionType.BACK = new CommentsError.ActionType("BACK", 0);
        CommentsError.ActionType.REFRESH = new CommentsError.ActionType("REFRESH", 1);
        CommentsError.ActionType.JOin = new CommentsError.ActionType("JOin", 2);
        CommentsError.ActionType[] arr_commentsError$ActionType = {CommentsError.ActionType.BACK, CommentsError.ActionType.REFRESH, CommentsError.ActionType.JOin};
        CommentsError.ActionType.$VALUES = arr_commentsError$ActionType;
        A.checkNotNullParameter(arr_commentsError$ActionType, "entries");
        CommentsError.ActionType.$ENTRIES = new EnumEntriesList(arr_commentsError$ActionType);
    }

    private CommentsError.ActionType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return CommentsError.ActionType.$ENTRIES;
    }

    public static CommentsError.ActionType valueOf(String s) {
        return (CommentsError.ActionType)Enum.valueOf(CommentsError.ActionType.class, s);
    }

    public static CommentsError.ActionType[] values() {
        return (CommentsError.ActionType[])CommentsError.ActionType.$VALUES.clone();
    }
}

