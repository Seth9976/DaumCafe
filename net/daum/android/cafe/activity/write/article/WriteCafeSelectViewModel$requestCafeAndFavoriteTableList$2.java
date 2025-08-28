package net.daum.android.cafe.activity.write.article;

import O7.d;
import U7.p;
import Xa.C;
import Xa.x;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.model.CafesAndFavoriteTables;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

@d(c = "net.daum.android.cafe.activity.write.article.WriteCafeSelectViewModel$requestCafeAndFavoriteTableList$2", f = "WriteCafeSelectViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/model/CafesAndFavoriteTables;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class WriteCafeSelectViewModel.requestCafeAndFavoriteTableList.2 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public WriteCafeSelectViewModel.requestCafeAndFavoriteTableList.2(f0 f00, kotlin.coroutines.d d0) {
        f0.this = f00;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new WriteCafeSelectViewModel.requestCafeAndFavoriteTableList.2(f0.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((CafesAndFavoriteTables)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(CafesAndFavoriteTables cafesAndFavoriteTables0, kotlin.coroutines.d d0) {
        return ((WriteCafeSelectViewModel.requestCafeAndFavoriteTableList.2)this.create(cafesAndFavoriteTables0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        CafesAndFavoriteTables cafesAndFavoriteTables0 = (CafesAndFavoriteTables)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        C c0 = f0.access$getSearchableSelectView$p(f0.this);
        if(c0 != null) {
            ((x)c0).setLoadingProgress(false);
        }
        if(cafesAndFavoriteTables0.isEmpty()) {
            C c1 = f0.access$getSearchableSelectView$p(f0.this);
            if(c1 != null) {
                ((x)c1).showErrorLayout(ErrorLayoutType.EMPTY_MY_CAFE);
                return L.INSTANCE;
            }
        }
        else {
            C c2 = f0.access$getSearchableSelectView$p(f0.this);
            if(c2 != null) {
                ((x)c2).onUpdateData(cafesAndFavoriteTables0);
            }
        }
        return L.INSTANCE;
    }
}

