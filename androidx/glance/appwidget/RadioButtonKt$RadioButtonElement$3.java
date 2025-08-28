package androidx.glance.appwidget;

import U7.p;
import a1.a;
import androidx.compose.runtime.o;
import androidx.glance.text.m;
import androidx.glance.y;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class RadioButtonKt.RadioButtonElement.3 extends Lambda implements p {
    final int $$changed;
    final int $$default;
    final boolean $checked;
    final k0 $colors;
    final boolean $enabled;
    final int $maxLines;
    final y $modifier;
    final a $onClick;
    final m $style;
    final String $text;

    public RadioButtonKt.RadioButtonElement.3(boolean z, a a0, y y0, boolean z1, String s, m m0, k0 k00, int v, int v1, int v2) {
        this.$checked = z;
        this.$onClick = a0;
        this.$modifier = y0;
        this.$enabled = z1;
        this.$text = s;
        this.$style = m0;
        this.$colors = k00;
        this.$maxLines = v;
        this.$$changed = v1;
        this.$$default = v2;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        RadioButtonKt.access$RadioButtonElement(this.$checked, this.$onClick, this.$modifier, this.$enabled, this.$text, this.$style, this.$colors, this.$maxLines, o0, this.$$changed | 1, this.$$default);
    }
}

