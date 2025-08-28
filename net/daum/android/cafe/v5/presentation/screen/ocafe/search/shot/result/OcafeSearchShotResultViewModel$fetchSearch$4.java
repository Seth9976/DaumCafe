package net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result;

import O7.d;
import U7.q;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.v5.presentation.model.OcafeShotSearchPostPage;

@d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.OcafeSearchShotResultViewModel$fetchSearch$4", f = "OcafeSearchShotResultViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u00012\u0006\u0010\u0003\u001A\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/search/shot/result/SearchShotResultUiState;", "state", "data", "Lnet/daum/android/cafe/v5/presentation/model/OcafeShotSearchPostPage;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OcafeSearchShotResultViewModel.fetchSearch.4 extends SuspendLambda implements q {
    final boolean $isRefresh;
    Object L$0;
    Object L$1;
    int label;

    public OcafeSearchShotResultViewModel.fetchSearch.4(boolean z, kotlin.coroutines.d d0) {
        this.$isRefresh = z;
        super(3, d0);
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        return this.invoke(((v)object0), ((OcafeShotSearchPostPage)object1), ((kotlin.coroutines.d)object2));
    }

    public final Object invoke(v v0, OcafeShotSearchPostPage ocafeShotSearchPostPage0, kotlin.coroutines.d d0) {
        OcafeSearchShotResultViewModel.fetchSearch.4 ocafeSearchShotResultViewModel$fetchSearch$40 = new OcafeSearchShotResultViewModel.fetchSearch.4(this.$isRefresh, d0);
        ocafeSearchShotResultViewModel$fetchSearch$40.L$0 = v0;
        ocafeSearchShotResultViewModel$fetchSearch$40.L$1 = ocafeShotSearchPostPage0;
        return ocafeSearchShotResultViewModel$fetchSearch$40.invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        v v0 = (v)this.L$0;
        OcafeShotSearchPostPage ocafeShotSearchPostPage0 = (OcafeShotSearchPostPage)this.L$1;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        int v1 = ocafeShotSearchPostPage0.getTotalCount();
        return this.$isRefresh ? v.copy$default(v0, null, null, 0, null, v1, ocafeShotSearchPostPage0.getRelateShots(), null, 0x4F, null) : v.copy$default(v0, null, null, 0, null, v1, v0.getSearchedRelateShots(), null, 0x4F, null);
    }
}

