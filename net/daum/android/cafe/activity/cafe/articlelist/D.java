package net.daum.android.cafe.activity.cafe.articlelist;

import Bd.f;
import G1.p;
import U7.l;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.cafe.r;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.model.Articles;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.CafeInfo;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.widget.errorlayout.ErrorLayout;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;
import p9.c;
import p9.e;
import p9.g;
import p9.h;

public final class d implements l {
    public final int b;
    public final ArticleListFragment c;

    public d(ArticleListFragment articleListFragment0, int v) {
        this.b = v;
        this.c = articleListFragment0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        View view0 = null;
        int v = -1;
        boolean z = false;
        ArticleListFragment articleListFragment0 = this.c;
        switch(this.b) {
            case 0: {
                if(((InitLoadingStatus)object0) != null) {
                    v = m.$EnumSwitchMapping$1[((InitLoadingStatus)object0).ordinal()];
                }
                switch(v) {
                    case 1: {
                        p p0 = articleListFragment0.z;
                        if(p0 != null) {
                            p0.setRefreshing(true);
                            return L.INSTANCE;
                        }
                        break;
                    }
                    case 2: {
                        p p1 = articleListFragment0.z;
                        if(p1 != null) {
                            p1.postDelayed(new j(articleListFragment0), 500L);
                            return L.INSTANCE;
                        }
                        break;
                    }
                    default: {
                        return L.INSTANCE;
                    }
                }
                return L.INSTANCE;
            }
            case 1: {
                if(((MoreLoadingStatus)object0) != null) {
                    v = m.$EnumSwitchMapping$2[((MoreLoadingStatus)object0).ordinal()];
                }
                switch(v) {
                    case 1: {
                        articleListFragment0.v.showLoadMoreRetryBtn(true);
                        int v1 = articleListFragment0.w.getItemCount();
                        RecyclerView recyclerView0 = articleListFragment0.A;
                        if(recyclerView0 != null) {
                            recyclerView0.post(new f(articleListFragment0, v1 - 1, 2));
                        }
                        return L.INSTANCE;
                    }
                    case 2: {
                        articleListFragment0.v.setLoadMore(true);
                        return L.INSTANCE;
                    }
                    case 3: {
                        articleListFragment0.v.setLoadMore(false);
                        return L.INSTANCE;
                    }
                    default: {
                        return L.INSTANCE;
                    }
                }
            }
            case 2: {
                Void void0 = (Void)object0;
                RecyclerView recyclerView1 = articleListFragment0.A;
                if(recyclerView1 != null) {
                    recyclerView1.scrollToPosition(0);
                }
                return L.INSTANCE;
            }
            case 3: {
                if(((ErrorLayoutType)object0) != null) {
                    articleListFragment0.o(((ErrorLayoutType)object0));
                }
                return L.INSTANCE;
            }
            case 4: {
                A.checkNotNullParameter(((h)object0), "it");
                articleListFragment0.getClass();
                if(((h)object0) instanceof p9.d) {
                    articleListFragment0.n().tiaraClick(Page.article_list_tab, Layer.quickmenu_btn);
                }
                else {
                    if(((h)object0) instanceof p9.f) {
                        articleListFragment0.n().tiaraClick(Page.article_list_tab, Layer.search_btn);
                        articleListFragment0.m().onClickSearch(articleListFragment0.n().getBoardLiveDataValue(), articleListFragment0.n().getHeadContent(), articleListFragment0.n().getHeadContentSortType());
                        articleListFragment0.getMainTabBarController().toggleOrGone(A.areEqual(((h)object0), p9.d.INSTANCE));
                        return L.INSTANCE;
                    }
                    if(((h)object0) instanceof c) {
                        articleListFragment0.n().tiaraClick(Page.article_list_tab, Layer.join_btn_2);
                        articleListFragment0.m().onClickJoin();
                        articleListFragment0.getMainTabBarController().toggleOrGone(A.areEqual(((h)object0), p9.d.INSTANCE));
                        return L.INSTANCE;
                    }
                    if(((h)object0) instanceof g) {
                        articleListFragment0.n().tiaraClick(Page.article_list_tab, Layer.write_btn);
                        articleListFragment0.m().onClickWrite(articleListFragment0.n().getBoardLiveDataValue());
                    }
                    else if(((h)object0) instanceof e) {
                        articleListFragment0.n().tiaraClick(Page.article_list_tab, Layer.refresh_btn);
                        articleListFragment0.E.onRequestRefresh();
                    }
                    else {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                articleListFragment0.getMainTabBarController().toggleOrGone(A.areEqual(((h)object0), p9.d.INSTANCE));
                return L.INSTANCE;
            }
            case 5: {
                articleListFragment0.onBoardContentChanged(((r)object0).getGrpCode(), ((r)object0).getFldId());
                return L.INSTANCE;
            }
            case 6: {
                if(((ShowDialogEvent)object0) != null) {
                    v = m.$EnumSwitchMapping$3[((ShowDialogEvent)object0).ordinal()];
                }
                switch(v) {
                    case 1: {
                        Context context0 = articleListFragment0.requireContext();
                        A.checkNotNullExpressionValue(context0, "requireContext(...)");
                        new xd.m(context0, 0, 2, null).setTitle(Z0.alert_need_join_for_keyword).setPositiveButton(Z0.SearchContent_alert_allow_join, new net.daum.android.cafe.activity.cafe.articlelist.h(articleListFragment0, 1)).setNegativeButton(Z0.cancel, new g9.e(12)).setCancelable(true).show();
                        return L.INSTANCE;
                    }
                    case 2: {
                        articleListFragment0.m().onClickAddKeyword(articleListFragment0.n().getBoardLiveDataValue());
                        return L.INSTANCE;
                    }
                    case 3: {
                        String[] arr_s = {articleListFragment0.getString(Z0.keyword_alim_setup), articleListFragment0.getString(Z0.hotply_alim_setup)};
                        Context context1 = articleListFragment0.requireContext();
                        A.checkNotNullExpressionValue(context1, "requireContext(...)");
                        new xd.m(context1, 0, 2, null).setTitle(Z0.NavigationBar_string_title_notification_setting).setItems(arr_s, new net.daum.android.cafe.activity.cafe.articlelist.h(articleListFragment0, 0)).setCancelable(true).setOnCancelListener(new Ab.g(2)).show();
                        return L.INSTANCE;
                    }
                    default: {
                        return L.INSTANCE;
                    }
                }
            }
            case 7: {
                if(!(((b)object0) instanceof a)) {
                    throw new NoWhenBranchMatchedException();
                }
                x0.showToast(articleListFragment0.requireContext(), Z0.Toast_unblock_failure);
                return L.INSTANCE;
            }
            case 8: {
                Void void1 = (Void)object0;
                articleListFragment0.E.onRequestRefresh();
                return L.INSTANCE;
            }
            case 9: {
                A.checkNotNull(((Board)object0));
                articleListFragment0.initViewBy(((Board)object0));
                return L.INSTANCE;
            }
            case 10: {
                if(((C)object0) != null) {
                    ViewGroup viewGroup0 = articleListFragment0.C;
                    if(viewGroup0 != null) {
                        ((k9.d)viewGroup0).restoreHeadContentState(articleListFragment0.n().getHeadContent(), articleListFragment0.n().getHeadContentSortType());
                    }
                    ViewGroup viewGroup1 = articleListFragment0.C;
                    if(viewGroup1 != null) {
                        ((k9.d)viewGroup1).onUpdateData(((C)object0), articleListFragment0.n().getHeadContent(), articleListFragment0.n().getHeadContentSortType());
                    }
                    if(((C)object0).getArticles().size() > 0) {
                        ViewGroup viewGroup2 = articleListFragment0.C;
                        if(viewGroup2 != null) {
                            ((k9.d)viewGroup2).toggleDisplay(0);
                        }
                        p p2 = articleListFragment0.z;
                        if(p2 != null) {
                            p2.setVisibility(0);
                        }
                        ErrorLayout errorLayout0 = articleListFragment0.B;
                        if(errorLayout0 != null) {
                            errorLayout0.hide();
                        }
                        ViewGroup viewGroup3 = articleListFragment0.C;
                        if(viewGroup3 != null) {
                            ((k9.d)viewGroup3).onUpdateData(((C)object0), articleListFragment0.n().getHeadContent(), articleListFragment0.n().getHeadContentSortType());
                        }
                        CafeInfo cafeInfo0 = ((C)object0).getCafeInfo();
                        articleListFragment0.u.setDefaultInfo(cafeInfo0, ((C)object0).getBoard(), ((C)object0).getCurrentMember());
                        CafeInfo cafeInfo1 = ((C)object0).getCafeInfo();
                        articleListFragment0.s.setDefaultInfo(cafeInfo1, ((C)object0).getBoard(), ((C)object0).getCurrentMember());
                        articleListFragment0.s.setData(((C)object0).getNotices());
                        articleListFragment0.u.setData(((C)object0).getArticles());
                        if(((C)object0).getTotalCount() > ((C)object0).getArticles().size()) {
                            z = true;
                        }
                        articleListFragment0.v.setLoadMore(z);
                        return L.INSTANCE;
                    }
                    if(((C)object0).getBoard().isFanmagazineBoard()) {
                        articleListFragment0.o(ErrorLayoutType.EMPTY_FANMAGAZINE_BOARD);
                        return L.INSTANCE;
                    }
                    articleListFragment0.o(ErrorLayoutType.EMPTY_BOARD);
                    ErrorLayout errorLayout1 = articleListFragment0.B;
                    if(errorLayout1 != null) {
                        view0 = errorLayout1.findViewById(T0.error_layout_button_write);
                    }
                    if(view0 != null) {
                        view0.setEnabled(((C)object0).canWrite());
                    }
                }
                return L.INSTANCE;
            }
            default: {
                ArticleListViewModel articleListViewModel0 = articleListFragment0.n();
                A.checkNotNull(((Articles)object0));
                articleListViewModel0.updateRecentBoard(((Articles)object0), new i(articleListFragment0, 1));
                return L.INSTANCE;
            }
        }
    }
}

