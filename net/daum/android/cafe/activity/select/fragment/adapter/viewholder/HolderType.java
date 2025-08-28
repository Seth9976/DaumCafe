package net.daum.android.cafe.activity.select.fragment.adapter.viewholder;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000B\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\f\u001A\u00020\rJ\u000E\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\rj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000B¨\u0006\u0012"}, d2 = {"Lnet/daum/android/cafe/activity/select/fragment/adapter/viewholder/HolderType;", "", "<init>", "(Ljava/lang/String;I)V", "Header", "HeaderEnd", "CafeItem", "BoardGroup", "BoardSeperator", "BoardItem", "FavBoardHeaderItem", "FavBoardItem", "getViewType", "", "equal", "", "viewType", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HolderType extends Enum {
    private static final a $ENTRIES;
    private static final HolderType[] $VALUES;
    public static final enum HolderType BoardGroup;
    public static final enum HolderType BoardItem;
    public static final enum HolderType BoardSeperator;
    public static final enum HolderType CafeItem;
    public static final Za.a Companion;
    public static final enum HolderType FavBoardHeaderItem;
    public static final enum HolderType FavBoardItem;
    public static final enum HolderType Header;
    public static final enum HolderType HeaderEnd;

    private static final HolderType[] $values() [...] // Inlined contents

    static {
        HolderType.Header = new HolderType("Header", 0);
        HolderType.HeaderEnd = new HolderType("HeaderEnd", 1);
        HolderType.CafeItem = new HolderType("CafeItem", 2);
        HolderType.BoardGroup = new HolderType("BoardGroup", 3);
        HolderType.BoardSeperator = new HolderType("BoardSeperator", 4);
        HolderType.BoardItem = new HolderType("BoardItem", 5);
        HolderType.FavBoardHeaderItem = new HolderType("FavBoardHeaderItem", 6);
        HolderType.FavBoardItem = new HolderType("FavBoardItem", 7);
        HolderType[] arr_holderType = {HolderType.Header, HolderType.HeaderEnd, HolderType.CafeItem, HolderType.BoardGroup, HolderType.BoardSeperator, HolderType.BoardItem, HolderType.FavBoardHeaderItem, HolderType.FavBoardItem};
        HolderType.$VALUES = arr_holderType;
        A.checkNotNullParameter(arr_holderType, "entries");
        HolderType.$ENTRIES = new EnumEntriesList(arr_holderType);
        HolderType.Companion = new Za.a(null);
    }

    private HolderType(String s, int v) {
        super(s, v);
    }

    public final boolean equal(int v) {
        return this.getViewType() == v;
    }

    public static a getEntries() {
        return HolderType.$ENTRIES;
    }

    public final int getViewType() {
        return this.ordinal();
    }

    public static HolderType valueOf(String s) {
        return (HolderType)Enum.valueOf(HolderType.class, s);
    }

    public static HolderType[] values() {
        return (HolderType[])HolderType.$VALUES.clone();
    }
}

