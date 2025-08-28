package net.daum.android.cafe.activity.cafe.home.tabs.recent;

import B1.d;
import Ib.P0;
import Ib.R0;
import La.c;
import La.k;
import U7.l;
import android.content.Context;
import android.os.Bundle;
import androidx.compose.runtime.a0;
import androidx.fragment.app.O;
import androidx.lifecycle.F;
import androidx.room.util.j;
import java.util.List;
import java.util.Map;
import jeb.synthetic.TWR;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.W;
import net.daum.android.cafe.X;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.Z;
import net.daum.android.cafe.activity.cafe.search.suggest.b;
import net.daum.android.cafe.activity.cafe.search.suggest.f;
import net.daum.android.cafe.activity.cafe.search.suggest.i;
import net.daum.android.cafe.activity.image.ImageViewerActivity;
import net.daum.android.cafe.activity.notice.MyNoticeCafeActionSubTab;
import net.daum.android.cafe.activity.notice.MyNoticeViewModel;
import net.daum.android.cafe.activity.notice.cafeaction.NoticeCafeActionFragment;
import net.daum.android.cafe.activity.notice.cafeaction.NoticeCafeActionSubTabFragment;
import net.daum.android.cafe.activity.notice.m;
import net.daum.android.cafe.activity.profile.ProfileActivity;
import net.daum.android.cafe.activity.profile.ProfileActivityViewModel;
import net.daum.android.cafe.activity.profile.ProfileArticleFragment;
import net.daum.android.cafe.activity.profile.ProfileArticleViewModel;
import net.daum.android.cafe.activity.profile.ProfileBlockFragment;
import net.daum.android.cafe.activity.profile.ProfileCommentArticleFragment;
import net.daum.android.cafe.activity.profile.ProfileCommentArticleViewModel;
import net.daum.android.cafe.activity.profile.ProfileFollowerViewModel;
import net.daum.android.cafe.activity.profile.ProfileFollowingViewModel;
import net.daum.android.cafe.activity.profile.ProfileFriendFragment;
import net.daum.android.cafe.activity.profile.entity.ProfileFriendTab;
import net.daum.android.cafe.activity.profile.state.LoadingStatus;
import net.daum.android.cafe.activity.profile.view.D;
import net.daum.android.cafe.activity.profile.w;
import net.daum.android.cafe.activity.profile.x;
import net.daum.android.cafe.activity.search.SearchActivity;
import net.daum.android.cafe.activity.search.main.SearchMainFragment;
import net.daum.android.cafe.activity.search.main.SearchTrendListComposeView;
import net.daum.android.cafe.activity.search.result.SearchTargetInitParam.Post;
import net.daum.android.cafe.activity.search.result.SearchTargetInitParam;
import net.daum.android.cafe.activity.search.result.name.SearchNameResultFragment;
import net.daum.android.cafe.activity.search.result.post.IntegratedPostSearchFilter.SortOrder;
import net.daum.android.cafe.activity.search.result.post.SearchPostResultFragment;
import net.daum.android.cafe.activity.search.result.post.r;
import net.daum.android.cafe.activity.search.result.post.y;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.external.tiara.SearchType;
import net.daum.android.cafe.model.interest.InterestArticleResult;
import net.daum.android.cafe.util.g;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Api;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;
import net.daum.android.cafe.v5.presentation.model.home.HomeTrendKeywordItem.Keyword;
import net.daum.android.cafe.v5.presentation.screen.composable.ad.CafeAdLoader;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public final class o implements l {
    public final int b;
    public final Object c;

    public o(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        int v = 0;
        Object object1 = null;
        Object object2 = this.c;
        switch(this.b) {
            case 0: {
                ((Boolean)object0).booleanValue();
                ((v)object2).setNoticeExpanded(!((v)object2).g);
                return L.INSTANCE;
            }
            case 1: {
                boolean z = ((Boolean)object0).booleanValue();
                b b0 = ((i)object2).c;
                if(b0 == null) {
                    A.throwUninitializedPropertyAccessException("presenter");
                    b0 = null;
                }
                ((f)b0).setUseSearchHistory(z);
                if(z) {
                    b b1 = ((i)object2).c;
                    if(b1 == null) {
                        A.throwUninitializedPropertyAccessException("presenter");
                    }
                    else {
                        object1 = b1;
                    }
                    ((f)object1).getSearchHistory();
                    return L.INSTANCE;
                }
                ((i)object2).displayHistoryResetButton(false);
                ((i)object2).showSearchHistoryOff();
                return L.INSTANCE;
            }
            case 2: {
                Void void0 = (Void)object0;
                ((ImageViewerActivity)object2).finish();
                return L.INSTANCE;
            }
            case 3: {
                ((MyNoticeViewModel)((NoticeCafeActionFragment)object2).t.getValue()).onMyNoticeEvent(m.INSTANCE);
                ((NoticeCafeActionFragment)object2).p(((MyNoticeCafeActionSubTab)MyNoticeCafeActionSubTab.getEntries().get(((int)(((Integer)object0))))));
                return L.INSTANCE;
            }
            case 4: {
                A.checkNotNullParameter(((net.daum.android.cafe.activity.notice.cafeaction.l)object0), "factory");
                a a0 = MyNoticeCafeActionSubTab.getEntries();
                Bundle bundle0 = ((NoticeCafeActionSubTabFragment)object2).getArguments();
                if(bundle0 != null) {
                    v = bundle0.getInt("position", 0);
                }
                return ((Z)(((net.daum.android.cafe.activity.notice.cafeaction.l)object0))).create(((MyNoticeCafeActionSubTab)a0.get(v)));
            }
            case 5: {
                if(((ErrorLayoutType)object0) != null) {
                    ((D)object2).showError(((ErrorLayoutType)object0));
                    return L.INSTANCE;
                }
                ((D)object2).hideError();
                return L.INSTANCE;
            }
            case 6: {
                if(((c)object0) instanceof La.b) {
                    x0.showToast(((ProfileActivity)object2), Z0.ProfileSetting_modify_grade);
                    return L.INSTANCE;
                }
                if(!(((c)object0) instanceof La.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                if(((La.a)(((c)object0))).getThrowable() instanceof NestedCafeException) {
                    x0.showToast(((ProfileActivity)object2), ((NestedCafeException)((La.a)(((c)object0))).getThrowable()).getInternalResultMessage());
                    return L.INSTANCE;
                }
                x0.showToast(((ProfileActivity)object2), Z0.ProfileSetting_modify_grade_fail);
                return L.INSTANCE;
            }
            case 7: {
                Void void1 = (Void)object0;
                Context context0 = ((ProfileArticleFragment)object2).requireContext();
                A.checkNotNullExpressionValue(context0, "requireContext(...)");
                new xd.m(context0, 0, 2, null).setMessage(Z0.ProfileActivity_stop_act_user).setPositiveButton(Z0.ok, new Ab.b(((ProfileArticleFragment)object2), 14)).show();
                return L.INSTANCE;
            }
            case 8: {
                if(((ErrorLayoutType)object0) != null) {
                    ((P0)object2).errorLayout.show(((ErrorLayoutType)object0));
                    return L.INSTANCE;
                }
                ((P0)object2).errorLayout.hide();
                return L.INSTANCE;
            }
            case 9: {
                A.checkNotNullParameter(((Throwable)object0), "it");
                ((ProfileArticleViewModel)object2).g.setValue(LoadingStatus.LoadMoreError);
                return L.INSTANCE;
            }
            case 10: {
                if(((x)object0) instanceof net.daum.android.cafe.activity.profile.v) {
                    ((ProfileActivityViewModel)((ProfileBlockFragment)object2).h.getValue()).setShowProgressLayout(((net.daum.android.cafe.activity.profile.v)(((x)object0))).isShow());
                    return L.INSTANCE;
                }
                if(!(((x)object0) instanceof w)) {
                    throw new NoWhenBranchMatchedException();
                }
                ((ProfileActivityViewModel)((ProfileBlockFragment)object2).h.getValue()).setShowProgressLayout(false);
                x0.showToast(((ProfileBlockFragment)object2).requireContext(), Z0.Toast_unblock_failure);
                return L.INSTANCE;
            }
            case 11: {
                Void void2 = (Void)object0;
                Context context1 = ((ProfileCommentArticleFragment)object2).requireContext();
                A.checkNotNullExpressionValue(context1, "requireContext(...)");
                new xd.m(context1, 0, 2, null).setMessage(Z0.ProfileActivity_stop_act_user).setPositiveButton(Z0.ok, new Ab.b(((ProfileCommentArticleFragment)object2), 15)).show();
                return L.INSTANCE;
            }
            case 12: {
                if(((ErrorLayoutType)object0) != null) {
                    ((R0)object2).errorLayout.show(((ErrorLayoutType)object0));
                    return L.INSTANCE;
                }
                ((R0)object2).errorLayout.hide();
                return L.INSTANCE;
            }
            case 13: {
                A.checkNotNullParameter(((Throwable)object0), "it");
                ((ProfileCommentArticleViewModel)object2).g.setValue(LoadingStatus.LoadMoreError);
                return L.INSTANCE;
            }
            case 14: {
                A.checkNotNullParameter(((Throwable)object0), "it");
                ((ProfileFollowerViewModel)object2).g.setValue(LoadingStatus.LoadMoreError);
                return L.INSTANCE;
            }
            case 15: {
                A.checkNotNullParameter(((Throwable)object0), "it");
                ((ProfileFollowingViewModel)object2).g.setValue(LoadingStatus.LoadMoreError);
                return L.INSTANCE;
            }
            case 16: {
                ((ProfileFriendFragment)object2).l().setFriendTab(k.get$default(ProfileFriendTab.Companion, ((int)(((Integer)object0))), null, 2, null));
                return L.INSTANCE;
            }
            case 17: {
                ((net.daum.android.cafe.activity.profile.view.l)object2).a.getMediator().onUpdateProfileFollowAble(((Boolean)object0));
                return L.INSTANCE;
            }
            case 18: {
                A.checkNotNullParameter(((Keyword)object0), "it");
                O o0 = ((SearchMainFragment)object2).requireActivity();
                SearchActivity searchActivity0 = o0 instanceof SearchActivity ? ((SearchActivity)o0) : null;
                if(searchActivity0 != null) {
                    String s = ((Keyword)object0).getTerm();
                    Post searchTargetInitParam$Post0 = new Post(null, IntegratedPostSearchFilter.SortOrder.Timely, 1, null);
                    searchActivity0.requestSearch(s, SearchType.trend, searchTargetInitParam$Post0);
                }
                return L.INSTANCE;
            }
            case 19: {
                A.checkNotNullParameter(((Keyword)object0), "it");
                l l0 = ((SearchTrendListComposeView)object2).l;
                if(l0 != null) {
                    l0.invoke(((Keyword)object0));
                }
                return L.INSTANCE;
            }
            case 20: {
                A.checkNotNullParameter(((y)object0), "comment");
                ((net.daum.android.cafe.activity.search.result.comment.adapter.c)object2).c.invoke(((y)object0));
                return L.INSTANCE;
            }
            case 21: {
                A.checkNotNullParameter(((net.daum.android.cafe.activity.search.result.name.v)object0), "factory");
                Bundle bundle1 = ((SearchNameResultFragment)object2).requireArguments();
                A.checkNotNullExpressionValue(bundle1, "requireArguments(...)");
                SearchTargetInitParam searchTargetInitParam0 = (SearchTargetInitParam)net.daum.android.cafe.extension.y.getParcelableCompat(bundle1, "SEARCH_TARGET", SearchTargetInitParam.class);
                if(searchTargetInitParam0 == null) {
                    searchTargetInitParam0 = new Post(null, null, 3, null);
                }
                return ((W)(((net.daum.android.cafe.activity.search.result.name.v)object0))).create(searchTargetInitParam0);
            }
            case 22: {
                A.checkNotNullParameter(((r)object0), "factory");
                Bundle bundle2 = ((SearchPostResultFragment)object2).requireArguments();
                A.checkNotNullExpressionValue(bundle2, "requireArguments(...)");
                Post searchTargetInitParam$Post1 = (Post)net.daum.android.cafe.extension.y.getParcelableCompat(bundle2, "SEARCH_TARGET", Post.class);
                if(searchTargetInitParam$Post1 == null) {
                    searchTargetInitParam$Post1 = new Post(null, null, 3, null);
                }
                return ((X)(((r)object0))).create(searchTargetInitParam$Post1);
            }
            case 23: {
                ((net.daum.android.cafe.activity.setting.history.article.k)object2).g.setValue(((List)object0));
                return L.INSTANCE;
            }
            case 24: {
                ((net.daum.android.cafe.activity.setting.interest.f)object2).getClass();
                if(((net.daum.android.cafe.activity.setting.interest.c)object0) instanceof net.daum.android.cafe.activity.setting.interest.b) {
                    InterestArticleResult interestArticleResult0 = ((net.daum.android.cafe.activity.setting.interest.b)(((net.daum.android.cafe.activity.setting.interest.c)object0))).getResult();
                    if(interestArticleResult0.isOff()) {
                        ((net.daum.android.cafe.activity.setting.interest.f)object2).q.onDeleteInterestArticle(interestArticleResult0.getGrpcode(), interestArticleResult0.getFldid(), interestArticleResult0.getDataid());
                        return L.INSTANCE;
                    }
                    ((net.daum.android.cafe.activity.setting.interest.f)object2).q.loadRecentInterestArticleList();
                }
                return L.INSTANCE;
            }
            case 25: {
                net.daum.android.cafe.push.l l1 = (net.daum.android.cafe.push.l)object2;
                A.checkNotNullParameter(((B1.b)object0), "_connection");
                d d0 = ((B1.b)object0).prepare("SELECT * FROM notificationData order by mId DESC limit 1");
                try {
                    int v1 = j.getColumnIndexOrThrow(d0, "mId");
                    int v2 = j.getColumnIndexOrThrow(d0, "notificationId");
                    int v3 = j.getColumnIndexOrThrow(d0, "pushGroup");
                    int v4 = j.getColumnIndexOrThrow(d0, "alert");
                    if(d0.step()) {
                        int v5 = (int)d0.getLong(v1);
                        int v6 = (int)d0.getLong(v2);
                        String s1 = d0.getText(v3);
                        object1 = new net.daum.android.cafe.push.f(v5, v6, l1.c.getPushGroup(s1), d0.getText(v4));
                    }
                }
                catch(Throwable throwable0) {
                    TWR.safeClose$NT(d0, throwable0);
                    throw throwable0;
                }
                d0.close();
                return object1;
            }
            case 26: {
                if(((F)object0) != null) {
                    androidx.lifecycle.y y0 = ((F)object0).getLifecycle();
                    if(y0 != null) {
                        y0.addObserver(new g(((net.daum.android.cafe.util.i)object2)));
                    }
                }
                return L.INSTANCE;
            }
            case 27: {
                A.checkNotNullParameter(((OcafeProfile)object0), "it");
                ((net.daum.android.cafe.v5.data.repository.x)object2).getDoOnCompletedWithProfile().invoke(((OcafeProfile)object0));
                return L.INSTANCE;
            }
            case 28: {
                return Api.a(((Map)object2), ((kotlin.text.x)object0));
            }
            default: {
                A.checkNotNullParameter(((a0)object0), "$this$DisposableEffect");
                return new net.daum.android.cafe.v5.presentation.screen.composable.ad.f(((CafeAdLoader)object2));
            }
        }
    }
}

