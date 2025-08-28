package net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000E\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000Bj\u0002\b\fj\u0002\b\rj\u0002\b\u000E¨\u0006\u000F"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/main/composable/OcafeMainNavigationAction;", "", "<init>", "(Ljava/lang/String;I)V", "CreateTable", "OpenOcafeDrawer", "GoSearch", "ClearDataStore", "GoToTableNumber", "GoShotSearch", "SetCreateTableLimitTotal", "SetCreateTableLimitDaily", "SetCreateTableLimitUnlimited", "GoTableExplore", "WriteFirst", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeMainNavigationAction extends Enum {
    private static final a $ENTRIES;
    private static final OcafeMainNavigationAction[] $VALUES;
    public static final enum OcafeMainNavigationAction ClearDataStore;
    public static final enum OcafeMainNavigationAction CreateTable;
    public static final enum OcafeMainNavigationAction GoSearch;
    public static final enum OcafeMainNavigationAction GoShotSearch;
    public static final enum OcafeMainNavigationAction GoTableExplore;
    public static final enum OcafeMainNavigationAction GoToTableNumber;
    public static final enum OcafeMainNavigationAction OpenOcafeDrawer;
    public static final enum OcafeMainNavigationAction SetCreateTableLimitDaily;
    public static final enum OcafeMainNavigationAction SetCreateTableLimitTotal;
    public static final enum OcafeMainNavigationAction SetCreateTableLimitUnlimited;
    public static final enum OcafeMainNavigationAction WriteFirst;

    private static final OcafeMainNavigationAction[] $values() [...] // Inlined contents

    static {
        OcafeMainNavigationAction.CreateTable = new OcafeMainNavigationAction("CreateTable", 0);
        OcafeMainNavigationAction.OpenOcafeDrawer = new OcafeMainNavigationAction("OpenOcafeDrawer", 1);
        OcafeMainNavigationAction.GoSearch = new OcafeMainNavigationAction("GoSearch", 2);
        OcafeMainNavigationAction.ClearDataStore = new OcafeMainNavigationAction("ClearDataStore", 3);
        OcafeMainNavigationAction.GoToTableNumber = new OcafeMainNavigationAction("GoToTableNumber", 4);
        OcafeMainNavigationAction.GoShotSearch = new OcafeMainNavigationAction("GoShotSearch", 5);
        OcafeMainNavigationAction.SetCreateTableLimitTotal = new OcafeMainNavigationAction("SetCreateTableLimitTotal", 6);
        OcafeMainNavigationAction.SetCreateTableLimitDaily = new OcafeMainNavigationAction("SetCreateTableLimitDaily", 7);
        OcafeMainNavigationAction.SetCreateTableLimitUnlimited = new OcafeMainNavigationAction("SetCreateTableLimitUnlimited", 8);
        OcafeMainNavigationAction.GoTableExplore = new OcafeMainNavigationAction("GoTableExplore", 9);
        OcafeMainNavigationAction.WriteFirst = new OcafeMainNavigationAction("WriteFirst", 10);
        OcafeMainNavigationAction[] arr_ocafeMainNavigationAction = {OcafeMainNavigationAction.CreateTable, OcafeMainNavigationAction.OpenOcafeDrawer, OcafeMainNavigationAction.GoSearch, OcafeMainNavigationAction.ClearDataStore, OcafeMainNavigationAction.GoToTableNumber, OcafeMainNavigationAction.GoShotSearch, OcafeMainNavigationAction.SetCreateTableLimitTotal, OcafeMainNavigationAction.SetCreateTableLimitDaily, OcafeMainNavigationAction.SetCreateTableLimitUnlimited, OcafeMainNavigationAction.GoTableExplore, OcafeMainNavigationAction.WriteFirst};
        OcafeMainNavigationAction.$VALUES = arr_ocafeMainNavigationAction;
        A.checkNotNullParameter(arr_ocafeMainNavigationAction, "entries");
        OcafeMainNavigationAction.$ENTRIES = new EnumEntriesList(arr_ocafeMainNavigationAction);
    }

    private OcafeMainNavigationAction(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return OcafeMainNavigationAction.$ENTRIES;
    }

    public static OcafeMainNavigationAction valueOf(String s) {
        return (OcafeMainNavigationAction)Enum.valueOf(OcafeMainNavigationAction.class, s);
    }

    public static OcafeMainNavigationAction[] values() {
        return (OcafeMainNavigationAction[])OcafeMainNavigationAction.$VALUES.clone();
    }
}

