package net.daum.android.cafe.v5.presentation.screen.composable.util;

import U7.a;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.a2;
import java.util.List;

public final class s implements a {
    public final int b;
    public final Object c;

    public s(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        return this.b != 0 ? N1.toMutableStateList(((List)this.c)) : Boolean.valueOf(net.daum.android.cafe.v5.presentation.screen.composable.util.LazyListPagingStateKt.onPageEnded.1.1.invokeSuspend$lambda$0(((a2)this.c)));
    }
}

