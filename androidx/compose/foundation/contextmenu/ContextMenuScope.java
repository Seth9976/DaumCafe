package androidx.compose.foundation.contextmenu;

import U7.p;
import U7.q;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.u1;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.text.T;

public final class ContextMenuScope {
    public static final int $stable;
    public final SnapshotStateList a;

    public ContextMenuScope() {
        super();
        this.a = N1.mutableStateListOf();
    }

    public final void Content$foundation_release(a a0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(1320309496);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(a0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(this) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !((s)o1).getSkipping()) {
            SnapshotStateList snapshotStateList0 = this.a;
            int v2 = snapshotStateList0.size();
            for(int v3 = 0; v3 < v2; ++v3) {
                ((q)snapshotStateList0.get(v3)).invoke(a0, o1, ((int)(v1 & 14)));
            }
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, v) {
                final int $$changed;
                final a $colors;
                final ContextMenuScope $tmp0_rcvr;

                {
                    this.$tmp0_rcvr = contextMenuScope0;
                    this.$colors = a0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    this.$tmp0_rcvr.Content$foundation_release(this.$colors, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public final void clear$foundation_release() {
        this.a.clear();
    }

    public final void item(p p0, w w0, boolean z, q q0, U7.a a0) {
        androidx.compose.runtime.internal.a a1 = b.composableLambdaInstance(0xF9F600C, true, new q(z, w0, q0, a0) {
            final boolean $enabled;
            final p $label;
            final q $leadingIcon;
            final w $modifier;
            final U7.a $onClick;

            {
                this.$label = p0;
                this.$enabled = z;
                this.$modifier = w0;
                this.$leadingIcon = q0;
                this.$onClick = a0;
                super(3);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                this.invoke(((a)object0), ((o)object1), ((Number)object2).intValue());
                return L.INSTANCE;
            }

            public final void invoke(a a0, o o0, int v) {
                if((v & 6) == 0) {
                    v |= (((s)o0).changed(a0) ? 4 : 2);
                }
                if((v & 19) == 18 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                Object object0 = this.$label.invoke(o0, 0);
                if(T.isBlank(((String)object0))) {
                    throw new IllegalStateException("Label must not be blank");
                }
                ContextMenuUi_androidKt.ContextMenuItem(((String)object0), this.$enabled, a0, this.$modifier, this.$leadingIcon, this.$onClick, o0, v << 6 & 0x380, 0);
            }
        });
        this.a.add(a1);
    }

    public static void item$default(ContextMenuScope contextMenuScope0, p p0, w w0, boolean z, q q0, U7.a a0, int v, Object object0) {
        if((v & 2) != 0) {
            w0 = w.Companion;
        }
        if((v & 4) != 0) {
            z = true;
        }
        if((v & 8) != 0) {
            q0 = null;
        }
        contextMenuScope0.item(p0, w0, z, q0, a0);
    }
}

