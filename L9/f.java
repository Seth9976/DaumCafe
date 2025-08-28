package l9;

import Ib.c0;
import Ib.w;
import android.app.Dialog;
import android.content.Context;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.ArrayAdapter;
import androidx.activity.OnBackPressedDispatcher;
import androidx.fragment.app.O;
import androidx.navigation.fragment.g;
import kotlin.jvm.internal.A;
import lc.c;
import m9.b;
import net.daum.android.cafe.P0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.articleview.article.common.CafeArticleViewFragment;
import net.daum.android.cafe.activity.cafe.home.tabs.best.BestArticleFragment;
import net.daum.android.cafe.activity.cafe.home.tabs.gallery.PhotoGalleryFragment;
import net.daum.android.cafe.activity.cafe.home.tabs.imagegrid.ImageGridArticleFragment;
import net.daum.android.cafe.activity.cafe.home.tabs.recent.RecentArticleFragment;
import net.daum.android.cafe.activity.cafe.menu.view.CafeMenuLayout;
import net.daum.android.cafe.activity.cafe.view.d;
import net.daum.android.cafe.activity.notice.cafeaction.NoticeCafeActionSubTabFragment;
import net.daum.android.cafe.activity.profile.ProfileArticleFragment;
import net.daum.android.cafe.activity.profile.ProfileBlockFragment;
import net.daum.android.cafe.activity.profile.ProfileCommentArticleFragment;
import net.daum.android.cafe.activity.profile.ProfileFollowerViewModel;
import net.daum.android.cafe.activity.profile.ProfileFollowingViewModel;
import net.daum.android.cafe.activity.profile.ProfileSettingRenameActivity;
import net.daum.android.cafe.activity.profile.ProfileSettingResetActivity;
import net.daum.android.cafe.activity.profile.view.D;
import net.daum.android.cafe.activity.profile.view.E;
import net.daum.android.cafe.activity.profile.view.I;
import net.daum.android.cafe.activity.profile.view.ProfileViewDetailUserInfo;
import net.daum.android.cafe.activity.profile.view.u;
import net.daum.android.cafe.activity.profile.view.v;
import net.daum.android.cafe.activity.search.SearchActivity;
import net.daum.android.cafe.activity.search.main.SearchMainFragment;
import net.daum.android.cafe.activity.search.main.SearchMainViewModel;
import net.daum.android.cafe.activity.setting.history.article.HistoryArticleFragment;
import net.daum.android.cafe.activity.setting.history.article.e;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.login.LoginFacade;
import net.daum.android.cafe.util.C0;
import net.daum.android.cafe.util.Y;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.v5.presentation.model.TableRestrictedType;
import net.daum.android.cafe.v5.presentation.screen.otable.restricted.OtableRestrictedHomeFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.write.setting.OtableWriteSettingActivity;
import xd.m;
import y9.a;

public final class f implements View.OnClickListener {
    public final int b;
    public final Object c;

