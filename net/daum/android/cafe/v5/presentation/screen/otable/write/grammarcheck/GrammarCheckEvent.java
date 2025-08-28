package net.daum.android.cafe.v5.presentation.screen.otable.write.grammarcheck;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/write/grammarcheck/GrammarCheckEvent;", "", "<init>", "(Ljava/lang/String;I)V", "NoGrammarError", "GrammarCheckFail", "RevisionDone", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class GrammarCheckEvent extends Enum {
    private static final a $ENTRIES;
    private static final GrammarCheckEvent[] $VALUES;
    public static final enum GrammarCheckEvent GrammarCheckFail;
    public static final enum GrammarCheckEvent NoGrammarError;
    public static final enum GrammarCheckEvent RevisionDone;

    private static final GrammarCheckEvent[] $values() [...] // Inlined contents

    static {
        GrammarCheckEvent.NoGrammarError = new GrammarCheckEvent("NoGrammarError", 0);
        GrammarCheckEvent.GrammarCheckFail = new GrammarCheckEvent("GrammarCheckFail", 1);
        GrammarCheckEvent.RevisionDone = new GrammarCheckEvent("RevisionDone", 2);
        GrammarCheckEvent[] arr_grammarCheckEvent = {GrammarCheckEvent.NoGrammarError, GrammarCheckEvent.GrammarCheckFail, GrammarCheckEvent.RevisionDone};
        GrammarCheckEvent.$VALUES = arr_grammarCheckEvent;
        A.checkNotNullParameter(arr_grammarCheckEvent, "entries");
        GrammarCheckEvent.$ENTRIES = new EnumEntriesList(arr_grammarCheckEvent);
    }

    private GrammarCheckEvent(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return GrammarCheckEvent.$ENTRIES;
    }

    public static GrammarCheckEvent valueOf(String s) {
        return (GrammarCheckEvent)Enum.valueOf(GrammarCheckEvent.class, s);
    }

    public static GrammarCheckEvent[] values() {
        return (GrammarCheckEvent[])GrammarCheckEvent.$VALUES.clone();
    }
}

