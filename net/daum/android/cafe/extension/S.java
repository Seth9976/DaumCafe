package net.daum.android.cafe.extension;

import android.text.TextUtils.TruncateAt;
import android.widget.EditText;
import kotlin.jvm.internal.A;

public abstract class s {
    public static final void applyHintTextSize(EditText editText0, CharSequence charSequence0, int v) {
        A.checkNotNullParameter(editText0, "<this>");
        A.checkNotNullParameter(charSequence0, "s");
        s.applyHintTextSize$default(editText0, charSequence0, v, 0.0f, 0, 0.0f, 28, null);
    }

    public static final void applyHintTextSize(EditText editText0, CharSequence charSequence0, int v, float f) {
        A.checkNotNullParameter(editText0, "<this>");
        A.checkNotNullParameter(charSequence0, "s");
        s.applyHintTextSize$default(editText0, charSequence0, v, f, 0, 0.0f, 24, null);
    }

    public static final void applyHintTextSize(EditText editText0, CharSequence charSequence0, int v, float f, int v1) {
        A.checkNotNullParameter(editText0, "<this>");
        A.checkNotNullParameter(charSequence0, "s");
        s.applyHintTextSize$default(editText0, charSequence0, v, f, v1, 0.0f, 16, null);
    }

    public static final void applyHintTextSize(EditText editText0, CharSequence charSequence0, int v, float f, int v1, float f1) {
        A.checkNotNullParameter(editText0, "<this>");
        A.checkNotNullParameter(charSequence0, "s");
        if(charSequence0.length() == 0) {
            editText0.setTextSize(2, f);
            editText0.setHint(v);
            editText0.setMaxLines(1);
            editText0.setEllipsize(TextUtils.TruncateAt.END);
            return;
        }
        editText0.setTextSize(2, f1);
        editText0.setHint("");
        editText0.setMaxLines(v1);
        editText0.setEllipsize(null);
    }

    public static void applyHintTextSize$default(EditText editText0, CharSequence charSequence0, int v, float f, int v1, float f1, int v2, Object object0) {
        if((v2 & 4) != 0) {
            f = 12.0f;
        }
        if((v2 & 8) != 0) {
            v1 = 5;
        }
        if((v2 & 16) != 0) {
            f1 = 14.0f;
        }
        s.applyHintTextSize(editText0, charSequence0, v, f, v1, f1);
    }
}