    public f(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        c0 c00 = null;
        Object object0 = this.c;
        switch(this.b) {
            case 0: {
                if(!((h)object0).i) {
                    x0.showToast(((h)object0).getContext(), Z0.ArticleListFragment_memo_toast_hidden);
                    return;
                }
                ((h)object0).b.onClick(view0, ((h)object0).d);
                return;
            }
            case 1: {
                a a0 = ((i)object0).b;
                if(a0 != null) {
                    A.checkNotNull(a0);
                    a0.onClick(view0, ((i)object0).d);
                }
                return;
            }
            case 2: {
                a a1 = ((k)object0).c;
                if(a1 != null) {
                    a1.onClick(view0, ((k)object0).h);
                }
                return;
            }
            case 3: {
                ((c)object0).reloadScheduleList();
                return;
            }
            case 4: {
                Dialog dialog0 = ((b)object0).getDialog();
                A.checkNotNull(dialog0);
                dialog0.dismiss();
                return;
            }
            case 5: {
                int v = view0.getId();
                if(v == T0.error_layout_button_retry) {
                    ((CafeArticleViewFragment)object0).hideErrorLayout();
                    ((CafeArticleViewFragment)object0).loadArticle();
                    return;
                }
                if(v == T0.error_layout_button_back) {
                    ((CafeArticleViewFragment)object0).getClass();
                    if(!g.findNavController(((CafeArticleViewFragment)object0)).popBackStack()) {
                        ((CafeArticleViewFragment)object0).f();
                        return;
                    }
                }
                else if(v == T0.error_layout_button_join) {
                    O o0 = ((CafeArticleViewFragment)object0).getActivity();
                    if(o0 != null) {
                        Bc.c c0 = new Bc.c(14, o0, ((CafeArticleViewFragment)object0));
                        LoginFacade.startLoginWithShowDialogWhenError$default(LoginFacade.INSTANCE, o0, c0, null, 4, null);
                    }
                }
                return;
            }
            case 6: {
                A.checkNotNullParameter(view0, "v");
                int v1 = view0.getId();
                if(v1 == T0.error_layout_button_write) {
                    ((net.daum.android.cafe.activity.cafe.O)((BestArticleFragment)object0).q.getValue()).onClickWrite(null);
                    return;
                }
                if(v1 == T0.error_layout_button_retry) {
                    ((BestArticleFragment)object0).n().reloadData();
                    return;
                }
                if(v1 == T0.error_layout_button_back) {
                    ((BestArticleFragment)object0).j();
                }
                return;
            }
            case 7: {
                A.checkNotNullParameter(view0, "v");
                int v2 = view0.getId();
                if(v2 == T0.error_layout_button_write) {
                    ((net.daum.android.cafe.activity.cafe.O)((PhotoGalleryFragment)object0).l.getValue()).onClickWrite(null);
                    return;
                }
                if(v2 == T0.error_layout_button_retry) {
                    ((PhotoGalleryFragment)object0).m().reloadData();
                    return;
                }
                if(v2 == T0.error_layout_button_back) {
                    ((PhotoGalleryFragment)object0).j();
                }
                return;
            }
            case 8: {
                A.checkNotNullParameter(view0, "v");
                int v3 = view0.getId();
                if(v3 == T0.error_layout_button_write) {
                    ((net.daum.android.cafe.activity.cafe.O)((ImageGridArticleFragment)object0).q.getValue()).onClickWrite(null);
                    return;
                }
                if(v3 == T0.error_layout_button_retry) {
                    ((ImageGridArticleFragment)object0).n().reloadData();
                    return;
                }
                if(v3 == T0.error_layout_button_back) {
                    O o1 = ((ImageGridArticleFragment)object0).getActivity();
                    if(o1 != null) {
                        OnBackPressedDispatcher onBackPressedDispatcher0 = o1.getOnBackPressedDispatcher();
                        if(onBackPressedDispatcher0 != null) {
                            onBackPressedDispatcher0.onBackPressed();
                        }
                    }
                }
                return;
            }
            case 9: {
                A.checkNotNullParameter(view0, "v");
                int v4 = view0.getId();
                if(v4 == T0.error_layout_button_write) {
                    ((net.daum.android.cafe.activity.cafe.O)((RecentArticleFragment)object0).q.getValue()).onClickWrite(null);
                    return;
                }
                if(v4 == T0.error_layout_button_retry) {
                    ((RecentArticleFragment)object0).n().loadDataIfNeed();
                    return;
                }
                if(v4 == T0.error_layout_button_back) {
                    O o2 = ((RecentArticleFragment)object0).getActivity();
                    if(o2 != null) {
                        OnBackPressedDispatcher onBackPressedDispatcher1 = o2.getOnBackPressedDispatcher();
                        if(onBackPressedDispatcher1 != null) {
                            onBackPressedDispatcher1.onBackPressed();
                        }
                    }
                }
                return;
            }
            case 10: {
                int v5 = view0.getId();
                if(v5 == T0.error_layout_button_back) {
                    net.daum.android.cafe.activity.cafe.menu.view.b b0 = ((CafeMenuLayout)object0).g;
                    if(b0 != null) {
                        ((d)b0).onClickCloseDrawer();
                        return;
                    }
                }
                else if(v5 == T0.error_layout_button_retry && ((CafeMenuLayout)object0).e.length() > 0) {
                    net.daum.android.cafe.activity.cafe.menu.view.b b1 = ((CafeMenuLayout)object0).g;
                    if(b1 != null) {
                        ((d)b1).onRequestGetBoardList(((CafeMenuLayout)object0).e);
                    }
                }
                return;
            }
            case 11: {
                if(view0.getId() == T0.error_layout_button_retry) {
                    ((NoticeCafeActionSubTabFragment)object0).onRefresh();
                }
                return;
            }
            case 12: {
                ((ProfileArticleFragment)object0).l().loadInit();
                return;
            }
            case 13: {
                ((ProfileBlockFragment)object0).l().getList();
                return;
            }
            case 14: {
                ((ProfileCommentArticleFragment)object0).l().loadInit();
                return;
            }
            case 15: {
                ((ProfileFollowerViewModel)object0).loadInit();
                return;
            }
            case 16: {
                ((ProfileFollowingViewModel)object0).loadInit();
                return;
            }
            case 17: {
                ProfileSettingRenameActivity.intent(((u)object0).a).grpcode(((u)object0).a.getGrpcode()).userid(((u)object0).a.getUserid()).start();
                return;
            }
            case 18: {
                ProfileSettingResetActivity.intent(((v)object0).a).grpcode(((v)object0).a.getGrpcode()).userid(((v)object0).a.getUserid()).start();
                return;
            }
            case 19: {
                Object object1 = ((D)object0).e.getValue();
                A.checkNotNullExpressionValue(object1, "getValue(...)");
                ((Y)object1).myProfileArticleClosed();
                A.checkNotNullExpressionValue(((D)object0).b.guideLayout, "guideLayout");
                ((D)object0).b.guideLayout.setVisibility(8);
                return;
            }
            case 20: {
                E e0 = ((ProfileViewDetailUserInfo)object0).b;
                if(e0 != null) {
                    ((I)e0).onRequestCloseInfoView();
                }
                return;
            }
            case 21: {
                A.checkNotNullExpressionValue(((I)object0).b.profileViewDetailUserInfo, "profileViewDetailUserInfo");
                if(((I)object0).b.profileViewDetailUserInfo.getVisibility() == 0) {
                    ((I)object0).onRequestWrapperFold();
                    return;
                }
                ((I)object0).onRequestWrapperUnfold();
                return;
            }
            case 22: {
                w w0 = ((SearchActivity)object0).y;
                if(w0 == null) {
                    A.throwUninitializedPropertyAccessException("binding");
                    w0 = null;
                }
                w0.viewDimmedArea.setVisibility(8);
                w w1 = ((SearchActivity)object0).y;
                if(w1 == null) {
                    A.throwUninitializedPropertyAccessException("binding");
                    w1 = null;
                }
                w1.viewSearchBar.hideKeyboard();
                ((SearchActivity)object0).m(false);
                w w2 = ((SearchActivity)object0).y;
                if(w2 == null) {
                    A.throwUninitializedPropertyAccessException("binding");
                    w2 = null;
                }
                w2.viewSearchBar.lostFocus();
                w w3 = ((SearchActivity)object0).y;
                if(w3 == null) {
                    A.throwUninitializedPropertyAccessException("binding");
                }
                else {
                    c00 = w3;
                }
                c00.viewDimmedArea.setClickable(false);
                return;
            }
            case 23: {
                ((SearchMainViewModel)((SearchMainFragment)object0).r.getValue()).loadData();
                return;
            }
            case 24: {
                c0 c01 = ((HistoryArticleFragment)object0).i;
                if(c01 == null) {
                    A.throwUninitializedPropertyAccessException("binding");
                }
                else {
                    c00 = c01;
                }
                c00.recyclerView.scrollToPosition(0);
                return;
            }
            case 25: {
                int v6 = ((net.daum.android.cafe.activity.setting.history.article.g)object0).getBindingAdapterPosition();
                ((e)((net.daum.android.cafe.activity.setting.history.article.g)object0).c).onClickItem(v6);
                return;
            }
            case 26: {
                if(view0.getId() == T0.error_layout_button_more_content) {
                    Context context0 = ((OtableRestrictedHomeFragment)object0).requireContext();
                    A.checkNotNullExpressionValue(context0, "requireContext(...)");
                    TableRestrictedType tableRestrictedType0 = ((net.daum.android.cafe.v5.presentation.screen.otable.restricted.k)((OtableRestrictedHomeFragment)object0).s.getValue(((OtableRestrictedHomeFragment)object0), OtableRestrictedHomeFragment.u[0])).getRestrictedType();
                    ((OtableRestrictedHomeFragment)object0).startActivity(net.daum.android.cafe.v5.presentation.screen.otable.restricted.d.INSTANCE.newIntent(context0, tableRestrictedType0));
                }
                return;
            }
            case 27: {
                String[] arr_s = ((OtableWriteSettingActivity)object0).getResources().getStringArray(P0.photo_size);
                A.checkNotNullExpressionValue(arr_s, "getStringArray(...)");
                ArrayAdapter arrayAdapter0 = new ArrayAdapter(((OtableWriteSettingActivity)object0), V0.item_cafe_flatdialog_list, 0x1020014, arr_s);
                new m(((OtableWriteSettingActivity)object0), 0, 2, null).setTitle(Z0.WriteFragment_article_info_photo_size).setAdapter(arrayAdapter0, new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.i(((OtableWriteSettingActivity)object0), 1)).show();
                net.daum.android.cafe.activity.a.clickCode$default(((OtableWriteSettingActivity)object0), Layer.image_size, null, null, null, 14, null);
                return;
            }
            case 28: {
                C0.performItemClick(((ob.b)object0).getParent(), view0, ((ob.b)object0).h, -1L);
                return;
            }
            default: {
                View.OnClickListener view$OnClickListener0 = ((t9.c)object0).a;
                if(view$OnClickListener0 != null) {
                    ((t9.c)object0).hideView();
                    view$OnClickListener0.onClick(view0);
                }
            }
        }
    }
}

