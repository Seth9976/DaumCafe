package net.daum.android.cafe.v5.presentation.screen.otable.post;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000E\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000B"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/post/OpenPostItemType;", "", "item", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getItem", "()Ljava/lang/String;", "ORIGIN", "LINKED", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OpenPostItemType extends Enum {
    private static final a $ENTRIES;
    private static final OpenPostItemType[] $VALUES;
    public static final k Companion;
    public static final enum OpenPostItemType LINKED;
    public static final enum OpenPostItemType ORIGIN;
    private final String item;

    private static final OpenPostItemType[] $values() [...] // Inlined contents

    static {
        OpenPostItemType.ORIGIN = new OpenPostItemType("ORIGIN", 0, "origin");
        OpenPostItemType.LINKED = new OpenPostItemType("LINKED", 1, "linked");
        OpenPostItemType[] arr_openPostItemType = {OpenPostItemType.ORIGIN, OpenPostItemType.LINKED};
        OpenPostItemType.$VALUES = arr_openPostItemType;
        A.checkNotNullParameter(arr_openPostItemType, "entries");
        OpenPostItemType.$ENTRIES = new EnumEntriesList(arr_openPostItemType);
        OpenPostItemType.Companion = new k(null);
    }

    private OpenPostItemType(String s, int v, String s1) {
        super(s, v);
        this.item = s1;
    }

    public static a getEntries() {
        return OpenPostItemType.$ENTRIES;
    }

    public final String getItem() {
        return this.item;
    }

    public static OpenPostItemType valueOf(String s) {
        return (OpenPostItemType)Enum.valueOf(OpenPostItemType.class, s);
    }

    public static OpenPostItemType[] values() {
        return (OpenPostItemType[])OpenPostItemType.$VALUES.clone();
    }
}

