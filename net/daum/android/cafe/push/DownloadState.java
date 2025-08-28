package net.daum.android.cafe.push;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/push/DownloadState;", "", "<init>", "(Ljava/lang/String;I)V", "Queued", "Progress", "Success", "Failure", "FailNoSpaceError", "Clear", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class DownloadState extends Enum {
    private static final a $ENTRIES;
    private static final DownloadState[] $VALUES;
    public static final enum DownloadState Clear;
    public static final enum DownloadState FailNoSpaceError;
    public static final enum DownloadState Failure;
    public static final enum DownloadState Progress;
    public static final enum DownloadState Queued;
    public static final enum DownloadState Success;

    private static final DownloadState[] $values() [...] // Inlined contents

    static {
        DownloadState.Queued = new DownloadState("Queued", 0);
        DownloadState.Progress = new DownloadState("Progress", 1);
        DownloadState.Success = new DownloadState("Success", 2);
        DownloadState.Failure = new DownloadState("Failure", 3);
        DownloadState.FailNoSpaceError = new DownloadState("FailNoSpaceError", 4);
        DownloadState.Clear = new DownloadState("Clear", 5);
        DownloadState[] arr_downloadState = {DownloadState.Queued, DownloadState.Progress, DownloadState.Success, DownloadState.Failure, DownloadState.FailNoSpaceError, DownloadState.Clear};
        DownloadState.$VALUES = arr_downloadState;
        A.checkNotNullParameter(arr_downloadState, "entries");
        DownloadState.$ENTRIES = new EnumEntriesList(arr_downloadState);
    }

    private DownloadState(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return DownloadState.$ENTRIES;
    }

    public static DownloadState valueOf(String s) {
        return (DownloadState)Enum.valueOf(DownloadState.class, s);
    }

    public static DownloadState[] values() {
        return (DownloadState[])DownloadState.$VALUES.clone();
    }
}

