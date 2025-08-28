package net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.v5.domain.model.OcafeSearchShotResultOrder;
import net.daum.android.cafe.v5.domain.model.ShotSearchRequestModel;

@d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.OcafeSearchShotResultViewModel$fetchSearch$2", f = "OcafeSearchShotResultViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/search/shot/result/SearchShotResultUiState;", "state"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OcafeSearchShotResultViewModel.fetchSearch.2 extends SuspendLambda implements p {
    final ShotSearchRequestModel $requestModel;
    Object L$0;
    int label;

    public OcafeSearchShotResultViewModel.fetchSearch.2(ShotSearchRequestModel shotSearchRequestModel0, kotlin.coroutines.d d0) {
        this.$requestModel = shotSearchRequestModel0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OcafeSearchShotResultViewModel.fetchSearch.2(this.$requestModel, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((v)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(v v0, kotlin.coroutines.d d0) {
        return ((OcafeSearchShotResultViewModel.fetchSearch.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        v v0 = (v)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        int v1 = this.$requestModel.getPage();
        OcafeSearchShotResultOrder ocafeSearchShotResultOrder0 = this.$requestModel.getSortOrder();
        return v.copy$default(v0, this.$requestModel.getQuery(), ocafeSearchShotResultOrder0, v1, null, 0, null, null, 120, null);
    }
}

