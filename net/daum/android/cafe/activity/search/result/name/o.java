package net.daum.android.cafe.activity.search.result.name;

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
import xd.m;

public final class o implements a {
    public final int b;
    public final SearchNameResultFragment c;

    public o(SearchNameResultFragment searchNameResultFragment0, int v) {
        this.b = v;
        this.c = searchNameResultFragment0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        if(this.b != 0) {
            SearchNameResultFragment searchNameResultFragment0 = this.c;
            searchNameResultFragment0.getClass();
            IntegratedNameSearchFilter.SearchTarget[] arr_integratedNameSearchFilter$SearchTarget = IntegratedNameSearchFilter.SearchTarget.values();
            ArrayList arrayList0 = new ArrayList(arr_integratedNameSearchFilter$SearchTarget.length);
            for(int v = 0; v < arr_integratedNameSearchFilter$SearchTarget.length; ++v) {
                arrayList0.add(searchNameResultFragment0.getString(arr_integratedNameSearchFilter$SearchTarget[v].getDescRes()));
            }
            String[] arr_s = (String[])arrayList0.toArray(new String[0]);
            IntegratedNameSearchFilter.SearchTarget integratedNameSearchFilter$SearchTarget0 = ((i)((net.daum.android.cafe.v5.presentation.base.i)searchNameResultFragment0.n().getFilterFlow()).getValue()).getSearchTarget();
            Context context0 = searchNameResultFragment0.requireContext();
            A.checkNotNullExpressionValue(context0, "requireContext(...)");
            m m0 = new m(context0, 0, 2, null).setTitle(Z0.Search_target);
            Context context1 = searchNameResultFragment0.requireContext();
            A.checkNotNullExpressionValue(context1, "requireContext(...)");
            m0.setAdapter(db.m.Companion.create(context1, arr_s, integratedNameSearchFilter$SearchTarget0.ordinal()), new b(searchNameResultFragment0, 24)).show();
            CafeBaseFragment.clickCode$default(searchNameResultFragment0, Layer.name_filter, null, null, null, 14, null);
            return L.INSTANCE;
        }
        SearchNameResultFragment searchNameResultFragment1 = this.c;
        IntegratedNameSearchFilter.SearchTarget integratedNameSearchFilter$SearchTarget1 = ((i)((net.daum.android.cafe.v5.presentation.base.i)searchNameResultFragment1.n().getFilterFlow()).getValue()).getSearchTarget();
        Iterable iterable0 = integratedNameSearchFilter$SearchTarget1.getUsedSortOrders();
        ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            arrayList1.add(searchNameResultFragment1.getString(((IntegratedNameSearchFilter.SortOrder)object0).getDescRes()));
        }
        String[] arr_s1 = (String[])arrayList1.toArray(new String[0]);
        IntegratedNameSearchFilter.SortOrder integratedNameSearchFilter$SortOrder0 = ((i)((net.daum.android.cafe.v5.presentation.base.i)searchNameResultFragment1.n().getFilterFlow()).getValue()).getSortOrder();
        int v1 = ((i)((net.daum.android.cafe.v5.presentation.base.i)searchNameResultFragment1.n().getFilterFlow()).getValue()).getSearchTarget().getUsedSortOrders().indexOf(integratedNameSearchFilter$SortOrder0);
        Context context2 = searchNameResultFragment1.requireContext();
        A.checkNotNullExpressionValue(context2, "requireContext(...)");
        m m1 = new m(context2, 0, 2, null).setTitle(Z0.Search_option);
        Context context3 = searchNameResultFragment1.requireContext();
        A.checkNotNullExpressionValue(context3, "requireContext(...)");
        m1.setAdapter(db.m.Companion.create(context3, arr_s1, v1), new Bb.m(16, searchNameResultFragment1, integratedNameSearchFilter$SearchTarget1)).show();
        CafeBaseFragment.clickCode$default(searchNameResultFragment1, Layer.name_sorting_option, null, null, null, 14, null);
        return L.INSTANCE;
    }
}

