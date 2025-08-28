package net.daum.android.cafe.download;

import net.daum.android.cafe.push.DownloadState;

public abstract class b {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[DownloadState.values().length];
        try {
            arr_v[DownloadState.Queued.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[DownloadState.Progress.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[DownloadState.Success.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[DownloadState.Failure.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[DownloadState.FailNoSpaceError.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[DownloadState.Clear.ordinal()] = 6;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        b.$EnumSwitchMapping$0 = arr_v;
    }
}

