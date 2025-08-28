package androidx.compose.runtime.saveable;

import U7.l;
import U7.p;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Y;
import androidx.compose.runtime.a0;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.u1;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.L;
import kotlin.collections.G0;
import kotlin.jvm.internal.s;

public final class SaveableStateHolderImpl implements a {
    public static final b Companion;
    public final Map a;
    public final LinkedHashMap b;
    public e c;
    public static final i d;

    static {
        SaveableStateHolderImpl.Companion = new b(null);
        SaveableStateHolderImpl.d = k.Saver(SaveableStateHolderImpl.Companion.Saver.1.INSTANCE, SaveableStateHolderImpl.Companion.Saver.2.INSTANCE);
    }

    public SaveableStateHolderImpl() {
        this(null, 1, null);
    }

    public SaveableStateHolderImpl(Map map0) {
        super();
        this.a = map0;
        this.b = new LinkedHashMap();
    }

    public SaveableStateHolderImpl(Map map0, int v, s s0) {
        if((v & 1) != 0) {
            map0 = new LinkedHashMap();
        }
        this(map0);
    }

    @Override  // androidx.compose.runtime.saveable.a
    public void SaveableStateProvider(Object object0, p p0, o o0, int v) {
        o o1 = ((androidx.compose.runtime.s)o0).startRestartGroup(0xB88FC293);
        int v1 = (v & 6) == 0 ? (((androidx.compose.runtime.s)o1).changedInstance(object0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((androidx.compose.runtime.s)o1).changedInstance(p0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((androidx.compose.runtime.s)o1).changedInstance(this) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((androidx.compose.runtime.s)o1).getSkipping()) {
            ((androidx.compose.runtime.s)o1).startReusableGroup(0xCF, object0);
            Object object1 = ((androidx.compose.runtime.s)o1).rememberedValue();
            n n0 = o.Companion;
            if(object1 == n0.getEmpty()) {
                if(!(this.c == null ? true : this.c.canBeSaved(object0))) {
                    throw new IllegalArgumentException(("Type of the key " + object0 + " is not supported. On Android you can only use types which can be stored inside the Bundle.").toString());
                }
                object1 = new SaveableStateHolderImpl.RegistryHolder(this, object0);
                ((androidx.compose.runtime.s)o1).updateRememberedValue(object1);
            }
            CompositionLocalKt.CompositionLocalProvider(h.getLocalSaveableStateRegistry().provides(((SaveableStateHolderImpl.RegistryHolder)object1).getRegistry()), p0, ((androidx.compose.runtime.s)o1), v1 & 0x70 | a1.$stable);
            L l0 = L.INSTANCE;
            boolean z = ((androidx.compose.runtime.s)o1).changedInstance(this);
            boolean z1 = ((androidx.compose.runtime.s)o1).changedInstance(object0);
            boolean z2 = ((androidx.compose.runtime.s)o1).changedInstance(((SaveableStateHolderImpl.RegistryHolder)object1));
            Object object2 = ((androidx.compose.runtime.s)o1).rememberedValue();
            if((z | z1 | z2) != 0 || object2 == n0.getEmpty()) {
                object2 = new l(object0, ((SaveableStateHolderImpl.RegistryHolder)object1)) {
                    final Object $key;
                    final SaveableStateHolderImpl.RegistryHolder $registryHolder;

                    {
                        SaveableStateHolderImpl.this = saveableStateHolderImpl0;
                        this.$key = object0;
                        this.$registryHolder = saveableStateHolderImpl$RegistryHolder0;
                        super(1);
                    }

                    public final Y invoke(a0 a00) {
                        boolean z = SaveableStateHolderImpl.this.b.containsKey(this.$key);
                        Object object0 = this.$key;
                        if(z) {
                            throw new IllegalArgumentException(("Key " + object0 + " was used multiple times ").toString());
                        }
                        SaveableStateHolderImpl.this.a.remove(this.$key);
                        SaveableStateHolderImpl.this.b.put(this.$key, this.$registryHolder);
                        return new c(this.$registryHolder, SaveableStateHolderImpl.this, this.$key);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return this.invoke(((a0)object0));
                    }
                };
                ((androidx.compose.runtime.s)o1).updateRememberedValue(object2);
            }
            EffectsKt.DisposableEffect(l0, ((l)object2), ((androidx.compose.runtime.s)o1), 6);
            ((androidx.compose.runtime.s)o1).endReusableGroup();
        }
        else {
            ((androidx.compose.runtime.s)o1).skipToGroupEnd();
        }
        u1 u10 = ((androidx.compose.runtime.s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(object0, p0, v) {
                final int $$changed;
                final p $content;
                final Object $key;
                final SaveableStateHolderImpl $tmp0_rcvr;

                {
                    this.$tmp0_rcvr = saveableStateHolderImpl0;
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
                    this.$tmp0_rcvr.SaveableStateProvider(this.$key, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final Map access$saveAll(SaveableStateHolderImpl saveableStateHolderImpl0) {
        Map map0 = G0.toMutableMap(saveableStateHolderImpl0.a);
        for(Object object0: saveableStateHolderImpl0.b.values()) {
            ((SaveableStateHolderImpl.RegistryHolder)object0).saveTo(map0);
        }
        return map0.isEmpty() ? null : map0;
    }

    public final e getParentSaveableStateRegistry() {
        return this.c;
    }

    @Override  // androidx.compose.runtime.saveable.a
    public void removeState(Object object0) {
        SaveableStateHolderImpl.RegistryHolder saveableStateHolderImpl$RegistryHolder0 = (SaveableStateHolderImpl.RegistryHolder)this.b.get(object0);
        if(saveableStateHolderImpl$RegistryHolder0 != null) {
            saveableStateHolderImpl$RegistryHolder0.setShouldSave(false);
            return;
        }
        this.a.remove(object0);
    }

    public final void setParentSaveableStateRegistry(e e0) {
        this.c = e0;
    }
}

