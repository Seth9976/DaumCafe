package androidx.compose.foundation.lazy.layout;

import U7.l;
import U7.p;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.Y;
import androidx.compose.runtime.a0;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.saveable.a;
import androidx.compose.runtime.saveable.d;
import androidx.compose.runtime.saveable.e;
import androidx.compose.runtime.saveable.h;
import androidx.compose.runtime.u1;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.L;

public final class LazySaveableStateHolder implements a, e {
    public static final LazySaveableStateHolder.Companion Companion;
    public final e a;
    public final D0 b;
    public final LinkedHashSet c;

    static {
        LazySaveableStateHolder.Companion = new LazySaveableStateHolder.Companion(null);
    }

    public LazySaveableStateHolder(e e0) {
        super();
        this.a = e0;
        this.b = S1.mutableStateOf$default(null, null, 2, null);
        this.c = new LinkedHashSet();
    }

    public LazySaveableStateHolder(e e0, Map map0) {
        this(h.SaveableStateRegistry(map0, new l() {
            final e $parentRegistry;

            {
                this.$parentRegistry = e0;
                super(1);
            }

            public final Boolean invoke(Object object0) {
                return this.$parentRegistry == null ? true : Boolean.valueOf(this.$parentRegistry.canBeSaved(object0));
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(object0);
            }
        }));
    }

    @Override  // androidx.compose.runtime.saveable.a
    public void SaveableStateProvider(Object object0, p p0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xD671DF0F);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(object0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(p0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(this) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) == 0x92 && ((s)o1).getSkipping()) {
            ((s)o1).skipToGroupEnd();
        }
        else {
            a a0 = this.getWrappedHolder();
            if(a0 == null) {
                throw new IllegalArgumentException("null wrappedHolder");
            }
            a0.SaveableStateProvider(object0, p0, o1, v1 & 0x7E);
            boolean z = ((s)o1).changedInstance(this);
            boolean z1 = ((s)o1).changedInstance(object0);
            Object object1 = ((s)o1).rememberedValue();
            if((z | z1) != 0 || object1 == o.Companion.getEmpty()) {
                object1 = new l(object0) {
                    final Object $key;

                    {
                        LazySaveableStateHolder.this = lazySaveableStateHolder0;
                        this.$key = object0;
                        super(1);
                    }

                    public final Y invoke(a0 a00) {
                        LazySaveableStateHolder.this.c.remove(this.$key);
                        return new g0(LazySaveableStateHolder.this, this.$key);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return this.invoke(((a0)object0));
                    }
                };
                ((s)o1).updateRememberedValue(object1);
            }
            EffectsKt.DisposableEffect(object0, ((l)object1), ((s)o1), v1 & 14);
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(object0, p0, v) {
                final int $$changed;
                final p $content;
                final Object $key;
                final LazySaveableStateHolder $tmp1_rcvr;

                {
                    this.$tmp1_rcvr = lazySaveableStateHolder0;
                    this.$key = object0;
                    this.$content = p0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    this.$tmp1_rcvr.SaveableStateProvider(this.$key, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    @Override  // androidx.compose.runtime.saveable.e
    public boolean canBeSaved(Object object0) {
        return this.a.canBeSaved(object0);
    }

    @Override  // androidx.compose.runtime.saveable.e
    public Object consumeRestored(String s) {
        return this.a.consumeRestored(s);
    }

    public final a getWrappedHolder() {
        return (a)this.b.getValue();
    }

    @Override  // androidx.compose.runtime.saveable.e
    public Map performSave() {
        a a0 = this.getWrappedHolder();
        if(a0 != null) {
            for(Object object0: this.c) {
                a0.removeState(object0);
            }
        }
        return this.a.performSave();
    }

    @Override  // androidx.compose.runtime.saveable.e
    public d registerProvider(String s, U7.a a0) {
        return this.a.registerProvider(s, a0);
    }

    @Override  // androidx.compose.runtime.saveable.a
    public void removeState(Object object0) {
        a a0 = this.getWrappedHolder();
        if(a0 == null) {
            throw new IllegalArgumentException("null wrappedHolder");
        }
        a0.removeState(object0);
    }

    public final void setWrappedHolder(a a0) {
        this.b.setValue(a0);
    }
}

