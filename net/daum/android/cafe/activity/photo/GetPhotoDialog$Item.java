package net.daum.android.cafe.activity.photo;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/activity/photo/GetPhotoDialog$Item;", "", "<init>", "(Ljava/lang/String;I)V", "PICK", "DELETE", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class GetPhotoDialog.Item extends Enum {
    private static final a $ENTRIES;
    private static final GetPhotoDialog.Item[] $VALUES;
    public static final d Companion;
    public static final enum GetPhotoDialog.Item DELETE;
    public static final enum GetPhotoDialog.Item PICK;

    private static final GetPhotoDialog.Item[] $values() [...] // Inlined contents

    static {
        GetPhotoDialog.Item.PICK = new GetPhotoDialog.Item("PICK", 0);
        GetPhotoDialog.Item.DELETE = new GetPhotoDialog.Item("DELETE", 1);
        GetPhotoDialog.Item[] arr_getPhotoDialog$Item = {GetPhotoDialog.Item.PICK, GetPhotoDialog.Item.DELETE};
        GetPhotoDialog.Item.$VALUES = arr_getPhotoDialog$Item;
        A.checkNotNullParameter(arr_getPhotoDialog$Item, "entries");
        GetPhotoDialog.Item.$ENTRIES = new EnumEntriesList(arr_getPhotoDialog$Item);
        GetPhotoDialog.Item.Companion = new d(null);
    }

    private GetPhotoDialog.Item(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return GetPhotoDialog.Item.$ENTRIES;
    }

    public static GetPhotoDialog.Item valueOf(String s) {
        return (GetPhotoDialog.Item)Enum.valueOf(GetPhotoDialog.Item.class, s);
    }

    public static GetPhotoDialog.Item[] values() {
        return (GetPhotoDialog.Item[])GetPhotoDialog.Item.$VALUES.clone();
    }
}

