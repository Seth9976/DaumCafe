package androidx.compose.foundation;

import U7.l;
import U7.p;
import androidx.compose.foundation.layout.i1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.draw.i;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.q;
import androidx.compose.ui.w;
import kotlin.L;

public abstract class CanvasKt {
    public static final void Canvas(w w0, l l0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xC8660B92);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !((s)o1).getSkipping()) {
            i1.Spacer(i.drawBehind(w0, l0), o1, 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w0, l0, v) {
                final int $$changed;
                final w $modifier;
                final l $onDraw;

                {
                    this.$modifier = w0;
                    this.$onDraw = l0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    CanvasKt.Canvas(this.$modifier, this.$onDraw, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void Canvas(w w0, String s, l l0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xBAB206DD);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            w w1 = i.drawBehind(w0, l0);
            Object object0 = ((s)o1).rememberedValue();
            if((v1 & 0x70) == 0x20 || object0 == o.Companion.getEmpty()) {
                object0 = new l(s) {
                    final String $contentDescription;

                    {
                        this.$contentDescription = s;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((androidx.compose.ui.semantics.w)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.semantics.w w0) {
                        SemanticsPropertiesKt.setContentDescription(w0, this.$contentDescription);
                    }
                };
                ((s)o1).updateRememberedValue(object0);
            }
            i1.Spacer(q.semantics$default(w1, false, ((l)object0), 1, null), ((s)o1), 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w0, s, l0, v) {
                final int $$changed;
                final String $contentDescription;
                final w $modifier;
                final l $onDraw;

                {
                    this.$modifier = w0;
                    this.$contentDescription = s;
                    this.$onDraw = l0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    CanvasKt.Canvas(this.$modifier, this.$contentDescription, this.$onDraw, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }
}

