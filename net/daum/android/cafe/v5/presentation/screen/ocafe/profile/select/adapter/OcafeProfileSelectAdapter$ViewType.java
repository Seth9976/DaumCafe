package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.select.adapter;

import gd.h;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/select/adapter/OcafeProfileSelectAdapter$ViewType;", "", "<init>", "(Ljava/lang/String;I)V", "ITEM", "NEW", "DISABLED", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeProfileSelectAdapter.ViewType extends Enum {
    private static final a $ENTRIES;
    private static final OcafeProfileSelectAdapter.ViewType[] $VALUES;
    public static final h Companion;
    public static final enum OcafeProfileSelectAdapter.ViewType DISABLED;
    public static final enum OcafeProfileSelectAdapter.ViewType ITEM;
    public static final enum OcafeProfileSelectAdapter.ViewType NEW;

    private static final OcafeProfileSelectAdapter.ViewType[] $values() [...] // Inlined contents

    static {
        OcafeProfileSelectAdapter.ViewType.ITEM = new OcafeProfileSelectAdapter.ViewType("ITEM", 0);
        OcafeProfileSelectAdapter.ViewType.NEW = new OcafeProfileSelectAdapter.ViewType("NEW", 1);
        OcafeProfileSelectAdapter.ViewType.DISABLED = new OcafeProfileSelectAdapter.ViewType("DISABLED", 2);
        OcafeProfileSelectAdapter.ViewType[] arr_ocafeProfileSelectAdapter$ViewType = {OcafeProfileSelectAdapter.ViewType.ITEM, OcafeProfileSelectAdapter.ViewType.NEW, OcafeProfileSelectAdapter.ViewType.DISABLED};
        OcafeProfileSelectAdapter.ViewType.$VALUES = arr_ocafeProfileSelectAdapter$ViewType;
        A.checkNotNullParameter(arr_ocafeProfileSelectAdapter$ViewType, "entries");
        OcafeProfileSelectAdapter.ViewType.$ENTRIES = new EnumEntriesList(arr_ocafeProfileSelectAdapter$ViewType);
        OcafeProfileSelectAdapter.ViewType.Companion = new h(null);
    }

    private OcafeProfileSelectAdapter.ViewType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return OcafeProfileSelectAdapter.ViewType.$ENTRIES;
    }

    public static OcafeProfileSelectAdapter.ViewType valueOf(String s) {
        return (OcafeProfileSelectAdapter.ViewType)Enum.valueOf(OcafeProfileSelectAdapter.ViewType.class, s);
    }

    public static OcafeProfileSelectAdapter.ViewType[] values() {
        return (OcafeProfileSelectAdapter.ViewType[])OcafeProfileSelectAdapter.ViewType.$VALUES.clone();
    }
}

