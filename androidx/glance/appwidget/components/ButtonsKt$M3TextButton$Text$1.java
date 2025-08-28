package androidx.glance.appwidget.components;

import U7.p;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.glance.text.TextKt;
import androidx.glance.text.g;
import androidx.glance.text.m;
import f1.a;
import g0.E;
import g0.F;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "(Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ButtonsKt.M3TextButton.Text.1 extends Lambda implements p {
    final a $contentColor;
    final int $maxLines;
    final String $text;

    public ButtonsKt.M3TextButton.Text.1(String s, a a0, int v) {
        this.$text = s;
        this.$contentColor = a0;
        this.$maxLines = v;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        if((v & 3) == 2 && ((s)o0).getSkipping()) {
            ((s)o0).skipToGroupEnd();
            return;
        }
        E e0 = E.box-impl(F.getSp(14));
        g g0 = g.box-impl(g.Companion.getMedium-WjrlUT0());
        m m0 = new m(this.$contentColor, e0, g0, null, null, null, null, 120, null);
        TextKt.Text(this.$text, null, m0, this.$maxLines, o0, 0, 2);
    }
}

