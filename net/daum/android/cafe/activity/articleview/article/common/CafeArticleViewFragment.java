package net.daum.android.cafe.activity.articleview.article.common;

import Fd.f;
import Ib.W;
import U4.p;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.b;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.J;
import androidx.fragment.app.Y;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.P0;
import androidx.lifecycle.r;
import java.util.HashMap;
import java.util.List;
import kotlin.L;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Lambda;
import kotlin.n;
import kotlinx.coroutines.V;
import net.daum.android.cafe.N0;
import net.daum.android.cafe.R0;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.activity.cafe.O;
import net.daum.android.cafe.activity.cafe.m0;
import net.daum.android.cafe.activity.comment.CommentsActivity;
import net.daum.android.cafe.activity.comment.LastReadCommentId;
import net.daum.android.cafe.activity.comment.menu.CommentMenu;
import net.daum.android.cafe.activity.comment.menu.CommentMenuOpenType;
import net.daum.android.cafe.activity.myfeed.bookmark.d;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.extension.N;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.u;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.Comment;
import net.daum.android.cafe.model.Member;
import net.daum.android.cafe.model.article.ArticleData;
import net.daum.android.cafe.model.article.ArticleMeta;
import net.daum.android.cafe.model.article.CommentEntityMetaType;
import net.daum.android.cafe.model.bookmark.BookmarkExistResult;
import net.daum.android.cafe.model.commentwrite.CommentInputData;
import net.daum.android.cafe.model.history.ReadUnreadCheckable;
import net.daum.android.cafe.model.interest.InterestArticleResult;
import net.daum.android.cafe.util.AppStateSender;
import net.daum.android.cafe.util.h0;
import net.daum.android.cafe.util.p0;
import net.daum.android.cafe.util.setting.SettingManager;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.util.z0;
import net.daum.android.cafe.v5.domain.feature.MainTabBarController;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

