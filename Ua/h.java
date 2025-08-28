package ua;

import net.daum.android.cafe.activity.myhome.adapter.MyCafeAdapter.Type;

public abstract class h {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[MyCafeAdapter.Type.values().length];
        try {
            arr_v[MyCafeAdapter.Type.FavCafeHeader.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[MyCafeAdapter.Type.MyCafeHeader.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[MyCafeAdapter.Type.NoFavCafeHeader.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[MyCafeAdapter.Type.CafeItem.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        h.$EnumSwitchMapping$0 = arr_v;
    }
}

