package androidx.compose.ui.text.platform;

import F0.u;
import androidx.compose.ui.text.I;
import androidx.compose.ui.text.M;
import androidx.compose.ui.text.font.s;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.n;
import androidx.compose.ui.text.style.A;
import androidx.compose.ui.text.style.B;
import androidx.compose.ui.text.z;
import f0.g;
import java.util.List;
import java.util.Locale;

public abstract class e {
    public static final z ActualParagraphIntrinsics(String s, k0 k00, List list0, List list1, g0.e e0, s s1) {
        return new AndroidParagraphIntrinsics(s, k00, list0, list1, s1, e0);
    }

    public static final boolean access$getHasEmojiCompat(k0 k00) {
        M m0 = k00.getPlatformStyle();
        if(m0 != null) {
            I i0 = m0.getParagraphStyle();
            if(i0 != null) {
                n n0 = n.box-impl(i0.getEmojiSupportMatch-_3YsG6Y());
                return n0 == null ? true : !n.equals-impl0(n0.unbox-impl(), n.Companion.getNone-_3YsG6Y());
            }
        }
        throw new NullPointerException();
    }

    public static final int resolveTextDirectionHeuristics-HklW4sA(int v, g g0) {
        Locale locale0;
        A a0 = B.Companion;
        if(!B.equals-impl0(v, a0.getContentOrLtr-s_7X-co())) {
            if(B.equals-impl0(v, a0.getContentOrRtl-s_7X-co())) {
                return 3;
            }
            if(B.equals-impl0(v, a0.getLtr-s_7X-co())) {
                return 0;
            }
            if(B.equals-impl0(v, a0.getRtl-s_7X-co())) {
                return 1;
            }
            if(!(B.equals-impl0(v, a0.getContent-s_7X-co()) ? true : B.equals-impl0(v, a0.getUnspecified-s_7X-co()))) {
                throw new IllegalStateException("Invalid TextDirection.");
            }
            if(g0 == null) {
                locale0 = Locale.getDefault();
            }
            else {
                locale0 = g0.get(0).getPlatformLocale();
                if(locale0 == null) {
                    locale0 = Locale.getDefault();
                }
            }
            int v1 = u.getLayoutDirectionFromLocale(locale0);
            return v1 != 0 && v1 == 1 ? 3 : 2;
        }
        return 2;
    }

    public static int resolveTextDirectionHeuristics-HklW4sA$default(int v, g g0, int v1, Object object0) {
        if((v1 & 2) != 0) {
            g0 = null;
        }
        return e.resolveTextDirectionHeuristics-HklW4sA(v, g0);
    }
}

