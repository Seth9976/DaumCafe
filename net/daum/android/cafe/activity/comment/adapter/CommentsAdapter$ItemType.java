package net.daum.android.cafe.activity.comment.adapter;

import Q9.t;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/activity/comment/adapter/CommentsAdapter$ItemType;", "", "<init>", "(Ljava/lang/String;I)V", "COMMENT", "BLOCK", "READ_UP_TO_HERE", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CommentsAdapter.ItemType extends Enum {
    private static final a $ENTRIES;
    private static final CommentsAdapter.ItemType[] $VALUES;
    public static final enum CommentsAdapter.ItemType BLOCK;
    public static final enum CommentsAdapter.ItemType COMMENT;
    public static final t Companion;
    public static final enum CommentsAdapter.ItemType READ_UP_TO_HERE;

    private static final CommentsAdapter.ItemType[] $values() [...] // Inlined contents

    static {
        CommentsAdapter.ItemType.COMMENT = new CommentsAdapter.ItemType("COMMENT", 0);
        CommentsAdapter.ItemType.BLOCK = new CommentsAdapter.ItemType("BLOCK", 1);
        CommentsAdapter.ItemType.READ_UP_TO_HERE = new CommentsAdapter.ItemType("READ_UP_TO_HERE", 2);
        CommentsAdapter.ItemType[] arr_commentsAdapter$ItemType = {CommentsAdapter.ItemType.COMMENT, CommentsAdapter.ItemType.BLOCK, CommentsAdapter.ItemType.READ_UP_TO_HERE};
        CommentsAdapter.ItemType.$VALUES = arr_commentsAdapter$ItemType;
        A.checkNotNullParameter(arr_commentsAdapter$ItemType, "entries");
        CommentsAdapter.ItemType.$ENTRIES = new EnumEntriesList(arr_commentsAdapter$ItemType);
        CommentsAdapter.ItemType.Companion = new t(null);
    }

    private CommentsAdapter.ItemType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return CommentsAdapter.ItemType.$ENTRIES;
    }

    public static CommentsAdapter.ItemType valueOf(String s) {
        return (CommentsAdapter.ItemType)Enum.valueOf(CommentsAdapter.ItemType.class, s);
    }

    public static CommentsAdapter.ItemType[] values() {
        return (CommentsAdapter.ItemType[])CommentsAdapter.ItemType.$VALUES.clone();
    }
}

