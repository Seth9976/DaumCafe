package net.daum.android.cafe.activity.articleview.article;

import Ib.T;
import Q8.q;
import S8.g;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import androidx.activity.G;
import androidx.activity.result.f;
import androidx.fragment.app.A0;
import androidx.fragment.app.O;
import com.kakao.tiara.data.Meta.Builder;
import com.kakao.tiara.data.Meta;
import fb.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.n;
import kotlin.reflect.z;
import net.daum.android.cafe.N0;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.activity.cafe.CafeActivity;
import net.daum.android.cafe.activity.cafe.CafeFragmentType;
import net.daum.android.cafe.activity.comment.CommentsActivity;
import net.daum.android.cafe.activity.comment.LastReadCommentId;
import net.daum.android.cafe.activity.comment.menu.CommentMenu;
import net.daum.android.cafe.activity.comment.menu.a;
import net.daum.android.cafe.activity.myfeed.bookmark.d;
import net.daum.android.cafe.activity.profile.ProfileActivity;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.extension.N;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.TiaraSectionKt;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.Comment;
import net.daum.android.cafe.model.Member;
import net.daum.android.cafe.model.article.ArticleData;
import net.daum.android.cafe.model.article.ArticleMeta;
import net.daum.android.cafe.util.p0;
import net.daum.android.cafe.util.setting.SettingManager;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.util.z0;
import net.daum.android.cafe.v5.domain.feature.MainTabBarController;
import net.daum.android.cafe.v5.presentation.base.L;
import net.daum.android.cafe.v5.presentation.base.P;

