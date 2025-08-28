package kotlin.io;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lkotlin/io/FileWalkDirection;", "", "<init>", "(Ljava/lang/String;I)V", "TOP_DOWN", "BOTTOM_UP", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class FileWalkDirection extends Enum {
    private static final a $ENTRIES;
    private static final FileWalkDirection[] $VALUES;
    public static final enum FileWalkDirection BOTTOM_UP;
    public static final enum FileWalkDirection TOP_DOWN;

    private static final FileWalkDirection[] $values() [...] // Inlined contents

    static {
        FileWalkDirection.TOP_DOWN = new FileWalkDirection("TOP_DOWN", 0);
        FileWalkDirection.BOTTOM_UP = new FileWalkDirection("BOTTOM_UP", 1);
        FileWalkDirection[] arr_fileWalkDirection = {FileWalkDirection.TOP_DOWN, FileWalkDirection.BOTTOM_UP};
        FileWalkDirection.$VALUES = arr_fileWalkDirection;
        A.checkNotNullParameter(arr_fileWalkDirection, "entries");
        FileWalkDirection.$ENTRIES = new EnumEntriesList(arr_fileWalkDirection);
    }

    private FileWalkDirection(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return FileWalkDirection.$ENTRIES;
    }

    public static FileWalkDirection valueOf(String s) {
        return (FileWalkDirection)Enum.valueOf(FileWalkDirection.class, s);
    }

    public static FileWalkDirection[] values() {
        return (FileWalkDirection[])FileWalkDirection.$VALUES.clone();
    }
}

