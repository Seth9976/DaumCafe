package net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable;

import U7.l;
import U7.p;
import androidx.compose.foundation.lazy.LazyListIntervalContent;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.runtime.internal.b;
import java.util.List;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.tiara.TiaraSectionKt;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.composable.f;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked.composable.OcafeProfileBlockedScreenKt.useProfileBlockedListItems..inlined.itemsIndexed.default.1;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked.composable.OcafeProfileBlockedScreenKt.useProfileBlockedListItems..inlined.itemsIndexed.default.2;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked.composable.OcafeProfileBlockedScreenKt.useProfileBlockedListItems..inlined.itemsIndexed.default.3;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.composable.OcafeProfileCommentListScreenKt.useProfileCommentListItems..inlined.itemsIndexed.default.1;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.composable.OcafeProfileCommentListScreenKt.useProfileCommentListItems..inlined.itemsIndexed.default.2;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.composable.OcafeProfileCommentListScreenKt.useProfileCommentListItems..inlined.itemsIndexed.default.3;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.createdtables.composable.OcafeProfileCreatedTablesScreenKt.useProfileCreatedTablesListItems..inlined.itemsIndexed.default.1;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.createdtables.composable.OcafeProfileCreatedTablesScreenKt.useProfileCreatedTablesListItems..inlined.itemsIndexed.default.2;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.createdtables.composable.OcafeProfileCreatedTablesScreenKt.useProfileCreatedTablesListItems..inlined.itemsIndexed.default.3;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined.composable.OcafeProfileJoinedTablesScreenKt.useProfileJoinedTablesListItems..inlined.itemsIndexed.default.1;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined.composable.OcafeProfileJoinedTablesScreenKt.useProfileJoinedTablesListItems..inlined.itemsIndexed.default.2;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined.composable.OcafeProfileJoinedTablesScreenKt.useProfileJoinedTablesListItems..inlined.itemsIndexed.default.3;
import net.daum.android.cafe.v5.presentation.screen.otable.search.composable.OtableSearchCommentResultScreenKt.useSearchCommentListItems..inlined.itemsIndexed.default.1;
import net.daum.android.cafe.v5.presentation.screen.otable.search.composable.OtableSearchCommentResultScreenKt.useSearchCommentListItems..inlined.itemsIndexed.default.2;
import net.daum.android.cafe.v5.presentation.screen.otable.search.composable.OtableSearchCommentResultScreenKt.useSearchCommentListItems..inlined.itemsIndexed.default.3;
import net.daum.android.cafe.v5.presentation.screen.otable.search.composable.x;

public final class y implements p {
    public final int b;
    public final l c;

    public y(l l0, int v) {
        this.b = v;
        this.c = l0;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((FavoriteState)object1), "state");
                n n0 = new n(((long)(((Long)object0))), ((FavoriteState)object1));
                this.c.invoke(n0);
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((FavoriteState)object1), "state");
                v v0 = new v(((long)(((Long)object0))), ((FavoriteState)object1));
                this.c.invoke(v0);
                return L.INSTANCE;
            }
            case 2: {
                A.checkNotNullParameter(((LazyListScope)object0), "$this$CafeLazyColumn");
                A.checkNotNullParameter(((List)object1), "it");
                ((LazyListIntervalContent)(((LazyListScope)object0))).items(((List)object1).size(), new OcafeProfileBlockedScreenKt.useProfileBlockedListItems..inlined.itemsIndexed.default.1(new f(1), ((List)object1)), new OcafeProfileBlockedScreenKt.useProfileBlockedListItems..inlined.itemsIndexed.default.2(((List)object1)), b.composableLambdaInstance(0xBEF78951, true, new OcafeProfileBlockedScreenKt.useProfileBlockedListItems..inlined.itemsIndexed.default.3(((List)object1), this.c)));
                return L.INSTANCE;
            }
            case 3: {
                A.checkNotNullParameter(((LazyListScope)object0), "$this$CafePagingLazyColumn");
                A.checkNotNullParameter(((List)object1), "items");
                ((LazyListIntervalContent)(((LazyListScope)object0))).items(((List)object1).size(), new OcafeProfileCommentListScreenKt.useProfileCommentListItems..inlined.itemsIndexed.default.1(new f(2), ((List)object1)), new OcafeProfileCommentListScreenKt.useProfileCommentListItems..inlined.itemsIndexed.default.2(((List)object1)), b.composableLambdaInstance(0xBEF78951, true, new OcafeProfileCommentListScreenKt.useProfileCommentListItems..inlined.itemsIndexed.default.3(((List)object1), this.c)));
                return L.INSTANCE;
            }
            case 4: {
                A.checkNotNullParameter(((LazyListScope)object0), "$this$CafeLazyColumn");
                A.checkNotNullParameter(((List)object1), "items");
                ((LazyListIntervalContent)(((LazyListScope)object0))).items(((List)object1).size(), new OcafeProfileCreatedTablesScreenKt.useProfileCreatedTablesListItems..inlined.itemsIndexed.default.1(new f(3), ((List)object1)), new OcafeProfileCreatedTablesScreenKt.useProfileCreatedTablesListItems..inlined.itemsIndexed.default.2(((List)object1)), b.composableLambdaInstance(0xBEF78951, true, new OcafeProfileCreatedTablesScreenKt.useProfileCreatedTablesListItems..inlined.itemsIndexed.default.3(((List)object1), this.c)));
                return L.INSTANCE;
            }
            case 5: {
                A.checkNotNullParameter(((LazyListScope)object0), "$this$CafeLazyColumn");
                A.checkNotNullParameter(((List)object1), "items");
                ((LazyListIntervalContent)(((LazyListScope)object0))).items(((List)object1).size(), new OcafeProfileJoinedTablesScreenKt.useProfileJoinedTablesListItems..inlined.itemsIndexed.default.1(new f(4), ((List)object1)), new OcafeProfileJoinedTablesScreenKt.useProfileJoinedTablesListItems..inlined.itemsIndexed.default.2(((List)object1)), b.composableLambdaInstance(0xBEF78951, true, new OcafeProfileJoinedTablesScreenKt.useProfileJoinedTablesListItems..inlined.itemsIndexed.default.3(((List)object1), this.c)));
                return L.INSTANCE;
            }
            case 6: {
                A.checkNotNullParameter(((LazyListScope)object0), "$this$CafePagingLazyColumn");
                A.checkNotNullParameter(((List)object1), "items");
                ((LazyListIntervalContent)(((LazyListScope)object0))).items(((List)object1).size(), new OtableSearchCommentResultScreenKt.useSearchCommentListItems..inlined.itemsIndexed.default.1(new f(9), ((List)object1)), new OtableSearchCommentResultScreenKt.useSearchCommentListItems..inlined.itemsIndexed.default.2(((List)object1)), b.composableLambdaInstance(0xBEF78951, true, new OtableSearchCommentResultScreenKt.useSearchCommentListItems..inlined.itemsIndexed.default.3(((List)object1), this.c)));
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((LazyListScope)object0), "$this$CafePagingLazyColumn");
                A.checkNotNullParameter(((List)object1), "items");
                TiaraSectionKt.itemsIndexedWithTiaraSection$default(((LazyListScope)object0), ((List)object1), new f(10), null, new f(11), b.composableLambdaInstance(0x12A736F9, true, new x(this.c)), 4, null);
                return L.INSTANCE;
            }
        }
    }
}

