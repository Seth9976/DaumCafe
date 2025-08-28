package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000E\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000B¨\u0006\r"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/comments/CommentStatus;", "", "status", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getStatus", "()Ljava/lang/String;", "NORMAL", "TEMPORARY_RESTRICTED", "ADMIN_DELETED", "DELETED", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CommentStatus extends Enum {
    private static final a $ENTRIES;
    private static final CommentStatus[] $VALUES;
    public static final enum CommentStatus ADMIN_DELETED;
    public static final b Companion;
    public static final enum CommentStatus DELETED;
    public static final enum CommentStatus NORMAL;
    public static final enum CommentStatus TEMPORARY_RESTRICTED;
    private final String status;

    private static final CommentStatus[] $values() [...] // Inlined contents

    static {
        CommentStatus.NORMAL = new CommentStatus("NORMAL", 0, "S");
        CommentStatus.TEMPORARY_RESTRICTED = new CommentStatus("TEMPORARY_RESTRICTED", 1, "T");
        CommentStatus.ADMIN_DELETED = new CommentStatus("ADMIN_DELETED", 2, "A");
        CommentStatus.DELETED = new CommentStatus("DELETED", 3, "D");
        CommentStatus[] arr_commentStatus = {CommentStatus.NORMAL, CommentStatus.TEMPORARY_RESTRICTED, CommentStatus.ADMIN_DELETED, CommentStatus.DELETED};
        CommentStatus.$VALUES = arr_commentStatus;
        A.checkNotNullParameter(arr_commentStatus, "entries");
        CommentStatus.$ENTRIES = new EnumEntriesList(arr_commentStatus);
        CommentStatus.Companion = new b(null);
    }

    private CommentStatus(String s, int v, String s1) {
        super(s, v);
        this.status = s1;
    }

    public static a getEntries() {
        return CommentStatus.$ENTRIES;
    }

    public final String getStatus() {
        return this.status;
    }

    public static CommentStatus valueOf(String s) {
        return (CommentStatus)Enum.valueOf(CommentStatus.class, s);
    }

    public static CommentStatus[] values() {
        return (CommentStatus[])CommentStatus.$VALUES.clone();
    }
}

