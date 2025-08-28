package net.daum.android.cafe.activity.myfeed.subscribe;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import net.daum.android.cafe.activity.myfeed.subscribe.entity.FilterType;

@d(c = "net.daum.android.cafe.activity.myfeed.subscribe.SubscribeViewModel$setHasNewFeed$1", f = "SubscribeViewModel.kt", i = {0}, l = {317}, m = "invokeSuspend", n = {"type"}, s = {"L$0"})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class SubscribeViewModel.setHasNewFeed.1 extends SuspendLambda implements p {
    final boolean $hasNewFeed;
    Object L$0;
    int label;

    public SubscribeViewModel.setHasNewFeed.1(SubscribeViewModel subscribeViewModel0, boolean z, kotlin.coroutines.d d0) {
        SubscribeViewModel.this = subscribeViewModel0;
        this.$hasNewFeed = z;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new SubscribeViewModel.setHasNewFeed.1(SubscribeViewModel.this, this.$hasNewFeed, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((SubscribeViewModel.setHasNewFeed.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                FilterType filterType0 = (FilterType)SubscribeViewModel.this.getFilterTypeLiveData().getValue();
                if(filterType0 == null) {
                    filterType0 = FilterType.DEFAULT;
                }
                boolean z = this.$hasNewFeed && filterType0.isDefault();
                this.L$0 = null;
                this.label = 1;
                return SubscribeViewModel.this.emit(SubscribeViewModel.this.isNewArticleButtonVisibleFlow(), O7.a.boxBoolean(z), this) == object1 ? object1 : L.INSTANCE;
            }
            case 1: {
                FilterType filterType1 = (FilterType)this.L$0;
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

