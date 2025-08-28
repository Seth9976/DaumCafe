package androidx.glance.appwidget.components;

import U7.p;
import U7.q;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.glance.B;
import androidx.glance.ImageKt;
import androidx.glance.k;
import androidx.glance.layout.BoxKt;
import androidx.glance.layout.RowKt;
import androidx.glance.layout.SpacerKt;
import androidx.glance.layout.e;
import androidx.glance.layout.t;
import androidx.glance.layout.v;
import androidx.glance.y;
import com.google.common.base.z;
import f1.a;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "(Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ButtonsKt.M3TextButton.1 extends Lambda implements p {
    final p $Text;
    final a $contentColor;
    final B $icon;
    final float $iconSize;

    public ButtonsKt.M3TextButton.1(B b0, float f, p p0, a a0) {
        this.$icon = b0;
        this.$iconSize = f;
        this.$Text = p0;
        this.$contentColor = a0;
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
        if(this.$icon != null) {
            ((s)o0).startReplaceableGroup(-1025746051);
            RowKt.Row-lMAjyxE(null, 0, e.Companion.getCenterVertically-mnfRV0w(), b.composableLambda(((s)o0), 0x10A1B3DB, true, new q(this.$iconSize, this.$icon, this.$Text) {
                final p $Text;
                final a $contentColor;
                final B $icon;
                final float $iconSize;

                {
                    this.$contentColor = a0;
                    this.$iconSize = f;
                    this.$icon = b0;
                    this.$Text = p0;
                    super(3);
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    this.invoke(((t)object0), ((o)object1), ((Number)object2).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(t t0, o o0, int v) {
                    k k0 = k.Companion.tint(this.$contentColor);
                    y y0 = v.size-3ABfNKs(y.Companion, this.$iconSize);
                    ImageKt.Image-GCr5PR4(this.$icon, null, y0, 0, k0, o0, k.$stable << 12 | 0x30, 8);
                    SpacerKt.Spacer(v.width-3ABfNKs(y.Companion, 8.0f), o0, 0, 0);
                    boolean z = !z.A(this.$Text, o0, 6);
                }
            }), ((s)o0), 0xC00, 3);
            ((s)o0).endReplaceableGroup();
            return;
        }
        ((s)o0).startReplaceableGroup(-1025263691);
        BoxKt.Box(v.size-3ABfNKs(y.Companion, this.$iconSize), null, androidx.glance.appwidget.components.a.INSTANCE.getLambda-1$glance_appwidget_release(), ((s)o0), 0x180, 2);
        this.$Text.invoke(((s)o0), 6);
        ((s)o0).endReplaceableGroup();
    }
}

