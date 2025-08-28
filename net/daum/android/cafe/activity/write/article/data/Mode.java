package net.daum.android.cafe.activity.write.article.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/activity/write/article/data/Mode;", "", "<init>", "(Ljava/lang/String;I)V", "UnEditable", "ReadOnly", "Editable", "TitleEditable", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class Mode extends Enum {
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/activity/write/article/data/Mode$Companion;", "", "<init>", "()V", "isNotEditable", "", "mode", "Lnet/daum/android/cafe/activity/write/article/data/Mode;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final boolean isNotEditable(Mode mode0) {
            return Mode.Editable != mode0 && Mode.TitleEditable != mode0;
        }
    }

    private static final a $ENTRIES;
    private static final Mode[] $VALUES;
    public static final Companion Companion;
    public static final enum Mode Editable;
    public static final enum Mode ReadOnly;
    public static final enum Mode TitleEditable;
    public static final enum Mode UnEditable;

    private static final Mode[] $values() [...] // Inlined contents

    static {
        Mode.UnEditable = new Mode("UnEditable", 0);
        Mode.ReadOnly = new Mode("ReadOnly", 1);
        Mode.Editable = new Mode("Editable", 2);
        Mode.TitleEditable = new Mode("TitleEditable", 3);
        Mode[] arr_mode = {Mode.UnEditable, Mode.ReadOnly, Mode.Editable, Mode.TitleEditable};
        Mode.$VALUES = arr_mode;
        A.checkNotNullParameter(arr_mode, "entries");
        Mode.$ENTRIES = new EnumEntriesList(arr_mode);
        Mode.Companion = new Companion(null);
    }

    private Mode(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return Mode.$ENTRIES;
    }

    public static Mode valueOf(String s) {
        return (Mode)Enum.valueOf(Mode.class, s);
    }

    public static Mode[] values() {
        return (Mode[])Mode.$VALUES.clone();
    }
}

