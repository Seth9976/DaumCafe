package androidx.compose.ui.text;

import androidx.compose.ui.text.style.A;
import androidx.compose.ui.text.style.B;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.NoWhenBranchMatchedException;

public abstract class m0 {
    public static final M access$createPlatformTextStyleInternal(K k0, I i0) {
        return k0 != null || i0 != null ? c.createPlatformTextStyle(k0, i0) : null;
    }

    public static final k0 lerp(k0 k00, k0 k01, float f) {
        return new k0(SpanStyleKt.lerp(k00.toSpanStyle(), k01.toSpanStyle(), f), D.lerp(k00.toParagraphStyle(), k01.toParagraphStyle(), f));
    }

    public static final k0 resolveDefaults(k0 k00, LayoutDirection layoutDirection0) {
        return new k0(SpanStyleKt.resolveSpanStyleDefaults(k00.getSpanStyle$ui_text_release()), D.resolveParagraphStyleDefaults(k00.getParagraphStyle$ui_text_release(), layoutDirection0), k00.getPlatformStyle());
    }

    public static final int resolveTextDirection-IhaHGbI(LayoutDirection layoutDirection0, int v) {
        A a0 = B.Companion;
        if(B.equals-impl0(v, a0.getContent-s_7X-co())) {
            switch(l0.$EnumSwitchMapping$0[layoutDirection0.ordinal()]) {
                case 1: {
                    return a0.getContentOrLtr-s_7X-co();
                }
                case 2: {
                    return a0.getContentOrRtl-s_7X-co();
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        if(B.equals-impl0(v, a0.getUnspecified-s_7X-co())) {
            switch(l0.$EnumSwitchMapping$0[layoutDirection0.ordinal()]) {
                case 1: {
                    return a0.getLtr-s_7X-co();
                }
                case 2: {
                    return a0.getRtl-s_7X-co();
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        return v;
    }
}

