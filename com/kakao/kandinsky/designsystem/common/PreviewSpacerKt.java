package com.kakao.kandinsky.designsystem.common;

import U7.l;
import U7.p;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.G;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.X0;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.layout.B0;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.layout.O;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001A1\u0010\u0007\u001A\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00012\u0012\u0010\u0006\u001A\u000E\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001A1\u0010\u0007\u001A\u00020\u0005*\u00020\t2\b\b\u0002\u0010\u0002\u001A\u00020\u00012\u0012\u0010\u0006\u001A\u000E\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0007¢\u0006\u0004\b\u0007\u0010\n\u001A%\u0010\u0006\u001A\u00020\u000B*\u00020\u000B2\u0012\u0010\u0006\u001A\u000E\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/foundation/layout/G;", "Landroidx/compose/foundation/layout/O0;", "boundPadding", "Lkotlin/Function1;", "LO/l;", "Lkotlin/L;", "onBoundsChanged", "PreviewSpacer", "(Landroidx/compose/foundation/layout/G;Landroidx/compose/foundation/layout/O0;LU7/l;Landroidx/compose/runtime/o;II)V", "Landroidx/compose/foundation/layout/X0;", "(Landroidx/compose/foundation/layout/X0;Landroidx/compose/foundation/layout/O0;LU7/l;Landroidx/compose/runtime/o;II)V", "Landroidx/compose/ui/w;", "(Landroidx/compose/ui/w;LU7/l;)Landroidx/compose/ui/w;", "designsystem_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class PreviewSpacerKt {
    public static final void PreviewSpacer(G g0, O0 o00, l l0, o o0, int v, int v1) {
        int v2;
        A.checkNotNullParameter(g0, "<this>");
        A.checkNotNullParameter(l0, "onBoundsChanged");
        o o1 = ((s)o0).startRestartGroup(0x570F730A);
        if((0x80000000 & v1) == 0) {
            v2 = (v & 14) == 0 ? (((s)o1).changed(g0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 1) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x70) == 0) {
            v2 |= (((s)o1).changed(o00) ? 0x20 : 16);
        }
        if((v1 & 2) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x380) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v2 & 731) != 0x92 || !((s)o1).getSkipping()) {
            if((v1 & 1) != 0) {
                o00 = PaddingKt.PaddingValues-YgX7TsA$default(0.0f, 0.0f, 3, null);
            }
            BoxKt.Box(PreviewSpacerKt.onBoundsChanged(G.weight$default(g0, PaddingKt.padding(SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null), o00), 1.0f, false, 2, null), l0), o1, 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(g0, o00, l0, v, v1) {
                final int $$changed;
                final int $$default;
                final O0 $boundPadding;
                final l $onBoundsChanged;
                final G $this_PreviewSpacer;

                {
                    this.$this_PreviewSpacer = g0;
                    this.$boundPadding = o00;
                    this.$onBoundsChanged = l0;
                    this.$$changed = v;
                    this.$$default = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    PreviewSpacerKt.PreviewSpacer(this.$this_PreviewSpacer, this.$boundPadding, this.$onBoundsChanged, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void PreviewSpacer(X0 x00, O0 o00, l l0, o o0, int v, int v1) {
        int v2;
        A.checkNotNullParameter(x00, "<this>");
        A.checkNotNullParameter(l0, "onBoundsChanged");
        o o1 = ((s)o0).startRestartGroup(487806450);
        if((0x80000000 & v1) == 0) {
            v2 = (v & 14) == 0 ? (((s)o1).changed(x00) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 1) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x70) == 0) {
            v2 |= (((s)o1).changed(o00) ? 0x20 : 16);
        }
        if((v1 & 2) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x380) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v2 & 731) != 0x92 || !((s)o1).getSkipping()) {
            if((v1 & 1) != 0) {
                o00 = PaddingKt.PaddingValues-YgX7TsA$default(0.0f, 0.0f, 3, null);
            }
            BoxKt.Box(PreviewSpacerKt.onBoundsChanged(X0.weight$default(x00, PaddingKt.padding(SizeKt.fillMaxHeight$default(w.Companion, 0.0f, 1, null), o00), 1.0f, false, 2, null), l0), o1, 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(x00, o00, l0, v, v1) {
                final int $$changed;
                final int $$default;
                final O0 $boundPadding;
                final l $onBoundsChanged;
                final X0 $this_PreviewSpacer;

                {
                    this.$this_PreviewSpacer = x00;
                    this.$boundPadding = o00;
                    this.$onBoundsChanged = l0;
                    this.$$changed = v;
                    this.$$default = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    PreviewSpacerKt.PreviewSpacer(this.$this_PreviewSpacer, this.$boundPadding, this.$onBoundsChanged, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final w onBoundsChanged(w w0, l l0) {
        A.checkNotNullParameter(w0, "<this>");
        A.checkNotNullParameter(l0, "onBoundsChanged");
        return B0.onGloballyPositioned(w0, new l(l0) {
            final l $onBoundsChanged;

            {
                this.$onBoundsChanged = l0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N)object0));
                return L.INSTANCE;
            }

            public final void invoke(N n0) {
                A.checkNotNullParameter(n0, "it");
                O.l l0 = O.boundsInParent(n0);
                this.$onBoundsChanged.invoke(l0);
            }
        });
    }
}

