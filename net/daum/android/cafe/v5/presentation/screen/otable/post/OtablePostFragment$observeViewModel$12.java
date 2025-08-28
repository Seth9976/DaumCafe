package net.daum.android.cafe.v5.presentation.screen.otable.post;

import Ib.F0;
import O7.d;
import U7.p;
import android.content.Context;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.v5.presentation.model.OtableSimplified;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostFragment$observeViewModel$12", f = "OtablePostFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "favoriteState", "Lnet/daum/android/cafe/favorite/FavoriteState;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtablePostFragment.observeViewModel.12 extends SuspendLambda implements p {
    final F0 $binding;
    Object L$0;
    int label;

    public OtablePostFragment.observeViewModel.12(F0 f00, OtablePostFragment otablePostFragment0, kotlin.coroutines.d d0) {
        this.$binding = f00;
        OtablePostFragment.this = otablePostFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OtablePostFragment.observeViewModel.12(this.$binding, OtablePostFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((FavoriteState)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(FavoriteState favoriteState0, kotlin.coroutines.d d0) {
        return ((OtablePostFragment.observeViewModel.12)this.create(favoriteState0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        FavoriteState favoriteState0 = (FavoriteState)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        Q q0 = new Q(OtablePostFragment.this, favoriteState0);
        this.$binding.favoriteGuidePopup.setListener(q0);
        OtableSimplified otableSimplified0 = OtablePostFragment.access$getActivityViewModel(OtablePostFragment.this).getTable();
        Context context0 = OtablePostFragment.this.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        String s = otableSimplified0.ellipsizedTableName(context0);
        this.$binding.favoriteGuidePopup.setTableName(s);
        this.$binding.favoriteGuidePopup.setVisibleWithAnimation();
        return L.INSTANCE;
    }
}

