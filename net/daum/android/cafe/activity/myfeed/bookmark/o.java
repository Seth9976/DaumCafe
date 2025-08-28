package net.daum.android.cafe.activity.myfeed.bookmark;

import net.daum.android.cafe.activity.myfeed.state.LoadingStatus;

public abstract class o {
    public static final int[] $EnumSwitchMapping$0;
    public static final int[] $EnumSwitchMapping$1;
    public static final int[] $EnumSwitchMapping$2;
    public static final int[] $EnumSwitchMapping$3;
    public static final int[] $EnumSwitchMapping$4;

    static {
        int[] arr_v = new int[LoadingStatus.values().length];
        try {
            arr_v[LoadingStatus.Idle.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[LoadingStatus.LoadInit.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[LoadingStatus.LoadInitError.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[LoadingStatus.LoadMore.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[LoadingStatus.LoadMoreError.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        o.$EnumSwitchMapping$0 = arr_v;
        int[] arr_v1 = new int[ActionFailure.values().length];
        try {
            arr_v1[ActionFailure.SelectedLimitOver.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[ActionFailure.MaxPined.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[ActionFailure.PinAddFailure.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[ActionFailure.PinRemoveFailure.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[ActionFailure.CleaningFailure.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[ActionFailure.FailureDeleteSelected.ordinal()] = 6;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        o.$EnumSwitchMapping$1 = arr_v1;
        int[] arr_v2 = new int[PinApiSuccess.values().length];
        try {
            arr_v2[PinApiSuccess.PinAdded.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v2[PinApiSuccess.PinRemoved.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        o.$EnumSwitchMapping$2 = arr_v2;
        int[] arr_v3 = new int[DeleteApiSuccess.values().length];
        try {
            arr_v3[DeleteApiSuccess.RemoveAllInvalid.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v3[DeleteApiSuccess.ReleaseSelected.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        o.$EnumSwitchMapping$3 = arr_v3;
        int[] arr_v4 = new int[ConfirmType.values().length];
        try {
            arr_v4[ConfirmType.DeletedArticleClicked.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v4[ConfirmType.ReleaseBtn.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        o.$EnumSwitchMapping$4 = arr_v4;
    }
}

