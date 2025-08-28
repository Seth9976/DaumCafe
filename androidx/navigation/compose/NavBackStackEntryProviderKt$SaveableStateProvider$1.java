package androidx.navigation.compose;

import U7.p;
import androidx.compose.runtime.o;
import androidx.compose.runtime.saveable.a;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class NavBackStackEntryProviderKt.SaveableStateProvider.1 extends Lambda implements p {
    final int $$changed;
    final p $content;
    final a $this_SaveableStateProvider;

    public NavBackStackEntryProviderKt.SaveableStateProvider.1(a a0, p p0, int v) {
        this.$this_SaveableStateProvider = a0;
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
        NavBackStackEntryProviderKt.access$SaveableStateProvider(this.$this_SaveableStateProvider, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
    }
}

