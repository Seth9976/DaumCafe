package net.daum.android.cafe.push;

import net.daum.android.cafe.model.push.PushGroup;

public abstract class c {
    public static final int[] $EnumSwitchMapping$0;
    public static final int[] $EnumSwitchMapping$1;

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
            arr_v[DownloadState.Clear.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[DownloadState.FailNoSpaceError.ordinal()] = 6;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        c.$EnumSwitchMapping$0 = arr_v;
        int[] arr_v1 = new int[PushGroup.values().length];
        try {
            arr_v1[PushGroup.FEED.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[PushGroup.CAFE.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[PushGroup.CHAT.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[PushGroup.SCHEDULE.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[PushGroup.APP_SCHEME.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[PushGroup.OTABLE_NEW_POST.ordinal()] = 6;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[PushGroup.NEW_COMMENT.ordinal()] = 7;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        c.$EnumSwitchMapping$1 = arr_v1;
    }
}

