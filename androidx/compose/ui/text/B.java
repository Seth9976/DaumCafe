package androidx.compose.ui.text;

import android.os.Build.VERSION;
import android.text.Spannable;
import android.text.SpannableString;
import androidx.compose.ui.text.platform.extensions.c;
import androidx.compose.ui.text.style.f;
import androidx.compose.ui.text.style.g;
import androidx.compose.ui.text.style.i;
import androidx.compose.ui.text.style.j;
import androidx.compose.ui.text.style.k;
import androidx.compose.ui.text.style.l;
import androidx.compose.ui.text.style.n;
import androidx.compose.ui.text.style.w;
import androidx.compose.ui.text.style.x;
import b0.E;
import g0.F;

public abstract class b {
    public static final CharSequence access$attachIndentationFixSpan(CharSequence charSequence0) {
        if(charSequence0.length() != 0) {
            charSequence0 = charSequence0 instanceof Spannable ? ((Spannable)charSequence0) : new SpannableString(charSequence0);
            c.setSpan(((Spannable)charSequence0), new d0.c(), charSequence0.length() - 1, charSequence0.length() - 1);
        }
        return charSequence0;
    }

    public static final int access$numberOfLinesThatFitMaxHeight(E e0, int v) {
        int v1 = e0.getLineCount();
        int v2 = 0;
        while(v2 < v1) {
            if(e0.getLineBottom(v2) <= ((float)v)) {
                ++v2;
                continue;
            }
            return v2;
        }
        return e0.getLineCount();
    }

    // 去混淆评级： 中等(60)
    public static final boolean access$shouldAttachIndentationFixSpan(k0 k00, boolean z) {
        return z && !g0.E.equals-impl0(k00.getLetterSpacing-XSAIIZE(), F.getSp(0)) && !g0.E.equals-impl0(k00.getLetterSpacing-XSAIIZE(), g0.E.Companion.getUnspecified-XSAIIZE()) && (!x.equals-impl0(k00.getTextAlign-e0LSkKk(), x.Companion.getUnspecified-e0LSkKk()) && !x.equals-impl0(k00.getTextAlign-e0LSkKk(), x.Companion.getStart-e0LSkKk()) && !x.equals-impl0(k00.getTextAlign-e0LSkKk(), x.Companion.getJustify-e0LSkKk()));
    }

    public static final int access$toLayoutAlign-aXe7zB0(int v) {
        w w0 = x.Companion;
        if(x.equals-impl0(v, w0.getLeft-e0LSkKk())) {
            return 3;
        }
        if(x.equals-impl0(v, w0.getRight-e0LSkKk())) {
            return 4;
        }
        if(x.equals-impl0(v, w0.getCenter-e0LSkKk())) {
            return 2;
        }
        if(x.equals-impl0(v, w0.getStart-e0LSkKk())) {
            return 0;
        }
        return x.equals-impl0(v, w0.getEnd-e0LSkKk()) ? 1 : 0;
    }

    public static final int access$toLayoutBreakStrategy-xImikfE(int v) {
        i i0 = j.Companion;
        if(!j.equals-impl0(v, i0.getSimple-fcGXIks())) {
            if(j.equals-impl0(v, i0.getHighQuality-fcGXIks())) {
                return 1;
            }
            return j.equals-impl0(v, i0.getBalanced-fcGXIks()) ? 2 : 0;
        }
        return 0;
    }

    public static final int access$toLayoutHyphenationFrequency--3fSNIE(int v) {
        f f0 = g.Companion;
        if(g.equals-impl0(v, f0.getAuto-vmbZdU8())) {
            return Build.VERSION.SDK_INT > 0x20 ? 4 : 2;
        }
        f0.getNone-vmbZdU8();
        return 0;
    }

    public static final int access$toLayoutLineBreakStyle-hpcqdu8(int v) {
        k k0 = l.Companion;
        if(!l.equals-impl0(v, k0.getDefault-usljTpc())) {
            if(l.equals-impl0(v, k0.getLoose-usljTpc())) {
                return 1;
            }
            if(l.equals-impl0(v, k0.getNormal-usljTpc())) {
                return 2;
            }
            return l.equals-impl0(v, k0.getStrict-usljTpc()) ? 3 : 0;
        }
        return 0;
    }

    // 去混淆评级： 低(20)
    public static final int access$toLayoutLineBreakWordStyle-wPN0Rpw(int v) {
        return n.equals-impl0(v, n.Companion.getDefault-jp8hJ3c()) || !n.equals-impl0(v, n.Companion.getPhrase-jp8hJ3c()) ? 0 : 1;
    }

    // 去混淆评级： 低(20)
    public static final int access$toLayoutTextGranularity-duNsdkg(int v) {
        return V.equals-impl0(v, V.Companion.getCharacter-DRrd7Zo()) || !V.equals-impl0(v, V.Companion.getWord-DRrd7Zo()) ? 0 : 1;
    }
}

