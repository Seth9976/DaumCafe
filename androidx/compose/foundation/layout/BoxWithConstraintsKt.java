package androidx.compose.foundation.layout;

import U7.p;
import U7.q;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.a;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.SubcomposeLayoutKt;
import androidx.compose.ui.layout.Z0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.w;
import g0.c;
import java.util.List;
import kotlin.L;

public abstract class BoxWithConstraintsKt {
    public static final void BoxWithConstraints(w w0, g g0, boolean z, q q0, o o0, int v, int v1) {
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x6A3450FD);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(g0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x800 : 0x400);
        }
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            if((v1 & 1) != 0) {
                w0 = w.Companion;
            }
            if((v1 & 2) != 0) {
                g0 = g.Companion.getTopStart();
            }
            if((v1 & 4) != 0) {
                z = false;
            }
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g0, z);
            boolean z1 = ((s)o1).changed(n00);
            Object object0 = ((s)o1).rememberedValue();
            if(((v2 & 0x1C00) == 0x800 | z1) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new p(n00, q0) {
                    final q $content;
                    final n0 $measurePolicy;

                    {
                        this.$measurePolicy = n00;
                        this.$content = q0;
                        super(2);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke-0kLqBqw(((Z0)object0), ((c)object1).unbox-impl());
                    }

                    public final o0 invoke-0kLqBqw(Z0 z00, long v) {
                        E e0 = new E(z00, v, null);
                        a a0 = b.composableLambdaInstance(-1945019079, true, new p(e0) {
                            final q $content;
                            final E $scope;

                            {
                                this.$content = q0;
                                this.$scope = e0;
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
                                this.$content.invoke(this.$scope, o0, 0);
                            }
                        });
                        List list0 = z00.subcompose(L.INSTANCE, a0);
                        return this.$measurePolicy.measure-3p2s80s(z00, list0, v);
                    }
                };
                ((s)o1).updateRememberedValue(object0);
            }
            SubcomposeLayoutKt.SubcomposeLayout(w0, ((p)object0), ((s)o1), v2 & 14, 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w0, g0, z, q0, v, v1) {
                final int $$changed;
                final int $$default;
                final q $content;
                final g $contentAlignment;
                final w $modifier;
                final boolean $propagateMinConstraints;

                {
                    this.$modifier = w0;
                    this.$contentAlignment = g0;
                    this.$propagateMinConstraints = z;
                    this.$content = q0;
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
                    BoxWithConstraintsKt.BoxWithConstraints(this.$modifier, this.$contentAlignment, this.$propagateMinConstraints, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }
}

