package net.daum.android.cafe.activity.image;

import C9.g;
import Ib.d0;
import R9.a;
import S9.e;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.widget.RelativeLayout.LayoutParams;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.J;
import androidx.fragment.app.O;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import da.b;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.l;
import kotlin.r;
import kotlin.reflect.z;
import n1.c;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.external.retrofit.v;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.model.Comment;
import net.daum.android.cafe.model.image.ImageViewerItem;
import net.daum.android.cafe.util.i;
import net.daum.android.cafe.util.z0;

@Metadata(d1 = {"\u0000\u008A\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001E\n\u0002\u0010 \n\u0002\b\u0006\b\u0007\u0018\u0000 ]2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001]B\u0007\u00A2\u0006\u0004\b\u0004\u0010\u0005J$\u00100\u001A\u0002012\u0006\u00102\u001A\u0002032\b\u00104\u001A\u0004\u0018\u0001052\b\u00106\u001A\u0004\u0018\u000107H\u0016J\u001A\u00108\u001A\u0002092\u0006\u0010:\u001A\u0002012\b\u00106\u001A\u0004\u0018\u000107H\u0016J\b\u0010;\u001A\u000209H\u0016J\u0010\u0010<\u001A\u0002092\u0006\u0010=\u001A\u00020\u0017H\u0016J\b\u0010>\u001A\u000209H\u0002J\b\u0010?\u001A\u000209H\u0002J\b\u0010@\u001A\u000209H\u0002J\b\u0010A\u001A\u000209H\u0002J\u0010\u0010B\u001A\u0002092\u0006\u0010C\u001A\u00020\u001EH\u0002J\b\u0010D\u001A\u000209H\u0002J\b\u0010E\u001A\u000209H\u0002J\u0010\u0010F\u001A\u0002092\u0006\u0010G\u001A\u00020\u001EH\u0002J\b\u0010H\u001A\u000209H\u0002J\u0010\u0010J\u001A\u0002092\u0006\u0010G\u001A\u00020\u001EH\u0002J\b\u0010K\u001A\u000209H\u0002J\b\u0010L\u001A\u000209H\u0016J\b\u0010M\u001A\u000209H\u0016J\b\u0010N\u001A\u000209H\u0016J\b\u0010O\u001A\u000209H\u0016J\b\u0010P\u001A\u000209H\u0016J\u0010\u0010Q\u001A\u0002092\u0006\u0010R\u001A\u00020\u0017H\u0002J\b\u0010S\u001A\u000209H\u0016J\b\u0010T\u001A\u000209H\u0016J\b\u0010U\u001A\u000209H\u0016J \u0010V\u001A\u00020\u00172\u000E\u0010W\u001A\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010X2\u0006\u0010Y\u001A\u00020\u001EH\u0002J\b\u0010Z\u001A\u000209H\u0002J\b\u0010[\u001A\u000209H\u0002J\b\u0010\\\u001A\u000209H\u0002R\u0014\u0010\u0006\u001A\u00020\u00078BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b\b\u0010\tR\u001B\u0010\n\u001A\u00020\u000B8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u000E\u0010\u000F\u001A\u0004\b\f\u0010\rR\u000E\u0010\u0010\u001A\u00020\u0011X\u0082.\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0012\u001A\u00020\u0013X\u0082.\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001A\u0004\u0018\u00010\u0015X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001A\u00020\u00178BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b\u0016\u0010\u0018R\u000E\u0010\u0019\u001A\u00020\u001AX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u001B\u001A\u0004\u0018\u00010\u001CX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u001D\u001A\u00020\u001EX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u001A\u0010\u001F\u001A\u00020\u0017X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b \u0010\u0018\"\u0004\b!\u0010\"R+\u0010%\u001A\u00020$2\u0006\u0010#\u001A\u00020$8B@BX\u0082\u008E\u0002\u00A2\u0006\u0012\n\u0004\b*\u0010+\u001A\u0004\b&\u0010\'\"\u0004\b(\u0010)R\u0014\u0010,\u001A\u00020-X\u0094\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b.\u0010/R\u0014\u0010I\u001A\u00020\u00178BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\bI\u0010\u0018\u00A8\u0006^"}, d2 = {"Lnet/daum/android/cafe/activity/image/ImageViewerFragment;", "Lnet/daum/android/cafe/activity/CafeBaseFragment;", "Lnet/daum/android/cafe/activity/image/adapter/PhotoViewPagerListener;", "Lnet/daum/android/cafe/activity/image/ImageCommentView$CommentViewEventListener;", "<init>", "()V", "activity", "Lnet/daum/android/cafe/activity/image/ImageViewerActivity;", "getActivity", "()Lnet/daum/android/cafe/activity/image/ImageViewerActivity;", "activityViewModel", "Lnet/daum/android/cafe/activity/image/ImageViewerActivityViewModel;", "getActivityViewModel", "()Lnet/daum/android/cafe/activity/image/ImageViewerActivityViewModel;", "activityViewModel$delegate", "Lkotlin/Lazy;", "navigationBar", "Lnet/daum/android/cafe/activity/image/ImageViewerNavigationBar;", "thumbnailAdapter", "Lnet/daum/android/cafe/activity/image/ThumbnailAdapter;", "selectedComment", "Lnet/daum/android/cafe/model/Comment;", "isCommentMode", "", "()Z", "api", "Lnet/daum/android/cafe/activity/comment/api/CafeCommentsApi;", "targetSubscription", "Lio/reactivex/disposables/Disposable;", "imageviewerTopMargin", "", "hasDisplayCutout", "getHasDisplayCutout", "setHasDisplayCutout", "(Z)V", "<set-?>", "Lnet/daum/android/cafe/databinding/FragmentImageViewerBinding;", "binding", "getBinding", "()Lnet/daum/android/cafe/databinding/FragmentImageViewerBinding;", "setBinding", "(Lnet/daum/android/cafe/databinding/FragmentImageViewerBinding;)V", "binding$delegate", "Lnet/daum/android/cafe/util/AutoClearedValue;", "onBackPressedCallback", "Landroidx/activity/OnBackPressedCallback;", "getOnBackPressedCallback", "()Landroidx/activity/OnBackPressedCallback;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "onDestroyView", "onDoubleTap", "isZoomed", "afterSetContentView", "toggleMenu", "hideMenu", "showMenu", "viewpagerTopMargin", "topMargin", "initCommentView", "initViewPager", "changeComment", "position", "initThumbnail", "isHideThumbnailBar", "onThumbnailClick", "updateTitle", "onSingleTap", "onEnable", "onDisable", "onDragEnd", "onDragStart", "setViewPagerDragEnabled", "isEnabled", "onCollapse", "onExpand", "onClickLanding", "isCommentExistsInList", "lists", "", "targetId", "onLoadStart", "onLoadEnd", "onLoadFail", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ImageViewerFragment extends CafeBaseFragment implements b, d {
    public static final int $stable;
    public static final o Companion;
    public final l h;
    public s i;
    public t j;
    public Comment k;
    public final a l;
    public io.reactivex.disposables.b m;
    public int n;
    public boolean o;
    public final i p;
    public final p q;
    public static final z[] r;

    static {
        ImageViewerFragment.r = new z[]{androidx.compose.ui.contentcapture.a.z(ImageViewerFragment.class, "binding", "getBinding()Lnet/daum/android/cafe/databinding/FragmentImageViewerBinding;", 0)};
        ImageViewerFragment.Companion = new o(null);
        ImageViewerFragment.$stable = 8;
    }

    public ImageViewerFragment() {
        super();
        this.h = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(k.class), new U7.a() {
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

            public final c invoke() {
                U7.a a0 = this.$extrasProducer;
                if(a0 != null) {
                    c c0 = (c)a0.invoke();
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
        this.l = v.getCommentsApi();
        this.p = net.daum.android.cafe.util.k.autoCleared(this);
        this.q = new p(this);
    }

    public static final void access$changeComment(ImageViewerFragment imageViewerFragment0, int v) {
        imageViewerFragment0.l(v);
    }

    public static final k access$getActivityViewModel(ImageViewerFragment imageViewerFragment0) {
        return imageViewerFragment0.n();
    }

    public static final t access$getThumbnailAdapter$p(ImageViewerFragment imageViewerFragment0) {
        return imageViewerFragment0.j;
    }

    public static final void access$toggleMenu(ImageViewerFragment imageViewerFragment0) {
        s s0 = imageViewerFragment0.i;
        if(s0 == null) {
            A.throwUninitializedPropertyAccessException("navigationBar");
            s0 = null;
        }
        if(s0.isShownNavigationBar()) {
            imageViewerFragment0.p();
            return;
        }
        imageViewerFragment0.r();
    }

    public static final void access$updateTitle(ImageViewerFragment imageViewerFragment0) {
        imageViewerFragment0.s();
    }

    public final boolean getHasDisplayCutout() {
        return this.o;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public final androidx.activity.G h() {
        return this.q;
    }

    public final void l(int v) {
        if(this.n().getMode() == Mode.COMMENTS) {
            ImageViewerItem imageViewerItem0 = this.n().getGalleryItem(v);
            Comment comment0 = imageViewerItem0 == null ? null : imageViewerItem0.getComment();
            this.k = comment0;
            if(comment0 != null) {
                this.o().imageCommentView.setComment(comment0);
                return;
            }
            this.f();
        }
    }

    public final ImageViewerActivity m() {
        O o0 = this.requireActivity();
        A.checkNotNull(o0, "null cannot be cast to non-null type net.daum.android.cafe.activity.image.ImageViewerActivity");
        return (ImageViewerActivity)o0;
    }

    public final k n() {
        return (k)this.h.getValue();
    }

    public final d0 o() {
        return (d0)this.p.getValue(this, ImageViewerFragment.r[0]);
    }

    @Override  // net.daum.android.cafe.activity.image.d
    public void onClickLanding() {
        if(this.k == null) {
            return;
        }
        net.daum.android.cafe.external.tiara.t.click$default(Section.image_viewer, Page.image_viewer_page, Layer.to_original_btn, null, null, null, 56, null);
        if(this.n().isFromComment()) {
            if(this.m != null && !this.m.isDisposed()) {
                return;
            }
            String s = this.n().getGrpCode();
            if(s == null) {
                return;
            }
            String s1 = this.n().getFldId();
            if(s1 == null) {
                return;
            }
            String s2 = this.n().getDataId();
            if(s2 == null) {
                return;
            }
            Comment comment0 = this.k;
            A.checkNotNull(comment0);
            int v = comment0.seq;
            this.m = this.l.getTargetExactComments(s, s1, s2, v).map(new e(new bd.a(22), 5)).observeOn(y7.c.mainThread()).doOnSubscribe(new g(new n(this, 2), 19)).doOnSuccess(new g(new n(this, 3), 20)).doOnError(new g(new n(this, 4), 21)).subscribe(new g(new N8.a(this, v, 4), 17), new g(new n(this, 1), 18));
            return;
        }
        this.m().landCommentToArticleView(this.k);
    }

    @Override  // net.daum.android.cafe.activity.image.d
    public void onCollapse() {
        this.o().imageCommentView.setFocusable(false);
        this.q(true);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        d0 d00 = d0.inflate(layoutInflater0);
        A.checkNotNullExpressionValue(d00, "inflate(...)");
        this.p.setValue(this, ImageViewerFragment.r[0], d00);
        View view0 = this.o().getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onDestroyView() {
        if(this.m != null && !this.m.isDisposed()) {
            io.reactivex.disposables.b b0 = this.m;
            if(b0 != null) {
                b0.dispose();
            }
        }
        super.onDestroyView();
    }

    @Override  // da.b
    public void onDisable() {
        this.q(true);
    }

    @Override  // da.b
    public void onDoubleTap(boolean z) {
        CafeBaseFragment.runSafely$default(this, 0L, new U7.l(z, null) {
            final boolean $isZoomed;
            int label;

            {
                ImageViewerFragment.this = imageViewerFragment0;
                this.$isZoomed = z;
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.image.ImageViewerFragment.onDoubleTap.1(ImageViewerFragment.this, this.$isZoomed, d0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((kotlin.coroutines.d)object0));
            }

            public final Object invoke(kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.image.ImageViewerFragment.onDoubleTap.1)this.create(d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                s s0 = ImageViewerFragment.this.i;
                if(s0 == null) {
                    A.throwUninitializedPropertyAccessException("navigationBar");
                    s0 = null;
                }
                boolean z = s0.isShownNavigationBar();
                boolean z1 = this.$isZoomed;
                if(z1 && z) {
                    ImageViewerFragment.this.p();
                    return L.INSTANCE;
                }
                if(!z1 && !z) {
                    ImageViewerFragment.this.r();
                }
                return L.INSTANCE;
            }
        }, 1, null);
    }

    @Override  // da.b
    public void onDragEnd() {
        this.q(true);
        Log.e("NewImageViewerFragment", "onDragEnd");
    }

    @Override  // da.b
    public void onDragStart() {
        this.q(false);
        Log.e("NewImageViewerFragment", "onDragStart");
    }

    @Override  // da.b
    public void onEnable() {
        this.q(false);
    }

    @Override  // net.daum.android.cafe.activity.image.d
    public void onExpand() {
        this.o().imageCommentView.setFocusable(true);
        this.q(false);
        net.daum.android.cafe.external.tiara.t.click$default(Section.image_viewer, Page.image_viewer_page, Layer.more_btn, null, null, null, 56, null);
    }

    @Override  // da.b
    public void onSingleTap() {
        CafeBaseFragment.runSafely$default(this, 0L, new U7.l(null) {
            int label;

            {
                ImageViewerFragment.this = imageViewerFragment0;
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.image.ImageViewerFragment.onSingleTap.1(ImageViewerFragment.this, d0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((kotlin.coroutines.d)object0));
            }

            public final Object invoke(kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.image.ImageViewerFragment.onSingleTap.1)this.create(d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                ImageViewerFragment.access$toggleMenu(ImageViewerFragment.this);
                return L.INSTANCE;
            }
        }, 1, null);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        int v = z0.getStatusBarHeight(this.getContext());
        this.n = -v;
        this.t(-v);
        ImageViewerActivity imageViewerActivity0 = this.m();
        d0 d00 = this.o();
        A.checkNotNullExpressionValue(d00.cafeLayout, "cafeLayout");
        int v1 = this.n().getGalleryItemList().size();
        this.i = new s(imageViewerActivity0, d00.cafeLayout, v1);
        this.s();
        ImageCommentView imageCommentView0 = this.o().imageCommentView;
        A.checkNotNullExpressionValue(imageCommentView0, "imageCommentView");
        int v2 = 0;
        imageCommentView0.setVisibility((this.n().getMode() == Mode.COMMENTS ? 8 : 0));
        this.o().imageCommentView.setEventListener(this);
        d0 d01 = this.o();
        da.a a0 = new da.a(this.n().getGalleryItemList(), this);
        d01.viewPager.setAdapter(a0);
        this.q(true);
        d0 d02 = this.o();
        ImageViewerFragment.initViewPager.1 imageViewerFragment$initViewPager$10 = new ImageViewerFragment.initViewPager.1(this);
        d02.viewPager.registerOnPageChangeCallback(imageViewerFragment$initViewPager$10);
        int v3 = this.n().getCurrentIndex();
        this.o().viewPager.setCurrentItem(v3, false);
        this.l(v3);
        RelativeLayout relativeLayout0 = this.o().rlThumbnail;
        A.checkNotNullExpressionValue(relativeLayout0, "rlThumbnail");
        if(this.n().getGalleryItemList().size() < 2 && this.n().getMode() == Mode.GALLERY) {
            v2 = 8;
        }
        relativeLayout0.setVisibility(v2);
        this.j = new t(this.n(), this.n().getGalleryItemList(), new n(this, 0));
        RecyclerView recyclerView0 = this.o().rcvThumbnail;
        t t0 = this.j;
        if(t0 == null) {
            A.throwUninitializedPropertyAccessException("thumbnailAdapter");
            t0 = null;
        }
        recyclerView0.setAdapter(t0);
        d0 d03 = this.o();
        int v4 = this.n().getCurrentIndex();
        d03.rcvThumbnail.smoothScrollToPosition(v4);
    }

    public final void p() {
        s s0 = this.i;
        if(s0 == null) {
            A.throwUninitializedPropertyAccessException("navigationBar");
            s0 = null;
        }
        s0.hide();
        d0 d00 = this.o();
        A.checkNotNullExpressionValue(d00.rlThumbnail, "rlThumbnail");
        d00.rlThumbnail.setVisibility(8);
        if(this.k != null) {
            d0 d01 = this.o();
            A.checkNotNullExpressionValue(d01.imageCommentView, "imageCommentView");
            d01.imageCommentView.setVisibility(8);
        }
        if(!this.o) {
            this.t(0);
        }
        this.m().getWindow().addFlags(0x400);
    }

    public final void q(boolean z) {
        CafeBaseFragment.runSafely$default(this, 0L, new ImageViewerFragment.setViewPagerDragEnabled.1(this, z, null), 1, null);
    }

    public final void r() {
        s s0 = this.i;
        if(s0 == null) {
            A.throwUninitializedPropertyAccessException("navigationBar");
            s0 = null;
        }
        s0.show();
        RelativeLayout relativeLayout0 = this.o().rlThumbnail;
        A.checkNotNullExpressionValue(relativeLayout0, "rlThumbnail");
        relativeLayout0.setVisibility((this.n().getGalleryItemList().size() < 2 && this.n().getMode() == Mode.GALLERY ? 8 : 0));
        if(this.k != null) {
            d0 d00 = this.o();
            A.checkNotNullExpressionValue(d00.imageCommentView, "imageCommentView");
            d00.imageCommentView.setVisibility(0);
        }
        if(!this.o) {
            this.t(this.n);
        }
        this.m().getWindow().clearFlags(0x400);
    }

    public final void s() {
        s s0 = this.i;
        s s1 = null;
        if(s0 == null) {
            A.throwUninitializedPropertyAccessException("navigationBar");
            s0 = null;
        }
        s0.setTitle(this.n().getCurrentIndex(), this.n().getGalleryItemList().size());
        s s2 = this.i;
        if(s2 == null) {
            A.throwUninitializedPropertyAccessException("navigationBar");
            s2 = null;
        }
        s2.setCopyEnabled(this.n().isCopyEnabled() || net.daum.android.cafe.util.setting.l.isDev());
        s s3 = this.i;
        if(s3 == null) {
            A.throwUninitializedPropertyAccessException("navigationBar");
        }
        else {
            s1 = s3;
        }
        s1.showDownloadButton(this.n().getShowDownloadButton());
    }

    public final void setHasDisplayCutout(boolean z) {
        this.o = z;
    }

    public final void t(int v) {
        ViewPager2 viewPager20 = this.o().viewPager;
        A.checkNotNullExpressionValue(viewPager20, "viewPager");
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = viewPager20.getLayoutParams();
        if(viewGroup$LayoutParams0 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        }
        ((RelativeLayout.LayoutParams)viewGroup$LayoutParams0).topMargin = v;
        viewPager20.setLayoutParams(((RelativeLayout.LayoutParams)viewGroup$LayoutParams0));
    }
}

