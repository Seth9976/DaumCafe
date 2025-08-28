package net.daum.android.cafe.activity.cafe;

import Ib.a;
import K8.c;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import androidx.activity.result.f;
import androidx.fragment.app.J;
import androidx.fragment.app.Q0;
import androidx.navigation.NavController;
import androidx.navigation.NavDestination;
import androidx.navigation.NavGraph;
import androidx.navigation.fragment.NavHostFragment;
import j.p;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.reflect.z;
import kotlin.t;
import net.daum.android.cafe.N0;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.X0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.cafe.apply.ApplyWriteActivity;
import net.daum.android.cafe.activity.cafe.home.CafeProfileActivity;
import net.daum.android.cafe.activity.cafe.home.edit.EditCafeHomeFragment;
import net.daum.android.cafe.activity.cafe.openchat.OpenChatActivity;
import net.daum.android.cafe.activity.cafe.view.CafeViewController;
import net.daum.android.cafe.activity.comment.CommentsActivity;
import net.daum.android.cafe.activity.comment.b;
import net.daum.android.cafe.activity.image.ImageViewerActivity;
import net.daum.android.cafe.activity.image.g;
import net.daum.android.cafe.activity.lock.LockScreenActivity;
import net.daum.android.cafe.activity.profile.ProfileActivity;
import net.daum.android.cafe.activity.profile.ProfileSettingActivity;
import net.daum.android.cafe.activity.select.SelectHotplaceActivity;
import net.daum.android.cafe.activity.setting.SettingActivity;
import net.daum.android.cafe.activity.webbrowser.WebBrowserActivity;
import net.daum.android.cafe.activity.webbrowser.WebBrowserType;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.retrofit.v;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.favorite.FavoriteActionInfo.Cafe;
import net.daum.android.cafe.favorite.n;
import net.daum.android.cafe.login.LoginFacade;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.ArticleInfo;
import net.daum.android.cafe.model.ArticleType;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.CafeDataModel;
import net.daum.android.cafe.model.Comment;
import net.daum.android.cafe.model.FolderType;
import net.daum.android.cafe.model.article.ArticleMeta;
import net.daum.android.cafe.schedule.list.ScheduleListActivity;
import net.daum.android.cafe.util.W;
import net.daum.android.cafe.util.z0;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState;
import s0.r;
import xd.m;
import y9.e;
import yc.i;

