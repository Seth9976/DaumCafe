package net.daum.android.cafe.v5.presentation.screen.otable.home.popular;

import U7.l;
import U7.p;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.runtime.internal.b;
import java.util.List;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.tiara.TiaraSectionKt;

public final class m implements p {
    public final List b;
    public final l c;

    public m(List list0, l l0) {
        super();
        this.b = list0;
        this.c = l0;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        A.checkNotNullParameter(((LazyListScope)object0), "$this$CafePagingLazyColumn");
        A.checkNotNullParameter(((List)object1), "items");
        TiaraSectionKt.itemsIndexedWithTiaraSection$default(((LazyListScope)object0), ((List)object1), new n(0), null, new n(1), b.composableLambdaInstance(0x3ED54017, true, new j(this.b, this.c)), 4, null);
        return L.INSTANCE;
    }
}

