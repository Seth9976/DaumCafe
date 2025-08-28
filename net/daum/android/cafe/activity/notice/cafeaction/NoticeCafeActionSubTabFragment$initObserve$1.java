package net.daum.android.cafe.activity.notice.cafeaction;

import O7.d;
import U7.p;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.activity.notice.Z;
import net.daum.android.cafe.activity.notice.a0;
import net.daum.android.cafe.activity.notice.b0;
import net.daum.android.cafe.activity.notice.c0;
import net.daum.android.cafe.activity.notice.d0;
import net.daum.android.cafe.activity.notice.f0;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Error;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState;
import net.daum.android.cafe.v5.domain.model.CafeAsyncStateKt;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

@d(c = "net.daum.android.cafe.activity.notice.cafeaction.NoticeCafeActionSubTabFragment$initObserve$1", f = "NoticeCafeActionSubTabFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "event", "Lnet/daum/android/cafe/activity/notice/NoticeUIEvent;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class NoticeCafeActionSubTabFragment.initObserve.1 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public NoticeCafeActionSubTabFragment.initObserve.1(NoticeCafeActionSubTabFragment noticeCafeActionSubTabFragment0, kotlin.coroutines.d d0) {
        NoticeCafeActionSubTabFragment.this = noticeCafeActionSubTabFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new NoticeCafeActionSubTabFragment.initObserve.1(NoticeCafeActionSubTabFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((f0)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(f0 f00, kotlin.coroutines.d d0) {
        return ((NoticeCafeActionSubTabFragment.initObserve.1)this.create(f00, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        f0 f00 = (f0)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        if(f00 instanceof b0) {
            CafeAsyncState cafeAsyncState0 = ((b0)f00).getState();
            if(cafeAsyncState0 instanceof Success) {
                NoticeCafeActionSubTabFragment.access$renderSuccessData(NoticeCafeActionSubTabFragment.this, f00);
                return L.INSTANCE;
            }
            if(cafeAsyncState0 instanceof Error) {
                ErrorLayoutType errorLayoutType0 = CafeAsyncStateKt.errorLayoutIfShowing(((b0)f00).getState());
                if(errorLayoutType0 != null) {
                    NoticeCafeActionSubTabFragment.this.showErrorLayout(errorLayoutType0);
                }
                NoticeCafeActionSubTabFragment.access$processAfterCompletion(NoticeCafeActionSubTabFragment.this);
                return L.INSTANCE;
            }
        }
        else {
            if(f00 instanceof c0) {
                NoticeCafeActionSubTabFragment.access$showRemoveAllCafeActionData(NoticeCafeActionSubTabFragment.this);
                NoticeCafeActionSubTabFragment.access$renderSuccessData(NoticeCafeActionSubTabFragment.this, f00);
                NoticeCafeActionSubTabFragment.n(NoticeCafeActionSubTabFragment.this);
                return L.INSTANCE;
            }
            if(f00 instanceof d0) {
                NoticeCafeActionSubTabFragment.access$showRemoveAllNewCommentData(NoticeCafeActionSubTabFragment.this);
                NoticeCafeActionSubTabFragment.access$renderSuccessData(NoticeCafeActionSubTabFragment.this, f00);
                NoticeCafeActionSubTabFragment.n(NoticeCafeActionSubTabFragment.this);
                return L.INSTANCE;
            }
            if(f00 instanceof Z) {
                List list0 = ((Z)f00).getRemovedList();
                NoticeCafeActionSubTabFragment.access$showRemoveDataOnList(NoticeCafeActionSubTabFragment.this, list0);
                NoticeCafeActionSubTabFragment.access$renderSuccessData(NoticeCafeActionSubTabFragment.this, f00);
                NoticeCafeActionSubTabFragment.n(NoticeCafeActionSubTabFragment.this);
                return L.INSTANCE;
            }
            if(f00 instanceof a0) {
                List list1 = ((a0)f00).getRemovedList();
                NoticeCafeActionSubTabFragment.access$showRemoveDataOnList(NoticeCafeActionSubTabFragment.this, list1);
                NoticeCafeActionSubTabFragment.access$renderSuccessData(NoticeCafeActionSubTabFragment.this, f00);
                NoticeCafeActionSubTabFragment.n(NoticeCafeActionSubTabFragment.this);
            }
        }
        return L.INSTANCE;
    }
}

