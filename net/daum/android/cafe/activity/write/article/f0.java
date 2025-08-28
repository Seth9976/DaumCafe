package net.daum.android.cafe.activity.write.article;

import Jc.e;
import Xa.C;
import cb.a;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u00042\u000E\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005B\u0019\b\u0007\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\u000B¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u0014\u001A\u00020\u0015H\u0002J\u001C\u0010\u0016\u001A\u00020\u00152\u0012\u0010\u0017\u001A\u000E\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0013H\u0016J\b\u0010\u0018\u001A\u00020\u0015H\u0016J\b\u0010\u0019\u001A\u00020\u0015H\u0016R\u0011\u0010\b\u001A\u00020\t¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\n\u001A\u00020\u000B¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u001C\u0010\u0012\u001A\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0013X\u0082\u000E¢\u0006\u0002\n\u0000¨\u0006\u001A"}, d2 = {"Lnet/daum/android/cafe/activity/write/article/WriteCafeSelectViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "Lnet/daum/android/cafe/activity/select/fragment/loader/ApiLoader;", "Lnet/daum/android/cafe/model/CafesAndFavoriteTables;", "Lnet/daum/android/cafe/activity/select/fragment/adapter/type/CafeAndTableSelectAdapter$Item;", "getFavoriteTablesUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/favorite/GetFavoriteTablesUseCase;", "getCafeListUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/compat/GetCafeListUseCase;", "<init>", "(Lnet/daum/android/cafe/v5/domain/usecase/favorite/GetFavoriteTablesUseCase;Lnet/daum/android/cafe/v5/domain/usecase/compat/GetCafeListUseCase;)V", "getGetFavoriteTablesUseCase", "()Lnet/daum/android/cafe/v5/domain/usecase/favorite/GetFavoriteTablesUseCase;", "getGetCafeListUseCase", "()Lnet/daum/android/cafe/v5/domain/usecase/compat/GetCafeListUseCase;", "searchableSelectView", "Lnet/daum/android/cafe/activity/select/fragment/SearchableSelectView;", "requestCafeAndFavoriteTableList", "", "bind", "view", "load", "unsubscribe", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class f0 extends CafeStateViewModel implements a {
    public static final int $stable = 8;
    public final e r;
    public final net.daum.android.cafe.v5.domain.usecase.compat.e s;
    public C t;

    public f0(e e0, net.daum.android.cafe.v5.domain.usecase.compat.e e1) {
        A.checkNotNullParameter(e0, "getFavoriteTablesUseCase");
        A.checkNotNullParameter(e1, "getCafeListUseCase");
        super(null, 1, null);
        this.r = e0;
        this.s = e1;
    }

    public static final C access$getSearchableSelectView$p(f0 f00) {
        return f00.t;
    }

    @Override  // cb.a
    public void bind(C c0) {
        A.checkNotNullParameter(c0, "view");
        this.t = c0;
    }

    public final net.daum.android.cafe.v5.domain.usecase.compat.e getGetCafeListUseCase() {
        return this.s;
    }

    public final e getGetFavoriteTablesUseCase() {
        return this.r;
    }

    @Override  // cb.a
    public void load() {
        j.launchIn(j.onEach(j.zip(new d0(new a0(new c0(this.s.invoke()))), new e0(new b0(j.catch(this.r.invoke(), new WriteCafeSelectViewModel.requestCafeAndFavoriteTableList.second.1(null)))), new WriteCafeSelectViewModel.requestCafeAndFavoriteTableList.1(null)), new WriteCafeSelectViewModel.requestCafeAndFavoriteTableList.2(this, null)), this.getScope());
    }

    @Override  // cb.a
    public void unsubscribe() {
    }
}

