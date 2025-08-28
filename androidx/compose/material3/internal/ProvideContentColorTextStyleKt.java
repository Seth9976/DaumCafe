package androidx.compose.material3.internal;

import U7.p;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Z;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.text.k0;
import kotlin.L;

public abstract class ProvideContentColorTextStyleKt {
    public static final void ProvideContentColorTextStyle-3J-VO9M(long v, k0 k00, p p0, o o0, int v1) {
        o o1 = ((s)o0).startRestartGroup(0xD550CCE5);
        int v2 = (v1 & 6) == 0 ? (((s)o1).changed(v) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v2 |= (((s)o1).changed(k00) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            k0 k01 = ((k0)((s)o1).consume(TextKt.getLocalTextStyle())).merge(k00);
            CompositionLocalKt.CompositionLocalProvider(new a1[]{Z.getLocalContentColor().provides(b0.box-impl(v)), TextKt.getLocalTextStyle().provides(k01)}, p0, ((s)o1), v2 >> 3 & 0x70 | a1.$stable);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(v, k00, p0, v1) {
                final int $$changed;
                final p $content;
                final long $contentColor;
                final k0 $textStyle;

                {
                    this.$contentColor = v;
                    this.$textStyle = k00;
                    this.$content = p0;
                    this.$$changed = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    ProvideContentColorTextStyleKt.ProvideContentColorTextStyle-3J-VO9M(this.$contentColor, this.$textStyle, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }
}

