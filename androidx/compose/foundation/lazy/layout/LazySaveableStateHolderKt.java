package androidx.compose.foundation.lazy.layout;

import U7.a;
import U7.p;
import U7.q;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.SaveableStateHolderKt;
import androidx.compose.runtime.saveable.e;
import androidx.compose.runtime.saveable.h;
import androidx.compose.runtime.saveable.i;
import androidx.compose.runtime.u1;
import java.util.Map;
import kotlin.L;
import kotlin.collections.G0;

public abstract class LazySaveableStateHolderKt {
    public static final void LazySaveableStateHolderProvider(q q0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x282F3FA8);
        if((((v & 6) == 0 ? (((s)o1).changedInstance(q0) ? 4 : 2) | v : v) & 3) != 2 || !((s)o1).getSkipping()) {
            e e0 = (e)((s)o1).consume(h.getLocalSaveableStateRegistry());
            Object[] arr_object = {e0};
            i i0 = LazySaveableStateHolder.Companion.saver(e0);
            boolean z = ((s)o1).changedInstance(e0);
            Object object0 = ((s)o1).rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = new a(e0) {
                    final e $currentRegistry;

                    {
                        this.$currentRegistry = e0;
                        super(0);
                    }

                    public final LazySaveableStateHolder invoke() {
                        Map map0 = G0.emptyMap();
                        return new LazySaveableStateHolder(this.$currentRegistry, map0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }
                };
                ((s)o1).updateRememberedValue(object0);
            }
            LazySaveableStateHolder lazySaveableStateHolder0 = (LazySaveableStateHolder)RememberSaveableKt.rememberSaveable(arr_object, i0, null, ((a)object0), ((s)o1), 0, 4);
            CompositionLocalKt.CompositionLocalProvider(h.getLocalSaveableStateRegistry().provides(lazySaveableStateHolder0), b.rememberComposableLambda(0x6F1942E8, true, new p(lazySaveableStateHolder0, q0) {
                final q $content;
                final LazySaveableStateHolder $holder;

                {
                    this.$holder = lazySaveableStateHolder0;
                    this.$content = q0;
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
                    androidx.compose.runtime.saveable.a a0 = SaveableStateHolderKt.rememberSaveableStateHolder(o0, 0);
                    this.$holder.setWrappedHolder(a0);
                    this.$content.invoke(this.$holder, o0, 0);
                }
            }, ((s)o1), 54), ((s)o1), a1.$stable | 0x30);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(q0, v) {
                final int $$changed;
                final q $content;

                {
                    this.$content = q0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    LazySaveableStateHolderKt.LazySaveableStateHolderProvider(this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }
}

