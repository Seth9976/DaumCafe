package net.daum.android.cafe.activity.write.article.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/activity/write/article/data/WriteType;", "", "<init>", "(Ljava/lang/String;I)V", "Write", "Modify", "Reply", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class WriteType extends Enum {
    private static final a $ENTRIES;
    private static final WriteType[] $VALUES;
    public static final enum WriteType Modify;
    public static final enum WriteType Reply;
    public static final enum WriteType Write;

    private static final WriteType[] $values() [...] // Inlined contents

    static {
        WriteType.Write = new WriteType("Write", 0);
        WriteType.Modify = new WriteType("Modify", 1);
        WriteType.Reply = new WriteType("Reply", 2);
        WriteType[] arr_writeType = {WriteType.Write, WriteType.Modify, WriteType.Reply};
        WriteType.$VALUES = arr_writeType;
        A.checkNotNullParameter(arr_writeType, "entries");
        WriteType.$ENTRIES = new EnumEntriesList(arr_writeType);
    }

    private WriteType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return WriteType.$ENTRIES;
    }

    public static WriteType valueOf(String s) {
        return (WriteType)Enum.valueOf(WriteType.class, s);
    }

    public static WriteType[] values() {
        return (WriteType[])WriteType.$VALUES.clone();
    }
}

