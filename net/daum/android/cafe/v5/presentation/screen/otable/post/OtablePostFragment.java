package net.daum.android.cafe.v5.presentation.screen.otable.post;

import Ib.F0;
import Mc.j;
import Qc.c;
import U7.a;
import android.content.Context;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import androidx.activity.result.f;
import androidx.compose.runtime.internal.b;
import androidx.fragment.app.A0;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.I0;
import androidx.fragment.app.J;
import androidx.fragment.app.O;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.navigation.NavController;
import androidx.navigation.fragment.g;
import j.m;
import j.p;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.l;
import kotlin.n;
import kotlin.reflect.z;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.activity.comment.LastReadCommentId;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.v5.domain.feature.MainTabBarController;
import net.daum.android.cafe.v5.presentation.base.i;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.model.OtableHome;
import net.daum.android.cafe.v5.presentation.model.OtablePostComment;
import net.daum.android.cafe.v5.presentation.model.OtableSimplified;
import net.daum.android.cafe.v5.presentation.model.request.CommentRequest;
import net.daum.android.cafe.v5.presentation.model.request.CommentSortType;
import net.daum.android.cafe.v5.presentation.model.request.OtableRequestCommentId;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.OcafeProfileActivity;
import net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.OcafeSearchShotActivity;
import net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.d;
import net.daum.android.cafe.v5.presentation.screen.otable.OcafeFavoriteViewModel;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableActivity;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableBaseFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel;
import net.daum.android.cafe.v5.presentation.screen.otable.Q;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.A;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentWriterViewDelegator;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableWriteCommentViewModel;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.x;
import net.daum.android.cafe.v5.presentation.screen.otable.home.OtableHomeFragment;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;
import net.daum.android.cafe.widget.webview.CafeWebContentView;
import net.daum.android.cafe.widget.webview.CafeWebView;

