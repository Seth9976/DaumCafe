package net.daum.android.cafe.v5.presentation.screen.otable.restricted;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.v5.presentation.screen.view.o;
import net.daum.android.cafe.v5.presentation.screen.view.t;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.restricted.OtableRestrictedHomeFragment$observeViewModel$1", f = "OtableRestrictedHomeFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/presentation/screen/view/OcafeRepresentationProfile;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableRestrictedHomeFragment.observeViewModel.1 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public OtableRestrictedHomeFragment.observeViewModel.1(OtableRestrictedHomeFragment otableRestrictedHomeFragment0, kotlin.coroutines.d d0) {
        OtableRestrictedHomeFragment.this = otableRestrictedHomeFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OtableRestrictedHomeFragment.observeViewModel.1(OtableRestrictedHomeFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((t)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(t t0, kotlin.coroutines.d d0) {
        return ((OtableRestrictedHomeFragment.observeViewModel.1)this.create(t0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        t t0 = (t)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        o o0 = OtableRestrictedHomeFragment.access$getProfileIconLayout(OtableRestrictedHomeFragment.this);
        if(o0 != null) {
            o0.loadProfileImage(t0);
        }
        return L.INSTANCE;
    }
}

