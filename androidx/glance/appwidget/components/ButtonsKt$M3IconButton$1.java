package androidx.glance.appwidget.components;

import U7.p;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.glance.B;
import androidx.glance.ImageKt;
import androidx.glance.k;
import androidx.glance.layout.v;
import androidx.glance.y;
import f1.a;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "(Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ButtonsKt.M3IconButton.1 extends Lambda implements p {
    final a $contentColor;
    final String $contentDescription;
    final B $imageProvider;

    public ButtonsKt.M3IconButton.1(a a0, B b0, String s) {
        this.$contentColor = a0;
        this.$imageProvider = b0;
        this.$contentDescription = s;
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
        k k0 = k.Companion.tint(this.$contentColor);
        y y0 = v.size-3ABfNKs(y.Companion, 24.0f);
        ImageKt.Image-GCr5PR4(this.$imageProvider, this.$contentDescription, y0, 0, k0, o0, k.$stable << 12, 8);
    }
}

