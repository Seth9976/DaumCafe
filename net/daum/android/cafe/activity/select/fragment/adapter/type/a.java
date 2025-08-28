package net.daum.android.cafe.activity.select.fragment.adapter.type;

import Tc.t;
import U7.l;
import android.content.Context;
import androidx.compose.runtime.S1;
import androidx.lifecycle.E0;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.extension.h;
import net.daum.android.cafe.model.Cafe;
import net.daum.android.cafe.v5.domain.model.OcafeProfileLookupModel;
import net.daum.android.cafe.v5.presentation.base.CafeStateStore;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.s;
import net.daum.android.cafe.v5.presentation.model.CommentShort;
import net.daum.android.cafe.v5.presentation.model.FavoriteTable;
import net.daum.android.cafe.v5.presentation.model.OcafeBanner;
import net.daum.android.cafe.v5.presentation.model.OcafeLabel;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;
import net.daum.android.cafe.v5.presentation.model.PopularTable;
import net.daum.android.cafe.v5.presentation.model.RecommendTable;
import net.daum.android.cafe.v5.presentation.model.TableRestrictedType;
import net.daum.android.cafe.v5.presentation.model.home.HomeBanner;
import net.daum.android.cafe.v5.presentation.model.home.HomeCategoryPopularArticleItem.Article;
import net.daum.android.cafe.v5.presentation.model.home.HomeCategoryPopularArticleItem.CategoryAndArticles;
import net.daum.android.cafe.v5.presentation.model.home.HomeNoticeItem;
import net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem.QuickIcon;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendCafeItem.CafeArticle;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.FandomCafe;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.RecommendFanCafe;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.StarArticle;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendTable;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendTablePost;
import net.daum.android.cafe.v5.presentation.model.home.HomeTrendKeywordItem;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.OcafeProfilePostsViewModel;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked.OcafeProfileBlockedFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.OcafeProfileCommentsViewModel;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.e;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.adapter.m;
import net.daum.android.cafe.v5.presentation.screen.otable.home.OtableHomeFragment;

public final class a implements U7.a {
    public final int b;
    public final Object c;
    public final Object d;

    public a(int v, Object object0, Object object1) {
        this.b = v;
        this.c = object0;
        this.d = object1;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        Object object0 = this.d;
        Object object1 = this.c;
        switch(this.b) {
            case 0: {
                Cafe cafe0 = ((d)object0).getCafe();
                ((k)object1).a.invoke(cafe0);
                return L.INSTANCE;
            }
            case 1: {
                FavoriteTable favoriteTable0 = ((f)object0).getTable();
                ((k)object1).b.invoke(favoriteTable0);
                return L.INSTANCE;
            }
            case 2: {
                ((l)object1).invoke(((h)object0));
                return true;
            }
            case 3: {
                if(((s)object1) == null) {
                    throw new IllegalStateException("CafeStateStore is null");
                }
                return new CafeStateStore(((s)object1), E0.getViewModelScope(((CafeStateViewModel)object0)));
            }
            case 4: {
                ((CafeStateViewModel)object1).tryEmit(((CafeStateViewModel)object1).getGoToEditProfileEvent(), ((OcafeProfile)object0));
                return L.INSTANCE;
            }
            case 5: {
                ((l)object1).invoke(((CommentShort)object0));
                return L.INSTANCE;
            }
            case 6: {
                if(((net.daum.android.cafe.v5.presentation.screen.drawer.composable.a)object1).isNotEmptyQuery()) {
                    ((U7.a)object0).invoke();
                }
                return L.INSTANCE;
            }
            case 7: {
                ((l)object1).invoke(((HomeBanner)object0));
                return L.INSTANCE;
            }
            case 8: {
                if(!A.areEqual(((Sc.a)object1).getLoadState(), t.INSTANCE)) {
                    ((l)object0).invoke(((CategoryAndArticles)((Sc.a)object1).getData()).getCategory());
                }
                return L.INSTANCE;
            }
            case 9: {
                ((l)object1).invoke(((Article)object0));
                return L.INSTANCE;
            }
            case 10: {
                ((l)object1).invoke(((HomeNoticeItem)object0).getNotice());
                return L.INSTANCE;
            }
            case 11: {
                ((l)object1).invoke(((QuickIcon)object0));
                return L.INSTANCE;
            }
            case 12: {
                ((l)object1).invoke(((CafeArticle)object0));
                return L.INSTANCE;
            }
            case 13: {
                ((l)object1).invoke(((net.daum.android.cafe.v5.presentation.model.home.HomeRecommendCafeItem.Cafe)object0));
                return L.INSTANCE;
            }
            case 14: {
                ((l)object1).invoke(((FandomCafe)object0));
                return L.INSTANCE;
            }
            case 15: {
                ((l)object1).invoke(((RecommendFanCafe)object0).getFanCafe());
                return L.INSTANCE;
            }
            case 16: {
                ((l)object1).invoke(((StarArticle)object0));
                return L.INSTANCE;
            }
            case 17: {
                ((l)object1).invoke(((HomeRecommendTable)object0).getTableId());
                return L.INSTANCE;
            }
            case 18: {
                ((l)object1).invoke(((HomeRecommendTablePost)object0));
                return L.INSTANCE;
            }
            case 19: {
                return S1.mutableStateOf$default(((HomeTrendKeywordItem)object1).toTimeText(((Context)object0)), null, 2, null);
            }
            case 20: {
                ((l)object1).invoke(((OcafeBanner)object0));
                return L.INSTANCE;
            }
            case 21: {
                ((l)object1).invoke(((OcafeLabel)object0));
                return L.INSTANCE;
            }
            case 22: {
                ((l)object1).invoke(((RecommendTable)object0));
                return L.INSTANCE;
            }
            case 23: {
                ((l)object1).invoke(((PopularTable)object0).getTableId());
                return L.INSTANCE;
            }
            case 24: {
                return ((OcafeProfilePostsViewModel)object1).ignoreCommonError(((OcafeProfilePostsViewModel)object1).s.invoke(((OcafeProfileLookupModel)object0)));
            }
            case 25: {
                ((OcafeProfileBlockedFragment)object1).p().unblockProfile(((String)object0));
                return L.INSTANCE;
            }
            case 26: {
                return ((OcafeProfileCommentsViewModel)object1).ignoreCommonError(((OcafeProfileCommentsViewModel)object1).s.invoke(((OcafeProfileLookupModel)object0)));
            }
            case 27: {
                ((l)object1).invoke(((e)object0));
                return L.INSTANCE;
            }
            case 28: {
                ((l)object1).invoke(((m)object0).getActionId());
                return L.INSTANCE;
            }
            default: {
                Context context0 = ((OtableHomeFragment)object1).requireContext();
                A.checkNotNullExpressionValue(context0, "requireContext(...)");
                ((OtableHomeFragment)object1).startActivity(net.daum.android.cafe.v5.presentation.screen.otable.restricted.d.INSTANCE.newIntent(context0, ((TableRestrictedType)object0)));
                return L.INSTANCE;
            }
        }
    }
}

