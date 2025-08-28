package androidx.annotation;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.f;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000B"}, d2 = {"androidx/annotation/RestrictTo$Scope", "", "Landroidx/annotation/RestrictTo$Scope;", "<init>", "(Ljava/lang/String;I)V", "LIBRARY", "LIBRARY_GROUP", "LIBRARY_GROUP_PREFIX", "GROUP_ID", "TESTS", "SUBCLASSES", "annotation"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class RestrictTo.Scope extends Enum {
    private static final a $ENTRIES;
    private static final RestrictTo.Scope[] $VALUES;
    @f
    public static final enum RestrictTo.Scope GROUP_ID;
    public static final enum RestrictTo.Scope LIBRARY;
    public static final enum RestrictTo.Scope LIBRARY_GROUP;
    public static final enum RestrictTo.Scope LIBRARY_GROUP_PREFIX;
    public static final enum RestrictTo.Scope SUBCLASSES;
    public static final enum RestrictTo.Scope TESTS;

    private static final RestrictTo.Scope[] $values() [...] // Inlined contents

    static {
        RestrictTo.Scope.LIBRARY = new RestrictTo.Scope("LIBRARY", 0);
        RestrictTo.Scope.LIBRARY_GROUP = new RestrictTo.Scope("LIBRARY_GROUP", 1);
        RestrictTo.Scope.LIBRARY_GROUP_PREFIX = new RestrictTo.Scope("LIBRARY_GROUP_PREFIX", 2);
        RestrictTo.Scope.GROUP_ID = new RestrictTo.Scope("GROUP_ID", 3);
        RestrictTo.Scope.TESTS = new RestrictTo.Scope("TESTS", 4);
        RestrictTo.Scope.SUBCLASSES = new RestrictTo.Scope("SUBCLASSES", 5);
        RestrictTo.Scope[] arr_restrictTo$Scope = {RestrictTo.Scope.LIBRARY, RestrictTo.Scope.LIBRARY_GROUP, RestrictTo.Scope.LIBRARY_GROUP_PREFIX, RestrictTo.Scope.GROUP_ID, RestrictTo.Scope.TESTS, RestrictTo.Scope.SUBCLASSES};
        RestrictTo.Scope.$VALUES = arr_restrictTo$Scope;
        A.checkNotNullParameter(arr_restrictTo$Scope, "entries");
        RestrictTo.Scope.$ENTRIES = new EnumEntriesList(arr_restrictTo$Scope);
    }

    private RestrictTo.Scope(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return RestrictTo.Scope.$ENTRIES;
    }

    public static RestrictTo.Scope valueOf(String s) {
        return (RestrictTo.Scope)Enum.valueOf(RestrictTo.Scope.class, s);
    }

    public static RestrictTo.Scope[] values() {
        return (RestrictTo.Scope[])RestrictTo.Scope.$VALUES.clone();
    }
}

