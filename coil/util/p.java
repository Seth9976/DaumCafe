package coil.util;

import android.widget.ImageView.ScaleType;
import coil.decode.DataSource;
import coil.size.Scale;

public abstract class p {
    public static final int[] $EnumSwitchMapping$0;
    public static final int[] $EnumSwitchMapping$1;
    public static final int[] $EnumSwitchMapping$2;

    static {
        int[] arr_v = new int[DataSource.values().length];
        try {
            arr_v[DataSource.MEMORY_CACHE.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[DataSource.MEMORY.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[DataSource.DISK.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[DataSource.NETWORK.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        p.$EnumSwitchMapping$0 = arr_v;
        int[] arr_v1 = new int[ImageView.ScaleType.values().length];
        try {
            arr_v1[ImageView.ScaleType.FIT_START.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[ImageView.ScaleType.FIT_CENTER.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[ImageView.ScaleType.FIT_END.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        p.$EnumSwitchMapping$1 = arr_v1;
        int[] arr_v2 = new int[Scale.values().length];
        try {
            arr_v2[Scale.FILL.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v2[Scale.FIT.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        p.$EnumSwitchMapping$2 = arr_v2;
    }
}

