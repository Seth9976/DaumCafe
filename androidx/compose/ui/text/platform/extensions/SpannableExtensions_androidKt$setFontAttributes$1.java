package androidx.compose.ui.text.platform.extensions;

import U7.q;
import U7.r;
import android.graphics.Typeface;
import android.text.Spannable;
import androidx.compose.ui.text.S;
import androidx.compose.ui.text.font.H;
import androidx.compose.ui.text.font.J;
import androidx.compose.ui.text.font.T;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001A\u00020\u00052\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u00022\u0006\u0010\u0004\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/compose/ui/text/S;", "spanStyle", "", "start", "end", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/text/S;II)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SpannableExtensions_androidKt.setFontAttributes.1 extends Lambda implements q {
    final r $resolveTypeface;
    final Spannable $this_setFontAttributes;

    public SpannableExtensions_androidKt.setFontAttributes.1(Spannable spannable0, r r0) {
        this.$this_setFontAttributes = spannable0;
        this.$resolveTypeface = r0;
        super(3);
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        this.invoke(((S)object0), ((Number)object1).intValue(), ((Number)object2).intValue());
        return L.INSTANCE;
    }

    public final void invoke(S s0, int v, int v1) {
        T t0 = s0.getFontWeight() == null ? T.Companion.getNormal() : s0.getFontWeight();
        H h0 = s0.getFontStyle-4Lr2A7w();
        J j0 = s0.getFontSynthesis-ZQGJjVo();
        this.$this_setFontAttributes.setSpan(new d0.q(((Typeface)this.$resolveTypeface.invoke(s0.getFontFamily(), t0, H.box-impl((h0 == null ? H.Companion.getNormal-_-LCdwA() : h0.unbox-impl())), J.box-impl((j0 == null ? J.Companion.getAll-GVVA2EU() : j0.unbox-impl()))))), v, v1, 33);
    }
}

