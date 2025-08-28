package net.daum.android.cafe.v5.presentation.screen.ocafe;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.activity.homemain.e;
import net.daum.android.cafe.activity.homemain.f;
import net.daum.android.cafe.v5.data.repository.T;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;
import net.daum.android.cafe.v5.presentation.screen.drawer.OcafeDrawerFragment;

@d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeMainFragment$observeFlow$1", f = "OcafeMainFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "appHomeAction", "Lnet/daum/android/cafe/activity/homemain/AppHomeAction;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OcafeMainFragment.observeFlow.1 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public OcafeMainFragment.observeFlow.1(OcafeMainFragment ocafeMainFragment0, kotlin.coroutines.d d0) {
        OcafeMainFragment.this = ocafeMainFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OcafeMainFragment.observeFlow.1(OcafeMainFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((f)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(f f0, kotlin.coroutines.d d0) {
        return ((OcafeMainFragment.observeFlow.1)this.create(f0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        f f0 = (f)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        if(f0 instanceof e) {
            T.checkPublicProfile$default(OcafeMainFragment.this.getOcafeUserStatusController(), null, new h(OcafeMainFragment.this, 0), 1, null);
        }
        return L.INSTANCE;
    }

    private static final L invokeSuspend$lambda$0(OcafeMainFragment ocafeMainFragment0, OcafeProfile ocafeProfile0) {
        OcafeDrawerFragment ocafeDrawerFragment0 = OcafeMainFragment.access$getDrawerFragment(ocafeMainFragment0);
        if(ocafeDrawerFragment0 != null) {
            ocafeDrawerFragment0.fetchProfileData(ocafeProfile0.getProfileId(), true);
        }
        return L.INSTANCE;
    }
}

