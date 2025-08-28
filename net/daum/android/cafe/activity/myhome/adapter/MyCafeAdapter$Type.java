package net.daum.android.cafe.activity.myhome.adapter;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.Z0;
import ua.g;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u000B\b\u0086\u0081\u0002\u0018\u0000 \u000F2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000FB\u001D\b\u0002\u0012\b\b\u0002\u0010\u0002\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0004\u0010\nj\u0002\b\u000Bj\u0002\b\fj\u0002\b\rj\u0002\b\u000E¨\u0006\u0010"}, d2 = {"Lnet/daum/android/cafe/activity/myhome/adapter/MyCafeAdapter$Type;", "", "resId", "", "isEdit", "", "<init>", "(Ljava/lang/String;IIZ)V", "getResId", "()I", "()Z", "FavCafeHeader", "NoFavCafeHeader", "MyCafeHeader", "CafeItem", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class MyCafeAdapter.Type extends Enum {
    private static final a $ENTRIES;
    private static final MyCafeAdapter.Type[] $VALUES;
    public static final enum MyCafeAdapter.Type CafeItem;
    public static final g Companion;
    public static final enum MyCafeAdapter.Type FavCafeHeader;
    public static final enum MyCafeAdapter.Type MyCafeHeader;
    public static final enum MyCafeAdapter.Type NoFavCafeHeader;
    private final boolean isEdit;
    private final int resId;

    private static final MyCafeAdapter.Type[] $values() [...] // Inlined contents

    static {
        MyCafeAdapter.Type.FavCafeHeader = new MyCafeAdapter.Type("FavCafeHeader", 0, Z0.MyCafeItemView_section_title_favorite, true);
        MyCafeAdapter.Type.NoFavCafeHeader = new MyCafeAdapter.Type("NoFavCafeHeader", 1, 0, false, 3, null);
        MyCafeAdapter.Type.MyCafeHeader = new MyCafeAdapter.Type("MyCafeHeader", 2, Z0.MyCafeItemView_section_title_all, false, 2, null);
        MyCafeAdapter.Type.CafeItem = new MyCafeAdapter.Type("CafeItem", 3, 0, false, 3, null);
        MyCafeAdapter.Type[] arr_myCafeAdapter$Type = {MyCafeAdapter.Type.FavCafeHeader, MyCafeAdapter.Type.NoFavCafeHeader, MyCafeAdapter.Type.MyCafeHeader, MyCafeAdapter.Type.CafeItem};
        MyCafeAdapter.Type.$VALUES = arr_myCafeAdapter$Type;
        A.checkNotNullParameter(arr_myCafeAdapter$Type, "entries");
        MyCafeAdapter.Type.$ENTRIES = new EnumEntriesList(arr_myCafeAdapter$Type);
        MyCafeAdapter.Type.Companion = new g(null);
    }

    private MyCafeAdapter.Type(String s, int v, int v1, boolean z) {
        super(s, v);
        this.resId = v1;
        this.isEdit = z;
    }

    public MyCafeAdapter.Type(String s, int v, int v1, boolean z, int v2, s s1) {
        if((v2 & 1) != 0) {
            v1 = -1;
        }
        if((v2 & 2) != 0) {
            z = false;
        }
        this(s, v, v1, z);
    }

    public static a getEntries() {
        return MyCafeAdapter.Type.$ENTRIES;
    }

    public final int getResId() {
        return this.resId;
    }

    public final boolean isEdit() {
        return this.isEdit;
    }

    public static MyCafeAdapter.Type valueOf(String s) {
        return (MyCafeAdapter.Type)Enum.valueOf(MyCafeAdapter.Type.class, s);
    }

    public static MyCafeAdapter.Type[] values() {
        return (MyCafeAdapter.Type[])MyCafeAdapter.Type.$VALUES.clone();
    }
}

