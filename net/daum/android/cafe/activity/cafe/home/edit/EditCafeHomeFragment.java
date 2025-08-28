package net.daum.android.cafe.activity.cafe.home.edit;

import Ib.a0;
import Qb.m;
import U7.a;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.f;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.J;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.P0;
import androidx.lifecycle.r;
import j.p;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Lambda;
import kotlin.l;
import kotlin.n;
import kotlin.text.T;
import n1.c;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.activity.cafe.O;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.external.editor.KeditorServiceDomain;
import net.daum.android.cafe.image.g;
import net.daum.android.cafe.image.j;
import net.daum.android.cafe.util.z0;
import net.daum.android.cafe.util.z;
import xd.y;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u0000 <2\u00020\u0001:\u0001<B\u0007\u00A2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u001F\u001A\u00020 2\b\u0010!\u001A\u0004\u0018\u00010\"H\u0016J$\u0010#\u001A\u00020$2\u0006\u0010%\u001A\u00020&2\b\u0010\'\u001A\u0004\u0018\u00010(2\b\u0010!\u001A\u0004\u0018\u00010\"H\u0016J\u001A\u0010)\u001A\u00020 2\u0006\u0010*\u001A\u00020$2\b\u0010!\u001A\u0004\u0018\u00010\"H\u0016J\b\u0010+\u001A\u00020 H\u0002J\b\u0010,\u001A\u00020 H\u0002J\b\u0010-\u001A\u00020 H\u0002J\b\u0010.\u001A\u00020 H\u0002J\b\u0010/\u001A\u00020 H\u0002J\u0010\u00100\u001A\u00020 2\u0006\u00101\u001A\u00020\u0019H\u0002J\u0012\u00102\u001A\u00020 2\b\u00103\u001A\u0004\u0018\u00010\u0019H\u0002J\u0010\u00104\u001A\u00020 2\u0006\u00105\u001A\u00020\u0019H\u0002J\b\u00106\u001A\u00020 H\u0002J\b\u00107\u001A\u00020 H\u0002J\b\u00108\u001A\u00020 H\u0016J\b\u00109\u001A\u00020 H\u0002J\u0006\u0010:\u001A\u00020 J\u0006\u0010;\u001A\u00020 R\u0010\u0010\u0004\u001A\u0004\u0018\u00010\u0005X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001A\u00020\u00058BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b\u0007\u0010\bR\u001B\u0010\t\u001A\u00020\n8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\r\u0010\u000E\u001A\u0004\b\u000B\u0010\fR\u001B\u0010\u000F\u001A\u00020\u00108BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u0013\u0010\u000E\u001A\u0004\b\u0011\u0010\u0012R\u000E\u0010\u0014\u001A\u00020\u0015X\u0082.\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0016\u001A\u00020\u0017X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001A\u0004\u0018\u00010\u0019X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u001C\u0010\u001A\u001A\u0010\u0012\f\u0012\n \u001D*\u0004\u0018\u00010\u001C0\u001C0\u001BX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u001C\u0010\u001E\u001A\u0010\u0012\f\u0012\n \u001D*\u0004\u0018\u00010\u001C0\u001C0\u001BX\u0082\u0004\u00A2\u0006\u0002\n\u0000\u00A8\u0006="}, d2 = {"Lnet/daum/android/cafe/activity/cafe/home/edit/EditCafeHomeFragment;", "Lnet/daum/android/cafe/activity/CafeBaseFragment;", "<init>", "()V", "_binding", "Lnet/daum/android/cafe/databinding/FragmentEditCafeHomeBinding;", "binding", "getBinding", "()Lnet/daum/android/cafe/databinding/FragmentEditCafeHomeBinding;", "activityViewModel", "Lnet/daum/android/cafe/activity/cafe/CafeActivityViewModel;", "getActivityViewModel", "()Lnet/daum/android/cafe/activity/cafe/CafeActivityViewModel;", "activityViewModel$delegate", "Lkotlin/Lazy;", "viewModel", "Lnet/daum/android/cafe/activity/cafe/home/edit/EditCafeHomeViewModel;", "getViewModel", "()Lnet/daum/android/cafe/activity/cafe/home/edit/EditCafeHomeViewModel;", "viewModel$delegate", "progressDialog", "Lnet/daum/android/cafe/widget/UploadProgressDialog;", "flagGetPhotoDialog", "", "bannerSrc", "", "cafeIconImagePickerResultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "cafeHomeImagePickerResultLauncher", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "initView", "initObserve", "initCafeLayout", "onClickButtonEditIcon", "onClickButtonEditBackground", "setIconImage", "iconImageUri", "setHomeImage", "homeImageUri", "setBanner", "bannerImageUrl", "onCafeImageChangeFail", "onCafeImageAttachFail", "onDestroyView", "injectFragmentArguments", "startCafeProfileImagePicker", "startCafeHomeImagePicker", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class EditCafeHomeFragment extends CafeBaseFragment {
    public static final int $stable;
    public static final d Companion;
    public a0 h;
    public final l i;
    public final l j;
    public y k;
    public boolean l;
    public String m;
    public final f n;
    public final f o;
    public static final String p;

    static {
        EditCafeHomeFragment.Companion = new d(null);
        EditCafeHomeFragment.$stable = 8;
        String s = EditCafeHomeFragment.class.getSimpleName();
        A.checkNotNullExpressionValue(s, "getSimpleName(...)");
        EditCafeHomeFragment.p = s;
    }

    public EditCafeHomeFragment() {
        super();
        this.i = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(O.class), new a() {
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

            public final c invoke() {
                a a0 = this.$extrasProducer;
                if(a0 != null) {
                    c c0 = (c)a0.invoke();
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
        net.daum.android.cafe.activity.cafe.home.edit.EditCafeHomeFragment.special..inlined.viewModels.default.2 editCafeHomeFragment$special$$inlined$viewModels$default$20 = new a() {
            final a $ownerProducer;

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
        l l0 = n.lazy(LazyThreadSafetyMode.NONE, editCafeHomeFragment$special$$inlined$viewModels$default$20);
        this.j = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(EditCafeHomeViewModel.class), new a() {
            final l $owner$delegate;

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
        }, new a(l0) {
            final a $extrasProducer;
            final l $owner$delegate;

            {
                this.$extrasProducer = a0;
                this.$owner$delegate = l0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final c invoke() {
                a a0 = this.$extrasProducer;
                if(a0 != null) {
                    c c0 = (c)a0.invoke();
                    if(c0 != null) {
                        return c0;
                    }
                }
                P0 p00 = FragmentViewModelLazyKt.access$viewModels$lambda-1(this.$owner$delegate);
                r r0 = p00 instanceof r ? ((r)p00) : null;
                return r0 != null ? r0.getDefaultViewModelCreationExtras() : n1.a.INSTANCE;
            }
        }, new a(l0) {
            final l $owner$delegate;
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
        f f0 = this.registerForActivityResult(new p(), new net.daum.android.cafe.activity.cafe.home.edit.a(this, 0));
        A.checkNotNullExpressionValue(f0, "registerForActivityResult(...)");
        this.n = f0;
        f f1 = this.registerForActivityResult(new p(), new net.daum.android.cafe.activity.cafe.home.edit.a(this, 1));
        A.checkNotNullExpressionValue(f1, "registerForActivityResult(...)");
        this.o = f1;

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/fragment/app/Fragment;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$5"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        public final class net.daum.android.cafe.activity.cafe.home.edit.EditCafeHomeFragment.special..inlined.viewModels.default.1 extends Lambda implements a {
            final J $this_viewModels;

            public net.daum.android.cafe.activity.cafe.home.edit.EditCafeHomeFragment.special..inlined.viewModels.default.1(J j0) {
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

    public static final void access$setHomeImage(EditCafeHomeFragment editCafeHomeFragment0, String s) {
        editCafeHomeFragment0.getClass();
        if(s != null && s.length() != 0) {
            if(z.isMatchFind("https?://", s).booleanValue()) {
                a0 a00 = editCafeHomeFragment0.h;
                A.checkNotNull(a00);
                a00.homeImageBackground.setImageUrl(s);
                return;
            }
            a0 a01 = editCafeHomeFragment0.h;
            A.checkNotNull(a01);
            a01.homeImageBackground.setImageLocalUri(s);
        }
    }

    public static final void access$setIconImage(EditCafeHomeFragment editCafeHomeFragment0, String s) {
        editCafeHomeFragment0.getClass();
        if(z.isMatchFind("https?://", s).booleanValue()) {
            a0 a00 = editCafeHomeFragment0.h;
            A.checkNotNull(a00);
            A.checkNotNullExpressionValue(a00.imageIconImageView, "imageIconImageView");
            String s1 = net.daum.android.cafe.image.c.convertImageSize(s, new g(150, 150));
            Qb.z z0 = new Qb.z().placeholder98();
            m.loadImage$default(a00.imageIconImageView, s1, z0, null, null, null, 28, null);
            return;
        }
        if(!T.isBlank(s)) {
            a0 a01 = editCafeHomeFragment0.h;
            A.checkNotNull(a01);
            A.checkNotNullExpressionValue(a01.imageIconImageView, "imageIconImageView");
            Qb.z z1 = new Qb.z().placeholder98();
            m.loadImage$default(a01.imageIconImageView, s, z1, null, null, null, 28, null);
            return;
        }
        a0 a02 = editCafeHomeFragment0.h;
        A.checkNotNull(a02);
        a02.imageIconImageView.setImageResource(S0.img_placeholder_cafe_98_only_white);
    }

    public final EditCafeHomeViewModel l() {
        return (EditCafeHomeViewModel)this.j.getValue();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        Bundle bundle1 = this.getArguments();
        if(bundle1 != null) {
            this.m = bundle1.getString("CURRENT_BANNER_SRC");
        }
        Context context0 = this.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        this.k = new y(context0, new E9.f(this, 28));
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        a0 a00 = a0.inflate(layoutInflater0);
        this.h = a00;
        A.checkNotNull(a00);
        View view0 = a00.getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onDestroyView() {
        super.onDestroyView();
        y y0 = this.k;
        if(y0 == null) {
            A.throwUninitializedPropertyAccessException("progressDialog");
            y0 = null;
        }
        y0.dismiss();
        this.h = null;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        a0 a00 = this.h;
        A.checkNotNull(a00);
        a00.cafeLayout.setBackgroundResource(Q0.transparent);
        int v = z0.getStatusBarHeight();
        a00.cafeLayout.addAppbarTopPadding(v, true);
        a00.cafeLayout.overlayNavigationBar();
        a00.cafeLayout.transparentAppbarLayout();
        net.daum.android.cafe.activity.cafe.home.edit.c c0 = new net.daum.android.cafe.activity.cafe.home.edit.c(this, a00.cafeLayout);
        a00.cafeLayout.setOnClickNavigationBarMenuListener(c0);
        a0 a01 = this.h;
        A.checkNotNull(a01);
        b b0 = new b(this, 0);
        a01.backgroundEditButtonImageView.setOnClickListener(b0);
        a0 a02 = this.h;
        A.checkNotNull(a02);
        b b1 = new b(this, 1);
        a02.iconEditButtonImageView.setOnClickListener(b1);
        a0 a03 = this.h;
        A.checkNotNull(a03);
        a03.imageIconWrapper.setClipToOutline(true);
        a0 a04 = this.h;
        A.checkNotNull(a04);
        a04.banner.setClipToOutline(true);
        String s = this.m;
        if(s != null) {
            a0 a05 = this.h;
            A.checkNotNull(a05);
            int v1 = z0.dp2px(0x90);
            a05.guideInfoLayerBottom.setGuidelineBegin(v1);
            a0 a06 = this.h;
            A.checkNotNull(a06);
            a06.banner.setVisibility(0);
            String s1 = net.daum.android.cafe.image.c.convertImageSize(s, new j(0x400, 0));
            a0 a07 = this.h;
            A.checkNotNull(a07);
            A.checkNotNullExpressionValue(a07.bannerImageView, "bannerImageView");
            Ea.d d0 = new Ea.d(this, 5);
            m.loadImage$default(a07.bannerImageView, s1, null, d0, null, null, 26, null);
        }
        FlowKt.launchWithLifecycle$default(((O)this.i.getValue()).getCafeInfoFlow(), this, null, new EditCafeHomeFragment.initObserve.1(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.l().getUiState(), this, null, new EditCafeHomeFragment.initObserve.2(this, null), 2, null);
        this.l().getEditCafeHomeStatus().observe(this.getViewLifecycleOwner(), new net.daum.android.cafe.activity.cafe.home.edit.j(new Ac.c(this, 27)));
    }

    public final void startCafeHomeImagePicker() {
        if(((O)this.i.getValue()).getGrpCode() != null) {
            net.daum.android.cafe.activity.photo.m m0 = net.daum.android.cafe.activity.photo.m.Companion.builder().cropRatio(0.574713f);
            Context context0 = this.requireContext();
            A.checkNotNullExpressionValue(context0, "requireContext(...)");
            Intent intent0 = m0.newIntent(context0, KeditorServiceDomain.CAFE);
            this.o.launch(intent0);
        }
    }

    public final void startCafeProfileImagePicker() {
        if(((O)this.i.getValue()).getGrpCode() != null) {
            net.daum.android.cafe.activity.photo.m m0 = net.daum.android.cafe.activity.photo.m.Companion.builder().cropRatio(1.0f);
            Context context0 = this.requireContext();
            A.checkNotNullExpressionValue(context0, "requireContext(...)");
            Intent intent0 = m0.newIntent(context0, KeditorServiceDomain.CAFE);
            this.n.launch(intent0);
        }
    }
}

