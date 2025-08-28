package net.daum.android.cafe.v5.presentation.screen.otable.post;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001A\u00020\u0000j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/post/CommentInputStatus;", "", "<init>", "(Ljava/lang/String;I)V", "OPEN", "CLOSED", "toggle", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CommentInputStatus extends Enum {
    private static final a $ENTRIES;
    private static final CommentInputStatus[] $VALUES;
    public static final enum CommentInputStatus CLOSED;
    public static final enum CommentInputStatus OPEN;

    private static final CommentInputStatus[] $values() [...] // Inlined contents

    static {
        CommentInputStatus.OPEN = new CommentInputStatus("OPEN", 0);
        CommentInputStatus.CLOSED = new CommentInputStatus("CLOSED", 1);
        CommentInputStatus[] arr_commentInputStatus = {CommentInputStatus.OPEN, CommentInputStatus.CLOSED};
        CommentInputStatus.$VALUES = arr_commentInputStatus;
        A.checkNotNullParameter(arr_commentInputStatus, "entries");
        CommentInputStatus.$ENTRIES = new EnumEntriesList(arr_commentInputStatus);
    }

    private CommentInputStatus(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return CommentInputStatus.$ENTRIES;
    }

    public final CommentInputStatus toggle() {
        return this == CommentInputStatus.OPEN ? CommentInputStatus.CLOSED : CommentInputStatus.OPEN;
    }

    public static CommentInputStatus valueOf(String s) {
        return (CommentInputStatus)Enum.valueOf(CommentInputStatus.class, s);
    }

    public static CommentInputStatus[] values() {
        return (CommentInputStatus[])CommentInputStatus.$VALUES.clone();
    }
}

