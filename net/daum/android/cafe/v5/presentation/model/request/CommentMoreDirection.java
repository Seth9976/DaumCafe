package net.daum.android.cafe.v5.presentation.model.request;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/request/CommentMoreDirection;", "", "string", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getString", "()Ljava/lang/String;", "NEXT", "PREVIOUS", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CommentMoreDirection extends Enum {
    private static final a $ENTRIES;
    private static final CommentMoreDirection[] $VALUES;
    public static final enum CommentMoreDirection NEXT;
    public static final enum CommentMoreDirection PREVIOUS;
    private final String string;

    private static final CommentMoreDirection[] $values() [...] // Inlined contents

    static {
        CommentMoreDirection.NEXT = new CommentMoreDirection("NEXT", 0, "next");
        CommentMoreDirection.PREVIOUS = new CommentMoreDirection("PREVIOUS", 1, "prev");
        CommentMoreDirection[] arr_commentMoreDirection = {CommentMoreDirection.NEXT, CommentMoreDirection.PREVIOUS};
        CommentMoreDirection.$VALUES = arr_commentMoreDirection;
        A.checkNotNullParameter(arr_commentMoreDirection, "entries");
        CommentMoreDirection.$ENTRIES = new EnumEntriesList(arr_commentMoreDirection);
    }

    private CommentMoreDirection(String s, int v, String s1) {
        super(s, v);
        this.string = s1;
    }

    public static a getEntries() {
        return CommentMoreDirection.$ENTRIES;
    }

    public final String getString() {
        return this.string;
    }

    public static CommentMoreDirection valueOf(String s) {
        return (CommentMoreDirection)Enum.valueOf(CommentMoreDirection.class, s);
    }

    public static CommentMoreDirection[] values() {
        return (CommentMoreDirection[])CommentMoreDirection.$VALUES.clone();
    }
}

