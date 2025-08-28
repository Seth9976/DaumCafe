package net.daum.android.cafe.v5.presentation.screen.home;

import U7.a;
import java.util.List;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.extension.w;
import net.daum.android.cafe.v5.domain.model.home.HomeCategoryTypeModel;
import net.daum.android.cafe.v5.presentation.model.home.HomeCategoryPopularArticleItem.Category;
import net.daum.android.cafe.v5.presentation.model.home.HomeCategoryPopularArticleItem.CategoryAndArticles;
import net.daum.android.cafe.v5.presentation.model.home.HomeHotPlaceItem;

public final class t implements a {
    public final int b;
    public final HomeViewModel c;
    public final Object d;
    public final Object e;

    public t(HomeViewModel homeViewModel0, Object object0, Object object1, int v) {
        this.b = v;
        this.c = homeViewModel0;
        this.d = object0;
        this.e = object1;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        if(this.b != 0) {
            h h0 = this.c.w.invoke(((List)this.d));
            net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.updateHotPlaces.1.1.1 homeViewModel$updateHotPlaces$1$1$10 = new net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.updateHotPlaces.1.1.1(HomeHotPlaceItem.Companion);
            h h1 = this.c.mapData(h0, homeViewModel$updateHotPlaces$1$1$10);
            net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.updateHotPlaces.1.1.2 homeViewModel$updateHotPlaces$1$1$20 = new net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.updateHotPlaces.1.1.2(this.c, ((w)this.e), null);
            return this.c.onSuccess(h1, homeViewModel$updateHotPlaces$1$1$20);
        }
        HomeCategoryTypeModel homeCategoryTypeModel0 = ((Category)this.e).getType();
        h h2 = this.c.u.invoke(((String)this.d), ((Category)this.e).getId(), homeCategoryTypeModel0);
        net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.refreshCategoryArticle.1.1 homeViewModel$refreshCategoryArticle$1$10 = new net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.refreshCategoryArticle.1.1(CategoryAndArticles.Companion);
        return this.c.mapData(h2, homeViewModel$refreshCategoryArticle$1$10);
    }
}

