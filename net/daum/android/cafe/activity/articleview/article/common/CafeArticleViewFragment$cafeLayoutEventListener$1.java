package net.daum.android.cafe.activity.articleview.article.common;

import Id.c;
import U8.k;
import U8.l;
import android.os.Bundle;
import androidx.fragment.app.A0;
import androidx.fragment.app.O;
import e9.a;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.activity.cafe.CafeActivity;
import net.daum.android.cafe.activity.cafe.admin.view.ManageArticleEventType;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.block.Block;

public final class CafeArticleViewFragment.cafeLayoutEventListener.1 implements l {
    public final CafeArticleViewFragment a;

    public CafeArticleViewFragment.cafeLayoutEventListener.1(CafeArticleViewFragment cafeArticleViewFragment0) {
        super();
        this.a = cafeArticleViewFragment0;
    }

    @Override  // U8.l
    public void blockMemberFromArticleSuccess(String s, Block block0) {
        A.checkNotNullParameter(s, "userId");
        A.checkNotNullParameter(block0, "block");
        CafeArticleViewFragment.access$getPresenter(this.a).setBlock(s, block0);
        CafeArticleViewFragment.access$popBackStackOrFinish(this.a);
    }

    @Override  // U8.l
    public void hideCommentWriterBeforeNaviAction() {
        CafeArticleViewFragment.access$toggleWriteForm(this.a, false);
    }

    @Override  // U8.l
    public boolean isBookmarked() {
        k k0 = CafeArticleViewFragment.access$getCafeLayoutController$p(this.a);
        if(k0 == null) {
            A.throwUninitializedPropertyAccessException("cafeLayoutController");
            k0 = null;
        }
        return k0.isBookmarked();
    }

    @Override  // U8.l
    public void onDeleteArticleSuccess(String s) {
        A.checkNotNullParameter(s, "fldId");
        net.daum.android.cafe.activity.articleview.article.common.CafeArticleViewFragment.cafeLayoutEventListener.1.onDeleteArticleSuccess.1 cafeArticleViewFragment$cafeLayoutEventListener$1$onDeleteArticleSuccess$10 = new U7.l(s, null) {
            final String $fldId;
            int label;

            {
                CafeArticleViewFragment.this = cafeArticleViewFragment0;
                this.$fldId = s;
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(d d0) {
                return new net.daum.android.cafe.activity.articleview.article.common.CafeArticleViewFragment.cafeLayoutEventListener.1.onDeleteArticleSuccess.1(CafeArticleViewFragment.this, this.$fldId, d0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((d)object0));
            }

            public final Object invoke(d d0) {
                return ((net.daum.android.cafe.activity.articleview.article.common.CafeArticleViewFragment.cafeLayoutEventListener.1.onDeleteArticleSuccess.1)this.create(d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                CafeArticleViewFragment.access$onActivityBackPressed(CafeArticleViewFragment.this);
                O o0 = CafeArticleViewFragment.this.getActivity();
                CafeActivity cafeActivity0 = o0 instanceof CafeActivity ? ((CafeActivity)o0) : null;
                if(cafeActivity0 != null) {
                    cafeActivity0.refreshWhenArticleRemove(this.$fldId);
                }
                return L.INSTANCE;
            }
        };
        CafeBaseFragment.runSafely$default(this.a, 0L, cafeArticleViewFragment$cafeLayoutEventListener$1$onDeleteArticleSuccess$10, 1, null);
    }

    @Override  // U8.l
    public void onSpamProcessSuccessed(Article article0) {
        A.checkNotNullParameter(article0, "spamArticle");
        CafeArticleViewFragment.access$getActivityViewModel(this.a).onRequestArticleRemove(article0);
        Bundle bundle0 = new Bundle();
        bundle0.putSerializable("ARTICLE", article0);
        CafeArticleViewFragment.access$getManageArticleViewModel(this.a).getManageArticleEvent().setValue(new a(ManageArticleEventType.RemoveSpamArticleByManageView, bundle0));
        CafeArticleViewFragment.access$popBackStackOrFinish(this.a);
    }

    @Override  // U8.l
    public void refreshMovedArticle(Article article0, Article article1) {
        A.checkNotNullParameter(article0, "originArticle");
        A.checkNotNullParameter(article1, "movedArticle");
        CafeArticleViewFragment.access$getPresenter(this.a).refreshMovedArticle(article1.getFldid(), article1.getDataidToString());
        CafeArticleViewFragment.access$getActivityViewModel(this.a).onRequestArticleUpdate(article0, article1);
        Bundle bundle0 = new Bundle();
        bundle0.putSerializable("ORIGIN_ARTICLE", article0);
        bundle0.putSerializable("MOVED_ARTICLE", article1);
        CafeArticleViewFragment.access$getManageArticleViewModel(this.a).getManageArticleEvent().setValue(new a(ManageArticleEventType.UpdateArticleByManageView, bundle0));
    }

    @Override  // U8.l
    public void setBookmarkArticleStatus(boolean z) {
        k k0 = CafeArticleViewFragment.access$getCafeLayoutController$p(this.a);
        if(k0 == null) {
            A.throwUninitializedPropertyAccessException("cafeLayoutController");
            k0 = null;
        }
        k0.setBookmarkArticleStatus(z);
    }

    @Override  // U8.l
    public void setBookmarkExistAfterAddBookmark(int v, boolean z) {
        CafeArticleViewFragment cafeArticleViewFragment0 = this.a;
        Article article0 = CafeArticleViewFragment.access$getPresenter(cafeArticleViewFragment0).getArticle();
        if(article0 != null) {
            article0.setBookmarkInfo(v, z);
        }
        k k0 = CafeArticleViewFragment.access$getCafeLayoutController$p(cafeArticleViewFragment0);
        if(k0 == null) {
            A.throwUninitializedPropertyAccessException("cafeLayoutController");
            k0 = null;
        }
        k0.setBookmarkArticleStatus(z);
    }

    @Override  // U8.l
    public void showCommentList() {
        this.a.showCommentsView();
    }

    @Override  // U8.l
    public void showCommentWriteView() {
        CafeArticleViewFragment cafeArticleViewFragment0 = this.a;
        if(!cafeArticleViewFragment0.isAdded()) {
            return;
        }
        cafeArticleViewFragment0.openCommentWriteForm();
    }

    @Override  // U8.l
    public void showPopupMenu() {
        CafeArticleViewFragment cafeArticleViewFragment0 = this.a;
        Article article0 = CafeArticleViewFragment.access$getPresenter(cafeArticleViewFragment0).getArticle();
        if(article0 == null) {
            return;
        }
        CafeArticleViewFragment.access$getViewModel(cafeArticleViewFragment0).setNightMode(CafeArticleViewFragment.access$getPresenter(cafeArticleViewFragment0).isNightMode());
        boolean z = CafeArticleViewFragment.access$getViewModel(cafeArticleViewFragment0).isNightMode();
        h h0 = CafeArticleViewFragment.access$getBottomMenuListener$p(cafeArticleViewFragment0);
        c c0 = c.Companion.newInstance(article0, false, z, h0);
        A0 a00 = cafeArticleViewFragment0.getChildFragmentManager();
        A.checkNotNullExpressionValue(a00, "getChildFragmentManager(...)");
        c0.show(a00, c.Companion.getTAG());
    }

    @Override  // U8.l
    public void updateViewMode() {
        CafeArticleViewFragment.access$getPresenter(this.a).toggleNightMode();
        CafeArticleViewFragment.access$getContentViewController(this.a).updateViewMode(CafeArticleViewFragment.access$getPresenter(this.a).isNightMode());
    }
}

