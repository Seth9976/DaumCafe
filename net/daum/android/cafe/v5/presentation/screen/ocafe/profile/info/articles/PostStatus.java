package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001A\u00020\tj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\u000B"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/articles/PostStatus;", "", "<init>", "(Ljava/lang/String;I)V", "NORMAL", "TEMPORARY_RESTRICTED", "ADMIN_DELETED", "DELETED", "isNormal", "", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PostStatus extends Enum {
    private static final a $ENTRIES;
    private static final PostStatus[] $VALUES;
    public static final enum PostStatus ADMIN_DELETED;
    public static final s Companion;
    public static final enum PostStatus DELETED;
    public static final enum PostStatus NORMAL;
    public static final enum PostStatus TEMPORARY_RESTRICTED;

    private static final PostStatus[] $values() [...] // Inlined contents

    static {
        PostStatus.NORMAL = new PostStatus("NORMAL", 0);
        PostStatus.TEMPORARY_RESTRICTED = new PostStatus("TEMPORARY_RESTRICTED", 1);
        PostStatus.ADMIN_DELETED = new PostStatus("ADMIN_DELETED", 2);
        PostStatus.DELETED = new PostStatus("DELETED", 3);
        PostStatus[] arr_postStatus = {PostStatus.NORMAL, PostStatus.TEMPORARY_RESTRICTED, PostStatus.ADMIN_DELETED, PostStatus.DELETED};
        PostStatus.$VALUES = arr_postStatus;
        A.checkNotNullParameter(arr_postStatus, "entries");
        PostStatus.$ENTRIES = new EnumEntriesList(arr_postStatus);
        PostStatus.Companion = new s(null);
    }

    private PostStatus(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return PostStatus.$ENTRIES;
    }

    public final boolean isNormal() {
        return this == PostStatus.NORMAL;
    }

    public static PostStatus valueOf(String s) {
        return (PostStatus)Enum.valueOf(PostStatus.class, s);
    }

    public static PostStatus[] values() {
        return (PostStatus[])PostStatus.$VALUES.clone();
    }
}

