package net.daum.android.cafe.v5.presentation.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/DisplayErrorMethod;", "", "<init>", "(Ljava/lang/String;I)V", "Alert", "Toast", "None", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class DisplayErrorMethod extends Enum {
    private static final a $ENTRIES;
    private static final DisplayErrorMethod[] $VALUES;
    public static final enum DisplayErrorMethod Alert;
    public static final enum DisplayErrorMethod None;
    public static final enum DisplayErrorMethod Toast;

    private static final DisplayErrorMethod[] $values() [...] // Inlined contents

    static {
        DisplayErrorMethod.Alert = new DisplayErrorMethod("Alert", 0);
        DisplayErrorMethod.Toast = new DisplayErrorMethod("Toast", 1);
        DisplayErrorMethod.None = new DisplayErrorMethod("None", 2);
        DisplayErrorMethod[] arr_displayErrorMethod = {DisplayErrorMethod.Alert, DisplayErrorMethod.Toast, DisplayErrorMethod.None};
        DisplayErrorMethod.$VALUES = arr_displayErrorMethod;
        A.checkNotNullParameter(arr_displayErrorMethod, "entries");
        DisplayErrorMethod.$ENTRIES = new EnumEntriesList(arr_displayErrorMethod);
    }

    private DisplayErrorMethod(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return DisplayErrorMethod.$ENTRIES;
    }

    public static DisplayErrorMethod valueOf(String s) {
        return (DisplayErrorMethod)Enum.valueOf(DisplayErrorMethod.class, s);
    }

    public static DisplayErrorMethod[] values() {
        return (DisplayErrorMethod[])DisplayErrorMethod.$VALUES.clone();
    }
}

