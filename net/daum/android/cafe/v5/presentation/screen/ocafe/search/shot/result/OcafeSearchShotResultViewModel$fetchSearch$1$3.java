package net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result;

import O7.d;
import U7.l;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Companion;
import net.daum.android.cafe.v5.presentation.model.OcafeError;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

@d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.OcafeSearchShotResultViewModel$fetchSearch$1$3", f = "OcafeSearchShotResultViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lnet/daum/android/cafe/v5/presentation/model/OcafeError;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OcafeSearchShotResultViewModel.fetchSearch.1.3 extends SuspendLambda implements l {
    int label;

    public OcafeSearchShotResultViewModel.fetchSearch.1.3(kotlin.coroutines.d d0) {
        super(1, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
        return new OcafeSearchShotResultViewModel.fetchSearch.1.3(d0);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((kotlin.coroutines.d)object0));
    }

    public final Object invoke(kotlin.coroutines.d d0) {
        return ((OcafeSearchShotResultViewModel.fetchSearch.1.3)this.create(d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        return Companion.error$default(OcafeError.Companion, ErrorLayoutType.EMPTY_SHOT_SEARCH, null, 2, null);
    }
}

