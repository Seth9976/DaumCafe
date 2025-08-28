package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.composable;

import U7.l;
import U7.p;
import androidx.compose.foundation.lazy.LazyListIntervalContent;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.runtime.internal.b;
import java.util.List;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.screen.otable.details.composable.OtableSuspendProfileListScreenKt.useSuspendProfileListItems..inlined.itemsIndexed.default.1;
import net.daum.android.cafe.v5.presentation.screen.otable.details.composable.OtableSuspendProfileListScreenKt.useSuspendProfileListItems..inlined.itemsIndexed.default.2;
import net.daum.android.cafe.v5.presentation.screen.otable.details.composable.OtableSuspendProfileListScreenKt.useSuspendProfileListItems..inlined.itemsIndexed.default.3;

public final class e implements p {
    public final int b;
    public final l c;
    public final l d;

    public e(l l0, l l1, int v) {
        this.b = v;
        this.c = l0;
        this.d = l1;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if(this.b != 0) {
            A.checkNotNullParameter(((LazyListScope)object0), "$this$CafeLazyColumn");
            A.checkNotNullParameter(((List)object1), "items");
            ((LazyListIntervalContent)(((LazyListScope)object0))).items(((List)object1).size(), new OtableSuspendProfileListScreenKt.useSuspendProfileListItems..inlined.itemsIndexed.default.1(new f(8), ((List)object1)), new OtableSuspendProfileListScreenKt.useSuspendProfileListItems..inlined.itemsIndexed.default.2(((List)object1)), b.composableLambdaInstance(0xBEF78951, true, new OtableSuspendProfileListScreenKt.useSuspendProfileListItems..inlined.itemsIndexed.default.3(((List)object1), this.c, this.d)));
            return L.INSTANCE;
        }
        A.checkNotNullParameter(((LazyListScope)object0), "$this$CafePagingLazyColumn");
        A.checkNotNullParameter(((List)object1), "items");
        ((LazyListIntervalContent)(((LazyListScope)object0))).items(((List)object1).size(), new OcafeProfilePostListScreenKt.useProfilePostListItems..inlined.itemsIndexed.default.1(new f(0), ((List)object1)), new OcafeProfilePostListScreenKt.useProfilePostListItems..inlined.itemsIndexed.default.2(((List)object1)), b.composableLambdaInstance(0xBEF78951, true, new OcafeProfilePostListScreenKt.useProfilePostListItems..inlined.itemsIndexed.default.3(((List)object1), this.c, this.d)));
        return L.INSTANCE;
    }
}

