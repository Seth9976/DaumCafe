package androidx.compose.foundation.contextmenu;

import U7.a;
import U7.l;
import U7.p;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.w;
import com.google.common.base.z;
import g0.v;
import kotlin.L;
import kotlin.jvm.internal.A;

public abstract class ContextMenuArea_androidKt {
    public static final void ContextMenu(i i0, a a0, w w0, l l0, o o0, int v, int v1) {
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x267EA035);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(i0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(w0) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x800 : 0x400);
        }
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            if((v1 & 4) != 0) {
                w0 = w.Companion;
            }
            h h0 = i0.getStatus();
            if(!(h0 instanceof g)) {
                u1 u10 = ((s)o1).endRestartGroup();
                if(u10 != null) {
                    ((RecomposeScopeImpl)u10).updateScope(new p(i0, a0, w0, l0, v, v1) {
                        final int $$changed;
                        final int $$default;
                        final l $contextMenuBuilderBlock;
                        final w $modifier;
                        final a $onDismiss;
                        final i $state;

                        {
                            this.$state = i0;
                            this.$onDismiss = a0;
                            this.$modifier = w0;
                            this.$contextMenuBuilderBlock = l0;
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
                            ContextMenuArea_androidKt.ContextMenu(this.$state, this.$onDismiss, this.$modifier, this.$contextMenuBuilderBlock, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                        }
                    });
                }
                return;
            }
            boolean z = ((s)o1).changed(h0);
            Object object0 = ((s)o1).rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = new c(v.round-k-4lQ0M(((g)h0).getOffset-F1C5BW0()), null);
                ((s)o1).updateRememberedValue(object0);
            }
            ContextMenuUi_androidKt.ContextMenuPopup(((c)object0), a0, w0, l0, ((s)o1), v2 & 0x1FF0, 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u11 = ((s)o1).endRestartGroup();
        if(u11 != null) {
            ((RecomposeScopeImpl)u11).updateScope(new p(i0, a0, w0, l0, v, v1) {
                final int $$changed;
                final int $$default;
                final l $contextMenuBuilderBlock;
                final w $modifier;
                final a $onDismiss;
                final i $state;

                {
                    this.$state = i0;
                    this.$onDismiss = a0;
                    this.$modifier = w0;
                    this.$contextMenuBuilderBlock = l0;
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
                    ContextMenuArea_androidKt.ContextMenu(this.$state, this.$onDismiss, this.$modifier, this.$contextMenuBuilderBlock, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void ContextMenuArea(i i0, a a0, l l0, w w0, boolean z, p p0, o o0, int v, int v1) {
        boolean z1;
        w w1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(-84584070);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(i0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
            w1 = w0;
        }
        else if((v & 0xC00) == 0) {
            w1 = w0;
            v2 |= (((s)o1).changed(w1) ? 0x800 : 0x400);
        }
        else {
            w1 = w0;
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x4000 : 0x2000);
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
        }
        else if((v & 0x30000) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x20000 : 0x10000);
        }
        if((74899 & v2) != 74898 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 8) == 0 ? w1 : w.Companion;
            boolean z2 = (v1 & 16) == 0 ? z : true;
            w w3 = z2 ? ContextMenuGestures_androidKt.contextMenuGestures(w2, i0) : w2;
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(androidx.compose.ui.g.Companion.getTopStart(), true);
            int v3 = k.getCurrentCompositeKeyHash(o1, 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w4 = n.materializeModifier(((s)o1), w3);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a1 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a1);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            p p1 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v3)) {
                z.w(v3, ((s)o2), v3, p1);
            }
            Updater.set-impl(((s)o2), w4, f1.getSetModifier());
            p0.invoke(((s)o1), ((int)(v2 >> 15 & 14)));
            ContextMenuArea_androidKt.ContextMenu(i0, a0, null, l0, ((s)o1), v2 & 0x7E | v2 << 3 & 0x1C00, 4);
            ((s)o1).endNode();
            w1 = w2;
            z1 = z2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            z1 = z;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(i0, a0, l0, w1, z1, p0, v, v1) {
                final int $$changed;
                final int $$default;
                final p $content;
                final l $contextMenuBuilderBlock;
                final boolean $enabled;
                final w $modifier;
                final a $onDismiss;
                final i $state;

                {
                    this.$state = i0;
                    this.$onDismiss = a0;
                    this.$contextMenuBuilderBlock = l0;
                    this.$modifier = w0;
                    this.$enabled = z;
                    this.$content = p0;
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
                    ContextMenuArea_androidKt.ContextMenuArea(this.$state, this.$onDismiss, this.$contextMenuBuilderBlock, this.$modifier, this.$enabled, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }
}

