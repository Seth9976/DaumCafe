package net.daum.android.cafe.activity.write.article;

import O7.d;
import U7.q;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.model.Cafes;
import net.daum.android.cafe.model.CafesAndFavoriteTables;
import net.daum.android.cafe.v5.domain.model.FavoriteTableInfoModel;
import net.daum.android.cafe.v5.domain.model.TableSummaryModel;
import net.daum.android.cafe.v5.presentation.model.FavoriteTable;

@d(c = "net.daum.android.cafe.activity.write.article.WriteCafeSelectViewModel$requestCafeAndFavoriteTableList$1", f = "WriteCafeSelectViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u00032\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005H\n"}, d2 = {"<anonymous>", "Lnet/daum/android/cafe/model/CafesAndFavoriteTables;", "result1", "Lnet/daum/android/cafe/model/Cafes;", "result2", "", "Lnet/daum/android/cafe/v5/domain/model/FavoriteTableInfoModel;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class WriteCafeSelectViewModel.requestCafeAndFavoriteTableList.1 extends SuspendLambda implements q {
    Object L$0;
    Object L$1;
    int label;

    public WriteCafeSelectViewModel.requestCafeAndFavoriteTableList.1(kotlin.coroutines.d d0) {
        super(3, d0);
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        return this.invoke(((Cafes)object0), ((List)object1), ((kotlin.coroutines.d)object2));
    }

    public final Object invoke(Cafes cafes0, List list0, kotlin.coroutines.d d0) {
        WriteCafeSelectViewModel.requestCafeAndFavoriteTableList.1 writeCafeSelectViewModel$requestCafeAndFavoriteTableList$10 = new WriteCafeSelectViewModel.requestCafeAndFavoriteTableList.1(d0);
        writeCafeSelectViewModel$requestCafeAndFavoriteTableList$10.L$0 = cafes0;
        writeCafeSelectViewModel$requestCafeAndFavoriteTableList$10.L$1 = list0;
        return writeCafeSelectViewModel$requestCafeAndFavoriteTableList$10.invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Cafes cafes0 = (Cafes)this.L$0;
        List list0 = (List)this.L$1;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        for(Object object1: list0) {
            TableSummaryModel tableSummaryModel0 = ((FavoriteTableInfoModel)object1).getTable();
            arrayList0.add(FavoriteTable.Companion.from(tableSummaryModel0));
        }
        return new CafesAndFavoriteTables(cafes0, arrayList0);
    }
}

