package net.daum.android.cafe.v5.presentation.screen.otable.details;

import O7.d;
import U7.p;
import android.view.View;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.favorite.FavoriteState.Favorite.UnSubscribed;
import net.daum.android.cafe.favorite.FavoriteState.None;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.v5.presentation.model.OtableDetails;
import net.daum.android.cafe.v5.presentation.model.OtableHome;
import net.daum.android.cafe.widget.FavoriteButton;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.details.OtableDetailsFragment$observeViewModel$4", f = "OtableDetailsFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/favorite/FavoriteState;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableDetailsFragment.observeViewModel.4 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public OtableDetailsFragment.observeViewModel.4(OtableDetailsFragment otableDetailsFragment0, kotlin.coroutines.d d0) {
        OtableDetailsFragment.this = otableDetailsFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OtableDetailsFragment.observeViewModel.4(OtableDetailsFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((FavoriteState)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(FavoriteState favoriteState0, kotlin.coroutines.d d0) {
        return ((OtableDetailsFragment.observeViewModel.4)this.create(favoriteState0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        FavoriteState favoriteState0 = (FavoriteState)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        View view0 = OtableDetailsFragment.access$getBinding(OtableDetailsFragment.this).navigationBar.findButtonByType(NavigationButtonType.FAVORITE);
        OtableHome otableHome0 = null;
        FavoriteButton favoriteButton0 = view0 instanceof FavoriteButton ? ((FavoriteButton)view0) : null;
        if(favoriteButton0 != null) {
            UnSubscribed favoriteState$Favorite$UnSubscribed0 = favoriteState0.isFavorite() ? UnSubscribed.INSTANCE : None.INSTANCE;
            favoriteButton0.setState(favoriteState$Favorite$UnSubscribed0);
        }
        OtableDetailsFragment otableDetailsFragment0 = OtableDetailsFragment.this;
        OtableDetails otableDetails0 = OtableDetailsFragment.access$getViewModel(otableDetailsFragment0).getOtableDetails();
        if(otableDetails0 != null) {
            otableHome0 = otableDetails0.toOtableHome();
        }
        OtableDetailsFragment.access$setResult(otableDetailsFragment0, otableHome0, favoriteState0);
        return L.INSTANCE;
    }
}

