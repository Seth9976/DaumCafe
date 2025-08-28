package androidx.compose.foundation.text;

import androidx.compose.ui.text.e;

public abstract class q {
    public static final String INLINE_CONTENT_TAG = "androidx.compose.foundation.text.inlineContent";

    public static final void appendInlineContent(e e0, String s, String s1) {
        if(s1.length() <= 0) {
            throw new IllegalArgumentException("alternateText can\'t be an empty string.");
        }
        e0.pushStringAnnotation("androidx.compose.foundation.text.inlineContent", s);
        e0.append(s1);
        e0.pop();
    }

    public static void appendInlineContent$default(e e0, String s, String s1, int v, Object object0) {
        if((v & 2) != 0) {
            s1 = "\uFFFD";
        }
        q.appendInlineContent(e0, s, s1);
    }
}