@Metadata(d1 = {"\u0000\u008A\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002*\u0002\u00D1\u0001\b\u0007\u0018\u0000 \u00D6\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u00D6\u0001B\u0007\u00A2\u0006\u0004\b\u0004\u0010\u0005J\b\u0010H\u001A\u00020IH\u0002J\u0012\u0010_\u001A\u00020I2\b\u0010`\u001A\u0004\u0018\u00010aH\u0016J$\u0010b\u001A\u00020c2\u0006\u0010d\u001A\u00020e2\b\u0010f\u001A\u0004\u0018\u00010g2\b\u0010`\u001A\u0004\u0018\u00010aH\u0016J\u001A\u0010h\u001A\u00020I2\u0006\u0010i\u001A\u00020c2\b\u0010`\u001A\u0004\u0018\u00010aH\u0016J\b\u0010j\u001A\u00020IH\u0002J\b\u0010k\u001A\u00020IH\u0002J\u0006\u0010l\u001A\u00020IJ\b\u0010m\u001A\u00020IH\u0002J \u0010n\u001A\u00020I2\u0006\u0010o\u001A\u00020p2\u0006\u0010q\u001A\u0002032\u0006\u0010r\u001A\u00020sH\u0016J\b\u0010t\u001A\u00020IH\u0002J\u0010\u0010y\u001A\u00020I2\u0006\u0010z\u001A\u00020{H\u0002J\u0018\u0010|\u001A\u00020I2\u0006\u0010o\u001A\u00020p2\u0006\u0010r\u001A\u00020sH\u0016J\u0010\u0010}\u001A\u00020I2\u0006\u0010~\u001A\u00020sH\u0016J\b\u0010\u007F\u001A\u00020IH\u0016J\u001E\u0010\u0080\u0001\u001A\u00020I2\b\u0010\u0081\u0001\u001A\u00030\u0082\u00012\t\u0010\u0083\u0001\u001A\u0004\u0018\u00010TH\u0016J\t\u0010\u0084\u0001\u001A\u00020IH\u0016J\t\u0010\u0085\u0001\u001A\u00020IH\u0016J\t\u0010\u0086\u0001\u001A\u00020IH\u0016J\u0012\u0010\u0087\u0001\u001A\u00020I2\u0007\u0010\u0088\u0001\u001A\u00020sH\u0016J\u0012\u0010\u0089\u0001\u001A\u00020I2\u0007\u0010\u008A\u0001\u001A\u000203H\u0016J\t\u0010\u008B\u0001\u001A\u00020IH\u0016J\u0012\u0010\u008C\u0001\u001A\u00020I2\u0007\u0010\u008D\u0001\u001A\u00020sH\u0016J\u0018\u0010\u008E\u0001\u001A\u00020I2\r\u0010\u008F\u0001\u001A\b0\u0090\u0001j\u0003`\u0091\u0001H\u0016J\u0012\u0010\u0092\u0001\u001A\u00020I2\u0007\u0010\u0093\u0001\u001A\u000203H\u0016J\t\u0010\u0094\u0001\u001A\u00020IH\u0016J\t\u0010\u0095\u0001\u001A\u00020IH\u0002J\t\u0010\u0096\u0001\u001A\u00020IH\u0016J\t\u0010\u0097\u0001\u001A\u00020IH\u0016J(\u0010\u0098\u0001\u001A\u00020I2\b\u0010\u0099\u0001\u001A\u00030\u009A\u00012\u0007\u0010\u009B\u0001\u001A\u00020c2\n\u0010\u009C\u0001\u001A\u0005\u0018\u00010\u009D\u0001H\u0016J\u0013\u0010\u009E\u0001\u001A\u00020I2\b\u0010\u009F\u0001\u001A\u00030\u00A0\u0001H\u0016J\u0013\u0010\u00A1\u0001\u001A\u00020I2\b\u0010\u009F\u0001\u001A\u00030\u00A0\u0001H\u0016J\u0018\u0010\u00A2\u0001\u001A\u00020I2\r\u0010\u008F\u0001\u001A\b0\u0090\u0001j\u0003`\u0091\u0001H\u0016J\u0013\u0010\u00A3\u0001\u001A\u00020I2\b\u0010\u00A4\u0001\u001A\u00030\u00A5\u0001H\u0016J\t\u0010\u00A6\u0001\u001A\u00020IH\u0016J\t\u0010\u00A7\u0001\u001A\u00020IH\u0016J\t\u0010\u00A8\u0001\u001A\u00020IH\u0016J\t\u0010\u00A9\u0001\u001A\u00020IH\u0016J\u0013\u0010\u00AA\u0001\u001A\u00020I2\b\u0010\u00AB\u0001\u001A\u00030\u00AC\u0001H\u0016J\u0013\u0010\u00AD\u0001\u001A\u00020I2\b\u0010\u00AB\u0001\u001A\u00030\u00AC\u0001H\u0016J\u0013\u0010\u00AE\u0001\u001A\u00020I2\b\u0010\u00AF\u0001\u001A\u00030\u00B0\u0001H\u0016J\t\u0010\u00B1\u0001\u001A\u00020IH\u0016J\u0012\u0010\u00B2\u0001\u001A\u00020I2\u0007\u0010\u00B3\u0001\u001A\u000203H\u0002J\u001B\u0010\u00B4\u0001\u001A\u00020I2\u0006\u0010S\u001A\u00020T2\b\u0010z\u001A\u0004\u0018\u00010{H\u0016J\u0011\u0010\u00B5\u0001\u001A\u00020I2\u0006\u0010z\u001A\u00020{H\u0016J\t\u0010\u00B6\u0001\u001A\u00020IH\u0002J\u0013\u0010\u00B7\u0001\u001A\u00020I2\b\u0010\u00AB\u0001\u001A\u00030\u00AC\u0001H\u0002J\t\u0010\u00B8\u0001\u001A\u000203H\u0002J\u0011\u0010\u00B9\u0001\u001A\u00020I2\u0006\u0010z\u001A\u00020{H\u0002J\u001D\u0010\u00BA\u0001\u001A\u00020I2\b\u0010\u00BB\u0001\u001A\u00030\u00BC\u00012\b\u0010\u00BD\u0001\u001A\u00030\u00BE\u0001H\u0002J\u0015\u0010\u00BF\u0001\u001A\u00020I2\n\u0010\u00AB\u0001\u001A\u0005\u0018\u00010\u00AC\u0001H\u0002J\t\u0010\u00C0\u0001\u001A\u000203H\u0002J\f\u0010\u00C1\u0001\u001A\u0005\u0018\u00010\u00C2\u0001H\u0002J\t\u0010\u00C3\u0001\u001A\u00020IH\u0002J\t\u0010\u00C4\u0001\u001A\u00020IH\u0002J\u0013\u0010\u00C5\u0001\u001A\u00020I2\b\u0010\u00C6\u0001\u001A\u00030\u00C7\u0001H\u0016J\u0012\u0010\u00C8\u0001\u001A\u00020I2\u0007\u0010\u00C9\u0001\u001A\u00020sH\u0002J8\u0010\u00CA\u0001\u001A\u00020I2-\u0010\u00CB\u0001\u001A(\u0012\u0005\u0012\u00030\u00B0\u0001\u0012\u0007\u0012\u0005\u0018\u00010\u00CD\u00010\u00CC\u0001j\u0013\u0012\u0005\u0012\u00030\u00B0\u0001\u0012\u0007\u0012\u0005\u0018\u00010\u00CD\u0001`\u00CE\u0001H\u0016J\t\u0010\u00CF\u0001\u001A\u00020IH\u0016R\u001B\u0010\u0006\u001A\u00020\u00078BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\n\u0010\u000B\u001A\u0004\b\b\u0010\tR\u001B\u0010\f\u001A\u00020\r8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u0010\u0010\u000B\u001A\u0004\b\u000E\u0010\u000FR\u001B\u0010\u0011\u001A\u00020\u00128BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u0015\u0010\u000B\u001A\u0004\b\u0013\u0010\u0014R\u001B\u0010\u0016\u001A\u00020\u00178BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u001A\u0010\u000B\u001A\u0004\b\u0018\u0010\u0019R\u001B\u0010\u001B\u001A\u00020\u001C8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u001F\u0010\u000B\u001A\u0004\b\u001D\u0010\u001ER\u0010\u0010 \u001A\u0004\u0018\u00010!X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0014\u0010\"\u001A\u00020!8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b#\u0010$R\u001B\u0010%\u001A\u00020&8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b)\u0010\u000B\u001A\u0004\b\'\u0010(R\u000E\u0010*\u001A\u00020+X\u0082.\u00A2\u0006\u0002\n\u0000R\u000E\u0010,\u001A\u00020-X\u0082.\u00A2\u0006\u0002\n\u0000R\u000E\u0010.\u001A\u00020/X\u0082.\u00A2\u0006\u0002\n\u0000R\u0010\u00100\u001A\u0004\u0018\u000101X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u00102\u001A\u000203X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u001E\u00104\u001A\u0002058\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b6\u00107\"\u0004\b8\u00109R\u001E\u0010:\u001A\u00020;8\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001E\u0010@\u001A\u00020A8\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\bB\u0010C\"\u0004\bD\u0010ER\u000E\u0010F\u001A\u00020GX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010J\u001A\u00020KX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010L\u001A\u00020MX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u001A\u0010N\u001A\u000E\u0012\u0004\u0012\u00020P\u0012\u0004\u0012\u00020I0OX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010Q\u001A\u00020RX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0016\u0010S\u001A\u0004\u0018\u00010T8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\bU\u0010VR\u000E\u0010W\u001A\u00020XX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010Y\u001A\u00020ZX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0014\u0010[\u001A\u00020\\X\u0094\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b]\u0010^R\u0014\u0010u\u001A\u00020v8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\bw\u0010xR\u0013\u0010\u00D0\u0001\u001A\u00030\u00D1\u0001X\u0082\u0004\u00A2\u0006\u0005\n\u0003\u0010\u00D2\u0001R\u0017\u0010\u00D3\u0001\u001A\n\u0012\u0005\u0012\u00030\u00D5\u00010\u00D4\u0001X\u0082\u0004\u00A2\u0006\u0002\n\u0000\u00A8\u0006\u00D7\u0001\u00B2\u0006\f\u0010\u00D8\u0001\u001A\u00030\u00D9\u0001X\u008A\u0084\u0002"}, d2 = {"Lnet/daum/android/cafe/activity/articleview/article/common/CafeArticleViewFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseFragment;", "Lnet/daum/android/cafe/activity/articleview/article/common/CafeArticleView;", "Lnet/daum/android/cafe/widget/commentwriter/view/CommentWriterPhotoHandler;", "<init>", "()V", "activityViewModel", "Lnet/daum/android/cafe/activity/cafe/CafeActivityViewModel;", "getActivityViewModel", "()Lnet/daum/android/cafe/activity/cafe/CafeActivityViewModel;", "activityViewModel$delegate", "Lkotlin/Lazy;", "manageArticleViewModel", "Lnet/daum/android/cafe/activity/cafe/admin/view/ManageArticleViewModel;", "getManageArticleViewModel", "()Lnet/daum/android/cafe/activity/cafe/admin/view/ManageArticleViewModel;", "manageArticleViewModel$delegate", "viewModel", "Lnet/daum/android/cafe/activity/articleview/article/common/CafeArticleViewModel;", "getViewModel", "()Lnet/daum/android/cafe/activity/articleview/article/common/CafeArticleViewModel;", "viewModel$delegate", "presenter", "Lnet/daum/android/cafe/activity/articleview/article/common/presenter/CafeArticlePresenterImpl;", "getPresenter", "()Lnet/daum/android/cafe/activity/articleview/article/common/presenter/CafeArticlePresenterImpl;", "presenter$delegate", "articleViewHelper", "Lnet/daum/android/cafe/activity/articleview/helper/ArticleViewHelper;", "getArticleViewHelper", "()Lnet/daum/android/cafe/activity/articleview/helper/ArticleViewHelper;", "articleViewHelper$delegate", "_binding", "Lnet/daum/android/cafe/databinding/FragmentCafeArticleViewBinding;", "binding", "getBinding", "()Lnet/daum/android/cafe/databinding/FragmentCafeArticleViewBinding;", "viewPagerAdapter", "Landroidx/viewpager/widget/PagerAdapter;", "getViewPagerAdapter", "()Landroidx/viewpager/widget/PagerAdapter;", "viewPagerAdapter$delegate", "progressDialog", "Lnet/daum/android/cafe/widget/progressdialog/CafeProgressDialog;", "commentWriter", "Lnet/daum/android/cafe/widget/commentwriter/CommentWriterController;", "cafeLayoutController", "Lnet/daum/android/cafe/activity/articleview/article/common/view/CafeLayoutController;", "commentPopupMenu", "Landroid/app/Dialog;", "isPhoneAndLandscape", "", "mainTabBarController", "Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;", "getMainTabBarController", "()Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;", "setMainTabBarController", "(Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;)V", "bookmarkEventBus", "Lnet/daum/android/cafe/activity/myfeed/bookmark/BookmarkEventBus;", "getBookmarkEventBus", "()Lnet/daum/android/cafe/activity/myfeed/bookmark/BookmarkEventBus;", "setBookmarkEventBus", "(Lnet/daum/android/cafe/activity/myfeed/bookmark/BookmarkEventBus;)V", "interestArticleEventBus", "Lnet/daum/android/cafe/activity/setting/interest/InterestArticleEventBus;", "getInterestArticleEventBus", "()Lnet/daum/android/cafe/activity/setting/interest/InterestArticleEventBus;", "setInterestArticleEventBus", "(Lnet/daum/android/cafe/activity/setting/interest/InterestArticleEventBus;)V", "clickListener", "Landroid/view/View$OnClickListener;", "joinCafe", "", "onPageChangeListener", "Landroidx/viewpager/widget/ViewPager$SimpleOnPageChangeListener;", "cafeLayoutEventListener", "Lnet/daum/android/cafe/activity/articleview/article/common/view/CafeLayoutEventListener;", "onTabAction", "Lkotlin/Function1;", "Lnet/daum/android/cafe/v5/presentation/screen/otable/post/composable/OtablePostTabAction;", "onClickNavigationBarButtonListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "board", "Lnet/daum/android/cafe/model/Board;", "getBoard", "()Lnet/daum/android/cafe/model/Board;", "commentEventListener", "Lnet/daum/android/cafe/activity/articleview/article/common/view/CommentEventListener;", "articleViewHelperListener", "Lnet/daum/android/cafe/activity/articleview/helper/ArticleViewHelperListener;", "onBackPressedCallback", "Landroidx/activity/OnBackPressedCallback;", "getOnBackPressedCallback", "()Landroidx/activity/OnBackPressedCallback;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "initViewModel", "init", "loadArticle", "reloadComments", "render", "articleData", "Lnet/daum/android/cafe/model/article/ArticleData;", "isNightMode", "highlightCommentSeq", "", "updateArticleMeta", "contentViewController", "Lnet/daum/android/cafe/activity/articleview/article/common/view/ContentViewController;", "getContentViewController", "()Lnet/daum/android/cafe/activity/articleview/article/common/view/ContentViewController;", "updateView", "article", "Lnet/daum/android/cafe/model/Article;", "renderComments", "highlightComment", "commentSeq", "resetWhenPageChange", "showErrorLayout", "errorLayoutType", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "boardForNestedCafeException", "hideErrorLayout", "showTabBar", "hideTabBar", "showToast", "resId", "requestGoCafeHome", "ignoreDrawerOpened", "hideNavigationBarIfNoInformation", "showErrorDialog", "message", "showErrorToast", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "enableBookmarkButton", "enable", "onResume", "setPortraitIfWriterShowing", "onPause", "onDestroy", "onCreateContextMenu", "menu", "Landroid/view/ContextMenu;", "v", "menuInfo", "Landroid/view/ContextMenu$ContextMenuInfo;", "switchInterestArticle", "interestArticleResult", "Lnet/daum/android/cafe/model/interest/InterestArticleResult;", "updateInterestArticleIcon", "switchInterestArticleFail", "setBookmarkState", "bookmarkExistResult", "Lnet/daum/android/cafe/model/bookmark/BookmarkExistResult;", "showDialog", "dismissDialog", "showCommentsView", "openCommentWriteForm", "replyCommentWriteForm", "comment", "Lnet/daum/android/cafe/model/Comment;", "editCommentWriteForm", "handleGetPhoto", "url", "", "cancelGetPhoto", "toggleWriteForm", "display", "sendTiaraWhenLoadedArticle", "updatePageInfoWhenLoadedArticle", "popBackStackOrFinish", "moveToComment", "checkAllowOrientation", "sendImageSizeLog", "clickMoreMenu", "type", "Lnet/daum/android/cafe/activity/articleview/article/common/entity/ArticleBottomSheetMenuType;", "sectionByBoard", "Lnet/daum/android/cafe/external/tiara/Section;", "commentsMenuClick", "checkDismissForOnBackPressed", "findArticleBottomSheetMenu", "Lnet/daum/android/cafe/widget/popup/ArticleBottomSheetMenu;", "setOrientationFullUser", "setOrientationToPrev", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onSetOrientation", "orientation", "setResult", "blockMap", "Ljava/util/HashMap;", "Lnet/daum/android/cafe/model/block/Block;", "Lkotlin/collections/HashMap;", "onDestroyView", "bottomMenuListener", "net/daum/android/cafe/activity/articleview/article/common/CafeArticleViewFragment$bottomMenuListener$1", "Lnet/daum/android/cafe/activity/articleview/article/common/CafeArticleViewFragment$bottomMenuListener$1;", "getPhotoCommentWriterLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "Companion", "app_prodRelease", "state", "Lnet/daum/android/cafe/activity/articleview/article/composable/ArticleViewBottomTabBarState;"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CafeArticleViewFragment extends s implements f, a {
    public static final int $stable = 0;
    public p A;
    public static final String ARTICLE_META = "articleMeta";
    public boolean B;
    public static final String BLOCK_MAP = "BLOCK_MAP";
    public final l9.f C;
    public static final e Companion = null;
    public final l D;
    public final CafeArticleViewFragment.cafeLayoutEventListener.1 E;
    public final c F;
    public final Bb.c G;
    public final i H;
    public final g I;
    public final k J;
    public final h K;
    public final androidx.activity.result.f L;
    public static final String REQUEST_KEY = "CAFE_ARTICLE_VIEW_REQUEST_KEY";
    public static final String TAG;
    public d bookmarkEventBus;
    public net.daum.android.cafe.activity.setting.interest.d interestArticleEventBus;
    public MainTabBarController mainTabBarController;
    public final kotlin.l q;
    public final kotlin.l r;
    public final kotlin.l s;
    public final kotlin.l t;
    public final kotlin.l u;
    public W v;
    public final kotlin.l w;
    public Kd.c x;
    public Bd.c y;
    public U8.k z;

    static {
        CafeArticleViewFragment.Companion = new e(null);
        CafeArticleViewFragment.$stable = 8;
        String s = CafeArticleViewFragment.class.getName();
        A.checkNotNullExpressionValue(s, "getName(...)");
        CafeArticleViewFragment.TAG = s;
    }

    public CafeArticleViewFragment() {
        super();
        this.q = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(O.class), new U7.a() {
            final J $this_activityViewModels;

            {
                this.$this_activityViewModels = j0;
                super(0);
            }

            public final O0 invoke() {
                return this.$this_activityViewModels.requireActivity().getViewModelStore();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, new U7.a(this) {
            final U7.a $extrasProducer;
            final J $this_activityViewModels;

            {
                this.$extrasProducer = a0;
                this.$this_activityViewModels = j0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final n1.c invoke() {
                U7.a a0 = this.$extrasProducer;
                if(a0 != null) {
                    n1.c c0 = (n1.c)a0.invoke();
                    return c0 == null ? this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras() : c0;
                }
                return this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras();
            }
        }, new U7.a() {
            final J $this_activityViewModels;

            {
                this.$this_activityViewModels = j0;
                super(0);
            }

            public final J0 invoke() {
                return this.$this_activityViewModels.requireActivity().getDefaultViewModelProviderFactory();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        net.daum.android.cafe.activity.articleview.article.common.CafeArticleViewFragment.special..inlined.viewModels.default.2 cafeArticleViewFragment$special$$inlined$viewModels$default$20 = new U7.a() {
            final U7.a $ownerProducer;

            {
                this.$ownerProducer = a0;
                super(0);
            }

            public final P0 invoke() {
                return (P0)this.$ownerProducer.invoke();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        };
        kotlin.l l0 = n.lazy(LazyThreadSafetyMode.NONE, cafeArticleViewFragment$special$$inlined$viewModels$default$20);
        this.r = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(e9.h.class), new U7.a() {
            final kotlin.l $owner$delegate;

            {
                this.$owner$delegate = l0;
                super(0);
            }

            public final O0 invoke() {
                return FragmentViewModelLazyKt.access$viewModels$lambda-1(this.$owner$delegate).getViewModelStore();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, new U7.a(l0) {
            final U7.a $extrasProducer;
            final kotlin.l $owner$delegate;

            {
                this.$extrasProducer = a0;
                this.$owner$delegate = l0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final n1.c invoke() {
                U7.a a0 = this.$extrasProducer;
                if(a0 != null) {
                    n1.c c0 = (n1.c)a0.invoke();
                    if(c0 != null) {
                        return c0;
                    }
                }
                P0 p00 = FragmentViewModelLazyKt.access$viewModels$lambda-1(this.$owner$delegate);
                r r0 = p00 instanceof r ? ((r)p00) : null;
                return r0 != null ? r0.getDefaultViewModelCreationExtras() : n1.a.INSTANCE;
            }
        }, new U7.a(l0) {
            final kotlin.l $owner$delegate;
            final J $this_viewModels;

            {
                this.$this_viewModels = j0;
                this.$owner$delegate = l0;
                super(0);
            }

            public final J0 invoke() {
                P0 p00 = FragmentViewModelLazyKt.access$viewModels$lambda-1(this.$owner$delegate);
                r r0 = p00 instanceof r ? ((r)p00) : null;
                if(r0 != null) {
                    J0 j00 = r0.getDefaultViewModelProviderFactory();
                    return j00 == null ? this.$this_viewModels.getDefaultViewModelProviderFactory() : j00;
                }
                return this.$this_viewModels.getDefaultViewModelProviderFactory();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        net.daum.android.cafe.activity.articleview.article.common.CafeArticleViewFragment.special..inlined.viewModels.default.7 cafeArticleViewFragment$special$$inlined$viewModels$default$70 = new U7.a() {
            final U7.a $ownerProducer;

            {
                this.$ownerProducer = a0;
                super(0);
            }

            public final P0 invoke() {
                return (P0)this.$ownerProducer.invoke();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        };
        kotlin.l l1 = n.lazy(LazyThreadSafetyMode.NONE, cafeArticleViewFragment$special$$inlined$viewModels$default$70);
        this.s = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(CafeArticleViewModel.class), new U7.a() {
            final kotlin.l $owner$delegate;

            {
                this.$owner$delegate = l0;
                super(0);
            }

            public final O0 invoke() {
                return FragmentViewModelLazyKt.access$viewModels$lambda-1(this.$owner$delegate).getViewModelStore();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, new U7.a(l1) {
            final U7.a $extrasProducer;
            final kotlin.l $owner$delegate;

            {
                this.$extrasProducer = a0;
                this.$owner$delegate = l0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final n1.c invoke() {
                U7.a a0 = this.$extrasProducer;
                if(a0 != null) {
                    n1.c c0 = (n1.c)a0.invoke();
                    if(c0 != null) {
                        return c0;
                    }
                }
                P0 p00 = FragmentViewModelLazyKt.access$viewModels$lambda-1(this.$owner$delegate);
                r r0 = p00 instanceof r ? ((r)p00) : null;
                return r0 != null ? r0.getDefaultViewModelCreationExtras() : n1.a.INSTANCE;
            }
        }, new U7.a(l1) {
            final kotlin.l $owner$delegate;
            final J $this_viewModels;

            {
                this.$this_viewModels = j0;
                this.$owner$delegate = l0;
                super(0);
            }

            public final J0 invoke() {
                P0 p00 = FragmentViewModelLazyKt.access$viewModels$lambda-1(this.$owner$delegate);
                r r0 = p00 instanceof r ? ((r)p00) : null;
                if(r0 != null) {
                    J0 j00 = r0.getDefaultViewModelProviderFactory();
                    return j00 == null ? this.$this_viewModels.getDefaultViewModelProviderFactory() : j00;
                }
                return this.$this_viewModels.getDefaultViewModelProviderFactory();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.t = n.lazy(new net.daum.android.cafe.activity.articleview.article.common.d(this, 3));
        this.u = n.lazy(new net.daum.android.cafe.activity.articleview.article.common.d(this, 4));
        this.w = n.lazy(new net.daum.android.cafe.activity.articleview.article.common.d(this, 5));
        this.C = new l9.f(this, 5);
        this.D = new l(this);
        this.E = new CafeArticleViewFragment.cafeLayoutEventListener.1(this);
        this.F = new c(this, 7);
        this.G = new Bb.c(this, 13);
        this.H = new i(this);
        this.I = new g(this);
        this.J = new k(this);
        this.K = new h(this);
        this.L = N.pickPhotoResultLauncher$default(this, new c(this, 0), new net.daum.android.cafe.activity.articleview.article.common.d(this, 0), null, 4, null);

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/fragment/app/Fragment;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$5"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        public final class net.daum.android.cafe.activity.articleview.article.common.CafeArticleViewFragment.special..inlined.viewModels.default.1 extends Lambda implements U7.a {
            final J $this_viewModels;

            public net.daum.android.cafe.activity.articleview.article.common.CafeArticleViewFragment.special..inlined.viewModels.default.1(J j0) {
                this.$this_viewModels = j0;
                super(0);
            }

            public final J invoke() {
                return this.$this_viewModels;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }


        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/fragment/app/Fragment;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$5"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        public final class net.daum.android.cafe.activity.articleview.article.common.CafeArticleViewFragment.special..inlined.viewModels.default.6 extends Lambda implements U7.a {
            final J $this_viewModels;

            public net.daum.android.cafe.activity.articleview.article.common.CafeArticleViewFragment.special..inlined.viewModels.default.6(J j0) {
                this.$this_viewModels = j0;
                super(0);
            }

            public final J invoke() {
                return this.$this_viewModels;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }

    }

    public static final boolean access$checkDismissForOnBackPressed(CafeArticleViewFragment cafeArticleViewFragment0) {
        Id.c c1;
        Bd.c c0 = null;
        if(cafeArticleViewFragment0.isAdded()) {
            J j0 = cafeArticleViewFragment0.getChildFragmentManager().findFragmentByTag(Id.c.Companion.getTAG());
            c1 = j0 instanceof Id.c ? ((Id.c)j0) : null;
        }
        else {
            c1 = null;
        }
        if(c1 != null && c1.isAdded()) {
            c1.dismissAllowingStateLoss();
            return true;
        }
        if(cafeArticleViewFragment0.A != null && cafeArticleViewFragment0.A.isShowing()) {
            p p0 = cafeArticleViewFragment0.A;
            A.checkNotNull(p0);
            p0.dismiss();
            return true;
        }
        Bd.c c2 = cafeArticleViewFragment0.y;
        if(c2 == null) {
            A.throwUninitializedPropertyAccessException("commentWriter");
        }
        else {
            c0 = c2;
        }
        if(c0.ifShowingThenHide()) {
            cafeArticleViewFragment0.s(false);
            return true;
        }
        return false;
    }

    public static final void access$commentsMenuClick(CafeArticleViewFragment cafeArticleViewFragment0, Comment comment0) {
        Context context0 = cafeArticleViewFragment0.getContext();
        if((cafeArticleViewFragment0.A == null || !cafeArticleViewFragment0.A.isShowing()) && comment0 != null && context0 != null) {
            if(cafeArticleViewFragment0.B) {
                x0.showToast(cafeArticleViewFragment0.getContext(), Z0.ArticleView_toast_message_not_support_landscape);
                return;
            }
            Bd.c c0 = cafeArticleViewFragment0.y;
            if(c0 == null) {
                A.throwUninitializedPropertyAccessException("commentWriter");
                c0 = null;
            }
            c0.fold();
            Article article0 = cafeArticleViewFragment0.o().getArticle();
            if(article0 != null && p0.isEnableShowCommentMenu(article0, comment0)) {
                net.daum.android.cafe.activity.comment.menu.a a0 = CommentMenu.Companion.builder();
                Board board0 = article0.getBoard();
                A.checkNotNullExpressionValue(board0, "getBoard(...)");
                net.daum.android.cafe.activity.comment.menu.a a1 = a0.setBoard(board0).setComment(comment0);
                Member member0 = article0.getMember();
                A.checkNotNullExpressionValue(member0, "getMember(...)");
                p p0 = a1.setMember(member0).setArticle(article0).setOpenType(CommentMenuOpenType.ARTICLE_VIEW).setCallback(new net.daum.android.cafe.activity.articleview.article.i(1, comment0, context0, cafeArticleViewFragment0)).buildBottomSheetDialog(context0);
                p0.show();
                cafeArticleViewFragment0.A = p0;
            }
        }
    }

    public static final X8.a access$getArticleViewHelper(CafeArticleViewFragment cafeArticleViewFragment0) {
        return (X8.a)cafeArticleViewFragment0.u.getValue();
    }

    public static final W access$getBinding(CafeArticleViewFragment cafeArticleViewFragment0) {
        W w0 = cafeArticleViewFragment0.v;
        A.checkNotNull(w0);
        return w0;
    }

    public static final h access$getBottomMenuListener$p(CafeArticleViewFragment cafeArticleViewFragment0) {
        return cafeArticleViewFragment0.K;
    }

    public static final U8.k access$getCafeLayoutController$p(CafeArticleViewFragment cafeArticleViewFragment0) {
        return cafeArticleViewFragment0.z;
    }

    public static final U8.n access$getContentViewController(CafeArticleViewFragment cafeArticleViewFragment0) {
        L1.a a0 = (L1.a)cafeArticleViewFragment0.w.getValue();
        A.checkNotNull(a0, "null cannot be cast to non-null type net.daum.android.cafe.activity.articleview.article.common.view.ContentViewController");
        return (U8.n)a0;
    }

    public static final e9.h access$getManageArticleViewModel(CafeArticleViewFragment cafeArticleViewFragment0) {
        return (e9.h)cafeArticleViewFragment0.r.getValue();
    }

    public static final L1.a access$getViewPagerAdapter(CafeArticleViewFragment cafeArticleViewFragment0) {
        return (L1.a)cafeArticleViewFragment0.w.getValue();
    }

    public static final void access$onActivityBackPressed(CafeArticleViewFragment cafeArticleViewFragment0) {
        cafeArticleViewFragment0.j();
    }

    public static final V8.d access$onViewCreated$lambda$14$lambda$10(a2 a20) {
        return (V8.d)a20.getValue();
    }

    public static final void access$popBackStackOrFinish(CafeArticleViewFragment cafeArticleViewFragment0) {
        cafeArticleViewFragment0.getClass();
        if(!androidx.navigation.fragment.g.findNavController(cafeArticleViewFragment0).popBackStack()) {
            cafeArticleViewFragment0.f();
        }
    }

    public static final void access$sendImageSizeLog(CafeArticleViewFragment cafeArticleViewFragment0, Article article0) {
        cafeArticleViewFragment0.getClass();
        List list0 = article0.getImageList();
        if(list0 != null) {
            int v = list0.size();
            if(v > 100) {
                StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("grpCode:", article0.getGrpcode(), ":fldid:", article0.getFldid(), ":dataid:");
                stringBuilder0.append(article0.getDataidToString());
                stringBuilder0.append(":imagelength:");
                stringBuilder0.append(v);
                AppStateSender.sendLog("ARTICLE_IMAGE_SIZE", stringBuilder0.toString());
            }
        }
    }

    public static final void access$setOrientationFullUser(CafeArticleViewFragment cafeArticleViewFragment0) {
        androidx.fragment.app.O o0 = cafeArticleViewFragment0.getActivity();
        if(o0 != null) {
            o0.setRequestedOrientation(13);
        }
    }

    public static final void access$toggleWriteForm(CafeArticleViewFragment cafeArticleViewFragment0, boolean z) {
        cafeArticleViewFragment0.s(z);
    }

    public static final void access$updateArticleMeta(CafeArticleViewFragment cafeArticleViewFragment0) {
        CafeArticleViewModel cafeArticleViewModel0 = cafeArticleViewFragment0.p();
        ArticleMeta articleMeta0 = cafeArticleViewFragment0.o().getArticlePageInfo().getCurrentArticleMeta();
        A.checkNotNullExpressionValue(articleMeta0, "getCurrentArticleMeta(...)");
        cafeArticleViewModel0.setArticleMeta(articleMeta0);
    }

    public static final void access$updateView(CafeArticleViewFragment cafeArticleViewFragment0, Article article0) {
        if(cafeArticleViewFragment0.isAdded()) {
            Bd.c c0 = cafeArticleViewFragment0.y;
            U8.k k0 = null;
            if(c0 == null) {
                A.throwUninitializedPropertyAccessException("commentWriter");
                c0 = null;
            }
            c0.hide();
            if(cafeArticleViewFragment0.B) {
                U8.k k1 = cafeArticleViewFragment0.z;
                if(k1 == null) {
                    A.throwUninitializedPropertyAccessException("cafeLayoutController");
                    k1 = null;
                }
                k1.saveTempalteData(article0);
                U8.k k2 = cafeArticleViewFragment0.z;
                if(k2 == null) {
                    A.throwUninitializedPropertyAccessException("cafeLayoutController");
                }
                else {
                    k0 = k2;
                }
                k0.hideNavigationBar();
                cafeArticleViewFragment0.p().setBottomTabBarVisible(false);
                return;
            }
            U8.k k3 = cafeArticleViewFragment0.z;
            if(k3 == null) {
                A.throwUninitializedPropertyAccessException("cafeLayoutController");
                k3 = null;
            }
            k3.showNavigationBar();
            cafeArticleViewFragment0.p().setBottomTabBarVisible(true);
            Bd.c c1 = cafeArticleViewFragment0.y;
            if(c1 == null) {
                A.throwUninitializedPropertyAccessException("commentWriter");
                c1 = null;
            }
            c1.setBoardType(article0.getBoard());
            U8.k k4 = cafeArticleViewFragment0.z;
            if(k4 == null) {
                A.throwUninitializedPropertyAccessException("cafeLayoutController");
                k4 = null;
            }
            k4.setNavigationBarWithSaveState(article0);
            U8.k k5 = cafeArticleViewFragment0.z;
            if(k5 == null) {
                A.throwUninitializedPropertyAccessException("cafeLayoutController");
            }
            else {
                k0 = k5;
            }
            k0.showNavigationBar();
            cafeArticleViewFragment0.p().setBottomTabBarArticle(article0);
        }
    }

    @Override  // Fd.f
    public void cancelGetPhoto() {
        Bd.c c0 = this.y;
        if(c0 == null) {
            A.throwUninitializedPropertyAccessException("commentWriter");
            c0 = null;
        }
        c0.cancelAttachImage();
    }

    @Override  // net.daum.android.cafe.activity.articleview.article.common.a
    public void dismissDialog() {
        Kd.c c0 = this.x;
        if(c0 == null) {
            A.throwUninitializedPropertyAccessException("progressDialog");
            c0 = null;
        }
        c0.dismiss();
    }

    @Override  // net.daum.android.cafe.activity.articleview.article.common.a
    public void editCommentWriteForm(Comment comment0) {
        A.checkNotNullParameter(comment0, "comment");
        if(this.o().hasRole()) {
            Bd.c c0 = this.y;
            if(c0 == null) {
                A.throwUninitializedPropertyAccessException("commentWriter");
                c0 = null;
            }
            c0.edit(new CommentInputData(this.o().getCommentEntity().setType(CommentEntityMetaType.EDIT), comment0));
            this.s(true);
            this.highlightComment(comment0.seq);
            return;
        }
        this.showToast(Z0.CommentWriteView_toast_no_perm_edit_comment);
    }

    @Override  // net.daum.android.cafe.activity.articleview.article.common.a
    public void enableBookmarkButton(boolean z) {
        U8.k k0 = this.z;
        if(k0 == null) {
            A.throwUninitializedPropertyAccessException("cafeLayoutController");
            k0 = null;
        }
        k0.enableBookmarkBtn(z);
    }

    public final d getBookmarkEventBus() {
        d d0 = this.bookmarkEventBus;
        if(d0 != null) {
            return d0;
        }
        A.throwUninitializedPropertyAccessException("bookmarkEventBus");
        return null;
    }

    public final net.daum.android.cafe.activity.setting.interest.d getInterestArticleEventBus() {
        net.daum.android.cafe.activity.setting.interest.d d0 = this.interestArticleEventBus;
        if(d0 != null) {
            return d0;
        }
        A.throwUninitializedPropertyAccessException("interestArticleEventBus");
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
    public final androidx.activity.G h() {
        return this.J;
    }

    @Override  // Fd.f
    public void handleGetPhoto(String s) {
        A.checkNotNullParameter(s, "url");
        Bd.c c0 = this.y;
        if(c0 == null) {
            A.throwUninitializedPropertyAccessException("commentWriter");
            c0 = null;
        }
        c0.attachImage(s);
    }

    @Override  // net.daum.android.cafe.activity.articleview.article.common.a
    public void hideErrorLayout() {
        W w0 = this.v;
        A.checkNotNull(w0);
        w0.errorLayout.hide();
        W w1 = this.v;
        A.checkNotNull(w1);
        A.checkNotNullExpressionValue(w1.viewPager, "viewPager");
        w1.viewPager.setVisibility(0);
    }

    @Override  // net.daum.android.cafe.activity.articleview.article.common.a
    public void hideNavigationBarIfNoInformation() {
        U8.k k0 = this.z;
        if(k0 == null) {
            A.throwUninitializedPropertyAccessException("cafeLayoutController");
            k0 = null;
        }
        k0.hideNavigationBarWhenEmptyTitle();
    }

    @Override  // net.daum.android.cafe.activity.articleview.article.common.a
    public void hideTabBar() {
        this.p().setBottomTabBarVisible(false);
    }

    @Override  // net.daum.android.cafe.activity.articleview.article.common.a
    public void highlightComment(int v) {
        L1.a a0 = (L1.a)this.w.getValue();
        A.checkNotNull(a0, "null cannot be cast to non-null type net.daum.android.cafe.activity.articleview.article.common.view.ContentViewController");
        ((U8.n)a0).highlightComment(v);
    }

    public final void loadArticle() {
        this.o().loadArticle();
    }

    public final O m() {
        return (O)this.q.getValue();
    }

    public final Board n() {
        Article article0 = this.o().getArticle();
        return article0 == null ? null : article0.getBoard();
    }

    public final T8.c o() {
        return (T8.c)this.t.getValue();
    }

    @Override  // androidx.fragment.app.J
    public void onConfigurationChanged(Configuration configuration0) {
        A.checkNotNullParameter(configuration0, "newConfig");
        super.onConfigurationChanged(configuration0);
        this.q(configuration0.orientation);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.p().visitCafeArticle();
    }

    @Override  // androidx.fragment.app.J
    public void onCreateContextMenu(ContextMenu contextMenu0, View view0, ContextMenu.ContextMenuInfo contextMenu$ContextMenuInfo0) {
        A.checkNotNullParameter(contextMenu0, "menu");
        A.checkNotNullParameter(view0, "v");
        super.onCreateContextMenu(contextMenu0, view0, contextMenu$ContextMenuInfo0);
        L1.a a0 = (L1.a)this.w.getValue();
        Bd.c c0 = null;
        U8.n n0 = a0 instanceof U8.n ? ((U8.n)a0) : null;
        if(n0 != null) {
            WebView webView0 = n0.getWebView();
            if(webView0 != null) {
                Bd.c c1 = this.y;
                if(c1 == null) {
                    A.throwUninitializedPropertyAccessException("commentWriter");
                }
                else {
                    c0 = c1;
                }
                if(c0.isShowing()) {
                    return;
                }
                androidx.fragment.app.O o0 = this.requireActivity();
                A.checkNotNullExpressionValue(o0, "requireActivity(...)");
                U8.c c2 = U8.c.Companion.getInstance(o0);
                Article article0 = this.o().getArticle();
                c2.download(webView0, (article0 == null ? false : article0.getCopy()));
            }
        }
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        W w0 = W.inflate(layoutInflater0);
        this.v = w0;
        A.checkNotNull(w0);
        View view0 = w0.getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onDestroy() {
        this.r();
        super.onDestroy();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onDestroyView() {
        Bd.c c0 = this.y;
        if(c0 == null) {
            A.throwUninitializedPropertyAccessException("commentWriter");
            c0 = null;
        }
        c0.destroy();
        this.o().unsubscribe();
        this.v = null;
        super.onDestroyView();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onPause() {
        Bd.c c0 = this.y;
        if(c0 == null) {
            A.throwUninitializedPropertyAccessException("commentWriter");
            c0 = null;
        }
        c0.fold();
        super.onPause();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onResume() {
        super.onResume();
        Bd.c c0 = this.y;
        if(c0 == null) {
            A.throwUninitializedPropertyAccessException("commentWriter");
            c0 = null;
        }
        if(c0.isShowing()) {
            this.r();
        }
        else {
            androidx.fragment.app.O o0 = this.getActivity();
            if(o0 != null) {
                o0.setRequestedOrientation(13);
            }
        }
        W w0 = this.v;
        A.checkNotNull(w0);
        boolean z = SettingManager.isSlideArticleSetting();
        w0.viewPager.setEnablePager(z);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        W w0 = W.bind(view0);
        A.checkNotNullExpressionValue(w0, "bind(...)");
        this.registerForContextMenu(view0);
        A.checkNotNullExpressionValue(w0.cafeLayout, "cafeLayout");
        U8.k k0 = new U8.k(w0.cafeLayout);
        this.z = k0;
        k0.setOnClickNavigationBarButtonListener(this.G);
        int v = this.getResources().getDimensionPixelSize(R0.tab_bar_height_default);
        MainTabBarController mainTabBarController0 = this.getMainTabBarController();
        androidx.compose.runtime.internal.a a0 = b.composableLambdaInstance(0x150EAC25, true, new net.daum.android.cafe.activity.articleview.article.common.b(this, w0, v));
        w0.bottomTabBar.setContent(mainTabBarController0, a0);
        Context context0 = this.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        A.checkNotNullExpressionValue(w0.fragmentCafeCommentWriter, "fragmentCafeCommentWriter");
        this.y = new Bd.c(context0, w0.fragmentCafeCommentWriter, this.L);
        Context context1 = this.requireContext();
        A.checkNotNullExpressionValue(context1, "requireContext(...)");
        Kd.c c0 = Kd.c.Companion.getInstance(context1);
        c0.afterSetContentView();
        this.x = c0;
        w0.errorLayout.setOnButtonClickListener(this.C);
        w0.viewPager.addOnPageChangeListener(this.D);
        this.p().getArticleBottomSheetMenuClickEvent().observe(this.getViewLifecycleOwner(), new m(new c(this, 2)));
        this.p().setNightMode(h0.INSTANCE.isNightMode());
        this.m().getRequestShowCommentEvent().observe(this.getViewLifecycleOwner(), new m(new c(this, 3)));
        this.m().getReturnCommentPhotoEvent().observe(this.getViewLifecycleOwner(), new m(new c(this, 4)));
        this.m().getArticleEditEvent().observe(this.getViewLifecycleOwner(), new m(new c(this, 5)));
        this.m().getRequestRefreshCommentsEvent().observe(this.getViewLifecycleOwner(), new m(new c(this, 6)));
        U8.k k1 = this.z;
        Bd.c c1 = null;
        if(k1 == null) {
            A.throwUninitializedPropertyAccessException("cafeLayoutController");
            k1 = null;
        }
        String s = this.p().getArticleMeta().getNavigationTitle();
        A.checkNotNullExpressionValue(s, "getNavigationTitle(...)");
        k1.setNavigationBarTitle(s);
        W w1 = this.v;
        A.checkNotNull(w1);
        L1.a a1 = (L1.a)this.w.getValue();
        w1.viewPager.setAdapter(a1);
        Bd.c c2 = this.y;
        if(c2 == null) {
            A.throwUninitializedPropertyAccessException("commentWriter");
            c2 = null;
        }
        c2.setWriteSuccessListener(new m3.k(this, 4));
        Bd.c c3 = this.y;
        if(c3 == null) {
            A.throwUninitializedPropertyAccessException("commentWriter");
        }
        else {
            c1 = c3;
        }
        c1.setStateListener(new j(this));
        this.q(this.getResources().getConfiguration().orientation);
        this.loadArticle();

        @O7.d(c = "net.daum.android.cafe.activity.articleview.article.common.CafeArticleViewFragment$onViewCreated$1$1$1", f = "CafeArticleViewFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.activity.articleview.article.common.CafeArticleViewFragment.onViewCreated.1.1.1 extends SuspendLambda implements U7.p {
            final W $binding;
            final a2 $state$delegate;
            final int $tabBarHeight;
            int label;

            public net.daum.android.cafe.activity.articleview.article.common.CafeArticleViewFragment.onViewCreated.1.1.1(W w0, int v, a2 a20, kotlin.coroutines.d d0) {
                this.$binding = w0;
                this.$tabBarHeight = v;
                this.$state$delegate = a20;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.articleview.article.common.CafeArticleViewFragment.onViewCreated.1.1.1(this.$binding, this.$tabBarHeight, this.$state$delegate, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.articleview.article.common.CafeArticleViewFragment.onViewCreated.1.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                RelativeLayout relativeLayout0 = this.$binding.articleViewLayout;
                A.checkNotNullExpressionValue(relativeLayout0, "articleViewLayout");
                int v = CafeArticleViewFragment.access$onViewCreated$lambda$14$lambda$10(this.$state$delegate).isVisible() ? this.$tabBarHeight : 0;
                relativeLayout0.setPadding(relativeLayout0.getPaddingLeft(), relativeLayout0.getPaddingTop(), relativeLayout0.getPaddingRight(), v);
                return L.INSTANCE;
            }
        }

    }

    @Override  // net.daum.android.cafe.activity.articleview.article.common.a
    public void openCommentWriteForm() {
        if(this.B) {
            x0.showToast(this.getContext(), Z0.ArticleView_toast_message_not_support_landscape);
            return;
        }
        Bd.c c0 = this.y;
        if(c0 == null) {
            A.throwUninitializedPropertyAccessException("commentWriter");
            c0 = null;
        }
        c0.create(new CommentInputData(this.o().getCommentEntity()));
        this.s(true);
    }

    public final CafeArticleViewModel p() {
        return (CafeArticleViewModel)this.s.getValue();
    }

    public final void q(int v) {
        U8.k k0 = null;
        if(z0.isTablet()) {
            return;
        }
        switch(v) {
            case 1: {
                this.B = false;
                U8.k k1 = this.z;
                if(k1 == null) {
                    A.throwUninitializedPropertyAccessException("cafeLayoutController");
                    k1 = null;
                }
                k1.showNavigationBar();
                Bd.c c0 = this.y;
                if(c0 == null) {
                    A.throwUninitializedPropertyAccessException("commentWriter");
                }
                else {
                    k0 = c0;
                }
                if(!((Bd.c)k0).isShowing()) {
                    this.p().setBottomTabBarVisible(true);
                }
                return;
            }
            case 2: {
                this.B = true;
                U8.k k2 = this.z;
                if(k2 == null) {
                    A.throwUninitializedPropertyAccessException("cafeLayoutController");
                }
                else {
                    k0 = k2;
                }
                k0.hideNavigationBar();
                this.p().setBottomTabBarVisible(false);
            }
        }
    }

    public final void r() {
        Integer integer0 = this.o().getPrevOrientation();
        if(integer0 != null) {
            int v = integer0.intValue();
            androidx.fragment.app.O o0 = this.getActivity();
            if(o0 != null) {
                o0.setRequestedOrientation(v);
            }
        }
    }

    @Override  // net.daum.android.cafe.activity.articleview.article.common.a
    public void render(ArticleData articleData0, boolean z, int v) {
        A.checkNotNullParameter(articleData0, "articleData");
        CafeBaseFragment.runSafely$default(this, 0L, new U7.l(this, z, v, null) {
            final ArticleData $articleData;
            final int $highlightCommentSeq;
            final boolean $isNightMode;
            Object L$0;
            int label;

            {
                this.$articleData = articleData0;
                CafeArticleViewFragment.this = cafeArticleViewFragment0;
                this.$isNightMode = z;
                this.$highlightCommentSeq = v;
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.articleview.article.common.CafeArticleViewFragment.render.1(this.$articleData, CafeArticleViewFragment.this, this.$isNightMode, this.$highlightCommentSeq, d0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((kotlin.coroutines.d)object0));
            }

            public final Object invoke(kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.articleview.article.common.CafeArticleViewFragment.render.1)this.create(d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        Article article0 = this.$articleData.getArticle();
                        A.checkNotNull(article0);
                        CafeArticleViewFragment.this.p().setArticle(article0);
                        CafeArticleViewFragment.access$updateView(CafeArticleViewFragment.this, article0);
                        CafeArticleViewFragment.access$updateArticleMeta(CafeArticleViewFragment.this);
                        Context context0 = CafeArticleViewFragment.this.getContext();
                        fb.b.INSTANCE.addArticle(context0, article0, "");
                        CafeArticleViewFragment.access$getContentViewController(CafeArticleViewFragment.this).setData(this.$articleData);
                        CafeArticleViewFragment.access$getContentViewController(CafeArticleViewFragment.this).render(this.$articleData, this.$isNightMode, this.$highlightCommentSeq);
                        CafeArticleViewFragment.access$getBinding(CafeArticleViewFragment.this).viewPager.setCurrentItem(this.$articleData.getArticlePageInfo().getStartPage(), false);
                        CafeArticleViewModel cafeArticleViewModel0 = CafeArticleViewFragment.this.p();
                        ReadUnreadCheckable readUnreadCheckable0 = article0.getReadUnreadCheckable();
                        Long long0 = article0.getLatestCmtdataid();
                        this.L$0 = null;
                        this.label = 1;
                        return cafeArticleViewModel0.insertReadPostAndComment(readUnreadCheckable0, (long0 == null ? null : long0.toString()), this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        Article article1 = (Article)this.L$0;
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    @Override  // net.daum.android.cafe.activity.articleview.article.common.a
    public void renderComments(ArticleData articleData0, int v) {
        A.checkNotNullParameter(articleData0, "articleData");
        CafeBaseFragment.runSafely$default(this, 0L, new U7.l(articleData0, v, null) {
            final ArticleData $articleData;
            final int $highlightCommentSeq;
            int label;

            {
                CafeArticleViewFragment.this = cafeArticleViewFragment0;
                this.$articleData = articleData0;
                this.$highlightCommentSeq = v;
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.articleview.article.common.CafeArticleViewFragment.renderComments.1(CafeArticleViewFragment.this, this.$articleData, this.$highlightCommentSeq, d0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((kotlin.coroutines.d)object0));
            }

            public final Object invoke(kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.articleview.article.common.CafeArticleViewFragment.renderComments.1)this.create(d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                CafeArticleViewFragment.this.p().setBottomTabBarCommentCount(this.$articleData.getCommentCount());
                CafeArticleViewFragment.access$getContentViewController(CafeArticleViewFragment.this).renderComments(this.$articleData, this.$highlightCommentSeq);
                CafeArticleViewFragment.this.p().onRenderCommentsManually(CafeArticleViewFragment.this.o().getCommentList());
                return L.INSTANCE;
            }
        }, 1, null);
    }

    @Override  // net.daum.android.cafe.activity.articleview.article.common.a
    public void replyCommentWriteForm(Comment comment0) {
        A.checkNotNullParameter(comment0, "comment");
        Bd.c c0 = this.y;
        if(c0 == null) {
            A.throwUninitializedPropertyAccessException("commentWriter");
            c0 = null;
        }
        c0.reply(new CommentInputData(this.o().getCommentEntity().setType(CommentEntityMetaType.REPLY), comment0));
        this.s(true);
        this.highlightComment(comment0.seq);
    }

    @Override  // net.daum.android.cafe.activity.articleview.article.common.a
    public void requestGoCafeHome(boolean z) {
        x0.showToast(this.getContext(), Z0.ArticleView_toast_message_cannot_open_scrap_article);
        this.m().cafeGoAction(m0.INSTANCE);
    }

    @Override  // net.daum.android.cafe.activity.articleview.article.common.a
    public void resetWhenPageChange() {
        U8.k k0 = this.z;
        if(k0 == null) {
            A.throwUninitializedPropertyAccessException("cafeLayoutController");
            k0 = null;
        }
        k0.setBookmarkArticleStatus(false);
    }

    public final void s(boolean z) {
        Bd.c c0 = null;
        Bd.c c1 = this.y;
        if(z) {
            if(c1 == null) {
                A.throwUninitializedPropertyAccessException("commentWriter");
            }
            else {
                c0 = c1;
            }
            c0.show();
        }
        else {
            if(c1 == null) {
                A.throwUninitializedPropertyAccessException("commentWriter");
            }
            else {
                c0 = c1;
            }
            c0.hide();
        }
        this.p().setBottomTabBarVisible(!z);
    }

    @Override  // net.daum.android.cafe.activity.articleview.article.common.a
    public void sendTiaraWhenLoadedArticle(Board board0, Article article0) {
        A.checkNotNullParameter(board0, "board");
        u.pageViewWithQuery(Section.Companion.getSectionByBoard(board0), Page.article_view, article0);
    }

    public final void setBookmarkEventBus(d d0) {
        A.checkNotNullParameter(d0, "<set-?>");
        this.bookmarkEventBus = d0;
    }

    @Override  // net.daum.android.cafe.activity.articleview.article.common.a
    public void setBookmarkState(BookmarkExistResult bookmarkExistResult0) {
        A.checkNotNullParameter(bookmarkExistResult0, "bookmarkExistResult");
        U8.k k0 = this.z;
        if(k0 == null) {
            A.throwUninitializedPropertyAccessException("cafeLayoutController");
            k0 = null;
        }
        k0.setBookmarkArticleStatus(bookmarkExistResult0.isExists());
    }

    public final void setInterestArticleEventBus(net.daum.android.cafe.activity.setting.interest.d d0) {
        A.checkNotNullParameter(d0, "<set-?>");
        this.interestArticleEventBus = d0;
    }

    public final void setMainTabBarController(MainTabBarController mainTabBarController0) {
        A.checkNotNullParameter(mainTabBarController0, "<set-?>");
        this.mainTabBarController = mainTabBarController0;
    }

    @Override  // net.daum.android.cafe.activity.articleview.article.common.a
    public void setResult(HashMap hashMap0) {
        A.checkNotNullParameter(hashMap0, "blockMap");
        if(!this.isAdded()) {
            return;
        }
        Bundle bundle0 = new Bundle();
        bundle0.putSerializable("BLOCK_MAP", hashMap0);
        Y.setFragmentResult(this, "CAFE_ARTICLE_VIEW_REQUEST_KEY", bundle0);
    }

    @Override  // net.daum.android.cafe.activity.articleview.article.common.a
    public void showCommentsView() {
        androidx.fragment.app.O o0 = this.getActivity();
        if(o0 == null) {
            return;
        }
        Article article0 = this.p().getArticle();
        if(article0 == null) {
            return;
        }
        String s = article0.getGrpcode();
        LastReadCommentId lastReadCommentId0 = new LastReadCommentId(this.p().getPreviousLastReadCommentId().getValueAndClear(), false, 2, null);
        o0.startActivityForResult(net.daum.android.cafe.activity.comment.b.newIntent$default(CommentsActivity.Companion, o0, s, article0.getFldid(), article0.getDataidToString(), article0.getBoard().getBoardType(), lastReadCommentId0, 0, 0x40, null), RequestCode.COMMENT_ACTIVITY.getCode());
        o0.overridePendingTransition(N0.in_from_right, N0.out_to_left);
    }

    @Override  // net.daum.android.cafe.activity.articleview.article.common.a
    public void showDialog() {
        Kd.c c0 = this.x;
        if(c0 == null) {
            A.throwUninitializedPropertyAccessException("progressDialog");
            c0 = null;
        }
        c0.show();
    }

    @Override  // net.daum.android.cafe.activity.articleview.article.common.a
    public void showErrorDialog(int v) {
        if(this.getContext() == null) {
            return;
        }
        Context context0 = this.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        new xd.m(context0, 0, 2, null).setMessage(v).setPositiveButton(Z0.ok, new Ab.b(this, 9)).setOnCancelListener(new Ab.c(this, 2)).setCancelable(true).show();
    }

    @Override  // net.daum.android.cafe.activity.articleview.article.common.a
    public void showErrorLayout(ErrorLayoutType errorLayoutType0, Board board0) {
        A.checkNotNullParameter(errorLayoutType0, "errorLayoutType");
        W w0 = this.v;
        A.checkNotNull(w0);
        w0.errorLayout.show(errorLayoutType0);
        W w1 = this.v;
        A.checkNotNull(w1);
        A.checkNotNullExpressionValue(w1.viewPager, "viewPager");
        w1.viewPager.setVisibility(8);
        if(board0 != null) {
            U8.k k0 = this.z;
            if(k0 == null) {
                A.throwUninitializedPropertyAccessException("cafeLayoutController");
                k0 = null;
            }
            String s = board0.getName();
            A.checkNotNullExpressionValue(s, "getName(...)");
            k0.setNavigationBarTitle(s);
        }
    }

    @Override  // net.daum.android.cafe.activity.articleview.article.common.a
    public void showErrorToast(Exception exception0) {
        A.checkNotNullParameter(exception0, "exception");
        ExceptionCode exceptionCode0 = ExceptionCode.getExceptionCode(exception0);
        if(ExceptionCode.MSLEEP_CAFE_WRITE_RESTRICTION == exceptionCode0) {
            x0.showToast(this.getContext(), Z0.MSLEEP_CAFE_WRITE_RESTRICTION);
            return;
        }
        if(exception0 instanceof NestedCafeException) {
            x0.showToast(this.getContext(), ((NestedCafeException)exception0).getInternalResultMessage());
            return;
        }
        x0.showToast(this.getContext(), Z0.MCAFE_INTERNAL_ERROR_TMP);
    }

    @Override  // net.daum.android.cafe.activity.articleview.article.common.a
    public void showTabBar() {
        this.p().setBottomTabBarVisible(true);
    }

    @Override  // net.daum.android.cafe.activity.articleview.article.common.a
    public void showToast(int v) {
        x0.showToast(this.getContext(), v);
    }

    @Override  // net.daum.android.cafe.activity.articleview.article.common.a
    public void switchInterestArticle(InterestArticleResult interestArticleResult0) {
        A.checkNotNullParameter(interestArticleResult0, "interestArticleResult");
        this.getInterestArticleEventBus().produceEvent(new net.daum.android.cafe.activity.setting.interest.b(interestArticleResult0));
        if(this.getContext() == null) {
            return;
        }
        x0.showToast(this.getContext(), interestArticleResult0.getDisplayToastMessage(this.getContext()));
        this.updateInterestArticleIcon(interestArticleResult0);
    }

    @Override  // net.daum.android.cafe.activity.articleview.article.common.a
    public void switchInterestArticleFail(Exception exception0) {
        A.checkNotNullParameter(exception0, "exception");
        if(exception0 instanceof NestedCafeException) {
            x0.showToast(this.getContext(), ((NestedCafeException)exception0).getNestException().getResultMessage());
            return;
        }
        x0.showToast(this.getContext(), Z0.InterestArticleSettingFragment_failed_to_set_interest_article);
    }

    @Override  // net.daum.android.cafe.activity.articleview.article.common.a
    public void updateInterestArticleIcon(InterestArticleResult interestArticleResult0) {
        A.checkNotNullParameter(interestArticleResult0, "interestArticleResult");
        L1.a a0 = (L1.a)this.w.getValue();
        A.checkNotNull(a0, "null cannot be cast to non-null type net.daum.android.cafe.activity.articleview.article.common.view.ContentViewController");
        String s = interestArticleResult0.getTurn();
        A.checkNotNullExpressionValue(s, "getTurn(...)");
        ((U8.n)a0).updateInterestArticleState(s);
    }

    @Override  // net.daum.android.cafe.activity.articleview.article.common.a
    public void updatePageInfoWhenLoadedArticle(Article article0) {
        A.checkNotNullParameter(article0, "article");
        net.daum.android.cafe.util.W.updateCafePageInfo(article0.getGrpcode(), article0.getFldid(), article0.getDataidToString());
    }
}

