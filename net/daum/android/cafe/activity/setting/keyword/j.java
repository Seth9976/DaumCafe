package net.daum.android.cafe.activity.setting.keyword;

import B1.b;
import O.i;
import U7.l;
import U7.q;
import androidx.compose.foundation.lazy.LazyListIntervalContent;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.runtime.D0;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.setting.keyword.entity.ToastType;
import net.daum.android.cafe.activity.setting.keyword.state.NotificationState;
import net.daum.android.cafe.db.history.visit.VisitLogDao_Impl;
import net.daum.android.cafe.db.history.visit.h;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.TiaraSectionKt;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.model.RequestResult;
import net.daum.android.cafe.push.f;
import net.daum.android.cafe.v5.presentation.base.W;
import net.daum.android.cafe.v5.presentation.base.s;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;
import net.daum.android.cafe.v5.presentation.model.OcafeShotSearchPost;
import net.daum.android.cafe.v5.presentation.model.OtableHome;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.HomeTrendKeywordListItemKt.TrendKeywordAnimationLazyColumn.lambda.24.lambda.23.lambda.22.lambda.21..inlined.itemsIndexed.default.2;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.HomeTrendKeywordListItemKt.TrendKeywordAnimationLazyColumn.lambda.24.lambda.23.lambda.22.lambda.21..inlined.itemsIndexed.default.3;
import net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.OcafeSearchShotFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.I;
import net.daum.android.cafe.v5.presentation.screen.otable.OcafeFavoriteViewModel;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel;
import net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostFragment;
import t7.m;
import v7.a;

public final class j implements l {
    public final int b;
    public final Object c;
    public final Object d;

    public j(int v, Object object0, Object object1) {
        this.b = v;
        this.c = object0;
        this.d = object1;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        Object object1 = this.c;
        Object object2 = this.d;
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((RequestResult)object0), "it");
                ((KeywordNotiSettingViewModel)object1).getClass();
                ToastType toastType0 = ((NotificationState)object2).isYes() ? ToastType.KEYWORD_NOTIFICATION_ON_SUCCEED : ToastType.KEYWORD_NOTIFICATION_OFF_SUCCEED;
                ((KeywordNotiSettingViewModel)object1).j.setValue(toastType0);
                ((KeywordNotiSettingViewModel)object1).getKeywordList();
                return L.INSTANCE;
            }
            case 1: {
                if(((ArrayList)object0) != null) {
                    ((l)object1).invoke(((ArrayList)object0));
                    return L.INSTANCE;
                }
                ((l)object2).invoke(new NullPointerException());
                return L.INSTANCE;
            }
            case 2: {
                A.checkNotNullParameter(((b)object0), "_connection");
                ((VisitLogDao_Impl)object1).b.insert(((b)object0), ((h)object2));
                return L.INSTANCE;
            }
            case 3: {
                A.checkNotNullParameter(((Throwable)object0), "throwable");
                ((RetrofitManager)object1).getClass();
                RetrofitManager.a(((Throwable)object0));
                ((RetrofitManager)object1).unsubscribeCompletable(((a)object2));
                return L.INSTANCE;
            }
            case 4: {
                A.checkNotNullParameter(((b)object0), "_connection");
                ((net.daum.android.cafe.push.l)object1).b.insert(((b)object0), ((f)object2));
                return L.INSTANCE;
            }
            case 5: {
                if(((Throwable)object0) != null) {
                    ((ConcurrentHashMap)object1).remove(((String)object2));
                }
                return L.INSTANCE;
            }
            case 6: {
                A.checkNotNullParameter(((s)object0), "$this$setState");
                ((Tc.l)((l)object1).invoke(((W)object2).getState())).update$app_prodRelease(((W)object2).getAsyncState());
                return (s)((W)object2).getState();
            }
            case 7: {
                A.checkNotNullParameter(((LazyListScope)object0), "$this$LazyRow");
                if(((q)object1) != null) {
                    LazyListScope.item$default(((LazyListScope)object0), null, null, androidx.compose.runtime.internal.b.composableLambdaInstance(0xF5801FDA, true, new Vc.j(((q)object1), 3)), 3, null);
                }
                ((l)object2).invoke(((LazyListScope)object0));
                return L.INSTANCE;
            }
            case 8: {
                A.checkNotNullParameter(((LazyListScope)object0), "$this$LazyColumn");
                ((LazyListIntervalContent)(((LazyListScope)object0))).items(((List)object1).size(), null, new HomeTrendKeywordListItemKt.TrendKeywordAnimationLazyColumn.lambda.24.lambda.23.lambda.22.lambda.21..inlined.itemsIndexed.default.2(((List)object1)), androidx.compose.runtime.internal.b.composableLambdaInstance(0xBEF78951, true, new HomeTrendKeywordListItemKt.TrendKeywordAnimationLazyColumn.lambda.24.lambda.23.lambda.22.lambda.21..inlined.itemsIndexed.default.3(((List)object1), ((androidx.compose.runtime.internal.a)object2))));
                return L.INSTANCE;
            }
            case 9: {
                i i0 = (i)object0;
                ((D0)object2).setValue(Boolean.valueOf(!((Boolean)((D0)object2).getValue()).booleanValue()));
                ((U7.a)object1).invoke();
                return L.INSTANCE;
            }
            case 10: {
                A.checkNotNullParameter(((OcafeProfile)object0), "it");
                ((OcafeSearchShotFragment)object1).p().toggleRecommendPost(((OcafeShotSearchPost)object2));
                return L.INSTANCE;
            }
            case 11: {
                A.checkNotNullParameter(((OtableHome)object0), "it");
                ((OtableViewModel)object1).onEnter(((OtableHome)object0));
                ((l)object2).invoke(new I(((OtableHome)object0)));
                return L.INSTANCE;
            }
            case 12: {
                A.checkNotNullParameter(((OcafeProfile)object0), "it");
                OcafeFavoriteViewModel.toggleFavorite$default(OtablePostFragment.access$getOcafeFavoriteActivityViewModel(((OtablePostFragment)object1)), ((OtablePostFragment)object1).requireTableId(), ((FavoriteState)object2), false, 4, null);
                TiaraSectionKt.clickCode$default(((OtablePostFragment)object1).i(), Layer.popup_yes_btn, null, null, null, 14, null);
                return L.INSTANCE;
            }
            case 13: {
                return ((t7.l)object1).b(((m)object2), ((d)object0));
            }
            default: {
                return ((t7.l)object1).c(((List)object2), ((d)object0));
            }
        }
    }
}

