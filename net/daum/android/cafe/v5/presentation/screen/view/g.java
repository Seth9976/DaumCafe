package net.daum.android.cafe.v5.presentation.screen.view;

import android.text.InputFilter;
import android.text.Spanned;
import kotlin.jvm.internal.A;

public final class g implements InputFilter {
    public static final int $stable;

    public g() {
        super();
    }

    @Override  // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence0, int v, int v1, Spanned spanned0, int v2, int v3) {
        A.checkNotNullParameter(charSequence0, "source");
        while(v < v1) {
            switch(Character.getType(charSequence0.charAt(v))) {
                case 19: 
                case 28: {
                    return "";
                }
            }
            ++v;
        }
        return null;
    }
}