@Metadata(d1 = {"\u0000\u00EE\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u001F\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00C7\u00012\u00020\u00012\u00020\u0002:\u0004\u00C6\u0001\u00C7\u0001B\u0007\u00A2\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010@\u001A\u00020A2\b\u0010B\u001A\u0004\u0018\u00010CH\u0014J\b\u0010D\u001A\u00020AH\u0002J\b\u0010E\u001A\u00020FH\u0002J\b\u0010G\u001A\u00020AH\u0002J\b\u0010H\u001A\u00020AH\u0002J\u001C\u0010I\u001A\u00020A2\u0006\u0010J\u001A\u00020K2\n\b\u0002\u0010L\u001A\u0004\u0018\u00010CH\u0002J\u001C\u0010M\u001A\u00020A2\u0006\u0010N\u001A\u00020K2\n\b\u0002\u0010O\u001A\u0004\u0018\u00010CH\u0002J\u0010\u0010P\u001A\u00020A2\u0006\u0010Q\u001A\u00020RH\u0002J\b\u0010S\u001A\u00020FH\u0002J\u0006\u0010T\u001A\u00020AJ\b\u0010U\u001A\u00020AH\u0002J\u0012\u0010V\u001A\u00020A2\b\u0010W\u001A\u0004\u0018\u00010XH\u0002J\b\u0010Y\u001A\u00020AH\u0002J\b\u0010Z\u001A\u00020AH\u0002J\b\u0010[\u001A\u00020AH\u0002J\u0012\u0010\\\u001A\u00020A2\b\u0010]\u001A\u0004\u0018\u00010^H\u0002J\u0010\u0010_\u001A\u00020C2\u0006\u0010`\u001A\u00020aH\u0002J\u0010\u0010_\u001A\u00020C2\u0006\u00103\u001A\u000204H\u0002J\"\u0010b\u001A\u00020A2\u0006\u0010c\u001A\u00020K2\u0006\u0010d\u001A\u00020K2\b\u0010e\u001A\u0004\u0018\u00010;H\u0014J\b\u0010f\u001A\u00020AH\u0002J\b\u0010g\u001A\u00020AH\u0002J\u0012\u0010h\u001A\u00020A2\b\u0010e\u001A\u0004\u0018\u00010;H\u0002J\u0012\u0010i\u001A\u00020A2\b\u0010e\u001A\u0004\u0018\u00010;H\u0002J\u0014\u0010j\u001A\u0004\u0018\u0001042\b\u0010e\u001A\u0004\u0018\u00010;H\u0002J\u0012\u0010k\u001A\u00020A2\b\u0010e\u001A\u0004\u0018\u00010;H\u0002J\u0012\u0010n\u001A\u00020A2\b\u0010e\u001A\u0004\u0018\u00010;H\u0002J\b\u0010o\u001A\u00020AH\u0002J\u0012\u0010p\u001A\u00020A2\b\u00103\u001A\u0004\u0018\u000104H\u0002J\u001A\u0010q\u001A\u00020A2\b\u00103\u001A\u0004\u0018\u0001042\b\u0010r\u001A\u0004\u0018\u00010,J+\u0010s\u001A\u00020A2\u0006\u0010c\u001A\u00020K2\f\u0010t\u001A\b\u0012\u0004\u0012\u00020,0u2\u0006\u0010v\u001A\u00020wH\u0016\u00A2\u0006\u0002\u0010xJ\u000E\u0010y\u001A\u00020A2\u0006\u0010/\u001A\u00020,J\u000E\u0010z\u001A\u00020A2\u0006\u0010/\u001A\u00020,J\u0010\u0010{\u001A\u00020A2\u0006\u0010/\u001A\u00020,H\u0002J\u0010\u0010|\u001A\u00020A2\u0006\u00103\u001A\u000204H\u0002J\u0012\u0010}\u001A\u00020a2\b\u00103\u001A\u0004\u0018\u000104H\u0002J\u0012\u0010~\u001A\u00020,2\b\u00103\u001A\u0004\u0018\u000104H\u0002J\u001F\u0010\u007F\u001A\u00020A2\u0007\u0010\u0080\u0001\u001A\u00020,2\u0006\u0010/\u001A\u00020,2\u0006\u00101\u001A\u00020,J-\u0010\u0081\u0001\u001A\u00020A2\u0007\u0010\u0082\u0001\u001A\u00020,2\u0007\u0010\u0083\u0001\u001A\u00020,2\u0007\u0010\u0084\u0001\u001A\u00020,2\u0007\u0010\u0085\u0001\u001A\u00020FH\u0002J6\u0010\u0086\u0001\u001A\u00020A2\u0007\u0010\u0082\u0001\u001A\u00020,2\u0007\u0010\u0083\u0001\u001A\u00020,2\u0007\u0010\u0084\u0001\u001A\u00020,2\u0007\u0010\u0087\u0001\u001A\u00020K2\u0007\u0010\u0085\u0001\u001A\u00020FH\u0002J$\u0010\u0088\u0001\u001A\u00020A2\u0007\u0010\u0082\u0001\u001A\u00020,2\u0007\u0010\u0087\u0001\u001A\u00020K2\u0007\u0010\u0083\u0001\u001A\u00020,H\u0002J/\u0010\u0089\u0001\u001A\u00020A2\u001B\u0010\u008A\u0001\u001A\u0016\u0012\u0005\u0012\u00030\u008C\u00010\u008B\u0001j\n\u0012\u0005\u0012\u00030\u008C\u0001`\u008D\u00012\u0007\u0010\u008E\u0001\u001A\u00020KH\u0002J\u0013\u0010\u008F\u0001\u001A\u00020A2\b\u0010\u0090\u0001\u001A\u00030\u0091\u0001H\u0016J\t\u0010\u0092\u0001\u001A\u00020AH\u0016J$\u0010\u0093\u0001\u001A\u00020A2\u0007\u0010\u0094\u0001\u001A\u00020,2\n\u0010\u0095\u0001\u001A\u0005\u0018\u00010\u0096\u0001H\u0002\u00A2\u0006\u0003\u0010\u0097\u0001J\u001C\u0010\u0098\u0001\u001A\u00020A2\u0007\u0010\u0094\u0001\u001A\u00020,2\b\u0010\u0095\u0001\u001A\u00030\u0096\u0001H\u0002J\u0012\u0010\u0099\u0001\u001A\u00020A2\u0007\u0010\u0094\u0001\u001A\u00020,H\u0002J\u0012\u0010\u009A\u0001\u001A\u00020A2\u0007\u0010\u0082\u0001\u001A\u00020,H\u0002J\u0018\u0010|\u001A\u00020A2\u0006\u00103\u001A\u0002042\u0006\u0010Q\u001A\u00020RH\u0002J\u0011\u0010\u009A\u0001\u001A\u00020A2\u0006\u0010]\u001A\u00020^H\u0002J\u0012\u0010\u009B\u0001\u001A\u00020A2\u0007\u0010\u009C\u0001\u001A\u000204H\u0002J\u0011\u0010\u009D\u0001\u001A\u00020A2\u0006\u0010Q\u001A\u00020RH\u0002J\t\u0010\u009E\u0001\u001A\u00020AH\u0002J\u0011\u0010\u009F\u0001\u001A\u00020A2\u0006\u0010Q\u001A\u00020RH\u0002J\t\u0010\u00A0\u0001\u001A\u00020AH\u0002J\t\u0010\u00A1\u0001\u001A\u00020AH\u0002J\u0011\u0010\u00A2\u0001\u001A\u00020A2\u0006\u0010Q\u001A\u00020RH\u0002J\u0011\u0010\u00A3\u0001\u001A\u00020A2\u0006\u0010Q\u001A\u00020RH\u0002J\u0016\u0010\u00A4\u0001\u001A\u00020A2\u000B\b\u0002\u0010\u0082\u0001\u001A\u0004\u0018\u00010,H\u0002J\u001B\u0010\u00A5\u0001\u001A\u00020A2\b\u0010]\u001A\u0004\u0018\u00010^2\u0006\u0010Q\u001A\u00020RH\u0002J\t\u0010\u00A6\u0001\u001A\u00020AH\u0002J)\u0010\u00A7\u0001\u001A\u00020A2\b\u0010]\u001A\u0004\u0018\u00010^2\t\u0010\u00A8\u0001\u001A\u0004\u0018\u00010,2\t\u0010\u00A9\u0001\u001A\u0004\u0018\u00010,H\u0002J\u0011\u0010\u00AA\u0001\u001A\u00020A2\u0006\u0010Q\u001A\u00020RH\u0002J\u001C\u0010\u00AB\u0001\u001A\u00020A2\u0006\u0010Q\u001A\u00020R2\t\u0010\u00AC\u0001\u001A\u0004\u0018\u00010,H\u0002J\t\u0010\u00AD\u0001\u001A\u00020AH\u0002J\u0016\u0010\u00AE\u0001\u001A\u00020A2\u000B\b\u0002\u0010\u0082\u0001\u001A\u0004\u0018\u00010,H\u0002J\u0012\u0010\u00AF\u0001\u001A\u00020A2\u0007\u0010\u0082\u0001\u001A\u00020,H\u0002J&\u0010\u00B0\u0001\u001A\u00020A2\t\u0010\u00B1\u0001\u001A\u0004\u0018\u00010,2\u0007\u0010\u0082\u0001\u001A\u00020,2\u0007\u0010\u00B2\u0001\u001A\u00020,H\u0002J\t\u0010\u00B3\u0001\u001A\u00020AH\u0002J.\u0010\u00B4\u0001\u001A\u00020A2\b\u0010\u00B5\u0001\u001A\u00030\u00B6\u00012\u0007\u0010\u00B7\u0001\u001A\u00020,2\u0007\u0010\u00B8\u0001\u001A\u00020K2\u0007\u0010\u00B9\u0001\u001A\u00020KH\u0002J\u0011\u0010\u00BA\u0001\u001A\u00020F2\u0006\u0010Q\u001A\u00020RH\u0002J\t\u0010\u00BF\u0001\u001A\u00020AH\u0014J\t\u0010\u00C0\u0001\u001A\u00020AH\u0014J\t\u0010\u00C1\u0001\u001A\u00020AH\u0016J\t\u0010\u00C2\u0001\u001A\u00020AH\u0016J\u0013\u0010\u00C3\u0001\u001A\u00020A2\b\u0010\u00C4\u0001\u001A\u00030\u00C5\u0001H\u0016R\u001B\u0010\u0005\u001A\u00020\u00068BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\t\u0010\n\u001A\u0004\b\u0007\u0010\bR\u001E\u0010\u000B\u001A\u00020\f8\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\r\u0010\u000E\"\u0004\b\u000F\u0010\u0010R\u001E\u0010\u0011\u001A\u00020\u00128\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001E\u0010\u0017\u001A\u00020\u00188\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0019\u0010\u001A\"\u0004\b\u001B\u0010\u001CR\u001E\u0010\u001D\u001A\u00020\u001E8\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u001F\u0010 \"\u0004\b!\u0010\"R\u0016\u0010#\u001A\u0004\u0018\u00010$8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b%\u0010&R\u0014\u0010\'\u001A\u00020(8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b)\u0010*R\u0016\u0010+\u001A\u0004\u0018\u00010,8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b-\u0010.R\u0016\u0010/\u001A\u0004\u0018\u00010,8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b0\u0010.R\u0016\u00101\u001A\u0004\u0018\u00010,8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b2\u0010.R\u0016\u00103\u001A\u0004\u0018\u0001048BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b5\u00106R\u0014\u00107\u001A\u00020,8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b8\u0010.R\u0014\u00109\u001A\b\u0012\u0004\u0012\u00020;0:X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0014\u0010<\u001A\u00020=X\u0094\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b>\u0010?R\u0014\u0010l\u001A\u00020F8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\bl\u0010mR\u0018\u0010\u00BB\u0001\u001A\u00030\u00BC\u00018BX\u0082\u0004\u00A2\u0006\b\u001A\u0006\b\u00BD\u0001\u0010\u00BE\u0001\u00A8\u0006\u00C8\u0001"}, d2 = {"Lnet/daum/android/cafe/activity/cafe/CafeActivity;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseAppCompatActivity;", "Lnet/daum/android/cafe/activity/cafe/listener/OnRequestUpdateDrawerListener;", "<init>", "()V", "viewModel", "Lnet/daum/android/cafe/activity/cafe/CafeActivityViewModel;", "getViewModel", "()Lnet/daum/android/cafe/activity/cafe/CafeActivityViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "binding", "Lnet/daum/android/cafe/databinding/ActivityCafeBinding;", "getBinding", "()Lnet/daum/android/cafe/databinding/ActivityCafeBinding;", "setBinding", "(Lnet/daum/android/cafe/databinding/ActivityCafeBinding;)V", "progressDialog", "Lnet/daum/android/cafe/widget/progressdialog/CafeProgressDialog;", "getProgressDialog", "()Lnet/daum/android/cafe/widget/progressdialog/CafeProgressDialog;", "setProgressDialog", "(Lnet/daum/android/cafe/widget/progressdialog/CafeProgressDialog;)V", "viewController", "Lnet/daum/android/cafe/activity/cafe/view/CafeViewController;", "getViewController", "()Lnet/daum/android/cafe/activity/cafe/view/CafeViewController;", "setViewController", "(Lnet/daum/android/cafe/activity/cafe/view/CafeViewController;)V", "addfileDownloadHelper", "Lnet/daum/android/cafe/activity/addfile/AddfileDownloadHelper;", "getAddfileDownloadHelper", "()Lnet/daum/android/cafe/activity/addfile/AddfileDownloadHelper;", "setAddfileDownloadHelper", "(Lnet/daum/android/cafe/activity/addfile/AddfileDownloadHelper;)V", "navController", "Landroidx/navigation/NavController;", "getNavController", "()Landroidx/navigation/NavController;", "startFragment", "Lnet/daum/android/cafe/activity/cafe/CafeFragmentType;", "getStartFragment", "()Lnet/daum/android/cafe/activity/cafe/CafeFragmentType;", "grpCode", "", "getGrpCode", "()Ljava/lang/String;", "fldId", "getFldId", "dataId", "getDataId", "article", "Lnet/daum/android/cafe/model/Article;", "getArticle", "()Lnet/daum/android/cafe/model/Article;", "defaultTitle", "getDefaultTitle", "cafeProfileResultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "onBackPressedCallback", "Landroidx/activity/OnBackPressedCallback;", "getOnBackPressedCallback", "()Landroidx/activity/OnBackPressedCallback;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initData", "isNeedCafeInfoModel", "", "initView", "initViewModelObserve", "setNavGraph", "startDestination", "", "defaultArguments", "navigate", "navId", "bundle", "onClickFavorite", "cafeData", "Lnet/daum/android/cafe/model/CafeDataModel;", "hasFragmentListOnCurrentCafeActivity", "loadCafeInfoAndBoardList", "loadBoardList", "navigateToInaccessibleCafeFragment", "exception", "", "onLongTimeNoVisit", "initNavigation", "loadBoardType", "triageMovementMethod", "board", "Lnet/daum/android/cafe/model/Board;", "getArticleViewArgs", "articleMeta", "Lnet/daum/android/cafe/model/article/ArticleMeta;", "onActivityResult", "requestCode", "resultCode", "data", "updateDataWhenArticleEditSpam", "finishWhenArticleSpamSuccess", "doResultWrite", "doResultEdit", "getArticleFrom", "doResultComment", "isDisplayingCafeArticleViewFragment", "()Z", "doResultProfile", "doResultJoin", "goArticleAfterWrite", "downloadAddfile", "addfileDownUrl", "onRequestPermissionsResult", "permissions", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "onArticleAdded", "refreshWhenArticleRemove", "onBoardChanged", "onRequestGoArticle", "convertArticleToArticleMeta", "getNavigationTitleFrom", "onRequestGoArticleFromAlbumBoard", "boardType", "onRequestGoApplyWrite", "fldid", "title", "period", "isLevelUp", "onRequestGoApplyModify", "articleId", "onRequestGoApplyDetail", "onRequestOpenImageViewer", "list", "Ljava/util/ArrayList;", "Lnet/daum/android/cafe/model/image/ImageItem;", "Lkotlin/collections/ArrayList;", "position", "onRequestUpdateDrawer", "type", "Lnet/daum/android/cafe/model/FolderType;", "openDrawer", "onRequestGoUserProfile", "userId", "regDateTime", "", "(Ljava/lang/String;Ljava/lang/Long;)V", "startProfileActivity", "onRequestGoUserProfileSetting", "onRequestGoBoard", "onRequestGoComment", "item", "onRequestGoChat", "showAlertCanNotUseCafeChat", "openKakaoOpenChat", "onRequestGoJoin", "onRequestGoManagement", "onRequestGoManageArticle", "onRequestNotiAndSubscriptionSetting", "onRequestGoKeywordNotiSetting", "onRequestGoHotplaceNotiSetting", "onRequestGoSearch", "onRequestGoBoardSearch", "selectedHeadCont", "sortOption", "onRequestGoCafeProfile", "onRequestGoEditCafeHome", "currentBannerSrc", "onRequestGoCafeHome", "onRequestWriteActivity", "onRequestWriteMemoActivity", "requestScheduleListActivity", "grpcode", "name", "popCafeHome", "addFragment", "fragment", "Landroidx/fragment/app/Fragment;", "tag", "inAnim", "outAnim", "useFanCafeWidget", "fragmentTransaction", "Landroidx/fragment/app/FragmentTransaction;", "getFragmentTransaction", "()Landroidx/fragment/app/FragmentTransaction;", "onResume", "onDestroy", "setStatusBarFullScreen", "clearStatusBarFullScreen", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "IntentBuilder", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CafeActivity extends d0 implements e {
    public static final int $stable = 0;
    public static final z[] A = null;
    public static final B Companion = null;
    public static final String FRAGMENT_TYPE = "FRAGMENT_TYPE";
    public static final String NAVIGATION_TITLE = "NAVIGATION_TITLE";
    public c addfileDownloadHelper;
    public a binding;
    public Kd.c progressDialog;
    public CafeViewController viewController;
    public final CafeActivity.special..inlined.cafeViewModels.default.1 x;
    public final f y;
    public final G z;

    static {
        CafeActivity.A = new z[]{com.google.common.base.z.t(CafeActivity.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/activity/cafe/CafeActivityViewModel;", 0)};
        CafeActivity.Companion = new B(null);
        CafeActivity.$stable = 8;
    }

    public CafeActivity() {
        super();
        this.x = new CafeActivity.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), null, null, this, null);
        this.y = this.registerForActivityResult(new p(), new net.daum.android.cafe.activity.cafe.z(this));
        this.z = new G(this);
    }

    public static final void access$initNavigation(CafeActivity cafeActivity0) {
        cafeActivity0.o();
    }

    public static final void access$navigateToInaccessibleCafeFragment(CafeActivity cafeActivity0, Throwable throwable0) {
        cafeActivity0.getClass();
        cafeActivity0.u(T0.inaccessibleCafeFragment, androidx.core.os.f.bundleOf(new Pair[]{t.to("TYPE", throwable0), t.to("NAVIGATION_TITLE", cafeActivity0.n().getNavigationBarTitle())}));
    }

    public static final void access$onClickFavorite(CafeActivity cafeActivity0, CafeDataModel cafeDataModel0) {
        cafeActivity0.getClass();
        Layer layer0 = cafeDataModel0.getCafeInfo().useCheerWidget() ? Layer.fan_cafe_favorite_btn : Layer.cafe_favorite_btn_2;
        net.daum.android.cafe.external.tiara.t.click$default(Section.cafe, Page.cafe_home, layer0, null, null, null, 56, null);
        new n(cafeActivity0, FavoriteActionInfo.Cafe.Companion.create(cafeDataModel0), new H(cafeActivity0, !cafeDataModel0.isFavorite())).execute();
    }

    public static final void access$onLongTimeNoVisit(CafeActivity cafeActivity0) {
        cafeActivity0.getClass();
        String s = cafeActivity0.l();
        cafeActivity0.startActivity(LockScreenActivity.Companion.getRestMemberUnlockAndMoveCafeIntent(cafeActivity0, s, 0x64000000));
        cafeActivity0.finish();
    }

    public static final void access$onRequestGoApplyDetail(CafeActivity cafeActivity0, String s, int v, String s1) {
        cafeActivity0.r(v, s, s1);
    }

    public static final void access$onRequestGoApplyModify(CafeActivity cafeActivity0, String s, String s1, String s2, int v, boolean z) {
        Intent intent0 = ApplyWriteActivity.newIntent(cafeActivity0, cafeActivity0.l(), s, s1, s2, v, z);
        A.checkNotNullExpressionValue(intent0, "newIntent(...)");
        cafeActivity0.startActivityForResult(intent0, RequestCode.APPLY_WRITE_ACTIVITY.getCode());
        cafeActivity0.overridePendingTransition(N0.slide_up, N0.hold);
    }

    public static final void access$onRequestGoApplyWrite(CafeActivity cafeActivity0, String s, String s1, String s2, boolean z) {
        Intent intent0 = ApplyWriteActivity.newIntent(cafeActivity0, cafeActivity0.l(), s, s1, s2, -1, z);
        A.checkNotNullExpressionValue(intent0, "newIntent(...)");
        cafeActivity0.startActivityForResult(intent0, RequestCode.APPLY_WRITE_ACTIVITY.getCode());
        cafeActivity0.overridePendingTransition(N0.slide_up, N0.hold);
    }

    public static final void access$onRequestGoArticle(CafeActivity cafeActivity0, Article article0) {
        cafeActivity0.q(T0.action_to_cafeArticleFragment, cafeActivity0.j(cafeActivity0.h(article0)));
    }

    public static final void access$onRequestGoArticle(CafeActivity cafeActivity0, Article article0, CafeDataModel cafeDataModel0) {
        cafeActivity0.getClass();
        article0.setCafeInfo(cafeDataModel0.getCafeInfo());
        cafeActivity0.q(T0.action_to_cafeArticleFragment, cafeActivity0.j(cafeActivity0.h(article0)));
    }

    public static final void access$onRequestGoBoard(CafeActivity cafeActivity0, String s) {
        cafeActivity0.getViewController().closeDrawer();
        cafeActivity0.q(T0.articleListFragment, androidx.core.os.f.bundleOf(new Pair[]{t.to("GRPCODE", cafeActivity0.l()), t.to("FLDID", s)}));
    }

    public static final void access$onRequestGoBoard(CafeActivity cafeActivity0, Board board0) {
        cafeActivity0.getViewController().closeDrawer();
        if(board0.isLinkBoard()) {
            if(board0.getFldDesc() != null && yc.f.isHttpScheme(Uri.parse(board0.getFldDesc()))) {
                i.getUrlPattern(Uri.parse(board0.getFldDesc())).startScheme(cafeActivity0);
                return;
            }
            WebBrowserActivity.Companion.intent(cafeActivity0).url(board0.getFldDesc()).type(WebBrowserType.Default).start();
            return;
        }
        if(board0.isApplyBoard()) {
            cafeActivity0.q(T0.applyListFragment, androidx.core.os.f.bundleOf(new Pair[]{t.to("FLDID", board0.getFldid()), t.to("TITLE", board0.getName())}));
            return;
        }
        if(board0.isSchedule()) {
            String s = cafeActivity0.l();
            String s1 = board0.getFldid();
            A.checkNotNullExpressionValue(s1, "getFldid(...)");
            String s2 = board0.getName();
            A.checkNotNullExpressionValue(s2, "getName(...)");
            cafeActivity0.t(s, s1, s2);
            return;
        }
        cafeActivity0.q(T0.articleListFragment, androidx.core.os.f.bundleOf(new Pair[]{t.to("GRPCODE", cafeActivity0.l()), t.to("FLDID", board0.getFldid()), t.to("BOARD", board0)}));
    }

    public static final void access$onRequestGoBoardSearch(CafeActivity cafeActivity0, Board board0, String s, String s1) {
        cafeActivity0.s(board0, s, s1);
    }

    public static final void access$onRequestGoCafeHome(CafeActivity cafeActivity0) {
        if(cafeActivity0.n().getStartFragment().isFeedArticle()) {
            CafeActivity.Companion.intent(cafeActivity0).grpCode(cafeActivity0.l()).start();
            return;
        }
        NavController navController0 = cafeActivity0.m();
        if(navController0 != null) {
            NavDestination navDestination0 = navController0.getCurrentDestination();
            if((navDestination0 == null || navDestination0.getId() != T0.cafeHomeFragment) && !navController0.popBackStack(T0.cafeHomeFragment, false)) {
                navController0.popBackStack(navController0.getGraph().getStartDestinationId(), true);
                cafeActivity0.q(T0.cafeHomeFragment, null);
            }
        }
        cafeActivity0.getViewController().closeDrawer();
    }

    public static final void access$onRequestGoCafeProfile(CafeActivity cafeActivity0, CafeDataModel cafeDataModel0) {
        NavController navController0 = cafeActivity0.m();
        if(navController0 != null) {
            NavDestination navDestination0 = navController0.getCurrentDestination();
            if(navDestination0 != null && navDestination0.getId() == T0.cafeHomeFragment) {
                if(cafeDataModel0.getCafeInfo().useCheerWidget()) {
                    net.daum.android.cafe.external.tiara.t.click$default(Section.cafe, Page.cafe_home, Layer.fan_cafe_profile, null, null, null, 56, null);
                }
                else {
                    net.daum.android.cafe.external.tiara.t.click$default(Section.cafe, Page.cafe_home, Layer.cafe_profile_2, null, null, null, 56, null);
                }
                Intent intent0 = new Intent(cafeActivity0, CafeProfileActivity.class);
                intent0.putExtra("CAFEINFOMODEL", cafeDataModel0);
                r r0 = r.makeCustomAnimation(cafeActivity0, N0.slide_in_from_right, N0.hold);
                cafeActivity0.y.launch(intent0, r0);
            }
        }
    }

    public static final void access$onRequestGoChat(CafeActivity cafeActivity0, CafeDataModel cafeDataModel0) {
        if(!cafeActivity0.getViewController().isDrawerClosed()) {
            cafeActivity0.getViewController().closeDrawer();
            if(cafeDataModel0.isUseChat()) {
                net.daum.android.cafe.external.tiara.t.click$default(Section.cafe, Page.slide_menu, Layer.openchat_btn, null, null, null, 56, null);
                Intent intent0 = new Intent(cafeActivity0, OpenChatActivity.class);
                intent0.putExtra("grpid", cafeDataModel0.getGrpid());
                intent0.putExtra("memberInfo", cafeDataModel0.getMember());
                cafeActivity0.startActivity(intent0);
                return;
            }
            new m(cafeActivity0, 0, 2, null).setMessage(Z0.chat_room_make_notice_block_chatting).setPositiveButton(Z0.confirmation, new E(1)).show();
        }
    }

    public static final void access$onRequestGoComment(CafeActivity cafeActivity0, Article article0) {
        String s = cafeActivity0.l();
        if(s != null) {
            cafeActivity0.startActivityForResult(b.newIntent$default(CommentsActivity.Companion, cafeActivity0, s, article0.getFldid(), article0.getDataidToString(), article0.getMode(), null, 0, 0x60, null), RequestCode.COMMENT_ACTIVITY.getCode());
            cafeActivity0.overridePendingTransition(N0.in_from_right, N0.out_to_left);
        }
    }

    public static final void access$onRequestGoEditCafeHome(CafeActivity cafeActivity0, CafeDataModel cafeDataModel0, String s) {
        cafeActivity0.getClass();
        if(!net.daum.android.cafe.util.z.isEmpty(cafeDataModel0.getHomeImage()) && !net.daum.android.cafe.util.z.isEmpty(cafeDataModel0.getParCateId()) && !net.daum.android.cafe.util.z.isEmpty(cafeDataModel0.getCateId()) && !net.daum.android.cafe.util.z.isEmpty(cafeActivity0.l())) {
            net.daum.android.cafe.external.tiara.t.click$default(Section.cafe, Page.cafe_home, Layer.edit_btn, null, null, null, 56, null);
            J j0 = EditCafeHomeFragment.Companion.getNewInstance(s);
            String s1 = EditCafeHomeFragment.Companion.getTAG();
            int v = N0.fadein_from_invisiable;
            int v1 = N0.fadeout_to_invisiable;
            if(!cafeActivity0.isFinishing()) {
                Q0 q00 = cafeActivity0.getSupportFragmentManager().beginTransaction();
                A.checkNotNullExpressionValue(q00, "beginTransaction(...)");
                q00.setCustomAnimations(v, -1, -1, v1);
                q00.add(T0.content_view, j0, s1);
                q00.addToBackStack(null);
                try {
                    q00.commitAllowingStateLoss();
                }
                catch(Exception exception0) {
                    bc.a.e(exception0);
                }
            }
        }
    }

    public static final void access$onRequestGoHotplaceNotiSetting(CafeActivity cafeActivity0, Board board0, CafeDataModel cafeDataModel0) {
        cafeActivity0.getClass();
        Wa.i i0 = SelectHotplaceActivity.Companion.intent(cafeActivity0).flags(0x24000000).setPushOffAlert(true).setCafe(cafeDataModel0.toCafe());
        if(board0 != null) {
            i0.setBoard(board0);
        }
        i0.startForResult(RequestCode.SELECT_HOTPLY.getCode());
    }

    public static final void access$onRequestGoJoin(CafeActivity cafeActivity0) {
        cafeActivity0.getClass();
        w w0 = new w(cafeActivity0, 2);
        LoginFacade.startLoginWithShowDialogWhenError$default(LoginFacade.INSTANCE, cafeActivity0, w0, null, 4, null);
    }

    public static final void access$onRequestGoKeywordNotiSetting(CafeActivity cafeActivity0, String s) {
        cafeActivity0.getClass();
        SettingActivity.Companion.intent(cafeActivity0).fragmentType(CafeFragmentType.KEYWORD_NOTI_SETTING).grpCode(cafeActivity0.l()).fldId(s).start();
    }

    public static final void access$onRequestGoManageArticle(CafeActivity cafeActivity0, CafeDataModel cafeDataModel0) {
        cafeActivity0.q(T0.managementArticleFragment, androidx.core.os.f.bundleOf(new Pair[]{t.to("GRPCODE", cafeActivity0.l()), t.to("GRPID", cafeDataModel0.getGrpid())}));
    }

    public static final void access$onRequestGoManagement(CafeActivity cafeActivity0) {
        cafeActivity0.getViewController().closeDrawer();
        cafeActivity0.q(T0.managementFragment, null);
    }

    public static final void access$onRequestGoSearch(CafeActivity cafeActivity0) {
        cafeActivity0.getViewController().closeDrawer();
        cafeActivity0.s(null, null, null);
    }

    public static final void access$onRequestGoUserProfile(CafeActivity cafeActivity0, String s, Long long0) {
        cafeActivity0.getViewController().closeDrawer();
        long v = long0 == null ? 0L : ((long)long0);
        String s1 = cafeActivity0.l();
        if(s1 != null && s != null && s.length() != 0) {
            ProfileActivity.Companion.intent(cafeActivity0).grpcode(s1).userid(s).datetime(v).startForResult(RequestCode.PROFILE_ACTIVITY.getCode());
        }
    }

    public static final void access$onRequestGoUserProfileSetting(CafeActivity cafeActivity0, String s) {
        cafeActivity0.getViewController().closeDrawer();
        ProfileSettingActivity.intent(cafeActivity0).grpcode(cafeActivity0.l()).userid(s).startForResult(RequestCode.PROFILE_SETTING_ACTIVITY.getCode());
    }

    public static final void access$onRequestNotiAndSubscriptionSetting(CafeActivity cafeActivity0, CafeDataModel cafeDataModel0) {
        cafeActivity0.getClass();
        if(cafeDataModel0.isGuest()) {
            new m(cafeActivity0, 0, 2, null).setTitle(Z0.alert_need_join_for_keyword).setPositiveButton(Z0.SearchContent_alert_allow_join, new F(cafeActivity0, 1)).setNegativeButton(Z0.cancel, new E(2)).setCancelable(true).show();
            return;
        }
        net.daum.android.cafe.external.tiara.t.click$default(Section.cafe, Page.cafe_home, Layer.noti_btn, null, null, null, 56, null);
        String[] arr_s = {cafeActivity0.getString(Z0.keyword_alim_setup), cafeActivity0.getString(Z0.hotply_alim_setup)};
        new m(cafeActivity0, 0, 2, null).setTitle(Z0.NavigationBar_string_title_notification_setting).setItems(arr_s, new F(cafeActivity0, 2)).setCancelable(true).setOnCancelListener(new net.daum.android.cafe.activity.cafe.A()).show();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final void access$onRequestOpenImageViewer(CafeActivity cafeActivity0, ArrayList arrayList0, int v) {
        cafeActivity0.getClass();
        g g0 = ImageViewerActivity.Companion.intent(cafeActivity0).imageItems(arrayList0).currentIndex(v);
        String s = cafeActivity0.l();
        if(s != null) {
            g0.grpCode(s);
        }
        String s1 = cafeActivity0.k();
        if(s1 != null) {
            g0.fldId(s1);
        }
        String s2 = cafeActivity0.n().getDataId();
        if(s2 != null) {
            g0.dataId(s2);
        }
        g0.start();
    }

    public static final void access$onRequestWriteActivity(CafeActivity cafeActivity0, String s) {
        cafeActivity0.getClass();
        y y0 = new y(cafeActivity0, s, 0);
        LoginFacade.startLoginWithShowDialogWhenError$default(LoginFacade.INSTANCE, cafeActivity0, y0, null, 4, null);
    }

    public static final void access$onRequestWriteMemoActivity(CafeActivity cafeActivity0, String s) {
        cafeActivity0.getClass();
        y y0 = new y(cafeActivity0, s, 1);
        LoginFacade.startLoginWithShowDialogWhenError$default(LoginFacade.INSTANCE, cafeActivity0, y0, null, 4, null);
    }

    @Override  // net.daum.android.cafe.activity.a
    public void clearStatusBarFullScreen() {
        super.clearStatusBarFullScreen();
        this.getViewController().setMenuLayoutPaddingTop(0);
    }

    public final void downloadAddfile(Article article0, String s) {
        c c0 = this.getAddfileDownloadHelper();
        A.checkNotNull(article0);
        A.checkNotNull(s);
        c0.download(this, article0, s);
    }

    public final c getAddfileDownloadHelper() {
        c c0 = this.addfileDownloadHelper;
        if(c0 != null) {
            return c0;
        }
        A.throwUninitializedPropertyAccessException("addfileDownloadHelper");
        return null;
    }

    public final a getBinding() {
        a a0 = this.binding;
        if(a0 != null) {
            return a0;
        }
        A.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    @Override  // net.daum.android.cafe.activity.a
    public final androidx.activity.G getOnBackPressedCallback() {
        return this.z;
    }

    public final Kd.c getProgressDialog() {
        Kd.c c0 = this.progressDialog;
        if(c0 != null) {
            return c0;
        }
        A.throwUninitializedPropertyAccessException("progressDialog");
        return null;
    }

    public final CafeViewController getViewController() {
        CafeViewController cafeViewController0 = this.viewController;
        if(cafeViewController0 != null) {
            return cafeViewController0;
        }
        A.throwUninitializedPropertyAccessException("viewController");
        return null;
    }

    public final ArticleMeta h(Article article0) {
        String s1;
        A.checkNotNull(article0);
        ArticleMeta articleMeta0 = new ArticleMeta(article0).setCurrentBoardType(article0.getMode());
        if(net.daum.android.cafe.util.p.isSearch(article0.getMode()) || net.daum.android.cafe.util.p.isProfile(article0.getMode())) {
            articleMeta0.setSearchCtx(article0.getRownum(), article0.getSearchCtx());
        }
        A.checkNotNull(article0);
        String s = article0.getMode();
        if(A.areEqual("M", s)) {
            s1 = this.getResources().getString(Z0.NavigationBar_string_title_recent_article);
            A.checkNotNullExpressionValue(s1, "getString(...)");
        }
        else if(A.areEqual("N", s)) {
            s1 = this.getResources().getString(Z0.popular_posts);
            A.checkNotNullExpressionValue(s1, "getString(...)");
        }
        else if(A.areEqual("Z", s)) {
            s1 = this.getResources().getString(Z0.popular_posts);
            A.checkNotNullExpressionValue(s1, "getString(...)");
        }
        else if(A.areEqual("S", s)) {
            s1 = this.getResources().getString(Z0.gallery);
            A.checkNotNullExpressionValue(s1, "getString(...)");
        }
        else if(net.daum.android.cafe.util.z.isNotEmpty(article0.getFldname())) {
            s1 = article0.getFldname();
        }
        else {
            s1 = net.daum.android.cafe.util.z.isNotEmpty(article0.getBoardName()) ? article0.getBoardName() : "";
        }
        articleMeta0.setNavigationTitle(s1);
        A.checkNotNull(articleMeta0);
        return articleMeta0;
    }

    public final void i(Intent intent0) {
        A.checkNotNull(intent0);
        Article article0 = (Article)net.daum.android.cafe.extension.y.getSerializableExtraCompat(intent0, "WriteArticleInfo", Article.class);
        A.checkNotNull(article0);
        if(Board.isMemoBoard(article0.getBoard().getBoardType())) {
            article0.setMode("C");
        }
        this.q(T0.action_to_cafeArticleFragment, this.j(this.h(article0)));
        A.checkNotNull(article0);
        this.onArticleAdded(article0.getFldid());
    }

    public static final C intent(Context context0) {
        return CafeActivity.Companion.intent(context0);
    }

    public final Bundle j(ArticleMeta articleMeta0) {
        String s = articleMeta0.getNavigationTitle();
        if(s == null || s.length() == 0) {
            articleMeta0.setNavigationTitle(this.n().getNavigationBarTitle());
        }
        return androidx.core.os.f.bundleOf(new Pair[]{t.to("articleMeta", articleMeta0)});
    }

    public final String k() {
        return this.n().getFldId();
    }

    public final String l() {
        return this.n().getGrpCode();
    }

    public final void loadCafeInfoAndBoardList() {
        String s = this.n().getGrpCode();
        if(s == null || s.length() == 0) {
            this.finish();
        }
        this.n().loadCafeInfo();
        String s1 = this.l();
        if(s1 != null && s1.length() > 0) {
            this.getViewController().getBoardList(s1);
        }
    }

    public final NavController m() {
        J j0 = this.getSupportFragmentManager().findFragmentById(T0.content_view);
        NavHostFragment navHostFragment0 = j0 instanceof NavHostFragment ? ((NavHostFragment)j0) : null;
        return navHostFragment0 == null ? null : navHostFragment0.getNavController();
    }

    public final O n() {
        return (O)this.x.getValue(this, CafeActivity.A[0]);
    }

    public final void o() {
        if(this.n().getStartFragment().isBoard()) {
            RetrofitManager retrofitManager0 = new RetrofitManager();
            Hb.c c0 = v.INSTANCE.getArticleListApi();
            String s = this.l();
            A.checkNotNull(s);
            retrofitManager0.subscribe(c0.getBoardsList(s), new K(this, 2), new x());  // 初始化器: Ljava/lang/Object;-><init>()V
            return;
        }
        switch(D.$EnumSwitchMapping$0[this.n().getStartFragment().ordinal()]) {
            case 1: {
                this.u(T0.cafeHomeFragment, androidx.core.os.f.bundleOf(new Pair[]{t.to("WRITEFROMSCHEME", Boolean.TRUE)}));
                return;
            }
            case 2: {
                this.u(T0.cafeHomeFragment, null);
                return;
            }
            case 3: {
                this.u(T0.cafeHomeFragment, androidx.core.os.f.bundleOf(new Pair[]{t.to("JOINFROMSCHEME", Boolean.TRUE)}));
                return;
            }
            case 4: {
                int v = T0.cafeArticleViewFragment;
                ArticleMeta articleMeta0 = new ArticleMeta(this.l(), this.k(), this.n().getDataId()).setArticleType(ArticleType.NORMAL_FROM_SCRAP);
                A.checkNotNullExpressionValue(articleMeta0, "setArticleType(...)");
                this.u(v, this.j(articleMeta0));
                return;
            }
            case 5: 
            case 6: 
            case 7: 
            case 8: {
                this.u(T0.cafeArticleViewFragment, this.j(new ArticleMeta(this.l(), this.k(), this.n().getDataId())));
                return;
            }
            case 9: 
            case 10: {
                int v1 = T0.cafeArticleViewFragment;
                ArticleMeta articleMeta1 = new ArticleMeta(this.l(), this.k(), this.n().getDataId()).setCurrentBoardType("C");
                A.checkNotNullExpressionValue(articleMeta1, "setCurrentBoardType(...)");
                this.u(v1, this.j(articleMeta1));
                return;
            }
            case 11: 
            case 12: {
                this.u(T0.cafeArticleViewFragment, this.j(this.h(this.n().getArticle())));
            }
        }
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onActivityResult(int v, int v1, Intent intent0) {
        String s2;
        String s = "";
        super.onActivityResult(v, v1, intent0);
        switch(v1) {
            case -1: {
                if(v == RequestCode.WRITE_ACTIVITY.getCode()) {
                    this.i(intent0);
                    return;
                }
                if(v == RequestCode.WRITE_ACTIVITY_REPLY.getCode()) {
                    this.i(intent0);
                    return;
                }
                if(v == RequestCode.WRITE_ACTIVITY_EDIT.getCode()) {
                    if(this.p()) {
                        A.checkNotNull(intent0);
                        Article article0 = (Article)net.daum.android.cafe.extension.y.getSerializableExtraCompat(intent0, "WriteArticleInfo", Article.class);
                        this.n().onArticleEdited();
                        A.checkNotNull(article0);
                        this.onArticleAdded(article0.getFldid());
                        return;
                    }
                    this.i(intent0);
                    return;
                }
                if(v == RequestCode.COMMENT_ACTIVITY.getCode()) {
                    A.checkNotNull(intent0);
                    boolean z = intent0.getBooleanExtra("refresh_status", false);
                    String s1 = intent0.getStringExtra("refresh_dataid");
                    if(s1 != null) {
                        s = s1;
                    }
                    ArticleInfo articleInfo0 = (ArticleInfo)net.daum.android.cafe.extension.y.getSerializableExtraCompat(intent0, "return_article_info", ArticleInfo.class);
                    if(z && net.daum.android.cafe.util.z.isNotEmpty(s)) {
                        if(this.p()) {
                            this.n().onReturnArticleFromComments();
                            return;
                        }
                    }
                    else if(articleInfo0 != null && !this.p()) {
                        ArticleMeta articleMeta0 = new ArticleMeta(articleInfo0.getGrpcode(), articleInfo0.getFldid(), articleInfo0.getDataid());
                        if(net.daum.android.cafe.util.p.isMemo(articleInfo0.getMode())) {
                            articleMeta0.setCurrentBoardType(articleInfo0.getMode());
                        }
                        this.q(T0.action_to_cafeArticleFragment, this.j(articleMeta0));
                        return;
                    }
                }
                else {
                    if(v == RequestCode.JOIN_ACTIVITY.getCode()) {
                        this.n().setStartFragment(CafeFragmentType.CAFE_HOME);
                        this.loadCafeInfoAndBoardList();
                        return;
                    }
                    if(v == RequestCode.PROFILE_ACTIVITY.getCode()) {
                        if(intent0 == null) {
                            s2 = "";
                        }
                        else {
                            s2 = intent0.getStringExtra("name");
                            if(s2 == null) {
                                s2 = "";
                            }
                        }
                        if(intent0 != null) {
                            String s3 = intent0.getStringExtra("profileimage");
                            if(s3 != null) {
                                s = s3;
                            }
                        }
                        this.getViewController().updateProfile(s2, s);
                        return;
                    }
                    if(v != RequestCode.IMAGE_VIEWER_COMMENT_LAND.getCode()) {
                        if(v == RequestCode.APPLY_WRITE_ACTIVITY.getCode()) {
                            A.checkNotNull(intent0);
                            int v2 = intent0.getIntExtra("ARTICLEID", -1);
                            String s4 = intent0.getStringExtra("FLDID");
                            String s5 = intent0.getStringExtra("TITLE");
                            A.checkNotNull(s4);
                            A.checkNotNull(s5);
                            this.r(v2, s4, s5);
                            return;
                        }
                        if(v == RequestCode.SCHEDULE_OPEN.getCode()) {
                            A.checkNotNull(intent0);
                            if(intent0.getBooleanExtra("updateBoard", false)) {
                                CafeViewController cafeViewController0 = this.getViewController();
                                String s6 = this.l();
                                A.checkNotNull(s6);
                                cafeViewController0.getBoardList(s6);
                                return;
                            }
                        }
                    }
                    else if(this.p()) {
                        A.checkNotNull(intent0);
                        Comment comment0 = (Comment)net.daum.android.cafe.extension.y.getSerializableExtraCompat(intent0, "COMMENT", Comment.class);
                        if(comment0 != null) {
                            this.n().onRequestShowComment(comment0);
                            return;
                        }
                    }
                }
                break;
            }
            case 0: {
                if(v == RequestCode.WRITE_ACTIVITY_EDIT.getCode() && intent0 != null && intent0.getBooleanExtra("WRITE_ARTICLE_SPAM", false)) {
                    if(this.p()) {
                        if(this.getSupportFragmentManager().getFragments().size() <= 1) {
                            Intent intent1 = new Intent();
                            intent1.putExtra("RELOAD_ARTICLE_LIST", true);
                            this.setResult(0, intent1);
                            this.finish();
                            return;
                        }
                        this.getSupportFragmentManager().popBackStackImmediate();
                    }
                    this.n().onRequestRefreshList();
                    return;
                }
                break;
            }
        }
    }

    public final void onArticleAdded(String s) {
        A.checkNotNullParameter(s, "fldId");
        O o0 = this.n();
        String s1 = this.l();
        A.checkNotNull(s1);
        o0.onBoardChanged(s1, s);
    }

    @Override  // l.w
    public void onConfigurationChanged(Configuration configuration0) {
        A.checkNotNullParameter(configuration0, "newConfig");
        super.onConfigurationChanged(configuration0);
        this.getViewController().closeDrawer();
    }

    @Override  // net.daum.android.cafe.activity.cafe.d0
    public final void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.setContentView(this.getBinding().getRoot());
        this.getProgressDialog().afterSetContentView();
        FlowKt.launchWithLifecycle$default(this.n().getCafeInfoFlow(), this, null, new CafeActivity.initViewModelObserve.1(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.n().getLongTimeNoVisitEvent(), this, null, new CafeActivity.initViewModelObserve.2(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.n().getInaccessibleCafeExceptionEvent(), this, null, new CafeActivity.initViewModelObserve.3(this, null), 2, null);
        this.n().getStartCafeSchemeEvent().observe(this, new I(new w(this, 1)));
        FlowKt.launchWithLifecycle$default(this.n().getArticleListEventWithCafeInfo(), this, null, new CafeActivity.initViewModelObserve.5(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.n().getCafeActionWithCafeInfo(), this, null, new CafeActivity.initViewModelObserve.6(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.n().getCafeGoActionWithCafeInfo(), this, null, new CafeActivity.initViewModelObserve.7(this, null), 2, null);
        if(((CafeAsyncState)((net.daum.android.cafe.v5.presentation.base.i)this.n().getCafeInfoFlow()).getValue()).invoke() == null) {
            this.loadCafeInfoAndBoardList();
        }
        else {
            this.o();
            String s = this.l();
            if(s != null && s.length() > 0) {
                this.getViewController().getBoardList(s);
            }
        }
        this.getViewController().setOnDrawerStateChanged(new w(this, 0));
    }

    @Override  // net.daum.android.cafe.activity.cafe.d0
    public final void onDestroy() {
        this.getViewController().onDestroy();
        this.getProgressDialog().dismiss();
        super.onDestroy();
    }

    public final void onRequestGoArticleFromAlbumBoard(String s, String s1, String s2) {
        A.checkNotNullParameter(s, "boardType");
        A.checkNotNullParameter(s1, "fldId");
        A.checkNotNullParameter(s2, "dataId");
        int v = T0.action_to_cafeArticleFragment;
        ArticleMeta articleMeta0 = new ArticleMeta(this.l(), s1, s2).setCurrentBoardType((A.areEqual("S", s) ? "S" : "5"));
        A.checkNotNullExpressionValue(articleMeta0, "setCurrentBoardType(...)");
        this.q(v, this.j(articleMeta0));
    }

    @Override  // androidx.fragment.app.O
    public void onRequestPermissionsResult(int v, String[] arr_s, int[] arr_v) {
        A.checkNotNullParameter(arr_s, "permissions");
        A.checkNotNullParameter(arr_v, "grantResults");
        super.onRequestPermissionsResult(v, arr_s, arr_v);
        this.getAddfileDownloadHelper().onRequestPermissionsResult(this, v, arr_v);
    }

    @Override  // y9.e
    public void onRequestUpdateDrawer(FolderType folderType0) {
        A.checkNotNullParameter(folderType0, "type");
        String s = this.l();
        if(s != null) {
            this.getViewController().getRecentBoardList(s);
        }
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeNewBaseAppCompatActivity
    public final void onResume() {
        super.onResume();
        if(this.isFirstOnResume()) {
            if(!this.n().getStartFragment().isCafeArticleView() && !this.n().getStartFragment().isBoard()) {
                String s = this.l();
                if(s == null) {
                    s = "";
                }
                Map map0 = new net.daum.android.cafe.external.tiara.c(s, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x7FFFFFE, null).toMap();
                net.daum.android.cafe.external.tiara.t.pageViewWithQuery$default(Section.cafe, Page.cafe_home, map0, null, 8, null);
                W.updateCafePageInfo$default(this.l(), null, null, 6, null);
            }
            this.n = false;
        }
    }

    @Override  // y9.e
    public void openDrawer() {
        this.getViewController().openDrawer();
    }

    public final boolean p() {
        NavController navController0 = this.m();
        NavDestination navDestination0 = navController0 == null ? null : navController0.getCurrentDestination();
        return navDestination0 != null && navDestination0.getId() == T0.cafeArticleViewFragment;
    }

    public final void q(int v, Bundle bundle0) {
        NavController navController0 = this.m();
        if(navController0 != null) {
            net.daum.android.cafe.extension.K.navigateSafely$default(navController0, v, bundle0, null, 4, null);
        }
    }

    public final void r(int v, String s, String s1) {
        this.q(T0.action_applyListFragment_to_applyDetailFragment, androidx.core.os.f.bundleOf(new Pair[]{t.to("FLDID", s), t.to("ARTICLE_ID", v), t.to("TITLE", s1)}));
    }

    public final void refreshWhenArticleRemove(String s) {
        A.checkNotNullParameter(s, "fldId");
        O o0 = this.n();
        String s1 = this.l();
        A.checkNotNull(s1);
        o0.onBoardChanged(s1, s);
    }

    public final void s(Board board0, String s, String s1) {
        Bundle bundle0 = new Bundle();
        bundle0.putString("GRPCODE", this.l());
        if(board0 != null) {
            bundle0.putSerializable("BOARD", board0);
        }
        if(net.daum.android.cafe.util.z.isNotEmpty(s)) {
            bundle0.putString("HEADCONT", s);
        }
        if(net.daum.android.cafe.util.z.isNotEmpty(s1)) {
            bundle0.putString("SORTOPTION", s1);
        }
        this.q(T0.searchContentsFragment, bundle0);
    }

    public final void setAddfileDownloadHelper(c c0) {
        A.checkNotNullParameter(c0, "<set-?>");
        this.addfileDownloadHelper = c0;
    }

    public final void setBinding(a a0) {
        A.checkNotNullParameter(a0, "<set-?>");
        this.binding = a0;
    }

    public final void setProgressDialog(Kd.c c0) {
        A.checkNotNullParameter(c0, "<set-?>");
        this.progressDialog = c0;
    }

    @Override  // net.daum.android.cafe.activity.a
    public void setStatusBarFullScreen() {
        super.setStatusBarFullScreen();
        this.getViewController().setMenuLayoutPaddingTop(z0.getStatusBarHeight());
    }

    public final void setViewController(CafeViewController cafeViewController0) {
        A.checkNotNullParameter(cafeViewController0, "<set-?>");
        this.viewController = cafeViewController0;
    }

    public static final void startCafeActivity(Context context0, String s, String s1, String s2) {
        CafeActivity.Companion.startCafeActivity(context0, s, s1, s2);
    }

    public static final void startCafeActivityForMemo(Context context0, ArticleInfo articleInfo0) {
        CafeActivity.Companion.startCafeActivityForMemo(context0, articleInfo0);
    }

    public final void t(String s, String s1, String s2) {
        Intent intent0 = new Intent(this, ScheduleListActivity.class);
        intent0.putExtra("grpcode", s);
        intent0.putExtra("fldid", s1);
        intent0.putExtra("fldname", s2);
        intent0.putExtra("fromShortcut", true);
        this.startActivityForResult(intent0, RequestCode.SCHEDULE_OPEN.getCode());
        this.overridePendingTransition(N0.slide_up, N0.hold);
    }

    public final void u(int v, Bundle bundle0) {
        J j0 = this.getSupportFragmentManager().findFragmentById(T0.content_view);
        NavHostFragment navHostFragment0 = j0 instanceof NavHostFragment ? ((NavHostFragment)j0) : null;
        if(navHostFragment0 == null) {
            return;
        }
        NavController navController0 = navHostFragment0.getNavController();
        NavGraph navGraph0 = navController0.getNavInflater().inflate(X0.nav_graph_cafe_activity);
        navGraph0.setStartDestination(v);
        navController0.setGraph(navGraph0, bundle0);
    }
}

