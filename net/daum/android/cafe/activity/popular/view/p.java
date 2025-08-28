package net.daum.android.cafe.activity.popular.view;

import Ib.L0;
import U7.l;
import java.util.List;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.popular.adapter.PopularListAdapter;
import net.daum.android.cafe.model.popular.PopularCardType;
import net.daum.android.cafe.model.popular.PopularCategory;
import net.daum.android.cafe.model.popular.PopularPage;
import net.daum.android.cafe.v5.presentation.base.CafeNewBaseFragment;

public final class p implements l {
    public final int b;
    public final CafeNewBaseFragment c;

    public p(CafeNewBaseFragment cafeNewBaseFragment0, int v) {
        this.b = v;
        this.c = cafeNewBaseFragment0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        Object object1 = null;
        CafeNewBaseFragment cafeNewBaseFragment0 = this.c;
        switch(this.b) {
            case 0: {
                if(((List)object0) != null) {
                    Object object2 = null;
                    for(Object object3: ((List)object0)) {
                        if(((PopularPage)object3).getCategory().getCategoryType() == ((PopularListFragment)cafeNewBaseFragment0).w) {
                            object2 = object3;
                            break;
                        }
                    }
                    if(((PopularPage)object2) != null) {
                        PopularCategory popularCategory0 = ((PopularPage)object2).getCategory();
                        ((PopularListFragment)cafeNewBaseFragment0).x = popularCategory0;
                        PopularCategory popularCategory1 = popularCategory0 == null ? null : ((PopularListFragment)cafeNewBaseFragment0).r(popularCategory0);
                        L0 l00 = ((PopularListFragment)cafeNewBaseFragment0).n();
                        l00.fragmentPopularList.setItemViewCacheSize(0x80000000);
                        l00.fragmentPopularList.getRecycledViewPool().clear();
                        l00.fragmentPopularList.getRecycledViewPool().setMaxRecycledViews(PopularCardType.TYPE_ARTICLE.getViewType(), 0);
                        l00.fragmentPopularList.setItemViewCacheSize(2);
                        q q0 = new q(l00.fragmentPopularList);
                        l00.fragmentPopularList.postDelayed(q0, 500L);
                        PopularListAdapter popularListAdapter0 = ((PopularListFragment)cafeNewBaseFragment0).u;
                        if(popularListAdapter0 == null) {
                            A.throwUninitializedPropertyAccessException("popularListAdapter");
                        }
                        else {
                            object1 = popularListAdapter0;
                        }
                        ((PopularListAdapter)object1).setItems(((PopularPage)object2), popularCategory1);
                    }
                }
                return L.INSTANCE;
            }
            case 1: {
                if(((PopularListFragment)cafeNewBaseFragment0).x != null) {
                    return L.INSTANCE;
                }
                A.checkNotNull(((List)object0));
                for(Object object4: ((List)object0)) {
                    if(((PopularCategory)object4).getCategoryType() == ((PopularListFragment)cafeNewBaseFragment0).w) {
                        object1 = object4;
                        break;
                    }
                    if(false) {
                        break;
                    }
                }
                if(((PopularCategory)object1) != null) {
                    ((PopularListFragment)cafeNewBaseFragment0).r(((PopularCategory)object1));
                    ((PopularListFragment)cafeNewBaseFragment0).x = (PopularCategory)object1;
                }
                return L.INSTANCE;
            }
            default: {
                ((PopularMainFragment)cafeNewBaseFragment0).n().fragmentPopularViewpager.setCurrentItem(((int)(((Integer)object0))), false);
                return L.INSTANCE;
            }
        }
    }
}

