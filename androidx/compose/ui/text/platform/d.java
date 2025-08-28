package androidx.compose.ui.text.platform;

import U7.r;
import V0.u;
import android.text.Spannable;
import android.text.SpannableString;
import androidx.compose.ui.text.I;
import androidx.compose.ui.text.M;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.n;
import androidx.compose.ui.text.platform.extensions.b;
import androidx.compose.ui.text.style.J;
import androidx.compose.ui.text.style.v;
import androidx.compose.ui.text.style.z;
import g0.F;
import g0.e;
import java.util.List;
import kotlin.jvm.internal.A;

public abstract class d {
    public static final c a;

    static {
        d.a = new c();  // 初始化器: Landroid/text/style/CharacterStyle;-><init>()V
    }

    public static final CharSequence createCharSequence(String s, float f, k0 k00, List list0, List list1, e e0, r r0, boolean z) {
        CharSequence charSequence0;
        n n0;
        if(!z || !u.isConfigured()) {
            charSequence0 = s;
        }
        else {
            M m0 = k00.getPlatformStyle();
            if(m0 == null) {
                n0 = null;
            }
            else {
                I i0 = m0.getParagraphStyle();
                n0 = i0 == null ? null : n.box-impl(i0.getEmojiSupportMatch-_3YsG6Y());
            }
            charSequence0 = u.get().process(s, 0, s.length(), 0x7FFFFFFF, ((int)(n0 == null ? false : n.equals-impl0(n0.unbox-impl(), n.Companion.getAll-_3YsG6Y()))));
            A.checkNotNull(charSequence0);
        }
        if(list0.isEmpty() && list1.isEmpty() && A.areEqual(k00.getTextIndent(), J.Companion.getNone()) && F.isUnspecified--R2X_6o(k00.getLineHeight-XSAIIZE())) {
            return charSequence0;
        }
        CharSequence charSequence1 = charSequence0 instanceof Spannable ? ((Spannable)charSequence0) : new SpannableString(charSequence0);
        if(A.areEqual(k00.getTextDecoration(), z.Companion.getUnderline())) {
            androidx.compose.ui.text.platform.extensions.c.setSpan(((Spannable)charSequence1), d.a, 0, s.length());
        }
        if(!d.isIncludeFontPaddingEnabled(k00) || k00.getLineHeightStyle() != null) {
            v v0 = k00.getLineHeightStyle();
            if(v0 == null) {
                v0 = v.Companion.getDefault();
            }
            androidx.compose.ui.text.platform.extensions.c.setLineHeight-KmRG4DE(((Spannable)charSequence1), k00.getLineHeight-XSAIIZE(), f, e0, v0);
        }
        else {
            androidx.compose.ui.text.platform.extensions.c.setLineHeight-r9BaKPg(((Spannable)charSequence1), k00.getLineHeight-XSAIIZE(), f, e0);
        }
        androidx.compose.ui.text.platform.extensions.c.setTextIndent(((Spannable)charSequence1), k00.getTextIndent(), f, e0);
        androidx.compose.ui.text.platform.extensions.c.setSpanStyles(((Spannable)charSequence1), k00, list0, e0, r0);
        b.setPlaceholders(((Spannable)charSequence1), list1, e0);
        return charSequence1;
    }

    public static final boolean isIncludeFontPaddingEnabled(k0 k00) {
        M m0 = k00.getPlatformStyle();
        if(m0 != null) {
            I i0 = m0.getParagraphStyle();
            return i0 == null ? false : i0.getIncludeFontPadding();
        }
        return false;
    }
}

