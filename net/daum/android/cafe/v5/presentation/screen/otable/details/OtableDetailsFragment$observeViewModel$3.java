package net.daum.android.cafe.v5.presentation.screen.otable.details;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.v5.presentation.model.OtableDetails;
import net.daum.android.cafe.v5.presentation.model.OtableHome;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.details.OtableDetailsFragment$observeViewModel$3", f = "OtableDetailsFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/presentation/model/OtableDetails;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableDetailsFragment.observeViewModel.3 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public OtableDetailsFragment.observeViewModel.3(OtableDetailsFragment otableDetailsFragment0, kotlin.coroutines.d d0) {
        OtableDetailsFragment.this = otableDetailsFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OtableDetailsFragment.observeViewModel.3(OtableDetailsFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((OtableDetails)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(OtableDetails otableDetails0, kotlin.coroutines.d d0) {
        return ((OtableDetailsFragment.observeViewModel.3)this.create(otableDetails0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        OtableDetails otableDetails0 = (OtableDetails)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        if(otableDetails0 == null) {
            return L.INSTANCE;
        }
        OtableDetailsFragment.access$bind(OtableDetailsFragment.this, otableDetails0);
        OtableHome otableHome0 = otableDetails0.toOtableHome();
        FavoriteState favoriteState0 = OtableDetailsFragment.access$getViewModel(OtableDetailsFragment.this).getFavoriteState();
        OtableDetailsFragment.access$setResult(OtableDetailsFragment.this, otableHome0, favoriteState0);
        return L.INSTANCE;
    }
}

