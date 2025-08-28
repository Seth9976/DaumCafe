package net.daum.android.cafe.activity.popular.view;

import Ga.c;
import O7.d;
import U7.p;
import android.content.DialogInterface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.collections.x0;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.model.popular.PopularCategory;
import net.daum.android.cafe.model.popular.PopularCategoryType;

@d(c = "net.daum.android.cafe.activity.popular.view.PopularListFragment$initObserveViewModel$4", f = "PopularListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/activity/popular/event/PopularEvent;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class PopularListFragment.initObserveViewModel.4 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public PopularListFragment.initObserveViewModel.4(PopularListFragment popularListFragment0, kotlin.coroutines.d d0) {
        PopularListFragment.this = popularListFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new PopularListFragment.initObserveViewModel.4(PopularListFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    public final Object invoke(Ga.d d0, kotlin.coroutines.d d1) {
        return ((PopularListFragment.initObserveViewModel.4)this.create(d0, d1)).invokeSuspend(L.INSTANCE);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((Ga.d)object0), ((kotlin.coroutines.d)object1));
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object2;
        Ga.d d0 = (Ga.d)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        if(!(d0 instanceof c) || PopularListFragment.access$getCategoryType$p(PopularListFragment.this) != PopularCategoryType.CATEGORY_DAILY) {
            return L.INSTANCE;
        }
        Iterable iterable0 = ((c)d0).getCategories();
        ArrayList arrayList0 = new ArrayList();
        for(Object object1: iterable0) {
            if(((PopularCategory)object1).isCategoryDaily()) {
                arrayList0.add(object1);
            }
        }
        net.daum.android.cafe.activity.popular.view.r r0 = new net.daum.android.cafe.activity.popular.view.r(PopularListFragment.this, arrayList0, 2);
        Iterable iterable1 = s0.withIndex(arrayList0);
        PopularListFragment popularListFragment0 = PopularListFragment.this;
        Iterator iterator1 = iterable1.iterator();
        while(true) {
            object2 = null;
            if(!iterator1.hasNext()) {
                break;
            }
            Object object3 = iterator1.next();
            String s = ((PopularCategory)((x0)object3).getValue()).getId();
            PopularCategory popularCategory0 = PopularListFragment.access$getPageCategory$p(popularListFragment0);
            if(popularCategory0 != null) {
                object2 = popularCategory0.getId();
            }
            if(A.areEqual(s, object2)) {
                object2 = object3;
                break;
            }
        }
        String[] arr_s = PopularListFragment.access$getDialogItem(PopularListFragment.this, PopularCategoryType.CATEGORY_DAILY, arrayList0);
        String s1 = PopularListFragment.this.getString(Z0.popular_dialog_daily_title);
        A.checkNotNullExpressionValue(s1, "getString(...)");
        PopularListFragment.access$showSelectDialog(PopularListFragment.this, r0, arr_s, (((x0)object2) == null ? -1 : ((x0)object2).getIndex()), s1);
        return L.INSTANCE;
    }

    private static final void invokeSuspend$lambda$1(PopularListFragment popularListFragment0, List list0, DialogInterface dialogInterface0, int v) {
        PopularListFragment.access$setLastDailyIndex$p(popularListFragment0, v);
        if(PopularListFragment.access$getLastDailyIndex$p(popularListFragment0) == 0) {
            PopularListFragment.access$getViewModel(popularListFragment0).loadListAll(true, popularListFragment0.getAdLoaders());
        }
        else {
            PopularCategory popularCategory0 = (PopularCategory)list0.get(v);
            PopularFragmentViewModel.loadList$default(PopularListFragment.access$getViewModel(popularListFragment0), popularCategory0.getType(), popularCategory0.getId(), 1, popularListFragment0.getAdLoaders(), false, 16, null);
        }
        dialogInterface0.dismiss();
    }
}

