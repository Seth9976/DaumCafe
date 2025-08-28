package net.daum.android.cafe.activity.search.result.post;

import Ab.b;
import U7.a;
import android.content.Context;
import java.util.ArrayList;
import kotlin.L;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.v5.presentation.base.i;
import xd.m;

public final class l implements a {
    public final int b;
    public final SearchPostResultFragment c;

    public l(SearchPostResultFragment searchPostResultFragment0, int v) {
        this.b = v;
        this.c = searchPostResultFragment0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        if(this.b != 0) {
            SearchPostResultFragment searchPostResultFragment0 = this.c;
            searchPostResultFragment0.getClass();
            IntegratedPostSearchFilter.SearchTarget[] arr_integratedPostSearchFilter$SearchTarget = IntegratedPostSearchFilter.SearchTarget.values();
            ArrayList arrayList0 = new ArrayList(arr_integratedPostSearchFilter$SearchTarget.length);
            for(int v = 0; v < arr_integratedPostSearchFilter$SearchTarget.length; ++v) {
                arrayList0.add(searchPostResultFragment0.getString(arr_integratedPostSearchFilter$SearchTarget[v].getDescRes()));
            }
            String[] arr_s = (String[])arrayList0.toArray(new String[0]);
            IntegratedPostSearchFilter.SearchTarget integratedPostSearchFilter$SearchTarget0 = ((f)((i)searchPostResultFragment0.n().getFilterFlow()).getValue()).getSearchTarget();
            Context context0 = searchPostResultFragment0.requireContext();
            A.checkNotNullExpressionValue(context0, "requireContext(...)");
            m m0 = new m(context0, 0, 2, null).setTitle(Z0.Search_target);
            Context context1 = searchPostResultFragment0.requireContext();
            A.checkNotNullExpressionValue(context1, "requireContext(...)");
            m0.setAdapter(db.m.Companion.create(context1, arr_s, integratedPostSearchFilter$SearchTarget0.ordinal()), new b(searchPostResultFragment0, 25)).show();
            CafeBaseFragment.clickCode$default(searchPostResultFragment0, Layer.post_filter, null, null, null, 14, null);
            return L.INSTANCE;
        }
        SearchPostResultFragment searchPostResultFragment1 = this.c;
        IntegratedPostSearchFilter.SearchTarget integratedPostSearchFilter$SearchTarget1 = ((f)((i)searchPostResultFragment1.n().getFilterFlow()).getValue()).getSearchTarget();
        Iterable iterable0 = integratedPostSearchFilter$SearchTarget1.getUsedSortOrders();
        ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            arrayList1.add(searchPostResultFragment1.getString(((IntegratedPostSearchFilter.SortOrder)object0).getDescRes()));
        }
        String[] arr_s1 = (String[])arrayList1.toArray(new String[0]);
        IntegratedPostSearchFilter.SortOrder integratedPostSearchFilter$SortOrder0 = ((f)((i)searchPostResultFragment1.n().getFilterFlow()).getValue()).getSortOrder();
        int v1 = ((f)((i)searchPostResultFragment1.n().getFilterFlow()).getValue()).getSearchTarget().getUsedSortOrders().indexOf(integratedPostSearchFilter$SortOrder0);
        Context context2 = searchPostResultFragment1.requireContext();
        A.checkNotNullExpressionValue(context2, "requireContext(...)");
        m m1 = new m(context2, 0, 2, null).setTitle(Z0.Search_option);
        Context context3 = searchPostResultFragment1.requireContext();
        A.checkNotNullExpressionValue(context3, "requireContext(...)");
        m1.setAdapter(db.m.Companion.create(context3, arr_s1, v1), new Bb.m(17, searchPostResultFragment1, integratedPostSearchFilter$SearchTarget1)).show();
        CafeBaseFragment.clickCode$default(searchPostResultFragment1, Layer.post_sorting_option, null, null, null, 14, null);
        return L.INSTANCE;
    }
}

