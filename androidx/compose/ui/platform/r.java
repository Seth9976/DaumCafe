package androidx.compose.ui.platform;

import android.content.ClipData;
import android.content.ClipDescription;
import android.text.Annotation;
import android.text.SpannableString;
import android.text.Spanned;
import androidx.compose.ui.text.S;
import androidx.compose.ui.text.g;
import androidx.compose.ui.text.i;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;

public abstract class r {
    public static final i convertToAnnotatedString(CharSequence charSequence0) {
        if(charSequence0 == null) {
            return null;
        }
        if(!(charSequence0 instanceof Spanned)) {
            return new i(charSequence0.toString(), null, null, 6, null);
        }
        Annotation[] arr_annotation = (Annotation[])((Spanned)charSequence0).getSpans(0, charSequence0.length(), Annotation.class);
        ArrayList arrayList0 = new ArrayList();
        int v1 = b0.getLastIndex(arr_annotation);
        if(v1 >= 0) {
            for(int v = 0; true; ++v) {
                Annotation annotation0 = arr_annotation[v];
                if(A.areEqual(annotation0.getKey(), "androidx.compose.text.SpanStyle")) {
                    int v2 = ((Spanned)charSequence0).getSpanStart(annotation0);
                    int v3 = ((Spanned)charSequence0).getSpanEnd(annotation0);
                    arrayList0.add(new g(new z0(annotation0.getValue()).decodeSpanStyle(), v2, v3));
                }
                if(v == v1) {
                    break;
                }
            }
        }
        return new i(charSequence0.toString(), arrayList0, null, 4, null);
    }

    public static final CharSequence convertToCharSequence(i i0) {
        if(i0.getSpanStyles().isEmpty()) {
            return i0.getText();
        }
        CharSequence charSequence0 = new SpannableString(i0.getText());
        G0 g00 = new G0();
        List list0 = i0.getSpanStyles();
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            g g0 = (g)list0.get(v1);
            g00.reset();
            g00.encode(((S)g0.component1()));
            ((SpannableString)charSequence0).setSpan(new Annotation("androidx.compose.text.SpanStyle", g00.encodedString()), g0.component2(), g0.component3(), 33);
        }
        return charSequence0;
    }

    public static final v0 toClipEntry(ClipData clipData0) {
        return new v0(clipData0);
    }

    public static final w0 toClipMetadata(ClipDescription clipDescription0) {
        return new w0(clipDescription0);
    }
}