@Metadata(d1 = {"\u0000\u00EE\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\b\u0007\u0018\u0000 \u0087\u00012\u00020\u0001:\u0002\u0087\u0001B\u0007\u00A2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010A\u001A\u00020B2\u0006\u0010C\u001A\u00020 H\u0002J\"\u0010D\u001A\u00020B2\u0006\u0010E\u001A\u00020F2\u0006\u0010G\u001A\u00020H2\b\u0010I\u001A\u0004\u0018\u00010JH\u0016J$\u0010K\u001A\u00020H2\u0006\u0010L\u001A\u00020M2\b\u0010N\u001A\u0004\u0018\u00010O2\b\u0010P\u001A\u0004\u0018\u00010QH\u0016J\u001A\u0010R\u001A\u00020B2\u0006\u0010S\u001A\u00020H2\b\u0010P\u001A\u0004\u0018\u00010QH\u0016J\b\u0010T\u001A\u00020BH\u0002J\u0010\u0010U\u001A\u00020B2\u0006\u0010\u0004\u001A\u00020\u0005H\u0002J\b\u0010V\u001A\u00020BH\u0002J\u0018\u0010W\u001A\u00020B2\u0006\u0010X\u001A\u00020Y2\u0006\u0010Z\u001A\u00020 H\u0002J\u0010\u0010[\u001A\u00020B2\u0006\u0010\\\u001A\u00020]H\u0002J\u0010\u0010^\u001A\u00020B2\u0006\u0010\\\u001A\u00020]H\u0002J\u0018\u0010_\u001A\u00020B2\u0006\u0010\\\u001A\u00020]2\u0006\u0010`\u001A\u00020aH\u0002J\u0010\u0010b\u001A\u00020B2\u0006\u0010\\\u001A\u00020]H\u0002J\u0018\u0010c\u001A\u00020B2\u0006\u0010d\u001A\u00020e2\u0006\u0010\\\u001A\u00020]H\u0002J&\u0010f\u001A\u00020B2\u0006\u0010\\\u001A\u00020]2\u0006\u0010`\u001A\u00020a2\f\u0010g\u001A\b\u0012\u0004\u0012\u00020a0hH\u0002J\u0018\u0010i\u001A\u00020B2\u0006\u0010\\\u001A\u00020]2\u0006\u0010j\u001A\u00020eH\u0002J\u0010\u0010k\u001A\u00020B2\u0006\u0010\\\u001A\u00020]H\u0002J \u0010l\u001A\u00020B2\u0006\u0010m\u001A\u00020n2\u0006\u0010\u0004\u001A\u00020\u00052\u0006\u0010\\\u001A\u00020]H\u0002J \u0010o\u001A\u00020B2\u0006\u0010\u0004\u001A\u00020\u00052\u0006\u0010\\\u001A\u00020]2\u0006\u0010p\u001A\u00020 H\u0002J\u0010\u0010q\u001A\u00020B2\u0006\u0010\\\u001A\u00020]H\u0002J\u0010\u0010r\u001A\u00020B2\u0006\u0010m\u001A\u00020nH\u0002J\u0010\u0010s\u001A\u00020B2\u0006\u0010t\u001A\u00020uH\u0002J\b\u0010v\u001A\u00020 H\u0002J \u0010w\u001A\u00020B2\u0006\u0010\u0004\u001A\u00020\u00052\u0006\u0010\\\u001A\u00020]2\u0006\u0010`\u001A\u00020aH\u0002J\b\u0010x\u001A\u00020BH\u0002J\b\u0010y\u001A\u00020BH\u0002J\b\u0010z\u001A\u00020BH\u0002J\u0018\u0010{\u001A\u00020B2\u0006\u0010\\\u001A\u00020]2\u0006\u0010|\u001A\u00020 H\u0002J\b\u0010}\u001A\u00020BH\u0016J\u0011\u0010~\u001A\u00020B2\u0007\u0010\u007F\u001A\u00030\u0080\u0001H\u0016J\u0013\u0010\u0081\u0001\u001A\u00020B2\b\u0010\u0082\u0001\u001A\u00030\u0083\u0001H\u0002J\t\u0010\u0084\u0001\u001A\u00020BH\u0016J\t\u0010\u0085\u0001\u001A\u00020BH\u0016J\t\u0010\u0086\u0001\u001A\u00020BH\u0016R\u001B\u0010\u0004\u001A\u00020\u00058BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\u0006\u0010\u0007R\u001B\u0010\n\u001A\u00020\u000B8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u000E\u0010\u000F\u001A\u0004\b\f\u0010\rR\u0010\u0010\u0010\u001A\u0004\u0018\u00010\u0011X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001A\u00020\u00118BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b\u0013\u0010\u0014R\u001B\u0010\u0015\u001A\u00020\u00168BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u0019\u0010\t\u001A\u0004\b\u0017\u0010\u0018R\u001B\u0010\u001A\u001A\u00020\u001B8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u001E\u0010\t\u001A\u0004\b\u001C\u0010\u001DR\u000E\u0010\u001F\u001A\u00020 X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u001B\u0010!\u001A\u00020\"8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b%\u0010\t\u001A\u0004\b#\u0010$R\u0014\u0010&\u001A\b\u0012\u0004\u0012\u00020(0\'X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u001E\u0010)\u001A\u00020*8\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001E\u0010/\u001A\u0002008\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b1\u00102\"\u0004\b3\u00104R\u0014\u00105\u001A\u0002068TX\u0094\u0004\u00A2\u0006\u0006\u001A\u0004\b7\u00108R\u0014\u00109\u001A\u00020:X\u0094\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b;\u0010<R\u001C\u0010=\u001A\u0010\u0012\f\u0012\n >*\u0004\u0018\u00010(0(0\'X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010?\u001A\u00020@X\u0082\u0004\u00A2\u0006\u0002\n\u0000\u00A8\u0006\u0088\u0001\u00B2\u0006\f\u0010\u0089\u0001\u001A\u00030\u008A\u0001X\u008A\u0084\u0002"}, d2 = {"Lnet/daum/android/cafe/activity/articleview/article/ArticleViewFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseFragment;", "<init>", "()V", "viewType", "Lnet/daum/android/cafe/activity/articleview/article/ArticleViewType;", "getViewType", "()Lnet/daum/android/cafe/activity/articleview/article/ArticleViewType;", "viewType$delegate", "Lkotlin/Lazy;", "viewModel", "Lnet/daum/android/cafe/activity/articleview/article/ArticleViewModel;", "getViewModel", "()Lnet/daum/android/cafe/activity/articleview/article/ArticleViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "_binding", "Lnet/daum/android/cafe/databinding/FragmentArticleViewBinding;", "binding", "getBinding", "()Lnet/daum/android/cafe/databinding/FragmentArticleViewBinding;", "viewPagerAdapter", "Lnet/daum/android/cafe/activity/articleview/article/common/view/CafeArticleViewPagerAdapter;", "getViewPagerAdapter", "()Lnet/daum/android/cafe/activity/articleview/article/common/view/CafeArticleViewPagerAdapter;", "viewPagerAdapter$delegate", "articleViewHelper", "Lnet/daum/android/cafe/activity/articleview/helper/ArticleViewHelper;", "getArticleViewHelper", "()Lnet/daum/android/cafe/activity/articleview/helper/ArticleViewHelper;", "articleViewHelper$delegate", "isPhoneAndLandscape", "", "commentWriter", "Lnet/daum/android/cafe/widget/commentwriter/CommentWriterController;", "getCommentWriter", "()Lnet/daum/android/cafe/widget/commentwriter/CommentWriterController;", "commentWriter$delegate", "pickPhotoResultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "mainTabBarController", "Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;", "getMainTabBarController", "()Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;", "setMainTabBarController", "(Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;)V", "bookmarkEventBus", "Lnet/daum/android/cafe/activity/myfeed/bookmark/BookmarkEventBus;", "getBookmarkEventBus", "()Lnet/daum/android/cafe/activity/myfeed/bookmark/BookmarkEventBus;", "setBookmarkEventBus", "(Lnet/daum/android/cafe/activity/myfeed/bookmark/BookmarkEventBus;)V", "tiaraSection", "Lnet/daum/android/cafe/external/tiara/TiaraSection;", "getTiaraSection", "()Lnet/daum/android/cafe/external/tiara/TiaraSection;", "onBackPressedCallback", "Landroidx/activity/OnBackPressedCallback;", "getOnBackPressedCallback", "()Landroidx/activity/OnBackPressedCallback;", "imageViewerResultLauncher", "kotlin.jvm.PlatformType", "articleViewHelperListener", "Lnet/daum/android/cafe/activity/articleview/helper/ArticleViewHelperListener;", "toggleWriteForm", "", "display", "onCreateContextMenu", "menu", "Landroid/view/ContextMenu;", "v", "Landroid/view/View;", "menuInfo", "Landroid/view/ContextMenu$ContextMenuInfo;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "initToolbar", "initView", "observeViewModel", "showArticle", "uiState", "Lnet/daum/android/cafe/activity/articleview/article/ArticleViewUiState;", "isClearWebView", "sendTiaraWhenLoadedArticle", "article", "Lnet/daum/android/cafe/model/Article;", "openWriterProfile", "openCommentProfile", "comment", "Lnet/daum/android/cafe/model/Comment;", "openBoard", "loadArticleImageList", "imageUrl", "", "loadCommentImageList", "commentList", "", "downloadAddFile", "addFileUrl", "sendReport", "showShareDialog", "articleMeta", "Lnet/daum/android/cafe/model/article/ArticleMeta;", "showMoreDialog", "isNightMode", "visitCafe", "showCommentsView", "showCommentWriteForm", "articleData", "Lnet/daum/android/cafe/model/article/ArticleData;", "checkAllowOrientation", "commentsMenuClick", "currentWebviewManualClear", "setOrientationFullUser", "setOrientationToPrev", "toggleBookmark", "isBookmarked", "onResume", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onSetOrientation", "orientation", "", "onPause", "onDestroyView", "onDestroy", "Companion", "app_prodRelease", "state", "Lnet/daum/android/cafe/activity/articleview/article/composable/ArticleViewBottomTabBarState;"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ArticleViewFragment extends k0 {
    public static final int $stable;
    public final l A;
    public static final z[] B;
    public static final j Companion;
    public d bookmarkEventBus;
    public MainTabBarController mainTabBarController;
    public final kotlin.l q;
    public final ArticleViewFragment.special..inlined.cafeViewModels.default.1 r;
    public T s;
    public final kotlin.l t;
    public final kotlin.l u;
    public boolean v;
    public final kotlin.l w;
    public final f x;
    public final p y;
    public final f z;

    static {
        ArticleViewFragment.B = new z[]{com.google.common.base.z.t(ArticleViewFragment.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/activity/articleview/article/ArticleViewModel;", 0)};
        ArticleViewFragment.Companion = new j(null);
        ArticleViewFragment.$stable = 8;
    }

    public ArticleViewFragment() {
        super();
        this.q = n.lazy(new c(this, 3));
        net.daum.android.cafe.activity.articleview.article.d d0 = new net.daum.android.cafe.activity.articleview.article.d(this, 2);
        P p0 = new P(this);
        this.r = new ArticleViewFragment.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), this, p0, null, d0, null);
        this.t = n.lazy(new c(this, 4));
        this.u = n.lazy(new c(this, 5));
        this.w = n.lazy(new c(this, 0));
        this.x = N.pickPhotoResultLauncher$default(this, new net.daum.android.cafe.activity.articleview.article.d(this, 0), new c(this, 1), null, 4, null);
        this.y = new p(this);
        f f0 = this.registerForActivityResult(new j.p(), new e(this));
        A.checkNotNullExpressionValue(f0, "registerForActivityResult(...)");
        this.z = f0;
        this.A = new l(this);
    }

    public static final boolean access$checkAllowOrientation(ArticleViewFragment articleViewFragment0) {
        if(articleViewFragment0.v) {
            x0.showToast(articleViewFragment0.getContext(), Z0.ArticleView_toast_message_not_support_landscape);
            return true;
        }
        return false;
    }

    public static final void access$commentsMenuClick(ArticleViewFragment articleViewFragment0, ArticleViewType articleViewType0, Article article0, Comment comment0) {
        if(articleViewFragment0.v) {
            x0.showToast(articleViewFragment0.getContext(), Z0.ArticleView_toast_message_not_support_landscape);
            return;
        }
        if(p0.isEnableShowCommentMenu(article0, comment0)) {
            a a0 = CommentMenu.Companion.builder();
            Board board0 = article0.getBoard();
            A.checkNotNullExpressionValue(board0, "getBoard(...)");
            a a1 = a0.setBoard(board0).setComment(comment0);
            Member member0 = article0.getMember();
            A.checkNotNullExpressionValue(member0, "getMember(...)");
            a a2 = a1.setMember(member0).setArticle(article0).setOpenType(articleViewType0.getCommentMenuOpenType()).setCallback(new i(0, comment0, articleViewFragment0, article0));
            Context context0 = articleViewFragment0.requireContext();
            A.checkNotNullExpressionValue(context0, "requireContext(...)");
            a2.buildBottomSheetDialog(context0).show();
        }
    }

    public static final void access$downloadAddFile(ArticleViewFragment articleViewFragment0, Article article0, String s) {
        O o0 = articleViewFragment0.getActivity();
        if(o0 instanceof ArticleViewActivity) {
            ((ArticleViewActivity)o0).downloadAddfile(article0, s);
        }
    }

    public static final X8.a access$getArticleViewHelper(ArticleViewFragment articleViewFragment0) {
        return (X8.a)articleViewFragment0.u.getValue();
    }

    public static final T access$getBinding(ArticleViewFragment articleViewFragment0) {
        T t0 = articleViewFragment0.s;
        A.checkNotNull(t0);
        return t0;
    }

    public static final void access$loadArticleImageList(ArticleViewFragment articleViewFragment0, String s, Article article0) {
        ((X8.a)articleViewFragment0.u.getValue()).loadImageList(s, article0.getImageList(), article0);
    }

    public static final void access$loadCommentImageList(ArticleViewFragment articleViewFragment0, Article article0, Comment comment0, List list0) {
        articleViewFragment0.getClass();
        boolean z = comment0.hasMovie();
        kotlin.l l0 = articleViewFragment0.u;
        if(z) {
            ((X8.a)l0.getValue()).clickMovieImage(comment0);
            return;
        }
        CafeBaseFragment.clickCode$default(articleViewFragment0, Layer.comment_image, null, null, null, 14, null);
        Intent intent0 = ((X8.a)l0.getValue()).newIntentImageViewer(list0, comment0, article0, false).get();
        articleViewFragment0.z.launch(intent0);
    }

    public static final void access$onForceBackPressed(ArticleViewFragment articleViewFragment0) {
        articleViewFragment0.k();
    }

    public static final void access$openBoard(ArticleViewFragment articleViewFragment0, Article article0) {
        articleViewFragment0.getClass();
        Context context0 = articleViewFragment0.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        CafeActivity.Companion.intent(context0).startFragment(CafeFragmentType.BOARD).grpCode(article0.getGrpcode()).fldId(article0.getFldid()).start();
    }

    public static final void access$openCommentProfile(ArticleViewFragment articleViewFragment0, Article article0, Comment comment0) {
        articleViewFragment0.getClass();
        CafeBaseFragment.clickCode$default(articleViewFragment0, Layer.member_profile, null, null, null, 14, null);
        Context context0 = articleViewFragment0.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        ProfileActivity.Companion.intent(context0).grpcode(article0.getGrpcode()).datetime(comment0.regDateTime).userid((comment0.userid == null ? "" : comment0.userid)).start();
    }

    public static final void access$openWriterProfile(ArticleViewFragment articleViewFragment0, Article article0) {
        articleViewFragment0.getClass();
        CafeBaseFragment.clickCode$default(articleViewFragment0, Layer.member_profile, null, null, null, 14, null);
        Context context0 = articleViewFragment0.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        ProfileActivity.Companion.intent(context0).grpcode(article0.getGrpcode()).userid(article0.getUserid()).datetimeFrom(article0.getRegDttm()).start();
    }

    public static final void access$sendReport(ArticleViewFragment articleViewFragment0, Article article0) {
        articleViewFragment0.getClass();
        q q0 = new q();
        O o0 = articleViewFragment0.requireActivity();
        A.checkNotNullExpressionValue(o0, "requireActivity(...)");
        q0.doAction(o0, article0, null);
    }

    public static final void access$setOrientationFullUser(ArticleViewFragment articleViewFragment0) {
        O o0 = articleViewFragment0.getActivity();
        if(o0 != null) {
            o0.setRequestedOrientation(13);
        }
    }

    public static final void access$setOrientationToPrev(ArticleViewFragment articleViewFragment0) {
        Integer integer0 = articleViewFragment0.n().getPrevOrientation();
        if(integer0 != null) {
            int v = integer0.intValue();
            O o0 = articleViewFragment0.getActivity();
            if(o0 != null) {
                o0.setRequestedOrientation(v);
            }
        }
    }

    public static final void access$showArticle(ArticleViewFragment articleViewFragment0, ArticleViewUiState articleViewUiState0, boolean z) {
        articleViewFragment0.getClass();
        Article article0 = articleViewUiState0.requireArticle();
        if(z) {
            articleViewFragment0.o().clearContentView(-1);
        }
        T t0 = articleViewFragment0.s;
        A.checkNotNull(t0);
        String s = articleViewFragment0.getString(Z0.popular_article_title);
        A.checkNotNullExpressionValue(s, "getString(...)");
        String s1 = articleViewUiState0.title(article0, s);
        t0.naviBar.setTitleText(s1);
        articleViewFragment0.o().setData(articleViewUiState0.getArticleData());
        articleViewFragment0.o().render(articleViewUiState0.getArticleData(), articleViewUiState0.isNightMode(), 0);
        T t1 = articleViewFragment0.s;
        A.checkNotNull(t1);
        int v = articleViewUiState0.getStartPage();
        t1.viewPager.setCurrentItem(v, false);
        Context context0 = articleViewFragment0.requireContext();
        String s2 = articleViewUiState0.getArticleMeta().getCurrentBoardType();
        A.checkNotNullExpressionValue(s2, "getCurrentBoardType(...)");
        b.INSTANCE.addArticle(context0, article0, s2);
        net.daum.android.cafe.external.tiara.c c0 = new net.daum.android.cafe.external.tiara.c(article0.getGrpcode(), null, article0.getFldid(), article0.getDataidToString(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x7FFFFF2, null);
        Meta meta0 = new Builder().id(article0.getGrpcode() + "_" + article0.getFldid() + "_" + article0.getDataid()).name(article0.getPlainTextOfName()).authorId(article0.getUserid()).author(article0.getUsername()).build();
        TiaraSectionKt.pageView(articleViewFragment0.i(), c0.toMap(), meta0);
    }

    public static final void access$showCommentWriteForm(ArticleViewFragment articleViewFragment0, ArticleData articleData0) {
        articleViewFragment0.getClass();
        g g0 = new g();
        O o0 = articleViewFragment0.requireActivity();
        A.checkNotNullExpressionValue(o0, "requireActivity(...)");
        g0.doAction(o0, articleData0.getArticle(), new net.daum.android.cafe.activity.articleview.article.q(articleViewFragment0, articleData0));
    }

    public static final void access$showCommentsView(ArticleViewFragment articleViewFragment0, ArticleMeta articleMeta0) {
        O o0 = articleViewFragment0.getActivity();
        if(o0 != null) {
            String s = articleViewFragment0.n().getPreviousLastReadCommentId().getValueAndClear();
            String s1 = articleMeta0.getGrpcode();
            A.checkNotNullExpressionValue(s1, "getGrpcode(...)");
            String s2 = articleMeta0.getFldid();
            A.checkNotNullExpressionValue(s2, "getFldid(...)");
            String s3 = articleMeta0.getDataid();
            A.checkNotNullExpressionValue(s3, "getDataid(...)");
            LastReadCommentId lastReadCommentId0 = new LastReadCommentId(s, true);
            o0.startActivityForResult(net.daum.android.cafe.activity.comment.b.newIntent$default(CommentsActivity.Companion, o0, s1, s2, s3, articleMeta0.getCurrentBoardType(), lastReadCommentId0, 0, 0x40, null), RequestCode.COMMENT_ACTIVITY.getCode());
            o0.overridePendingTransition(N0.in_from_right, N0.out_to_left);
        }
    }

    public static final void access$showMoreDialog(ArticleViewFragment articleViewFragment0, ArticleViewType articleViewType0, Article article0, boolean z) {
        articleViewFragment0.getClass();
        boolean z1 = articleViewType0.isSearch();
        s s0 = new s(articleViewFragment0, article0, z);
        Id.c c0 = Id.c.Companion.newInstance(article0, z1, z, s0);
        A0 a00 = articleViewFragment0.getParentFragmentManager();
        A.checkNotNullExpressionValue(a00, "getParentFragmentManager(...)");
        c0.show(a00, Id.c.Companion.getTAG());
    }

    public static final void access$showShareDialog(ArticleViewFragment articleViewFragment0, ArticleMeta articleMeta0, ArticleViewType articleViewType0, Article article0) {
        articleViewFragment0.getClass();
        CafeBaseFragment.clickCode$default(articleViewFragment0, articleViewType0.getLayerShareBtn(), null, null, null, 14, null);
        pb.d d0 = pb.d.Companion.newInstance().setShareDialogResultListener(new t(articleViewFragment0, articleMeta0, articleViewType0, article0));
        A0 a00 = articleViewFragment0.getParentFragmentManager();
        A.checkNotNullExpressionValue(a00, "getParentFragmentManager(...)");
        d0.show(a00, pb.d.TAG);
    }

    public static final void access$toggleBookmark(ArticleViewFragment articleViewFragment0, Article article0, boolean z) {
        articleViewFragment0.getClass();
        CafeBaseFragment.clickCode$default(articleViewFragment0, Layer.bookmark_btn, null, null, null, 14, null);
        R8.e e0 = new R8.e(articleViewFragment0.getBookmarkEventBus());
        O o0 = articleViewFragment0.requireActivity();
        A.checkNotNullExpressionValue(o0, "requireActivity(...)");
        v v0 = new v(articleViewFragment0, z);
        T t0 = articleViewFragment0.s;
        A.checkNotNull(t0);
        A.checkNotNullExpressionValue(t0.naviBar, "naviBar");
        e0.doAction(o0, article0, v0, net.daum.android.cafe.widget.cafelayout.navigationbar.a.bookmarkButton(t0.naviBar));
    }

    public static final void access$toggleWriteForm(ArticleViewFragment articleViewFragment0, boolean z) {
        if(z) {
            articleViewFragment0.m().show();
            return;
        }
        articleViewFragment0.m().hide();
    }

    public static final void access$visitCafe(ArticleViewFragment articleViewFragment0, Article article0) {
        articleViewFragment0.getClass();
        CafeBaseFragment.clickCode$default(articleViewFragment0, Layer.tab_cafe_visit_btn, null, null, null, 14, null);
        Context context0 = articleViewFragment0.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        CafeActivity.Companion.intent(context0).grpCode(article0.getGrpcode()).navigationTitle(article0.getCafeInfo().getName()).start();
    }

    public final d getBookmarkEventBus() {
        d d0 = this.bookmarkEventBus;
        if(d0 != null) {
            return d0;
        }
        A.throwUninitializedPropertyAccessException("bookmarkEventBus");
        return null;
    }

    public final MainTabBarController getMainTabBarController() {
        MainTabBarController mainTabBarController0 = this.mainTabBarController;
        if(mainTabBarController0 != null) {
            return mainTabBarController0;
        }
        A.throwUninitializedPropertyAccessException("mainTabBarController");
        return null;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public final G h() {
        return this.y;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public final net.daum.android.cafe.external.tiara.n i() {
        Page page0 = ((ArticleViewType)this.q.getValue()).getPage();
        return new net.daum.android.cafe.external.tiara.n(Section.top, page0, null, false, false, 28, null);
    }

    public final Bd.c m() {
        return (Bd.c)this.w.getValue();
    }

    public final ArticleViewModel n() {
        return (ArticleViewModel)this.r.getValue(this, ArticleViewFragment.B[0]);
    }

    public final U8.f o() {
        return (U8.f)this.t.getValue();
    }

    @Override  // androidx.fragment.app.J
    public void onConfigurationChanged(Configuration configuration0) {
        A.checkNotNullParameter(configuration0, "newConfig");
        super.onConfigurationChanged(configuration0);
        this.p(configuration0.orientation);
    }

    @Override  // androidx.fragment.app.J
    public void onCreateContextMenu(ContextMenu contextMenu0, View view0, ContextMenu.ContextMenuInfo contextMenu$ContextMenuInfo0) {
        A.checkNotNullParameter(contextMenu0, "menu");
        A.checkNotNullParameter(view0, "v");
        super.onCreateContextMenu(contextMenu0, view0, contextMenu$ContextMenuInfo0);
        this.n().onCreateContextMenu();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        T t0 = T.inflate(layoutInflater0, viewGroup0, false);
        this.s = t0;
        A.checkNotNull(t0);
        View view0 = t0.getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onDestroy() {
        Integer integer0 = this.n().getPrevOrientation();
        if(integer0 != null) {
            int v = integer0.intValue();
            O o0 = this.getActivity();
            if(o0 != null) {
                o0.setRequestedOrientation(v);
            }
        }
        super.onDestroy();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onDestroyView() {
        this.m().destroy();
        this.s = null;
        super.onDestroyView();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onPause() {
        this.m().fold();
        super.onPause();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onResume() {
        super.onResume();
        O o0 = this.getActivity();
        if(o0 != null) {
            o0.setRequestedOrientation(13);
        }
        T t0 = this.s;
        A.checkNotNull(t0);
        boolean z = SettingManager.isSlideArticleSetting();
        t0.viewPager.setEnablePager(z);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        T t0 = this.s;
        A.checkNotNull(t0);
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = t0.naviBar.getLayoutParams();
        androidx.constraintlayout.widget.e e0 = viewGroup$LayoutParams0 instanceof androidx.constraintlayout.widget.e ? ((androidx.constraintlayout.widget.e)viewGroup$LayoutParams0) : null;
        if(e0 != null) {
            e0.topMargin = z0.getStatusBarHeight();
        }
        this.registerForContextMenu(view0);
        ArticleViewType articleViewType0 = (ArticleViewType)this.q.getValue();
        T t1 = this.s;
        A.checkNotNull(t1);
        t1.naviBar.setTemplate(articleViewType0.getNavigationBarTemplate());
        T t2 = this.s;
        A.checkNotNull(t2);
        net.daum.android.cafe.activity.articleview.article.f f0 = new net.daum.android.cafe.activity.articleview.article.f(this);
        t2.naviBar.setMenuClickListener(f0);
        T t3 = this.s;
        A.checkNotNull(t3);
        net.daum.android.cafe.activity.articleview.article.n n0 = new net.daum.android.cafe.activity.articleview.article.n(this);
        t3.viewPager.addOnPageChangeListener(n0);
        T t4 = this.s;
        A.checkNotNull(t4);
        U8.f f1 = this.o();
        t4.viewPager.setAdapter(f1);
        T t5 = this.s;
        A.checkNotNull(t5);
        net.daum.android.cafe.activity.articleview.article.g g0 = new net.daum.android.cafe.activity.articleview.article.g(this);
        t5.errorLayout.setOnButtonClickListener(g0);
        this.m().setWriteSuccessListener(new e(this));
        this.m().setStateListener(new o(this));
        T t6 = this.s;
        A.checkNotNull(t6);
        MainTabBarController mainTabBarController0 = this.getMainTabBarController();
        androidx.compose.runtime.internal.a a0 = androidx.compose.runtime.internal.b.composableLambdaInstance(0xF31A8BA7, true, new h(this));
        t6.tabBar.setContent(mainTabBarController0, a0);
        int v = this.getResources().getConfiguration().orientation;
        this.n().setPrevOrientation(v);
        this.p(v);
        FlowKt.launchWithLifecycle$default(this.n().getBookmark(), this, null, new ArticleViewFragment.observeViewModel.1(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.n().getErrorLayout(), this, null, new ArticleViewFragment.observeViewModel.2(this, null), 2, null);
        L.launchWithLifecycle$default(this.n(), this, null, new ArticleViewFragment.observeViewModel.3(this, null), 2, null);
        ArticleViewModel.loadArticle$default(this.n(), false, 1, null);
    }

    public final void p(int v) {
        if(z0.isTablet()) {
            return;
        }
        switch(v) {
            case 1: {
                this.v = false;
                T t0 = this.s;
                A.checkNotNull(t0);
                ViewKt.setVisible(t0.naviBar);
                this.n().setBottomTabBarVisible(true);
                return;
            }
            case 2: {
                this.v = true;
                T t1 = this.s;
                A.checkNotNull(t1);
                ViewKt.setGone(t1.naviBar);
                this.n().setBottomTabBarVisible(false);
            }
        }
    }

    public final void setBookmarkEventBus(d d0) {
        A.checkNotNullParameter(d0, "<set-?>");
        this.bookmarkEventBus = d0;
    }

    public final void setMainTabBarController(MainTabBarController mainTabBarController0) {
        A.checkNotNullParameter(mainTabBarController0, "<set-?>");
        this.mainTabBarController = mainTabBarController0;
    }
}

