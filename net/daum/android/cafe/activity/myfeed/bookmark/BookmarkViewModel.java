package net.daum.android.cafe.activity.myfeed.bookmark;

import A7.b;
import A7.g;
import D9.q;
import U7.p;
import android.net.Uri;
import android.os.Parcelable;
import androidx.lifecycle.X;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.collections.S0;
import kotlin.collections.T0;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.l;
import ma.d;
import net.daum.android.cafe.activity.cafe.CafeFragmentType;
import net.daum.android.cafe.activity.myfeed.event.TabBar;
import net.daum.android.cafe.activity.myfeed.o;
import net.daum.android.cafe.activity.myfeed.state.LoadingStatus;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.feature.login.domain.repository.LoginRepositoryKt;
import net.daum.android.cafe.feature.login.domain.repository.a;
import net.daum.android.cafe.model.CafeInitialData;
import net.daum.android.cafe.model.bookmark.Bookmark;
import net.daum.android.cafe.model.bookmark.TagBookmark;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.i;
import net.daum.android.cafe.v5.presentation.base.t;
import zc.c;

@Metadata(d1 = {"\u0000\u00F6\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u001D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u0004B\u0019\b\u0007\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u00A2\u0006\u0004\b\t\u0010\nJ\u0012\u0010I\u001A\u00020J2\n\b\u0002\u0010K\u001A\u0004\u0018\u00010(J\u0006\u0010L\u001A\u00020JJ\b\u0010M\u001A\u00020NH\u0002J\u001C\u0010O\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0\'0&2\u0006\u0010P\u001A\u00020NH\u0002J$\u0010Q\u001A\u00020J2\u001C\b\u0002\u0010R\u001A\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\'\u0012\u0004\u0012\u00020N\u0018\u00010SJ:\u0010T\u001A\u00020J2\u0006\u0010U\u001A\u00020:2\u0006\u0010V\u001A\u00020N2\u0010\b\u0002\u0010W\u001A\n\u0012\u0004\u0012\u00020Y\u0018\u00010X2\u0010\b\u0002\u0010Z\u001A\n\u0012\u0004\u0012\u00020[\u0018\u00010XJ\u0006\u0010\\\u001A\u00020JJ\u0006\u0010]\u001A\u00020JJ\u001E\u0010^\u001A\u00020J2\u0006\u0010U\u001A\u00020:2\f\u0010_\u001A\b\u0012\u0004\u0012\u00020.0\'H\u0002J$\u0010`\u001A\u00020J2\f\u0010a\u001A\b\u0012\u0004\u0012\u00020:092\f\u0010_\u001A\b\u0012\u0004\u0012\u00020.0\'H\u0002J\u000E\u0010b\u001A\u00020J2\u0006\u0010c\u001A\u00020.J\u0018\u0010d\u001A\u00020J2\u0006\u0010e\u001A\u0002032\b\b\u0002\u0010P\u001A\u00020NJ\u0010\u0010f\u001A\u00020J2\u0006\u0010c\u001A\u00020.H\u0002J\u000E\u0010g\u001A\u00020J2\u0006\u0010c\u001A\u00020.J\u0018\u0010h\u001A\u00020J2\u0006\u0010i\u001A\u0002032\b\b\u0002\u0010P\u001A\u00020NJ\u0006\u0010j\u001A\u00020NJ\u0006\u0010k\u001A\u00020NJ\u0006\u0010l\u001A\u00020JJ\u0006\u0010m\u001A\u00020JJ\u0006\u0010n\u001A\u00020JJ\u0006\u0010o\u001A\u00020NJ\u0006\u0010p\u001A\u00020JJ\u0018\u0010q\u001A\u00020J2\u0006\u0010e\u001A\u0002032\b\b\u0002\u0010P\u001A\u00020NJ\u0006\u0010r\u001A\u00020JJ\u0010\u0010s\u001A\u00020J2\b\u0010t\u001A\u0004\u0018\u00010(J\u0018\u0010u\u001A\u00020J2\u0006\u0010e\u001A\u0002032\b\b\u0002\u0010P\u001A\u00020NJ\u000E\u0010v\u001A\u00020J2\u0006\u0010w\u001A\u00020>J\u000E\u0010x\u001A\u00020y2\u0006\u0010z\u001A\u00020{J\u000E\u0010|\u001A\u00020y2\u0006\u0010}\u001A\u00020NR\u000E\u0010\u0005\u001A\u00020\u0006X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u000B\u001A\u00020\fX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0017\u0010\r\u001A\b\u0012\u0004\u0012\u00020\u000F0\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001A\b\u0012\u0004\u0012\u00020\u00130\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0011R\u0017\u0010\u0015\u001A\b\u0012\u0004\u0012\u00020\u00160\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0011R\u0017\u0010\u0018\u001A\b\u0012\u0004\u0012\u00020\u00190\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u0011R\u0017\u0010\u001B\u001A\b\u0012\u0004\u0012\u00020\u001C0\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u0011R)\u0010\u001E\u001A\u001A\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0\u001F0\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\u0011R\u0017\u0010\"\u001A\b\u0012\u0004\u0012\u00020#0\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010\u0011R\u001D\u0010%\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\'0&\u00A2\u0006\b\n\u0000\u001A\u0004\b)\u0010*R\u0019\u0010+\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010(0&\u00A2\u0006\b\n\u0000\u001A\u0004\b,\u0010*R\u001D\u0010-\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0\'0&\u00A2\u0006\b\n\u0000\u001A\u0004\b/\u0010*R\u001D\u00100\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0\'0&\u00A2\u0006\b\n\u0000\u001A\u0004\b1\u0010*R\u0017\u00102\u001A\b\u0012\u0004\u0012\u0002030&\u00A2\u0006\b\n\u0000\u001A\u0004\b4\u0010*R\u0017\u00105\u001A\b\u0012\u0004\u0012\u0002060&\u00A2\u0006\b\n\u0000\u001A\u0004\b7\u0010*R\u001D\u00108\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020:090&\u00A2\u0006\b\n\u0000\u001A\u0004\b;\u0010*R\u0019\u0010<\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010>0=\u00A2\u0006\b\n\u0000\u001A\u0004\b?\u0010@R\u0017\u0010A\u001A\b\u0012\u0004\u0012\u00020B0=\u00A2\u0006\b\n\u0000\u001A\u0004\bC\u0010@R\u0017\u0010D\u001A\b\u0012\u0004\u0012\u00020F0E\u00A2\u0006\b\n\u0000\u001A\u0004\bG\u0010H\u00A8\u0006~"}, d2 = {"Lnet/daum/android/cafe/activity/myfeed/bookmark/BookmarkViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "loginRepository", "Lnet/daum/android/cafe/feature/login/domain/repository/LoginRepository;", "eventFeature", "Lnet/daum/android/cafe/activity/myfeed/MyFeedEventFeature;", "<init>", "(Lnet/daum/android/cafe/feature/login/domain/repository/LoginRepository;Lnet/daum/android/cafe/activity/myfeed/MyFeedEventFeature;)V", "repository", "Lnet/daum/android/cafe/activity/myfeed/bookmark/repository/BookmarkRepository;", "loadingIndicatorEvent", "Lnet/daum/android/cafe/livedata/SingleLiveEvent;", "Lnet/daum/android/cafe/activity/myfeed/state/LoadingStatus;", "getLoadingIndicatorEvent", "()Lnet/daum/android/cafe/livedata/SingleLiveEvent;", "requestUserConfirm", "Lnet/daum/android/cafe/activity/myfeed/bookmark/ConfirmType;", "getRequestUserConfirm", "pinApiSuccessEvent", "Lnet/daum/android/cafe/activity/myfeed/bookmark/PinApiSuccess;", "getPinApiSuccessEvent", "deleteApiSuccessEvent", "Lnet/daum/android/cafe/activity/myfeed/bookmark/DeleteApiSuccess;", "getDeleteApiSuccessEvent", "actionFailureEvent", "Lnet/daum/android/cafe/activity/myfeed/bookmark/ActionFailure;", "getActionFailureEvent", "showArticleEvent", "Lkotlin/Triple;", "", "getShowArticleEvent", "moreBtnClickedEvent", "", "getMoreBtnClickedEvent", "tags", "Landroidx/lifecycle/MutableLiveData;", "", "Lnet/daum/android/cafe/model/bookmark/TagBookmark;", "getTags", "()Landroidx/lifecycle/MutableLiveData;", "selectedTag", "getSelectedTag", "pinedBookmarks", "Lnet/daum/android/cafe/model/bookmark/Bookmark;", "getPinedBookmarks", "bookmarks", "getBookmarks", "totalCount", "", "getTotalCount", "mode", "Lnet/daum/android/cafe/activity/myfeed/bookmark/Mode;", "getMode", "selectedIds", "", "", "getSelectedIds", "scrollState", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "Landroid/os/Parcelable;", "getScrollState", "()Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "bottomBarState", "Lnet/daum/android/cafe/activity/myfeed/bookmark/BookmarkBottomBarState;", "getBottomBarState", "event", "Lkotlinx/coroutines/flow/Flow;", "Lnet/daum/android/cafe/activity/myfeed/MyFeedEvent;", "getEvent", "()Lkotlinx/coroutines/flow/Flow;", "loadInit", "", "tag", "loadMore", "hasMoreBookmarks", "", "getBookmarkByPosition", "isPined", "loadTags", "callback", "Lio/reactivex/functions/BiConsumer;", "deleteBookmark", "id", "hasTag", "successCallback", "Lio/reactivex/functions/Consumer;", "Lnet/daum/android/cafe/model/RequestResult;", "failureCallback", "", "onClickRemoveAllInvalidItems", "onClickReleaseSelectedItems", "removeBookmark", "calculatedList", "removeBookmarks", "ids", "updateBookmark", "bookmark", "onClickItem", "adapterPosition", "openArticle", "select", "onClickBtnPin", "pinedAdapterPosition", "changeListMode", "changeEditMode", "reloadAllData", "reloadFirstPage", "clearSelectedIds", "isTagsEmpty", "onClickedMoreBtn", "onLongClickItem", "onClickScrollTop", "onClickTag", "tagBookmark", "onClickBtnDelete", "saveScrollState", "state", "attachTabBar", "Lkotlinx/coroutines/Job;", "tabBar", "Lnet/daum/android/cafe/activity/myfeed/event/TabBar;", "enableEditTabBarButton", "clearEnabled", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class BookmarkViewModel extends CafeStateViewModel {
    public static final int $stable = 8;
    public final X A;
    public final X B;
    public final X C;
    public final X D;
    public final X E;
    public final X F;
    public final X G;
    public final t H;
    public final t I;
    public final C J;
    public final a r;
    public final d s;
    public final ac.d t;
    public final ac.d u;
    public final ac.d v;
    public final ac.d w;
    public final ac.d x;
    public final ac.d y;
    public final ac.d z;

    public BookmarkViewModel(a a0, o o0) {
        A.checkNotNullParameter(a0, "loginRepository");
        A.checkNotNullParameter(o0, "eventFeature");
        super(null, 1, null);
        this.r = a0;
        this.s = new d();
        this.t = new ac.d();
        this.u = new ac.d();
        this.v = new ac.d();
        this.w = new ac.d();
        this.x = new ac.d();
        this.y = new ac.d();
        this.z = new ac.d();
        this.A = new X(h0.emptyList());
        this.B = new X(null);
        this.C = new X();
        this.D = new X();
        this.E = new X(-1);
        this.F = new X(Mode.List);
        this.G = new X(T0.emptySet());
        this.H = CafeFlow.Companion.stateFlow();
        net.daum.android.cafe.activity.myfeed.bookmark.a a1 = new net.daum.android.cafe.activity.myfeed.bookmark.a(null, false, 3, null);
        this.I = CafeFlow.Companion.stateFlow(a1);
        this.J = new C(o0.getEventBus().getEvents());
        l.launch$default(this.getScope(), null, null, new p(null) {
            int label;

            {
                BookmarkViewModel.this = bookmarkViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.myfeed.bookmark.BookmarkViewModel.1(BookmarkViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.myfeed.bookmark.BookmarkViewModel.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        e e0 = new e(BookmarkViewModel.this, 6);
                        this.label = 1;
                        return LoginRepositoryKt.observeState(BookmarkViewModel.access$getLoginRepository$p(BookmarkViewModel.this), e0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }

            private static final L invokeSuspend$lambda$0(BookmarkViewModel bookmarkViewModel0) {
                bookmarkViewModel0.reloadAllData();
                return L.INSTANCE;
            }
        }, 3, null);
    }

    public static final a access$getLoginRepository$p(BookmarkViewModel bookmarkViewModel0) {
        return bookmarkViewModel0.r;
    }

    public final N0 attachTabBar(TabBar tabBar0) {
        A.checkNotNullParameter(tabBar0, "tabBar");
        return CafeStateViewModel.launch$default(this, null, new p(tabBar0, null) {
            final TabBar $tabBar;
            int label;

            {
                BookmarkViewModel.this = bookmarkViewModel0;
                this.$tabBar = tabBar0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.myfeed.bookmark.BookmarkViewModel.attachTabBar.1(BookmarkViewModel.this, this.$tabBar, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.myfeed.bookmark.BookmarkViewModel.attachTabBar.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        net.daum.android.cafe.activity.myfeed.bookmark.a a0 = new net.daum.android.cafe.activity.myfeed.bookmark.a(this.$tabBar, false, 2, null);
                        this.label = 1;
                        return BookmarkViewModel.this.emit(BookmarkViewModel.this.getBottomBarState(), a0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public final boolean changeEditMode() {
        X x0 = this.F;
        if(x0.getValue() == Mode.List) {
            x0.postValue(Mode.Edit);
            return true;
        }
        return false;
    }

    public final boolean changeListMode() {
        X x0 = this.F;
        if(x0.getValue() == Mode.Edit) {
            x0.postValue(Mode.List);
            return true;
        }
        return false;
    }

    public final void clearSelectedIds() {
        this.G.postValue(T0.emptySet());
    }

    public final void deleteBookmark(long v, boolean z, g g0, g g1) {
        z z1 = new z(z, this, v, g0);
        if(g1 == null) {
            return;
        }
        this.s.deleteBookmark(v, z1, g1);
    }

    public static void deleteBookmark$default(BookmarkViewModel bookmarkViewModel0, long v, boolean z, g g0, g g1, int v1, Object object0) {
        bookmarkViewModel0.deleteBookmark(v, z, ((v1 & 4) == 0 ? g0 : null), ((v1 & 8) == 0 ? g1 : null));
    }

    public final N0 enableEditTabBarButton(boolean z) {
        return CafeStateViewModel.launch$default(this, null, new p(z, null) {
            final boolean $clearEnabled;
            int label;

            {
                BookmarkViewModel.this = bookmarkViewModel0;
                this.$clearEnabled = z;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.myfeed.bookmark.BookmarkViewModel.enableEditTabBarButton.1(BookmarkViewModel.this, this.$clearEnabled, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.myfeed.bookmark.BookmarkViewModel.enableEditTabBarButton.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        net.daum.android.cafe.activity.myfeed.bookmark.a a0 = net.daum.android.cafe.activity.myfeed.bookmark.a.copy$default(((net.daum.android.cafe.activity.myfeed.bookmark.a)((i)BookmarkViewModel.this.getBottomBarState()).getValue()), null, this.$clearEnabled, 1, null);
                        this.label = 1;
                        return BookmarkViewModel.this.emit(BookmarkViewModel.this.getBottomBarState(), a0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public final ac.d getActionFailureEvent() {
        return this.x;
    }

    public final X getBookmarks() {
        return this.D;
    }

    public final t getBottomBarState() {
        return this.I;
    }

    public final ac.d getDeleteApiSuccessEvent() {
        return this.w;
    }

    public final h getEvent() {
        return this.J;
    }

    public final ac.d getLoadingIndicatorEvent() {
        return this.t;
    }

    public final X getMode() {
        return this.F;
    }

    public final ac.d getMoreBtnClickedEvent() {
        return this.z;
    }

    public final ac.d getPinApiSuccessEvent() {
        return this.v;
    }

    public final X getPinedBookmarks() {
        return this.C;
    }

    public final ac.d getRequestUserConfirm() {
        return this.u;
    }

    public final t getScrollState() {
        return this.H;
    }

    public final X getSelectedIds() {
        return this.G;
    }

    public final X getSelectedTag() {
        return this.B;
    }

    public final ac.d getShowArticleEvent() {
        return this.y;
    }

    public final X getTags() {
        return this.A;
    }

    public final X getTotalCount() {
        return this.E;
    }

    public final boolean isTagsEmpty() {
        List list0 = (List)this.A.getValue();
        return list0 != null && list0.isEmpty();
    }

    public final void loadInit(TagBookmark tagBookmark0) {
        this.t.postValue(LoadingStatus.LoadInit);
        q q0 = new q(20, this, tagBookmark0);
        y y0 = new y(this, 6);
        this.s.getBookmarks((tagBookmark0 == null ? null : tagBookmark0.getId()), q0, y0, true);
    }

    public static void loadInit$default(BookmarkViewModel bookmarkViewModel0, TagBookmark tagBookmark0, int v, Object object0) {
        if((v & 1) != 0) {
            tagBookmark0 = null;
        }
        bookmarkViewModel0.loadInit(tagBookmark0);
    }

    public final void loadMore() {
        List list0 = (List)this.D.getValue();
        int v = 0;
        int v1 = list0 == null ? 0 : list0.size();
        Integer integer0 = (Integer)this.E.getValue();
        if(integer0 != null) {
            v = (int)integer0;
        }
        if(v1 < v && this.s.getBookmarksIsIdle()) {
            this.t.postValue(LoadingStatus.LoadMore);
            y y0 = new y(this, 1);
            y y1 = new y(this, 2);
            d.getBookmarks$default(this.s, null, y0, y1, false, 9, null);
        }
    }

    public final void loadTags(b b0) {
        q q0 = new q(19, this, b0);
        Bd.d d0 = new Bd.d(5);
        this.s.getTags(q0, d0);
    }

    public static void loadTags$default(BookmarkViewModel bookmarkViewModel0, b b0, int v, Object object0) {
        if((v & 1) != 0) {
            b0 = null;
        }
        bookmarkViewModel0.loadTags(b0);
    }

    public final void onClickBtnDelete(int v, boolean z) {
        List list0 = (List)(z ? this.C : this.D).getValue();
        if(list0 != null) {
            Bookmark bookmark0 = (Bookmark)list0.get(v);
            ConfirmType.ReleaseBtn.setTarget(bookmark0);
            this.u.postValue(ConfirmType.ReleaseBtn);
        }
    }

    public static void onClickBtnDelete$default(BookmarkViewModel bookmarkViewModel0, int v, boolean z, int v1, Object object0) {
        if((v1 & 2) != 0) {
            z = false;
        }
        bookmarkViewModel0.onClickBtnDelete(v, z);
    }

    public final void onClickBtnPin(int v, boolean z) {
        X x0 = this.C;
        List list0 = (List)(z ? x0 : this.D).getValue();
        if(list0 != null) {
            Bookmark bookmark0 = (Bookmark)list0.get(v);
            if(bookmark0 != null) {
                List list1 = (List)x0.getValue();
                d d0 = this.s;
                if(list1 != null && (!(list1 instanceof Collection) || !list1.isEmpty())) {
                    for(Object object0: list1) {
                        if(A.areEqual(((Bookmark)object0).getId(), bookmark0.getId())) {
                            net.daum.android.cafe.external.tiara.t.click$default(Section.top, Page.my_feed, Layer.unpin_btn, null, null, null, 56, null);
                            Long long0 = bookmark0.getId();
                            A.checkNotNullExpressionValue(long0, "getId(...)");
                            d0.removePins(long0.longValue(), new net.daum.android.cafe.activity.myfeed.bookmark.A(this, bookmark0, 0), new y(this, 7));
                            return;
                        }
                        if(false) {
                            break;
                        }
                    }
                }
                net.daum.android.cafe.external.tiara.t.click$default(Section.top, Page.my_feed, Layer.pin_btn, null, null, null, 56, null);
                Long long1 = bookmark0.getId();
                A.checkNotNullExpressionValue(long1, "getId(...)");
                d0.addPins(long1.longValue(), new net.daum.android.cafe.activity.myfeed.bookmark.A(this, bookmark0, 1), new y(this, 0));
            }
        }
    }

    public static void onClickBtnPin$default(BookmarkViewModel bookmarkViewModel0, int v, boolean z, int v1, Object object0) {
        if((v1 & 2) != 0) {
            z = false;
        }
        bookmarkViewModel0.onClickBtnPin(v, z);
    }

    public final void onClickItem(int v, boolean z) {
        List list0 = (List)(z ? this.C : this.D).getValue();
        if(list0 != null) {
            Bookmark bookmark0 = (Bookmark)list0.get(v);
            if(bookmark0 != null) {
                Mode mode0 = (Mode)this.F.getValue();
                switch((mode0 == null ? -1 : B.$EnumSwitchMapping$0[mode0.ordinal()])) {
                    case 1: {
                        String s = bookmark0.getPermLink();
                        A.checkNotNullExpressionValue(s, "getPermLink(...)");
                        String s1 = bookmark0.getTitle();
                        A.checkNotNullExpressionValue(s1, "getTitle(...)");
                        net.daum.android.cafe.external.tiara.i i0 = new net.daum.android.cafe.external.tiara.i(s, s1);
                        net.daum.android.cafe.external.tiara.t.click(Section.top, Page.my_feed, Layer.bookmark_article_title, i0);
                        if(bookmark0.isDeleted()) {
                            ConfirmType.DeletedArticleClicked.setTarget(bookmark0);
                            this.u.postValue(ConfirmType.DeletedArticleClicked);
                            return;
                        }
                        CafeInitialData cafeInitialData0 = new c(Uri.parse(bookmark0.getPermLink())).getCafeInitData();
                        if(cafeInitialData0.getType() == CafeFragmentType.ARTICLE_FROM_SCHEME) {
                            Triple triple0 = new Triple(cafeInitialData0.getGrpCode(), cafeInitialData0.getFldId(), cafeInitialData0.getDataId());
                            this.y.postValue(triple0);
                        }
                        break;
                    }
                    case 2: {
                        this.select(bookmark0);
                    }
                }
            }
        }
    }

    public static void onClickItem$default(BookmarkViewModel bookmarkViewModel0, int v, boolean z, int v1, Object object0) {
        if((v1 & 2) != 0) {
            z = false;
        }
        bookmarkViewModel0.onClickItem(v, z);
    }

    public final void onClickReleaseSelectedItems() {
        X x0 = this.G;
        if(x0.getValue() != null && this.D.getValue() != null) {
            Object object0 = x0.getValue();
            A.checkNotNull(object0);
            if(((Set)object0).isEmpty()) {
                this.x.postValue(ActionFailure.NotFoundSelectedItem);
                return;
            }
            List list0 = s0.toList(((Set)object0));
            q q0 = new q(18, this, ((Set)object0));
            y y0 = new y(this, 5);
            this.s.deleteBookmarks(list0, q0, y0);
        }
    }

    public final void onClickRemoveAllInvalidItems() {
        net.daum.android.cafe.external.tiara.t.click$default(Section.top, Page.my_feed, Layer.cleaning_btn, null, null, null, 56, null);
        y y0 = new y(this, 3);
        y y1 = new y(this, 4);
        this.s.deleteBookmarksArticleDeleted(y0, y1);
    }

    public final void onClickScrollTop() {
        net.daum.android.cafe.external.tiara.t.click$default(Section.top, Page.my_feed, Layer.top_btn_3, null, null, null, 56, null);
    }

    public final void onClickTag(TagBookmark tagBookmark0) {
        if(tagBookmark0 != null && tagBookmark0.getId() == -1) {
            net.daum.android.cafe.external.tiara.t.click$default(Section.top, Page.my_feed, Layer.no_tag_btn, null, null, null, 56, null);
        }
        this.loadInit(tagBookmark0);
    }

    public final void onClickedMoreBtn() {
        this.z.call();
    }

    public final void onLongClickItem(int v, boolean z) {
        X x0 = this.F;
        if(x0.getValue() == Mode.List) {
            x0.postValue(Mode.Edit);
            List list0 = (List)(z ? this.C : this.D).getValue();
            if(list0 != null) {
                Set set0 = S0.setOf(((Bookmark)list0.get(v)).getId());
                this.G.postValue(set0);
            }
        }
    }

    public static void onLongClickItem$default(BookmarkViewModel bookmarkViewModel0, int v, boolean z, int v1, Object object0) {
        if((v1 & 2) != 0) {
            z = false;
        }
        bookmarkViewModel0.onLongClickItem(v, z);
    }

    public final void reloadAllData() {
        BookmarkViewModel.loadInit$default(this, null, 1, null);
        BookmarkViewModel.loadTags$default(this, null, 1, null);
    }

    public final void reloadFirstPage() {
        this.loadInit(((TagBookmark)this.B.getValue()));
    }

    public final void saveScrollState(Parcelable parcelable0) {
        A.checkNotNullParameter(parcelable0, "state");
        this.tryEmit(this.H, parcelable0);
    }

    public final void select(Bookmark bookmark0) {
        A.checkNotNullParameter(bookmark0, "bookmark");
        if(this.D.getValue() != null) {
            X x0 = this.G;
            if(x0.getValue() != null) {
                Long long0 = bookmark0.getId();
                Object object0 = x0.getValue();
                A.checkNotNull(object0);
                Set set0 = s0.toMutableSet(((Iterable)object0));
                boolean z = set0.contains(long0);
                if(!z && set0.size() >= 100) {
                    this.x.postValue(ActionFailure.SelectedLimitOver);
                    return;
                }
                if(z) {
                    set0.remove(long0);
                }
                else {
                    A.checkNotNull(long0);
                    set0.add(long0);
                }
                x0.postValue(set0);
            }
        }
    }

    public final void updateBookmark(Bookmark bookmark0) {
        A.checkNotNullParameter(bookmark0, "bookmark");
        X x0 = this.C;
        List list0 = (List)x0.getValue();
        Object object0 = null;
        if(list0 != null) {
            Object object1 = null;
            for(Object object2: list0) {
                if(A.areEqual(bookmark0.getId(), ((Bookmark)object2).getId())) {
                    object1 = object2;
                    break;
                }
            }
            int v = s0.indexOf(list0, ((Bookmark)object1));
            if(v >= 0 && v <= h0.getLastIndex(list0)) {
                List list1 = s0.toMutableList(list0);
                list1.set(v, bookmark0);
                x0.postValue(list1);
            }
        }
        X x1 = this.D;
        List list2 = (List)x1.getValue();
        if(list2 != null) {
            for(Object object3: list2) {
                if(A.areEqual(bookmark0.getId(), ((Bookmark)object3).getId())) {
                    object0 = object3;
                    break;
                }
                if(false) {
                    break;
                }
            }
            if(((Bookmark)object0) != null) {
                int v1 = list2.indexOf(((Bookmark)object0));
                List list3 = s0.toMutableList(list2);
                list3.set(v1, bookmark0);
                x1.postValue(list3);
            }
        }
    }
}

