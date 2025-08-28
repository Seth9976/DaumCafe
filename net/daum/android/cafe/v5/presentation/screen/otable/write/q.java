package net.daum.android.cafe.v5.presentation.screen.otable.write;

import net.daum.android.cafe.v5.presentation.screen.otable.write.grammarcheck.GrammarCheckEvent;

public abstract class q {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[GrammarCheckEvent.values().length];
        try {
            arr_v[GrammarCheckEvent.NoGrammarError.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[GrammarCheckEvent.GrammarCheckFail.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[GrammarCheckEvent.RevisionDone.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        q.$EnumSwitchMapping$0 = arr_v;
    }
}