@Metadata(d1 = {"\u0000\u00D4\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002*\u0006\u00B9\u0001\u00BC\u0001\u00BF\u0001\b\u0007\u0018\u0000 \u00CD\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u00CD\u0001B\u0007\u00A2\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010Z\u001A\u00020[2\b\u0010\\\u001A\u0004\u0018\u00010]H\u0016J$\u0010^\u001A\u00020_2\u0006\u0010`\u001A\u00020a2\b\u0010b\u001A\u0004\u0018\u00010c2\b\u0010\\\u001A\u0004\u0018\u00010]H\u0016J\b\u0010d\u001A\u00020[H\u0002J\u001A\u0010e\u001A\u00020[2\u0006\u0010f\u001A\u00020_2\b\u0010\\\u001A\u0004\u0018\u00010]H\u0016J\u0010\u0010g\u001A\u00020[2\u0006\u0010h\u001A\u00020iH\u0016J\b\u0010j\u001A\u00020[H\u0002J\b\u0010k\u001A\u00020[H\u0002J\u0010\u0010l\u001A\u00020[2\u0006\u00100\u001A\u000201H\u0002J\b\u0010m\u001A\u00020[H\u0002J\u0010\u0010n\u001A\u00020[2\u0006\u00100\u001A\u000201H\u0002J\b\u0010o\u001A\u00020[H\u0016J\b\u0010p\u001A\u00020[H\u0016J\u0010\u0010q\u001A\u00020[2\u0006\u00100\u001A\u000201H\u0002J\u0012\u0010r\u001A\u00020[2\b\b\u0002\u0010s\u001A\u00020tH\u0002J\u0014\u0010u\u001A\u00020[2\n\b\u0002\u0010v\u001A\u0004\u0018\u00010wH\u0002J\u001E\u0010x\u001A\u00020[2\n\b\u0002\u0010y\u001A\u0004\u0018\u00010Y2\b\b\u0002\u0010z\u001A\u00020{H\u0002J\u0010\u0010|\u001A\u00020[2\u0006\u0010}\u001A\u00020YH\u0002J\u0010\u0010~\u001A\u00020[2\u0006\u0010\u007F\u001A\u00020YH\u0002J\u0011\u0010\u0080\u0001\u001A\u00020[2\u0006\u0010\u007F\u001A\u00020YH\u0002J\t\u0010\u0081\u0001\u001A\u00020[H\u0002J\t\u0010\u0082\u0001\u001A\u00020[H\u0002J\u0012\u0010\u0083\u0001\u001A\u00020[2\u0007\u0010\u0084\u0001\u001A\u00020wH\u0002J\u0013\u0010\u0085\u0001\u001A\u00020[2\b\u0010\u0086\u0001\u001A\u00030\u0087\u0001H\u0016J\u001B\u0010\u0088\u0001\u001A\u00020[2\u0007\u0010\u0084\u0001\u001A\u00020w2\u0007\u0010\u0089\u0001\u001A\u00020tH\u0016J\u0012\u0010\u008A\u0001\u001A\u00020[2\u0007\u0010y\u001A\u00030\u008B\u0001H\u0016J\u0011\u0010\u008C\u0001\u001A\u00020[2\u0006\u00100\u001A\u000201H\u0002J\u0013\u0010\u008D\u0001\u001A\u00020[2\b\u0010\u008E\u0001\u001A\u00030\u008F\u0001H\u0002J\u0013\u0010\u0090\u0001\u001A\u00020[2\b\u0010\u0091\u0001\u001A\u00030\u0092\u0001H\u0002J\u0013\u0010\u0093\u0001\u001A\u00020[2\b\u0010\u0094\u0001\u001A\u00030\u0095\u0001H\u0002J\u0013\u0010\u0096\u0001\u001A\u00020[2\b\u0010\u0094\u0001\u001A\u00030\u0095\u0001H\u0002J\u0012\u0010\u0097\u0001\u001A\u00020[2\u0007\u0010\u0098\u0001\u001A\u00020YH\u0002J\u001C\u0010\u0099\u0001\u001A\u00020[2\b\u0010\u009A\u0001\u001A\u00030\u009B\u00012\u0007\u0010\u009C\u0001\u001A\u00020tH\u0002J\u0012\u0010\u009D\u0001\u001A\u00020[2\u0007\u0010\u009E\u0001\u001A\u00020tH\u0002J2\u0010\u009F\u0001\u001A\u00020[2\u0007\u0010\u00A0\u0001\u001A\u00020Y2\b\u0010\u00A1\u0001\u001A\u00030\u009B\u00012\u0007\u0010\u00A2\u0001\u001A\u00020Y2\u000B\b\u0002\u0010\u00A3\u0001\u001A\u0004\u0018\u00010YH\u0002J\u0011\u0010\u00A4\u0001\u001A\u00020[2\u0006\u0010y\u001A\u00020YH\u0002J\u001B\u0010\u00A5\u0001\u001A\u00020[2\u0007\u0010\u00A6\u0001\u001A\u00020Y2\u0007\u0010\u0089\u0001\u001A\u00020tH\u0002J\u0012\u0010\u00A7\u0001\u001A\u00020[2\u0007\u0010\u00A8\u0001\u001A\u00020tH\u0002J$\u0010\u00A9\u0001\u001A\u00020[2\u0006\u0010y\u001A\u00020Y2\b\u0010\u009A\u0001\u001A\u00030\u009B\u00012\u0007\u0010\u009C\u0001\u001A\u00020tH\u0002J\u0011\u0010\u00AA\u0001\u001A\u00020[2\u0006\u00100\u001A\u000201H\u0002J\u0013\u0010\u00AB\u0001\u001A\u00020[2\b\u0010\u00AC\u0001\u001A\u00030\u009B\u0001H\u0002J\t\u0010\u00AD\u0001\u001A\u00020[H\u0002J\t\u0010\u00AE\u0001\u001A\u00020[H\u0016J\u0013\u0010\u00AF\u0001\u001A\u00020[2\b\u0010\u00B0\u0001\u001A\u00030\u00B1\u0001H\u0002J\u0012\u0010\u00B2\u0001\u001A\u00020[2\u0007\u0010\u00B3\u0001\u001A\u00020tH\u0002J\u0012\u0010\u00B4\u0001\u001A\u00020[2\u0007\u0010\u00B3\u0001\u001A\u00020tH\u0002J\u0013\u0010\u00B5\u0001\u001A\u00020[2\b\u0010\u00B6\u0001\u001A\u00030\u00B7\u0001H\u0002J\u0012\u0010\u00C1\u0001\u001A\u00030\u00C2\u00012\u0006\u00100\u001A\u000201H\u0002J\n\u0010\u00C3\u0001\u001A\u00030\u00C4\u0001H\u0002J(\u0010\u00C5\u0001\u001A\u00020[2\b\u0010\u00C6\u0001\u001A\u00030\u00C7\u00012\u0007\u0010\u00C8\u0001\u001A\u00020_2\n\u0010\u00C9\u0001\u001A\u0005\u0018\u00010\u00CA\u0001H\u0016J\t\u0010\u00CB\u0001\u001A\u00020[H\u0016J\t\u0010\u00CC\u0001\u001A\u00020[H\u0016R\u001B\u0010\u0006\u001A\u00020\u00078BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\n\u0010\u000B\u001A\u0004\b\b\u0010\tR\u001B\u0010\f\u001A\u00020\r8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u0010\u0010\u0011\u001A\u0004\b\u000E\u0010\u000FR\u001B\u0010\u0012\u001A\u00020\u00138BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u0016\u0010\u0011\u001A\u0004\b\u0014\u0010\u0015R\u001B\u0010\u0017\u001A\u00020\u00188BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u001B\u0010\u0011\u001A\u0004\b\u0019\u0010\u001AR\u001E\u0010\u001C\u001A\u00020\u001D8\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u001E\u0010\u001F\"\u0004\b \u0010!R\u0014\u0010\"\u001A\u00020#8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b$\u0010%R\u0014\u0010&\u001A\u00020\'8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b(\u0010)R\u0014\u0010*\u001A\u00020\'8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b+\u0010)R\u0014\u0010,\u001A\u00020-8TX\u0094\u0004\u00A2\u0006\u0006\u001A\u0004\b.\u0010/R\u000E\u00100\u001A\u000201X\u0082.\u00A2\u0006\u0002\n\u0000R\u001E\u00102\u001A\u0002038\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b4\u00105\"\u0004\b6\u00107R\u001E\u00108\u001A\u0002098\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001B\u0010>\u001A\u00020?8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\bB\u0010\u000B\u001A\u0004\b@\u0010AR\u001E\u0010C\u001A\u00020D8\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\bE\u0010F\"\u0004\bG\u0010HR\u001E\u0010I\u001A\u00020J8\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\bK\u0010L\"\u0004\bM\u0010NR\u0014\u0010O\u001A\u00020PX\u0094\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\bQ\u0010RR\u001C\u0010S\u001A\u0010\u0012\f\u0012\n V*\u0004\u0018\u00010U0U0TX\u0082\u0004\u00A2\u0006\u0002\n\u0000R(\u0010W\u001A\u001C\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020Y V*\n\u0012\u0004\u0012\u00020Y\u0018\u00010X0X0TX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0013\u0010\u00B8\u0001\u001A\u00030\u00B9\u0001X\u0082\u0004\u00A2\u0006\u0005\n\u0003\u0010\u00BA\u0001R\u0013\u0010\u00BB\u0001\u001A\u00030\u00BC\u0001X\u0082\u0004\u00A2\u0006\u0005\n\u0003\u0010\u00BD\u0001R\u0013\u0010\u00BE\u0001\u001A\u00030\u00BF\u0001X\u0082\u0004\u00A2\u0006\u0005\n\u0003\u0010\u00C0\u0001\u00A8\u0006\u00CE\u0001\u00B2\u0006\f\u0010\u00CF\u0001\u001A\u00030\u00D0\u0001X\u008A\u0084\u0002"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/post/OtablePostFragment;", "Lnet/daum/android/cafe/v5/presentation/screen/otable/OtableBaseFragment;", "Lnet/daum/android/cafe/v5/presentation/screen/otable/RequirePostId;", "Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/OtableCommentWriterViewDelegator$Listener;", "<init>", "()V", "activityViewModel", "Lnet/daum/android/cafe/v5/presentation/screen/otable/OtableViewModel;", "getActivityViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/OtableViewModel;", "activityViewModel$delegate", "Lkotlin/Lazy;", "ocafeFavoriteActivityViewModel", "Lnet/daum/android/cafe/v5/presentation/screen/otable/OcafeFavoriteViewModel;", "getOcafeFavoriteActivityViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/OcafeFavoriteViewModel;", "ocafeFavoriteActivityViewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "viewModel", "Lnet/daum/android/cafe/v5/presentation/screen/otable/post/OtablePostViewModel;", "getViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/post/OtablePostViewModel;", "viewModel$delegate", "writeCommentViewModel", "Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/OtableWriteCommentViewModel;", "getWriteCommentViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/OtableWriteCommentViewModel;", "writeCommentViewModel$delegate", "profileUpdateEventBus", "Lnet/daum/android/cafe/v5/presentation/event/OtableProfileUpdateEventBus;", "getProfileUpdateEventBus", "()Lnet/daum/android/cafe/v5/presentation/event/OtableProfileUpdateEventBus;", "setProfileUpdateEventBus", "(Lnet/daum/android/cafe/v5/presentation/event/OtableProfileUpdateEventBus;)V", "section", "Lnet/daum/android/cafe/external/tiara/Section;", "getSection", "()Lnet/daum/android/cafe/external/tiara/Section;", "page", "Lnet/daum/android/cafe/external/tiara/Page;", "getPage", "()Lnet/daum/android/cafe/external/tiara/Page;", "pageForTab", "getPageForTab", "tiaraSection", "Lnet/daum/android/cafe/external/tiara/TiaraSection;", "getTiaraSection", "()Lnet/daum/android/cafe/external/tiara/TiaraSection;", "binding", "Lnet/daum/android/cafe/databinding/FragmentOtablePostBinding;", "factory", "Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/OtableCommentWriterViewDelegatorFactory;", "getFactory", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/OtableCommentWriterViewDelegatorFactory;", "setFactory", "(Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/OtableCommentWriterViewDelegatorFactory;)V", "mainTabBarController", "Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;", "getMainTabBarController", "()Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;", "setMainTabBarController", "(Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;)V", "writerViewDelegator", "Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/OtableCommentWriterViewDelegator;", "getWriterViewDelegator", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/OtableCommentWriterViewDelegator;", "writerViewDelegator$delegate", "postUpdateEventBus", "Lnet/daum/android/cafe/v5/presentation/screen/OtablePostUpdateEventBus;", "getPostUpdateEventBus", "()Lnet/daum/android/cafe/v5/presentation/screen/OtablePostUpdateEventBus;", "setPostUpdateEventBus", "(Lnet/daum/android/cafe/v5/presentation/screen/OtablePostUpdateEventBus;)V", "otableEventBus", "Lnet/daum/android/cafe/v5/presentation/screen/OtableEventBus;", "getOtableEventBus", "()Lnet/daum/android/cafe/v5/presentation/screen/OtableEventBus;", "setOtableEventBus", "(Lnet/daum/android/cafe/v5/presentation/screen/OtableEventBus;)V", "onBackPressedCallback", "Landroidx/activity/OnBackPressedCallback;", "getOnBackPressedCallback", "()Landroidx/activity/OnBackPressedCallback;", "editResultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "requestPermissionLauncher", "", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "initTabBar", "onViewCreated", "view", "onAttach", "context", "Landroid/content/Context;", "observeEventBus", "initWriterViewDelegator", "initView", "initWebView", "initJavascriptInterface", "onResume", "onPause", "initOnClick", "visitTable", "keepBackStack", "", "showCommentWriteView", "parentComment", "Lnet/daum/android/cafe/v5/presentation/model/OtablePostComment;", "openCommentsActivity", "commentId", "sortType", "Lnet/daum/android/cafe/v5/presentation/model/request/CommentSortType;", "openProfileActivity", "profileId", "openSearchShotActivity", "shot", "clickCodeByShot", "onClickShare", "showArticleMoreMenu", "showCommentMoreMenu", "comment", "onCreatedComment", "data", "Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/CreatedCommentData;", "onUpdatedComment", "isBest", "onDeletedComment", "Lnet/daum/android/cafe/v5/presentation/model/request/OtableRequestCommentId;", "observeViewModel", "loadPost", "postInfo", "Lnet/daum/android/cafe/v5/presentation/screen/otable/post/WebViewPostInfo;", "onOtablePostTabAction", "action", "Lnet/daum/android/cafe/v5/presentation/screen/otable/post/composable/OtablePostTabAction;", "updateTabBarTemplate", "pageType", "Lnet/daum/android/cafe/v5/presentation/screen/otable/post/OtablePostPageType;", "updateTabBarTemplateForRestricted", "setTitle", "title", "updateWebViewPostRecommend", "recommendCount", "", "didIRecommend", "updateWebViewPostUnRecommend", "didIUnRecommend", "updateWebViewComments", "commentsString", "totalCommentCount", "bestCommentsString", "focusRequestedCommentId", "requestWebViewScrollTocomment", "updateWebViewComment", "commentString", "updateWebViewCommentInputClosed", "commentInputClosed", "updateWebViewCommentRecommend", "initSwipeRefreshLayout", "setTabBarCommentCount", "commentCount", "onRefresh", "refresh", "updateShots", "shots", "Lnet/daum/android/cafe/v5/presentation/model/Shots;", "updateViewMode", "isNightMode", "setProgressBackgroundColorBy", "clickCodeForTab", "layer", "Lnet/daum/android/cafe/external/tiara/Layer;", "javascriptEventListener", "net/daum/android/cafe/v5/presentation/screen/otable/post/OtablePostFragment$javascriptEventListener$1", "Lnet/daum/android/cafe/v5/presentation/screen/otable/post/OtablePostFragment$javascriptEventListener$1;", "postBottomMenuListener", "net/daum/android/cafe/v5/presentation/screen/otable/post/OtablePostFragment$postBottomMenuListener$1", "Lnet/daum/android/cafe/v5/presentation/screen/otable/post/OtablePostFragment$postBottomMenuListener$1;", "commentBottomMenuListener", "net/daum/android/cafe/v5/presentation/screen/otable/post/OtablePostFragment$commentBottomMenuListener$1", "Lnet/daum/android/cafe/v5/presentation/screen/otable/post/OtablePostFragment$commentBottomMenuListener$1;", "createWebChromeClient", "Landroid/webkit/WebChromeClient;", "createWebViewClient", "Landroid/webkit/WebViewClient;", "onCreateContextMenu", "menu", "Landroid/view/ContextMenu;", "v", "menuInfo", "Landroid/view/ContextMenu$ContextMenuInfo;", "hideTabBar", "showTabBar", "Companion", "app_prodRelease", "state", "Lnet/daum/android/cafe/v5/presentation/screen/otable/post/composable/OtablePostBottomTabBarState;"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtablePostFragment extends e implements Q, x {
    public static final int $stable = 0;
    public final P A;
    public final Y B;
    public final I C;
    public static final E Companion = null;
    public static final z[] D = null;
    public static final String FILE_SRC = "FILE_SRC";
    public static final String REQUEST_KEY = "OTABLE_POST_REQUEST_KEY";
    public static final String SEARCH_CTX = "SEARCH_CTX";
    public static final String VIEW_TYPE = "VIEW_TYPE";
    public A factory;
    public MainTabBarController mainTabBarController;
    public c otableEventBus;
    public Qc.e postUpdateEventBus;
    public j profileUpdateEventBus;
    public final l r;
    public final OtablePostFragment.special..inlined.cafeActivityViewModels.default.1 s;
    public final OtablePostFragment.special..inlined.cafeViewModels.default.1 t;
    public final OtablePostFragment.special..inlined.cafeViewModels.default.2 u;
    public F0 v;
    public final l w;
    public final U x;
    public final f y;
    public final f z;

    static {
        OtablePostFragment.D = new z[]{com.google.common.base.z.t(OtablePostFragment.class, "ocafeFavoriteActivityViewModel", "getOcafeFavoriteActivityViewModel()Lnet/daum/android/cafe/v5/presentation/screen/otable/OcafeFavoriteViewModel;", 0), com.google.common.base.z.t(OtablePostFragment.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/v5/presentation/screen/otable/post/OtablePostViewModel;", 0), com.google.common.base.z.t(OtablePostFragment.class, "writeCommentViewModel", "getWriteCommentViewModel()Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/OtableWriteCommentViewModel;", 0)};
        OtablePostFragment.Companion = new E(null);
        OtablePostFragment.$stable = 8;
    }

    public OtablePostFragment() {
        super();
        this.r = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(OtableViewModel.class), new a() {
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
        }, new a(this) {
            final a $extrasProducer;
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
                a a0 = this.$extrasProducer;
                if(a0 != null) {
                    n1.c c0 = (n1.c)a0.invoke();
                    return c0 == null ? this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras() : c0;
                }
                return this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras();
            }
        }, new a() {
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
        this.s = new OtablePostFragment.special..inlined.cafeActivityViewModels.default.1(new Ref.ObjectRef(), this, null, null);
        net.daum.android.cafe.v5.presentation.screen.otable.post.z z0 = new net.daum.android.cafe.v5.presentation.screen.otable.post.z(this, 1);
        net.daum.android.cafe.v5.presentation.base.P p0 = new net.daum.android.cafe.v5.presentation.base.P(this);
        this.t = new OtablePostFragment.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), this, p0, null, z0, null);
        net.daum.android.cafe.v5.presentation.screen.otable.post.z z1 = new net.daum.android.cafe.v5.presentation.screen.otable.post.z(this, 2);
        net.daum.android.cafe.v5.presentation.base.P p1 = new net.daum.android.cafe.v5.presentation.base.P(this);
        this.u = new OtablePostFragment.special..inlined.cafeViewModels.default.2(new Ref.ObjectRef(), this, p1, null, z1, null);
        this.w = n.lazy(new net.daum.android.cafe.v5.presentation.screen.otable.post.A(this, 1));
        this.x = new U(this);
        f f0 = this.registerForActivityResult(new p(), new B(this, 2));
        kotlin.jvm.internal.A.checkNotNullExpressionValue(f0, "registerForActivityResult(...)");
        this.y = f0;
        f f1 = this.registerForActivityResult(new m(), new B(this, 3));
        kotlin.jvm.internal.A.checkNotNullExpressionValue(f1, "registerForActivityResult(...)");
        this.z = f1;
        this.A = new P(this);
        this.B = new Y(this);
        this.C = new I(this);
    }

    public static final void access$clickCodeByShot(OtablePostFragment otablePostFragment0, String s) {
        otablePostFragment0.getClass();
        CafeBaseFragment.clickCode$default(otablePostFragment0, Layer.shot_keyword_btn, null, null, null, 14, null);
        net.daum.android.cafe.external.tiara.c c0 = new net.daum.android.cafe.external.tiara.c(null, null, null, null, null, null, null, null, null, String.valueOf(otablePostFragment0.o().getTableId()), otablePostFragment0.o().getPostId(), "rec_shot", s, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x7FFE1FF, null);
        CafeBaseFragment.clickUserAction$default(otablePostFragment0, null, Layer.shot_keyword_btn, c0, 1, null);
    }

    public static final void access$finish(OtablePostFragment otablePostFragment0) {
        otablePostFragment0.f();
    }

    public static final OcafeFavoriteViewModel access$getOcafeFavoriteActivityViewModel(OtablePostFragment otablePostFragment0) {
        return (OcafeFavoriteViewModel)otablePostFragment0.s.getValue(otablePostFragment0, OtablePostFragment.D[0]);
    }

    public static final Page access$getPage(OtablePostFragment otablePostFragment0) {
        return otablePostFragment0.o().getViewType().getPage();
    }

    public static final Section access$getSection(OtablePostFragment otablePostFragment0) {
        return otablePostFragment0.o().getViewType().getSection();
    }

    public static final OtableWriteCommentViewModel access$getWriteCommentViewModel(OtablePostFragment otablePostFragment0) {
        otablePostFragment0.getClass();
        return (OtableWriteCommentViewModel)otablePostFragment0.u.getValue(otablePostFragment0, OtablePostFragment.D[2]);
    }

    public static final OtableCommentWriterViewDelegator access$getWriterViewDelegator(OtablePostFragment otablePostFragment0) {
        return (OtableCommentWriterViewDelegator)otablePostFragment0.w.getValue();
    }

    public static final void access$loadPost(OtablePostFragment otablePostFragment0, U0 u00) {
        F0 f00 = otablePostFragment0.v;
        F0 f01 = null;
        if(f00 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            f00 = null;
        }
        f00.errorLayout.hide();
        Context context0 = otablePostFragment0.requireContext();
        kotlin.jvm.internal.A.checkNotNullExpressionValue(context0, "requireContext(...)");
        otablePostFragment0.r(u00.tableName(context0));
        F0 f02 = otablePostFragment0.v;
        if(f02 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            f02 = null;
        }
        f02.swipeRefreshLayout.setRefreshing(false);
        F0 f03 = otablePostFragment0.v;
        if(f03 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            f01 = f03;
        }
        String s = net.daum.android.cafe.dao.base.a.INSTANCE.getTableBaseUrl();
        f01.wvPost.loadDataWithBaseURL(s, u00.getHtmlString(), "text/html", "UTF-8");
        otablePostFragment0.o().setBottomTabBarCommentCount(u00.getCommentCount());
        u00.setLoaded(true);
    }

    public static final void access$openProfileActivity(OtablePostFragment otablePostFragment0, String s) {
        otablePostFragment0.getClass();
        Context context0 = otablePostFragment0.requireContext();
        kotlin.jvm.internal.A.checkNotNullExpressionValue(context0, "requireContext(...)");
        Long long0 = otablePostFragment0.n().getTableId();
        otablePostFragment0.startActivity(OcafeProfileActivity.Companion.newIntent(context0, s, long0));
    }

    public static final void access$openSearchShotActivity(OtablePostFragment otablePostFragment0, String s) {
        otablePostFragment0.getClass();
        Context context0 = otablePostFragment0.requireContext();
        kotlin.jvm.internal.A.checkNotNullExpressionValue(context0, "requireContext(...)");
        otablePostFragment0.startActivity(d.newIntent$default(OcafeSearchShotActivity.Companion, context0, s, null, 4, null));
    }

    public static final void access$requestWebViewScrollTocomment(OtablePostFragment otablePostFragment0, String s) {
        otablePostFragment0.q(s);
    }

    public static final void access$setTabBarCommentCount(OtablePostFragment otablePostFragment0, int v) {
        otablePostFragment0.o().setBottomTabBarCommentCount(v);
    }

    public static final void access$showCommentMoreMenu(OtablePostFragment otablePostFragment0, OtablePostComment otablePostComment0) {
        otablePostFragment0.getClass();
        q q0 = new q(otablePostFragment0.n().requireOtableHome().isCreator(), otablePostComment0.getWriter().getSuspendStatus(), otablePostComment0.getDidIWrite());
        net.daum.android.cafe.v5.presentation.screen.otable.post.p p0 = net.daum.android.cafe.v5.presentation.screen.otable.post.p.Companion.newInstance(q0, otablePostComment0, otablePostFragment0.C);
        A0 a00 = otablePostFragment0.getChildFragmentManager();
        kotlin.jvm.internal.A.checkNotNullExpressionValue(a00, "getChildFragmentManager(...)");
        p0.show(a00, net.daum.android.cafe.v5.presentation.screen.otable.post.p.Companion.getTAG());
    }

    public static final void access$showCommentWriteView(OtablePostFragment otablePostFragment0, OtablePostComment otablePostComment0) {
        otablePostFragment0.n().canWriteCommentAndDoNext(new y(otablePostFragment0, otablePostComment0));
    }

    public static final void access$updateTabBarTemplate(OtablePostFragment otablePostFragment0, w0 w00) {
        otablePostFragment0.o().setBottomTabBarType(w00);
        if(w00.isRestricted()) {
            if(kotlin.jvm.internal.A.areEqual(w00, s0.INSTANCE)) {
                F0 f00 = otablePostFragment0.v;
                F0 f01 = null;
                if(f00 == null) {
                    kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
                    f00 = null;
                }
                ViewKt.setGone(f00.tabBar);
                F0 f02 = otablePostFragment0.v;
                if(f02 == null) {
                    kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
                }
                else {
                    f01 = f02;
                }
                f01.errorLayout.show(ErrorLayoutType.API_RESULT_CONTENT_TYPE_EXCEPTION);
                return;
            }
            if(kotlin.jvm.internal.A.areEqual(w00, m0.INSTANCE) || kotlin.jvm.internal.A.areEqual(w00, t0.INSTANCE)) {
                otablePostFragment0.o().setBottomTabBarMoreEnabled(false);
            }
        }
    }

    public static final void access$updateViewMode(OtablePostFragment otablePostFragment0, boolean z) {
        F0 f00 = otablePostFragment0.v;
        F0 f01 = null;
        if(f00 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            f00 = null;
        }
        f00.swipeRefreshLayout.setProgressBackgroundColorBy(z);
        F0 f02 = otablePostFragment0.v;
        if(f02 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            f01 = f02;
        }
        f01.wvPost.loadScript("theme.darkmode(" + z + ")");
    }

    public static final void access$updateWebViewCommentInputClosed(OtablePostFragment otablePostFragment0, boolean z) {
        F0 f00 = otablePostFragment0.v;
        if(f00 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            f00 = null;
        }
        f00.wvPost.loadScript("commentRenderer.close(" + z + ");");
    }

    public static final void access$updateWebViewCommentRecommend(OtablePostFragment otablePostFragment0, String s, int v, boolean z) {
        F0 f00 = otablePostFragment0.v;
        if(f00 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            f00 = null;
        }
        StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.v("recommend.comment(\"", v, s, "\", ", ", ");
        stringBuilder0.append(z);
        stringBuilder0.append(");");
        f00.wvPost.loadScript(stringBuilder0.toString());
    }

    public static final void access$updateWebViewComments(OtablePostFragment otablePostFragment0, String s, int v, String s1, String s2) {
        F0 f00 = otablePostFragment0.v;
        if(f00 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            f00 = null;
        }
        StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.v("commentRenderer.renderComments(", v, s, ", ", ", ");
        stringBuilder0.append(s1);
        stringBuilder0.append(");");
        f00.wvPost.loadScript(stringBuilder0.toString());
        if(s2 != null) {
            otablePostFragment0.q(s2);
        }
    }

    public static final void access$updateWebViewPostRecommend(OtablePostFragment otablePostFragment0, int v, boolean z) {
        F0 f00 = otablePostFragment0.v;
        if(f00 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            f00 = null;
        }
        f00.wvPost.loadScript("recommend.post(" + v + ", " + z + ");");
    }

    public static final void access$updateWebViewPostUnRecommend(OtablePostFragment otablePostFragment0, boolean z) {
        F0 f00 = otablePostFragment0.v;
        if(f00 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            f00 = null;
        }
        f00.wvPost.loadScript("unrecommend.post(" + z + ");");
    }

    public final A getFactory() {
        A a0 = this.factory;
        if(a0 != null) {
            return a0;
        }
        kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("factory");
        return null;
    }

    public final MainTabBarController getMainTabBarController() {
        MainTabBarController mainTabBarController0 = this.mainTabBarController;
        if(mainTabBarController0 != null) {
            return mainTabBarController0;
        }
        kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("mainTabBarController");
        return null;
    }

    public final c getOtableEventBus() {
        c c0 = this.otableEventBus;
        if(c0 != null) {
            return c0;
        }
        kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("otableEventBus");
        return null;
    }

    public final Qc.e getPostUpdateEventBus() {
        Qc.e e0 = this.postUpdateEventBus;
        if(e0 != null) {
            return e0;
        }
        kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("postUpdateEventBus");
        return null;
    }

    public final j getProfileUpdateEventBus() {
        j j0 = this.profileUpdateEventBus;
        if(j0 != null) {
            return j0;
        }
        kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("profileUpdateEventBus");
        return null;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public final androidx.activity.G h() {
        return this.x;
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.comment.x
    public void hideTabBar() {
        this.o().setBottomTabBarVisible(false);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public final net.daum.android.cafe.external.tiara.n i() {
        return new net.daum.android.cafe.external.tiara.n(this.o().getViewType().getSection(), this.o().getViewType().getPage(), Page.table_post_view, false, false, 24, null);
    }

    public final void m(Layer layer0) {
        t.click$default(this.o().getViewType().getSection(), (this.o().isNormalViewType() ? Page.post_view_tab : this.o().getViewType().getPage()), layer0, null, null, null, 56, null);
    }

    public final OtableViewModel n() {
        return (OtableViewModel)this.r.getValue();
    }

    public final OtablePostViewModel o() {
        return (OtablePostViewModel)this.t.getValue(this, OtablePostFragment.D[1]);
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.post.e
    public void onAttach(Context context0) {
        kotlin.jvm.internal.A.checkNotNullParameter(context0, "context");
        super.onAttach(context0);
        r r0 = this.getPostUpdateEventBus().getEvents();
        androidx.lifecycle.y y0 = this.getLifecycle();
        kotlin.jvm.internal.A.checkNotNullExpressionValue(y0, "<get-lifecycle>(...)");
        FlowKt.launchWithLifecycle$default(r0, y0, null, new OtablePostFragment.observeEventBus.1(this, null), 2, null);
        kotlinx.coroutines.flow.U u0 = this.getOtableEventBus().getEvents();
        androidx.lifecycle.y y1 = this.getLifecycle();
        kotlin.jvm.internal.A.checkNotNullExpressionValue(y1, "<get-lifecycle>(...)");
        FlowKt.launchWithLifecycle$default(u0, y1, null, new OtablePostFragment.observeEventBus.2(this, null), 2, null);
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.comment.x
    public void onClickCommentStatusBar(CommentRequest commentRequest0) {
        x.super.onClickCommentStatusBar(commentRequest0);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.o().visitOtablePost(this.n().getFavoriteState());
        this.o().loadPost(true, true);
    }

    @Override  // androidx.fragment.app.J
    public void onCreateContextMenu(ContextMenu contextMenu0, View view0, ContextMenu.ContextMenuInfo contextMenu$ContextMenuInfo0) {
        kotlin.jvm.internal.A.checkNotNullParameter(contextMenu0, "menu");
        kotlin.jvm.internal.A.checkNotNullParameter(view0, "v");
        super.onCreateContextMenu(contextMenu0, view0, contextMenu$ContextMenuInfo0);
        F0 f00 = this.v;
        F0 f01 = null;
        if(f00 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            f00 = null;
        }
        if(f00.commentWriter.isShown()) {
            return;
        }
        O o0 = this.requireActivity();
        kotlin.jvm.internal.A.checkNotNullExpressionValue(o0, "requireActivity(...)");
        U8.c c0 = U8.c.Companion.getInstance(o0);
        F0 f02 = this.v;
        if(f02 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            f01 = f02;
        }
        CafeWebView cafeWebView0 = f01.wvPost.getWebView();
        U0 u00 = (U0)((i)this.o().getPostInfoFlow()).getValue();
        c0.download(cafeWebView0, (u00 == null ? true : u00.getCopyAllowed()));
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        kotlin.jvm.internal.A.checkNotNullParameter(layoutInflater0, "inflater");
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        F0 f00 = null;
        if(this.v == null) {
            F0 f01 = F0.inflate(layoutInflater0);
            kotlin.jvm.internal.A.checkNotNullExpressionValue(f01, "inflate(...)");
            this.v = f01;
            if(f01 == null) {
                kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
                f01 = null;
            }
            OtablePostJavascriptInterface otablePostJavascriptInterface0 = new OtablePostJavascriptInterface(this, this.A);
            f01.wvPost.addJavascriptInterface(otablePostJavascriptInterface0, "CAFE_APP");
        }
        ((OtableCommentWriterViewDelegator)this.w.getValue()).lazyInit();
        F0 f02 = this.v;
        if(f02 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            f00 = f02;
        }
        View view0 = f00.getRoot();
        kotlin.jvm.internal.A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.comment.x
    public void onCreatedComment(net.daum.android.cafe.v5.presentation.screen.otable.comment.a a0) {
        kotlin.jvm.internal.A.checkNotNullParameter(a0, "data");
        this.o().requestComments(a0.getOtableComment().getCommentId());
        this.o().updateLatestCommentid(a0.getOtableComment());
        if(a0.getOtableComment().isParentComment()) {
            this.o().setPreviousLatestCommentId(new LastReadCommentId(a0.getOtableComment().getCommentId(), false, 2, null));
        }
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.comment.x
    public void onDeletedComment(OtableRequestCommentId otableRequestCommentId0) {
        kotlin.jvm.internal.A.checkNotNullParameter(otableRequestCommentId0, "commentId");
        OtablePostViewModel.requestComments$default(this.o(), null, 1, null);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onPause() {
        super.onPause();
        F0 f00 = this.v;
        if(f00 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            f00 = null;
        }
        f00.wvPost.pauseWebView();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onResume() {
        super.onResume();
        F0 f00 = this.v;
        if(f00 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            f00 = null;
        }
        f00.wvPost.resumeWebView();
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.comment.x
    public void onUpdatedComment(OtablePostComment otablePostComment0, boolean z) {
        kotlin.jvm.internal.A.checkNotNullParameter(otablePostComment0, "comment");
        String s = otablePostComment0.getCommentsString();
        F0 f00 = this.v;
        if(f00 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            f00 = null;
        }
        f00.wvPost.loadScript("commentRenderer.renderComment(" + s + ", " + z + ");");
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        kotlin.jvm.internal.A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        F0 f00 = this.v;
        F0 f01 = null;
        if(f00 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            f00 = null;
        }
        F0 f02 = this.v;
        if(f02 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            f02 = null;
        }
        CafeWebContentView cafeWebContentView0 = f02.wvPost;
        F0 f03 = this.v;
        if(f03 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            f03 = null;
        }
        cafeWebContentView0.setWebChromeClient(new net.daum.android.cafe.v5.presentation.screen.otable.post.J(this, f03));
        F0 f04 = this.v;
        if(f04 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            f04 = null;
        }
        K k0 = new K(this);
        f04.wvPost.setWebViewClient(k0);
        F0 f05 = this.v;
        if(f05 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            f05 = null;
        }
        this.registerForContextMenu(f05.wvPost);
        F0 f06 = this.v;
        if(f06 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            f06 = null;
        }
        WebSettings webSettings0 = f06.wvPost.getSettings();
        String s = String.format("%s aCafe/%s OS(Android %s)", Arrays.copyOf(new Object[]{webSettings0.getUserAgentString(), "6.5.1", Build.VERSION.RELEASE}, 3));
        kotlin.jvm.internal.A.checkNotNullExpressionValue(s, "format(...)");
        webSettings0.setUserAgentString(s);
        F0 f07 = this.v;
        if(f07 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            f07 = null;
        }
        net.daum.android.cafe.v5.presentation.screen.otable.post.A a0 = new net.daum.android.cafe.v5.presentation.screen.otable.post.A(this, 0);
        f07.wvPost.setOnTouchUpListener(a0);
        f00.naviBar.setTemplate(NavigationBarTemplate.OTABLE_POST);
        OtableSimplified otableSimplified0 = this.n().getTable();
        Context context0 = this.requireContext();
        kotlin.jvm.internal.A.checkNotNullExpressionValue(context0, "requireContext(...)");
        this.r(otableSimplified0.tableName(context0));
        B b0 = new B(this, 0);
        f00.swipeRefreshLayout.setOnRefreshListener(b0);
        kotlin.jvm.internal.A.checkNotNullExpressionValue(f00.swipeRefreshLayout, "swipeRefreshLayout");
        f00.wvPost.setParentSwipeRefreshLayout(f00.swipeRefreshLayout);
        O o0 = this.getActivity();
        OtableActivity otableActivity0 = o0 instanceof OtableActivity ? ((OtableActivity)o0) : null;
        if(otableActivity0 != null) {
            I0 i00 = otableActivity0.getSelectProfileResultListener();
            if(i00 != null) {
                this.getParentFragmentManager().setFragmentResultListener("OCAFE_PROFILE_SELECT_REQUEST_KEY", this, i00);
            }
        }
        androidx.fragment.app.Y.setFragmentResultListener(this, "ADD_SHOT_COMPLETED", new net.daum.android.cafe.v5.presentation.screen.otable.post.f(this, 1));
        F0 f08 = this.v;
        if(f08 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            f08 = null;
        }
        net.daum.android.cafe.v5.presentation.screen.otable.post.x x0 = new net.daum.android.cafe.v5.presentation.screen.otable.post.x(this);
        f08.naviBar.setMenuClickListener(x0);
        B b1 = new B(this, 1);
        f08.naviBar.setTitleClickListener(b1);
        C c0 = new C(this);
        f08.errorLayout.setOnButtonClickListener(c0);
        F0 f09 = this.v;
        if(f09 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            f09 = null;
        }
        FlowKt.launchWithLifecycle$default(((OtableWriteCommentViewModel)this.u.getValue(this, OtablePostFragment.D[2])).getShowAlertMessageEvent(), this, null, new OtablePostFragment.observeViewModel.1(f09, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.o().isNightMode(), this, null, new OtablePostFragment.observeViewModel.2(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.o().getUpdateCommentEvent(), this, null, new OtablePostFragment.observeViewModel.3(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.o().getCommentsFlow(), this, null, new OtablePostFragment.observeViewModel.4(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.o().getUnRecommendToggleEvent(), this, null, new OtablePostFragment.observeViewModel.5(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.o().getOpenCommentWriterEvent(), this, null, new OtablePostFragment.observeViewModel.6(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.o().getOtablePostDeletedEvent(), this, null, new OtablePostFragment.observeViewModel.7(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.o().getReportEvent(), this, null, new OtablePostFragment.observeViewModel.8(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.o().getErrorLayoutStatusFlow(), this, null, new OtablePostFragment.observeViewModel.9(f09, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.o().getPostInfoFlow(), this, null, new OtablePostFragment.observeViewModel.10(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.o().getPageTypeEvent(), this, null, new OtablePostFragment.observeViewModel.11(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.o().getShowFavoriteGuidePopupEvent(), this, null, new OtablePostFragment.observeViewModel.12(f09, this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.o().getUiState(), this, null, new OtablePostFragment.observeViewModel.13(this, null), 2, null);
        r r0 = this.getProfileUpdateEventBus().getEvents();
        androidx.lifecycle.y y0 = this.getLifecycle();
        kotlin.jvm.internal.A.checkNotNullExpressionValue(y0, "<get-lifecycle>(...)");
        FlowKt.launchWithLifecycle$default(r0, y0, null, new OtablePostFragment.observeViewModel.14(this, null), 2, null);
        F0 f010 = this.v;
        if(f010 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            f010 = null;
        }
        f010.tabBar.disposeComposition();
        F0 f011 = this.v;
        if(f011 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            f01 = f011;
        }
        MainTabBarController mainTabBarController0 = this.getMainTabBarController();
        androidx.compose.runtime.internal.a a1 = b.composableLambdaInstance(1014296045, true, new D(this));
        f01.tabBar.setContent(mainTabBarController0, a1);
    }

    public static void p(OtablePostFragment otablePostFragment0, String s, CommentSortType commentSortType0, int v) {
        if((v & 1) != 0) {
            s = null;
        }
        if((v & 2) != 0) {
            commentSortType0 = CommentSortType.OLDEST;
        }
        otablePostFragment0.getClass();
        NavController navController0 = g.findNavController(otablePostFragment0);
        int v1 = T0.action_otablePostFragment_to_otableCommentsFragment;
        String s1 = otablePostFragment0.o().getPostId();
        String s2 = otablePostFragment0.o().getPreviousLatestCommentId().getValueAndClear();
        net.daum.android.cafe.extension.K.navigateSafely$default(navController0, v1, OtableCommentsFragment.Companion.bundle(s1, s, s2, commentSortType0), null, 4, null);
    }

    public final void q(String s) {
        F0 f00 = this.v;
        if(f00 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            f00 = null;
        }
        f00.wvPost.loadScript("commentRenderer.scrollTo(\"" + s + "\");");
    }

    public final void r(String s) {
        F0 f00 = this.v;
        F0 f01 = null;
        if(f00 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            f00 = null;
        }
        f00.naviBar.setTitleText(s);
        if(s.length() > 0) {
            F0 f02 = this.v;
            if(f02 == null) {
                kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            }
            else {
                f01 = f02;
            }
            f01.naviBar.showTitleTextLeftDrawable();
            return;
        }
        F0 f03 = this.v;
        if(f03 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            f01 = f03;
        }
        f01.naviBar.hideTitleTextLeftDrawable();
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.comment.x
    public void refresh() {
        OtablePostViewModel.loadPost$default(this.o(), false, false, 2, null);
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.Q
    public String requirePostId(OtableBaseFragment otableBaseFragment0) {
        return Q.super.requirePostId(otableBaseFragment0);
    }

    public final void s(boolean z) {
        NavController navController0 = g.findNavController(this);
        int v = z ? T0.action_otablePostFragment_to_otableHomeFragment_keep_backstack : T0.action_otablePostFragment_to_otableHomeFragment;
        OtableHome otableHome0 = this.n().requireOtableHome();
        net.daum.android.cafe.extension.K.navigateSafely$default(navController0, v, OtableHomeFragment.Companion.bundle(otableHome0), null, 4, null);
    }

    public final void setFactory(A a0) {
        kotlin.jvm.internal.A.checkNotNullParameter(a0, "<set-?>");
        this.factory = a0;
    }

    public final void setMainTabBarController(MainTabBarController mainTabBarController0) {
        kotlin.jvm.internal.A.checkNotNullParameter(mainTabBarController0, "<set-?>");
        this.mainTabBarController = mainTabBarController0;
    }

    public final void setOtableEventBus(c c0) {
        kotlin.jvm.internal.A.checkNotNullParameter(c0, "<set-?>");
        this.otableEventBus = c0;
    }

    public final void setPostUpdateEventBus(Qc.e e0) {
        kotlin.jvm.internal.A.checkNotNullParameter(e0, "<set-?>");
        this.postUpdateEventBus = e0;
    }

    public final void setProfileUpdateEventBus(j j0) {
        kotlin.jvm.internal.A.checkNotNullParameter(j0, "<set-?>");
        this.profileUpdateEventBus = j0;
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.comment.x
    public void showTabBar() {
        this.o().setBottomTabBarVisible(true);
    }
}

