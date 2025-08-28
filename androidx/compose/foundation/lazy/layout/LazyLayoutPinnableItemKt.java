package androidx.compose.foundation.lazy.layout;

import U7.l;
import U7.p;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Y;
import androidx.compose.runtime.a0;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.layout.K0;
import androidx.compose.ui.layout.L0;
import kotlin.L;

public abstract class LazyLayoutPinnableItemKt {
    public static final void LazyLayoutPinnableItem(Object object0, int v, Z z0, p p0, o o0, int v1) {
        o o1 = ((s)o0).startRestartGroup(-2079116560);
        int v2 = (v1 & 6) == 0 ? (((s)o1).changedInstance(object0) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v2 |= (((s)o1).changed(v) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(z0) ? 0x100 : 0x80);
        }
        if((v1 & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x800 : 0x400);
        }
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            boolean z1 = ((s)o1).changed(object0);
            boolean z2 = ((s)o1).changed(z0);
            Object object1 = ((s)o1).rememberedValue();
            if((z1 | z2) != 0 || object1 == o.Companion.getEmpty()) {
                object1 = new W(object0, z0);
                ((s)o1).updateRememberedValue(object1);
            }
            ((W)object1).setIndex(v);
            ((W)object1).setParentPinnableContainer(((K0)((s)o1).consume(L0.getLocalPinnableContainer())));
            boolean z3 = ((s)o1).changed(((W)object1));
            Object object2 = ((s)o1).rememberedValue();
            if(z3 || object2 == o.Companion.getEmpty()) {
                object2 = new l(((W)object1)) {
                    final W $pinnableItem;

                    {
                        this.$pinnableItem = w0;
                        super(1);
                    }

                    public final Y invoke(a0 a00) {
                        return new X(this.$pinnableItem);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return this.invoke(((a0)object0));
                    }
                };
                ((s)o1).updateRememberedValue(object2);
            }
            EffectsKt.DisposableEffect(((W)object1), ((l)object2), ((s)o1), 0);
            CompositionLocalKt.CompositionLocalProvider(L0.getLocalPinnableContainer().provides(((W)object1)), p0, ((s)o1), v2 >> 6 & 0x70 | a1.$stable);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(object0, v, z0, p0, v1) {
                final int $$changed;
                final p $content;
                final int $index;
                final Object $key;
                final Z $pinnedItemList;

                {
                    this.$key = object0;
                    this.$index = v;
                    this.$pinnedItemList = z0;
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
                    LazyLayoutPinnableItemKt.LazyLayoutPinnableItem(this.$key, this.$index, this.$pinnedItemList, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }
}

