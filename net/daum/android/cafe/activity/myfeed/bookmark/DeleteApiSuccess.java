package net.daum.android.cafe.activity.myfeed.bookmark;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001A\u0010\u0007\u001A\u00020\bX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\t\u0010\n\"\u0004\b\u000B\u0010\fj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\r"}, d2 = {"Lnet/daum/android/cafe/activity/myfeed/bookmark/DeleteApiSuccess;", "", "<init>", "(Ljava/lang/String;I)V", "Release", "ReleaseSelected", "RemoveAllInvalid", "deletedCount", "", "getDeletedCount", "()I", "setDeletedCount", "(I)V", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class DeleteApiSuccess extends Enum {
    private static final a $ENTRIES;
    private static final DeleteApiSuccess[] $VALUES;
    public static final enum DeleteApiSuccess Release;
    public static final enum DeleteApiSuccess ReleaseSelected;
    public static final enum DeleteApiSuccess RemoveAllInvalid;
    private int deletedCount;

    private static final DeleteApiSuccess[] $values() [...] // Inlined contents

    static {
        DeleteApiSuccess.Release = new DeleteApiSuccess("Release", 0);
        DeleteApiSuccess.ReleaseSelected = new DeleteApiSuccess("ReleaseSelected", 1);
        DeleteApiSuccess.RemoveAllInvalid = new DeleteApiSuccess("RemoveAllInvalid", 2);
        DeleteApiSuccess[] arr_deleteApiSuccess = {DeleteApiSuccess.Release, DeleteApiSuccess.ReleaseSelected, DeleteApiSuccess.RemoveAllInvalid};
        DeleteApiSuccess.$VALUES = arr_deleteApiSuccess;
        A.checkNotNullParameter(arr_deleteApiSuccess, "entries");
        DeleteApiSuccess.$ENTRIES = new EnumEntriesList(arr_deleteApiSuccess);
    }

    private DeleteApiSuccess(String s, int v) {
        super(s, v);
    }

    public final int getDeletedCount() {
        return this.deletedCount;
    }

    public static a getEntries() {
        return DeleteApiSuccess.$ENTRIES;
    }

    public final void setDeletedCount(int v) {
        this.deletedCount = v;
    }

    public static DeleteApiSuccess valueOf(String s) {
        return (DeleteApiSuccess)Enum.valueOf(DeleteApiSuccess.class, s);
    }

    public static DeleteApiSuccess[] values() {
        return (DeleteApiSuccess[])DeleteApiSuccess.$VALUES.clone();
    }
}

