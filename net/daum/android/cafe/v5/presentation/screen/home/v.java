package net.daum.android.cafe.v5.presentation.screen.home;

import U7.l;
import Yb.g;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.n0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.extension.m;
import net.daum.android.cafe.extension.w;
import net.daum.android.cafe.model.ArticleInfo;
import net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow;
import net.daum.android.cafe.v5.presentation.model.home.HomeHotPlaceItem.HomeHotPlace;
import net.daum.android.cafe.v5.presentation.model.home.HomeHotPlaceItem.HotPlaceArticle;
import net.daum.android.cafe.v5.presentation.model.home.HomeHotPlaceItem;

public final class v implements l {
    public final int b;
    public final Object c;

    public v(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        List list0;
        boolean z;
        Object object1 = this.c;
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((s)object0), "curState");
                w w0 = m.getCurrentHourMin();
                w w1 = ((HomeViewModel)object1).C;
                if(w1 == null) {
                    return L.INSTANCE;
                }
                if(w0.getHour() == w1.getHour()) {
                    if(w0.getMin() >= w1.getMin() + 1) {
                        z = false;
                        goto label_16;
                    }
                    return L.INSTANCE;
                }
                else {
                    z = true;
                }
            label_16:
                if(z) {
                    list0 = h0.emptyList();
                }
                else {
                    ArrayList arrayList0 = new ArrayList();
                    for(Object object2: ((s)object0).getHomeItems().getItems()) {
                        if(object2 instanceof HomeHotPlaceItem) {
                            arrayList0.add(object2);
                        }
                    }
                    ArrayList arrayList1 = new ArrayList();
                    for(Object object3: arrayList0) {
                        n0.addAll(arrayList1, ((HomeHotPlaceItem)object3).getHotPlaces());
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for(Object object4: arrayList1) {
                        if(!((HomeHotPlace)object4).getArticles().isEmpty()) {
                            arrayList2.add(object4);
                        }
                    }
                    list0 = new ArrayList(i0.collectionSizeOrDefault(arrayList2, 10));
                    for(Object object5: arrayList2) {
                        ((ArrayList)list0).add(((HotPlaceArticle)s0.first(((HomeHotPlace)object5).getArticles())).getGrpCode());
                    }
                }
                ((HomeViewModel)object1).launchInScopeWithState(((HomeViewModel)object1).mapIfSuccess(CafeStateStoreFlow.stateValueFlow$default(((HomeViewModel)object1), null, new t(((HomeViewModel)object1), list0, w0, 1), 1, null), new net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.updateHotPlaces.1.2(z, null)));
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((g)object0), "it");
                ((u)object1).invoke();
                return L.INSTANCE;
            }
            case 2: {
                A.checkNotNullParameter(((ArticleInfo)object0), "it");
                ((HomeFragment)object1).q(((ArticleInfo)object0).getGrpcode(), ((ArticleInfo)object0).getFldid(), ((ArticleInfo)object0).getDataid());
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((DrawScope)object0), "$this$drawBehind");
                DrawScope.drawRect-n-J9OG0$default(((DrawScope)object0), ((o)object1).getNavigationColor-0d7_KjU(), 0L, 0L, 0.0f, null, null, 0, 0x7E, null);
                return L.INSTANCE;
            }
        }
    }
}

