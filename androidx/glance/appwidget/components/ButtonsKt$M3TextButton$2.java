package androidx.glance.appwidget.components;

import U7.p;
import androidx.compose.runtime.o;
import androidx.glance.B;
import androidx.glance.y;
import f1.a;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class ButtonsKt.M3TextButton.2 extends Lambda implements p {
    final int $$changed;
    final int $$default;
    final int $backgroundResource;
    final a $backgroundTint;
    final a $contentColor;
    final boolean $enabled;
    final B $icon;
    final int $maxLines;
    final y $modifier;
    final a1.a $onClick;
    final String $text;

    public ButtonsKt.M3TextButton.2(String s, a1.a a0, y y0, boolean z, B b0, a a1, int v, a a2, int v1, int v2, int v3) {
        this.$text = s;
        this.$onClick = a0;
        this.$modifier = y0;
        this.$enabled = z;
        this.$icon = b0;
        this.$contentColor = a1;
        this.$backgroundResource = v;
        this.$backgroundTint = a2;
        this.$maxLines = v1;
        this.$$changed = v2;
        this.$$default = v3;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        ButtonsKt.access$M3TextButton(this.$text, this.$onClick, this.$modifier, this.$enabled, this.$icon, this.$contentColor, this.$backgroundResource, this.$backgroundTint, this.$maxLines, o0, this.$$changed | 1, this.$$default);
    }
}

