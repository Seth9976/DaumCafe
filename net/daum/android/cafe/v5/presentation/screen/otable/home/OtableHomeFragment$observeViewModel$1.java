package net.daum.android.cafe.v5.presentation.screen.otable.home;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.home.OtableHomeFragment$observeViewModel$1", f = "OtableHomeFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableHomeFragment.observeViewModel.1 extends SuspendLambda implements p {
    int label;

    public OtableHomeFragment.observeViewModel.1(OtableHomeFragment otableHomeFragment0, kotlin.coroutines.d d0) {
        OtableHomeFragment.this = otableHomeFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new OtableHomeFragment.observeViewModel.1(OtableHomeFragment.this, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((L)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(L l0, kotlin.coroutines.d d0) {
        return ((OtableHomeFragment.observeViewModel.1)this.create(l0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        OtableHomeFragment.access$getActivityViewModel(OtableHomeFragment.this).canWritePostAndDoNext(new l(OtableHomeFragment.this, 0));
        return L.INSTANCE;
    }

    private static final L invokeSuspend$lambda$0(OtableHomeFragment otableHomeFragment0) {
        OtableHomeFragment.access$startOtableWriteActivity(otableHomeFragment0);
        return L.INSTANCE;
    }
}

