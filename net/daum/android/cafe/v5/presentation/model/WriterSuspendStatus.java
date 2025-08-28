package net.daum.android.cafe.v5.presentation.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001A\u00020\u0000j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/WriterSuspendStatus;", "", "<init>", "(Ljava/lang/String;I)V", "SUSPENDED", "NORMAL", "toggle", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class WriterSuspendStatus extends Enum {
    private static final a $ENTRIES;
    private static final WriterSuspendStatus[] $VALUES;
    public static final enum WriterSuspendStatus NORMAL;
    public static final enum WriterSuspendStatus SUSPENDED;

    private static final WriterSuspendStatus[] $values() [...] // Inlined contents

    static {
        WriterSuspendStatus.SUSPENDED = new WriterSuspendStatus("SUSPENDED", 0);
        WriterSuspendStatus.NORMAL = new WriterSuspendStatus("NORMAL", 1);
        WriterSuspendStatus[] arr_writerSuspendStatus = {WriterSuspendStatus.SUSPENDED, WriterSuspendStatus.NORMAL};
        WriterSuspendStatus.$VALUES = arr_writerSuspendStatus;
        A.checkNotNullParameter(arr_writerSuspendStatus, "entries");
        WriterSuspendStatus.$ENTRIES = new EnumEntriesList(arr_writerSuspendStatus);
    }

    private WriterSuspendStatus(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return WriterSuspendStatus.$ENTRIES;
    }

    public final WriterSuspendStatus toggle() {
        return this == WriterSuspendStatus.SUSPENDED ? WriterSuspendStatus.NORMAL : WriterSuspendStatus.SUSPENDED;
    }

    public static WriterSuspendStatus valueOf(String s) {
        return (WriterSuspendStatus)Enum.valueOf(WriterSuspendStatus.class, s);
    }

    public static WriterSuspendStatus[] values() {
        return (WriterSuspendStatus[])WriterSuspendStatus.$VALUES.clone();
    }
}

