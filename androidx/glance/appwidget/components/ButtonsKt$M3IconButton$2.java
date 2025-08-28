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
final class ButtonsKt.M3IconButton.2 extends Lambda implements p {
    final int $$changed;
    final a $backgroundColor;
    final a $contentColor;
    final String $contentDescription;
    final boolean $enabled;
    final B $imageProvider;
    final y $modifier;
    final a1.a $onClick;
    final IconButtonShape $shape;

    public ButtonsKt.M3IconButton.2(B b0, String s, a a0, a a1, IconButtonShape iconButtonShape0, a1.a a2, y y0, boolean z, int v) {
        this.$imageProvider = b0;
        this.$contentDescription = s;
        this.$contentColor = a0;
        this.$backgroundColor = a1;
        this.$shape = iconButtonShape0;
        this.$onClick = a2;
        this.$modifier = y0;
        this.$enabled = z;
        this.$$changed = v;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        ButtonsKt.access$M3IconButton(this.$imageProvider, this.$contentDescription, this.$contentColor, this.$backgroundColor, this.$shape, this.$onClick, this.$modifier, this.$enabled, o0, this.$$changed | 1);
    }
}

