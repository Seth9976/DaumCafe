package net.daum.android.cafe.v5.presentation.screen.ocafe;

import net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.OcafeMainNavigationAction;

public abstract class g {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[OcafeMainNavigationAction.values().length];
        try {
            arr_v[OcafeMainNavigationAction.CreateTable.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[OcafeMainNavigationAction.OpenOcafeDrawer.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[OcafeMainNavigationAction.GoSearch.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[OcafeMainNavigationAction.ClearDataStore.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[OcafeMainNavigationAction.GoToTableNumber.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[OcafeMainNavigationAction.GoShotSearch.ordinal()] = 6;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[OcafeMainNavigationAction.SetCreateTableLimitTotal.ordinal()] = 7;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[OcafeMainNavigationAction.SetCreateTableLimitDaily.ordinal()] = 8;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[OcafeMainNavigationAction.SetCreateTableLimitUnlimited.ordinal()] = 9;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[OcafeMainNavigationAction.GoTableExplore.ordinal()] = 10;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[OcafeMainNavigationAction.WriteFirst.ordinal()] = 11;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        g.$EnumSwitchMapping$0 = arr_v;
    }
}

