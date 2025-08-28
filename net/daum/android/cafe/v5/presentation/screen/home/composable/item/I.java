package net.daum.android.cafe.v5.presentation.screen.home.composable.item;

import Ib.w1;
import Tc.c;
import U7.l;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.Button;
import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.w;
import com.kakao.kphotopicker.PhotoPickerConfig;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.reflect.d;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.j;
import net.daum.android.cafe.v5.domain.model.OcafeSearchShotResultOrder;
import net.daum.android.cafe.v5.presentation.model.CreatedTablesResponse;
import net.daum.android.cafe.v5.presentation.model.OcafeShotSearchPost;
import net.daum.android.cafe.v5.presentation.model.OcafeShotSearchPostPage;
import net.daum.android.cafe.v5.presentation.model.SuspendProfileList;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.StarArticle;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendTablePost;
import net.daum.android.cafe.v5.presentation.model.home.HomeTrendKeywordItem.Keyword;
import net.daum.android.cafe.v5.presentation.screen.ocafe.explore.C;
import net.daum.android.cafe.v5.presentation.screen.ocafe.explore.TableExploreFloatingButtonType;
import net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.OcafeMainNavigationAction;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined.f;
import net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.v;

public final class i implements l {
    public final int b;

    public i(int v) {
        this.b = v;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((StarArticle)object0), "it");
                return L.INSTANCE;
            }
            case 1: {
                ((Long)object0).longValue();
                return L.INSTANCE;
            }
            case 2: {
                A.checkNotNullParameter(((HomeRecommendTablePost)object0), "it");
                return L.INSTANCE;
            }
            case 3: {
                A.checkNotNullParameter(((Keyword)object0), "it");
                return L.INSTANCE;
            }
            case 4: {
                A.checkNotNullParameter(((Context)object0), "context");
                w1 w10 = w1.inflate(LayoutInflater.from(((Context)object0)), null, false);
                A.checkNotNullExpressionValue(w10.itemPopularCardTouchArea, "itemPopularCardTouchArea");
                d d0 = G.getOrCreateKotlinClass(Button.class);
                j.applyAccessibilityInfo$default(w10.itemPopularCardTouchArea, d0, null, null, null, null, null, 62, null);
                A.checkNotNullExpressionValue(w10, "apply(...)");
                return w10.getRoot();
            }
            case 5: {
                A.checkNotNullParameter(((AnimatedContentTransitionScope)object0), "$this$AnimatedContent");
                return AnimatedContentKt.togetherWith(EnterExitTransitionKt.slideInVertically$default(null, new i(6), 1, null), EnterExitTransitionKt.slideOutVertically$default(null, new i(7), 1, null));
            }
            case 6: {
                ((Integer)object0).intValue();
                return (Integer)object0;
            }
            case 7: {
                return (int)(-((int)(((Integer)object0))));
            }
            case 8: {
                A.checkNotNullParameter(((C)object0), "$this$launchInScopeWithState");
                return ((C)object0).getTabsState();
            }
            case 9: {
                A.checkNotNullParameter(((C)object0), "$this$setState");
                return C.copy$default(((C)object0), null, null, null, TableExploreFloatingButtonType.CreateTable, true, 7, null);
            }
            case 10: {
                A.checkNotNullParameter(((C)object0), "$this$setState");
                return ((C)object0).getChangedFavoriteState() == null ? ((C)object0) : C.copy$default(((C)object0), null, null, null, null, false, 27, null);
            }
            case 11: {
                A.checkNotNullParameter(((OcafeMainNavigationAction)object0), "it");
                return L.INSTANCE;
            }
            case 12: {
                A.checkNotNullParameter(((Context)object0), "context");
                Ib.C c0 = Ib.C.inflate(LayoutInflater.from(((Context)object0)), null, false);
                A.checkNotNullExpressionValue(c0, "inflate(...)");
                Object object1 = c0.getRoot();
                ((View)object1).setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
                return object1;
            }
            case 13: {
                A.checkNotNullParameter(((w)object0), "$this$semantics");
                return L.INSTANCE;
            }
            case 14: {
                A.checkNotNullParameter(((w)object0), "$this$semantics");
                SemanticsPropertiesKt.heading(((w)object0));
                return L.INSTANCE;
            }
            case 15: {
                A.checkNotNullParameter(((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked.d)object0), "$this$launchInScopeWithState");
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked.d)object0).getItems();
            }
            case 16: {
                A.checkNotNullParameter(((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked.j)object0), "it");
                return Boolean.valueOf(((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked.j)object0).getBlockProfiles().isEmpty());
            }
            case 17: {
                A.checkNotNullParameter(((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.createdtables.d)object0), "$this$launchInScopeWithState");
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.createdtables.d)object0).getTableItems();
            }
            case 18: {
                A.checkNotNullParameter(((CreatedTablesResponse)object0), "it");
                return Boolean.valueOf(((CreatedTablesResponse)object0).getCreatedTables().isEmpty());
            }
            case 19: {
                A.checkNotNullParameter(((f)object0), "$this$launchInScopeWithState");
                return ((f)object0).getTableItems();
            }
            case 20: {
                A.checkNotNullParameter(((c)object0), "it");
                return Boolean.valueOf(((c)object0).getItems().isEmpty());
            }
            case 21: {
                A.checkNotNullParameter(((OcafeShotSearchPost)object0), "it");
                return L.INSTANCE;
            }
            case 22: {
                A.checkNotNullParameter(((String)object0), "it");
                return L.INSTANCE;
            }
            case 23: {
                A.checkNotNullParameter(((OcafeSearchShotResultOrder)object0), "it");
                return L.INSTANCE;
            }
            case 24: {
                A.checkNotNullParameter(((v)object0), "$this$launchInScopeWithState");
                return ((v)object0).getSearchedItems();
            }
            case 25: {
                A.checkNotNullParameter(((OcafeShotSearchPostPage)object0), "it");
                return Boolean.valueOf(((OcafeShotSearchPostPage)object0).getList().isEmpty());
            }
            case 26: {
                A.checkNotNullParameter(((Throwable)object0), "obj");
                ((Throwable)object0).printStackTrace();
                return L.INSTANCE;
            }
            case 27: {
                A.checkNotNullParameter(((PhotoPickerConfig)object0), "$this$startPickPhoto");
                ((PhotoPickerConfig)object0).setTotalImageCountLimitRes(Z0.CommentWriter_picker_limit_image_count_custom_alert);
                return L.INSTANCE;
            }
            case 28: {
                A.checkNotNullParameter(((net.daum.android.cafe.v5.presentation.screen.otable.details.v)object0), "$this$launchInScopeWithState");
                return ((net.daum.android.cafe.v5.presentation.screen.otable.details.v)object0).getSuspendProfileList();
            }
            default: {
                A.checkNotNullParameter(((SuspendProfileList)object0), "it");
                return Boolean.valueOf(((SuspendProfileList)object0).getSuspendProfiles().isEmpty());
            }
        }
    }
}

