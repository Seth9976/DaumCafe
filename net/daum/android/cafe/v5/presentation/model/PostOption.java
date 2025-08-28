package net.daum.android.cafe.v5.presentation.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/PostOption;", "", "<init>", "(Ljava/lang/String;I)V", "COPY_ALLOWED", "COMMENT_CLOSED", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PostOption extends Enum {
    private static final a $ENTRIES;
    private static final PostOption[] $VALUES;
    public static final enum PostOption COMMENT_CLOSED;
    public static final enum PostOption COPY_ALLOWED;

    private static final PostOption[] $values() [...] // Inlined contents

    static {
        PostOption.COPY_ALLOWED = new PostOption("COPY_ALLOWED", 0);
        PostOption.COMMENT_CLOSED = new PostOption("COMMENT_CLOSED", 1);
        PostOption[] arr_postOption = {PostOption.COPY_ALLOWED, PostOption.COMMENT_CLOSED};
        PostOption.$VALUES = arr_postOption;
        A.checkNotNullParameter(arr_postOption, "entries");
        PostOption.$ENTRIES = new EnumEntriesList(arr_postOption);
    }

    private PostOption(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return PostOption.$ENTRIES;
    }

    public static PostOption valueOf(String s) {
        return (PostOption)Enum.valueOf(PostOption.class, s);
    }

    public static PostOption[] values() {
        return (PostOption[])PostOption.$VALUES.clone();
    }
}

