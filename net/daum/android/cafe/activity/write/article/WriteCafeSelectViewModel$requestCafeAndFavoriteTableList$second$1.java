package net.daum.android.cafe.activity.write.article;

import O7.d;
import U7.q;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.flow.i;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success;

@d(c = "net.daum.android.cafe.activity.write.article.WriteCafeSelectViewModel$requestCafeAndFavoriteTableList$second$1", f = "WriteCafeSelectViewModel.kt", i = {0}, l = {37}, m = "invokeSuspend", n = {"$this$catch"}, s = {"L$0"})
@Metadata(d1 = {"\u0000\u001C\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001A\u00020\u0001*\u0014\u0012\u0010\u0012\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u00022\u0006\u0010\u0006\u001A\u00020\u0007H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lnet/daum/android/cafe/v5/domain/model/CafeAsyncState;", "", "Lnet/daum/android/cafe/v5/domain/model/FavoriteTableInfoModel;", "it", ""}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class WriteCafeSelectViewModel.requestCafeAndFavoriteTableList.second.1 extends SuspendLambda implements q {
    private Object L$0;
    int label;

    public WriteCafeSelectViewModel.requestCafeAndFavoriteTableList.second.1(kotlin.coroutines.d d0) {
        super(3, d0);
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        return this.invoke(((i)object0), ((Throwable)object1), ((kotlin.coroutines.d)object2));
    }

    public final Object invoke(i i0, Throwable throwable0, kotlin.coroutines.d d0) {
        WriteCafeSelectViewModel.requestCafeAndFavoriteTableList.second.1 writeCafeSelectViewModel$requestCafeAndFavoriteTableList$second$10 = new WriteCafeSelectViewModel.requestCafeAndFavoriteTableList.second.1(d0);
        writeCafeSelectViewModel$requestCafeAndFavoriteTableList$second$10.L$0 = i0;
        return writeCafeSelectViewModel$requestCafeAndFavoriteTableList$second$10.invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        i i0 = (i)this.L$0;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                Success cafeAsyncState$Success0 = new Success(h0.emptyList());
                this.L$0 = null;
                this.label = 1;
                return i0.emit(cafeAsyncState$Success0, this) == object1 ? object1 : L.INSTANCE;
            }
            case 1: {
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

