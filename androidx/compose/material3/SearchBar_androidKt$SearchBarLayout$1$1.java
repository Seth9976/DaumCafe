package androidx.compose.material3;

import U7.l;
import androidx.compose.foundation.layout.p1;
import androidx.compose.foundation.layout.t1;
import androidx.compose.material3.internal.K;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/foundation/layout/p1;", "consumedInsets", "Lkotlin/L;", "invoke", "(Landroidx/compose/foundation/layout/p1;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SearchBar_androidKt.SearchBarLayout.1.1 extends Lambda implements l {
    final K $unconsumedInsets;
    final p1 $windowInsets;

    public SearchBar_androidKt.SearchBarLayout.1.1(K k0, p1 p10) {
        this.$unconsumedInsets = k0;
        this.$windowInsets = p10;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((p1)object0));
        return L.INSTANCE;
    }

    public final void invoke(p1 p10) {
        p1 p11 = t1.exclude(this.$windowInsets, p10);
        this.$unconsumedInsets.setInsets(p11);
    }
}

