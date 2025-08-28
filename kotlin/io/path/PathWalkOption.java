package kotlin.io.path;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lkotlin/io/path/PathWalkOption;", "", "<init>", "(Ljava/lang/String;I)V", "INCLUDE_DIRECTORIES", "BREADTH_FIRST", "FOLLOW_LINKS", "kotlin-stdlib-jdk7"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PathWalkOption extends Enum {
    private static final a $ENTRIES;
    private static final PathWalkOption[] $VALUES;
    public static final enum PathWalkOption BREADTH_FIRST;
    public static final enum PathWalkOption FOLLOW_LINKS;
    public static final enum PathWalkOption INCLUDE_DIRECTORIES;

    private static final PathWalkOption[] $values() [...] // Inlined contents

    static {
        PathWalkOption.INCLUDE_DIRECTORIES = new PathWalkOption("INCLUDE_DIRECTORIES", 0);
        PathWalkOption.BREADTH_FIRST = new PathWalkOption("BREADTH_FIRST", 1);
        PathWalkOption.FOLLOW_LINKS = new PathWalkOption("FOLLOW_LINKS", 2);
        PathWalkOption[] arr_pathWalkOption = {PathWalkOption.INCLUDE_DIRECTORIES, PathWalkOption.BREADTH_FIRST, PathWalkOption.FOLLOW_LINKS};
        PathWalkOption.$VALUES = arr_pathWalkOption;
        A.checkNotNullParameter(arr_pathWalkOption, "entries");
        PathWalkOption.$ENTRIES = new EnumEntriesList(arr_pathWalkOption);
    }

    private PathWalkOption(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return PathWalkOption.$ENTRIES;
    }

    public static PathWalkOption valueOf(String s) {
        return (PathWalkOption)Enum.valueOf(PathWalkOption.class, s);
    }

    public static PathWalkOption[] values() {
        return (PathWalkOption[])PathWalkOption.$VALUES.clone();
    }
}

