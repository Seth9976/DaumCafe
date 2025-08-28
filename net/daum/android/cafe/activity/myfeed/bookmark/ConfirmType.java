package net.daum.android.cafe.activity.myfeed.bookmark;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.bookmark.Bookmark;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001C\u0010\u0006\u001A\u0004\u0018\u00010\u0007X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000Bj\u0002\b\u0004j\u0002\b\u0005¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/activity/myfeed/bookmark/ConfirmType;", "", "<init>", "(Ljava/lang/String;I)V", "ReleaseBtn", "DeletedArticleClicked", "target", "Lnet/daum/android/cafe/model/bookmark/Bookmark;", "getTarget", "()Lnet/daum/android/cafe/model/bookmark/Bookmark;", "setTarget", "(Lnet/daum/android/cafe/model/bookmark/Bookmark;)V", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ConfirmType extends Enum {
    private static final a $ENTRIES;
    private static final ConfirmType[] $VALUES;
    public static final enum ConfirmType DeletedArticleClicked;
    public static final enum ConfirmType ReleaseBtn;
    private Bookmark target;

    private static final ConfirmType[] $values() [...] // Inlined contents

    static {
        ConfirmType.ReleaseBtn = new ConfirmType("ReleaseBtn", 0);
        ConfirmType.DeletedArticleClicked = new ConfirmType("DeletedArticleClicked", 1);
        ConfirmType[] arr_confirmType = {ConfirmType.ReleaseBtn, ConfirmType.DeletedArticleClicked};
        ConfirmType.$VALUES = arr_confirmType;
        A.checkNotNullParameter(arr_confirmType, "entries");
        ConfirmType.$ENTRIES = new EnumEntriesList(arr_confirmType);
    }

    private ConfirmType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return ConfirmType.$ENTRIES;
    }

    public final Bookmark getTarget() {
        return this.target;
    }

    public final void setTarget(Bookmark bookmark0) {
        this.target = bookmark0;
    }

    public static ConfirmType valueOf(String s) {
        return (ConfirmType)Enum.valueOf(ConfirmType.class, s);
    }

    public static ConfirmType[] values() {
        return (ConfirmType[])ConfirmType.$VALUES.clone();
    }
}

