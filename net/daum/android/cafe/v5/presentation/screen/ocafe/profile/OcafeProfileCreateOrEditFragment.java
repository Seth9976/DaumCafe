package net.daum.android.cafe.v5.presentation.screen.ocafe.profile;

import Ib.x0;
import U7.p;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.contentcapture.a;
import androidx.core.os.f;
import androidx.fragment.app.Y;
import io.reactivex.disposables.b;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.l;
import kotlin.n;
import kotlin.r;
import kotlin.reflect.z;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.photo.t;
import net.daum.android.cafe.activity.photo.w;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.util.i;
import net.daum.android.cafe.util.k;
import net.daum.android.cafe.v5.presentation.base.O;
import net.daum.android.cafe.v5.presentation.model.OcafeCreateProfileDraft;
import net.daum.android.cafe.v5.presentation.model.OcafeEditProfileDraft;
import net.daum.android.cafe.v5.presentation.model.OcafeImage;
import net.daum.android.cafe.v5.presentation.model.OcafeImageKt;
import net.daum.android.cafe.v5.presentation.model.OcafeProfileDraft;
import net.daum.android.cafe.v5.presentation.model.ProfileType;
import net.daum.android.cafe.v5.presentation.screen.view.OcafeInputTextLayout;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000B\n\u0002\b\u0002\b\u0007\u0018\u0000 72\u00020\u0001:\u00017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010#\u001A\u00020$2\u0006\u0010%\u001A\u00020&2\b\u0010\'\u001A\u0004\u0018\u00010(2\b\u0010)\u001A\u0004\u0018\u00010*H\u0016J\u001A\u0010+\u001A\u00020,2\u0006\u0010-\u001A\u00020$2\b\u0010)\u001A\u0004\u0018\u00010*H\u0016J\u0006\u0010.\u001A\u00020,J\b\u0010/\u001A\u00020,H\u0002J\b\u00100\u001A\u00020,H\u0002J\b\u00101\u001A\u00020,H\u0002J\b\u00102\u001A\u00020,H\u0002J\u0006\u00103\u001A\u00020,J\u0010\u00104\u001A\u00020,2\u0006\u00105\u001A\u000206H\u0002R\u001B\u0010\u0004\u001A\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\u0006\u0010\u0007R\u0016\u0010\n\u001A\u0004\u0018\u00010\u000B8TX\u0094\u0004¢\u0006\u0006\u001A\u0004\b\f\u0010\rR+\u0010\u0010\u001A\u00020\u000F2\u0006\u0010\u000E\u001A\u00020\u000F8B@BX\u0082\u008E\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001A\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001E\u0010\u0017\u001A\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u000E\n\u0000\u001A\u0004\b\u0019\u0010\u001A\"\u0004\b\u001B\u0010\u001CR\u001B\u0010\u001D\u001A\u00020\u001E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001A\u0004\b\u001F\u0010 ¨\u00068"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/OcafeProfileCreateOrEditFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseFragment;", "<init>", "()V", "viewModel", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/OcafeProfileCreateOrEditViewModel;", "getViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/OcafeProfileCreateOrEditViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "tiaraSection", "Lnet/daum/android/cafe/external/tiara/TiaraSection;", "getTiaraSection", "()Lnet/daum/android/cafe/external/tiara/TiaraSection;", "<set-?>", "Lnet/daum/android/cafe/databinding/FragmentOcafeProfileCreateBinding;", "binding", "getBinding", "()Lnet/daum/android/cafe/databinding/FragmentOcafeProfileCreateBinding;", "setBinding", "(Lnet/daum/android/cafe/databinding/FragmentOcafeProfileCreateBinding;)V", "binding$delegate", "Lnet/daum/android/cafe/util/AutoClearedValue;", "pickPhotoProcessorFactory", "Lnet/daum/android/cafe/activity/photo/PickPhotoProcessor$Factory;", "getPickPhotoProcessorFactory", "()Lnet/daum/android/cafe/activity/photo/PickPhotoProcessor$Factory;", "setPickPhotoProcessorFactory", "(Lnet/daum/android/cafe/activity/photo/PickPhotoProcessor$Factory;)V", "pickPhotoProcessor", "Lnet/daum/android/cafe/activity/photo/PickPhotoProcessor;", "getPickPhotoProcessor", "()Lnet/daum/android/cafe/activity/photo/PickPhotoProcessor;", "pickPhotoProcessor$delegate", "Lkotlin/Lazy;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "initView", "initOnClick", "initPhotoProcessorListener", "finishOrBack", "startCafeTermsActivity", "observeViewModel", "navigationButtonConfirmEnabled", "isEnabled", "", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeProfileCreateOrEditFragment extends c {
    public static final int $stable = 0;
    public static final j Companion = null;
    public static final String EXTRA_OCAFE_PROFILE_ID = "EXTRA_OCAFE_PROFILE_ID";
    public static final int MAX_COUNT_PROFILE_DESCRIPTION = 50;
    public static final int MAX_COUNT_PROFILE_NICK_NAME = 15;
    public static final String RESULT_FOR_OCAFE_PROFILE = "RESULT_FOR_OCAFE_PROFILE";
    public t pickPhotoProcessorFactory;
    public final OcafeProfileCreateOrEditFragment.special..inlined.cafeViewModels.default.1 q;
    public final i r;
    public final l s;
    public static final z[] t;

    static {
        OcafeProfileCreateOrEditFragment.t = new z[]{com.google.common.base.z.t(OcafeProfileCreateOrEditFragment.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/OcafeProfileCreateOrEditViewModel;", 0), a.z(OcafeProfileCreateOrEditFragment.class, "binding", "getBinding()Lnet/daum/android/cafe/databinding/FragmentOcafeProfileCreateBinding;", 0)};
        OcafeProfileCreateOrEditFragment.Companion = new j(null);
        OcafeProfileCreateOrEditFragment.$stable = 8;
    }

    public OcafeProfileCreateOrEditFragment() {
        super();
        O o0 = new O(this);
        this.q = new OcafeProfileCreateOrEditFragment.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), this, o0, null, null, null);
        this.r = k.autoCleared(this);
        this.s = n.lazy(new g(this, 2));
    }

    public static final void access$finishOrBack(OcafeProfileCreateOrEditFragment ocafeProfileCreateOrEditFragment0) {
        if(ocafeProfileCreateOrEditFragment0.getActivity() instanceof OcafeProfileCreateOrEditActivity) {
            androidx.fragment.app.O o0 = ocafeProfileCreateOrEditFragment0.getActivity();
            if(o0 != null) {
                o0.finish();
            }
        }
        else {
            androidx.navigation.fragment.g.findNavController(ocafeProfileCreateOrEditFragment0).popBackStack();
        }
    }

    public static final void access$navigationButtonConfirmEnabled(OcafeProfileCreateOrEditFragment ocafeProfileCreateOrEditFragment0, boolean z) {
        View view0 = ocafeProfileCreateOrEditFragment0.m().navigationBar.findButtonByType(NavigationButtonType.OK);
        if(view0 != null) {
            view0.setEnabled(z);
        }
    }

    public final t getPickPhotoProcessorFactory() {
        t t0 = this.pickPhotoProcessorFactory;
        if(t0 != null) {
            return t0;
        }
        A.throwUninitializedPropertyAccessException("pickPhotoProcessorFactory");
        return null;
    }

    // 去混淆评级： 低(20)
    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public final net.daum.android.cafe.external.tiara.n i() {
        return ((OcafeProfileDraft)((net.daum.android.cafe.v5.presentation.base.i)this.n().getProfileDraftFlow()).getValue()).isCreate() ? new net.daum.android.cafe.external.tiara.n(Section.table, Page.member_profile_create, null, true, false, 20, null) : null;
    }

    public final void initView() {
        this.m().navigationBar.setTemplate(NavigationBarTemplate.OCAFE_PROFILE_CREATE);
        this.m().navigationBar.setTitleText(Z0.OcafeCreateProfileActivity_create_public_profile);
        this.m().inputNickName.setHint(Z0.OcafeCreateProfileActivity_nick_name);
        this.m().inputNickName.setHintTextColor(Q0.type_4);
        this.m().inputNickName.setDesc(Z0.OcafeCreateProfileActivity_guide_for_nick_name, Q0.type_3, true);
        this.m().inputNickName.setMaxInputCount(15);
        x0 x00 = this.m();
        net.daum.android.cafe.v5.presentation.screen.view.A a0 = new net.daum.android.cafe.v5.presentation.screen.view.A();
        x00.inputNickName.addFilter(a0);
        x0 x01 = this.m();
        g g0 = new g(this, 3);
        b b0 = OcafeInputTextLayout.onTextChangedWithDebounce$default(x01.inputNickName, 0L, g0, null, 5, null).subscribe(new net.daum.android.cafe.external.retrofit.n(new h(this, 1), 4));
        A.checkNotNullExpressionValue(b0, "subscribe(...)");
        this.addToDispose(b0);
        this.m().inputDescription.setHint(Z0.OcafeCreateProfileActivity_introduce_me_optional);
        this.m().inputDescription.setHintTextColor(Q0.type_4);
        this.m().inputDescription.setMaxInputCount(50);
        this.m().inputDescription.setMaxInputLines(2);
        this.m().inputDescription.setDisabledEnter();
        x0 x02 = this.m();
        h h0 = new h(this, 2);
        x02.inputDescription.doAfterTextChanged(h0);
    }

    public final x0 m() {
        return (x0)this.r.getValue(this, OcafeProfileCreateOrEditFragment.t[1]);
    }

    public final OcafeProfileCreateOrEditViewModel n() {
        return (OcafeProfileCreateOrEditViewModel)this.q.getValue(this, OcafeProfileCreateOrEditFragment.t[0]);
    }

    public final void observeViewModel() {
        FlowKt.launchWithLifecycle$default(this.n().isCafeTermsVisibleEvent(), this, null, new p(null) {
            boolean Z$0;
            int label;

            {
                OcafeProfileCreateOrEditFragment.this = ocafeProfileCreateOrEditFragment0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.OcafeProfileCreateOrEditFragment.observeViewModel.1(OcafeProfileCreateOrEditFragment.this, d0);
                d1.Z$0 = ((Boolean)object0).booleanValue();
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Boolean)object0).booleanValue(), ((d)object1));
            }

            public final Object invoke(boolean z, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.OcafeProfileCreateOrEditFragment.observeViewModel.1)this.create(Boolean.valueOf(z), d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                boolean z = this.Z$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                ViewKt.setVisibleOrGone(OcafeProfileCreateOrEditFragment.this.m().ctlCafeTerms, z);
                return L.INSTANCE;
            }
        }, 2, null);
        FlowKt.launchWithLifecycle$default(this.n().getProfileDraftFlow(), this, null, new p(null) {
            Object L$0;
            int label;

            {
                OcafeProfileCreateOrEditFragment.this = ocafeProfileCreateOrEditFragment0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.OcafeProfileCreateOrEditFragment.observeViewModel.2(OcafeProfileCreateOrEditFragment.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((OcafeProfileDraft)object0), ((d)object1));
            }

            public final Object invoke(OcafeProfileDraft ocafeProfileDraft0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.OcafeProfileCreateOrEditFragment.observeViewModel.2)this.create(ocafeProfileDraft0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                OcafeProfileDraft ocafeProfileDraft0 = (OcafeProfileDraft)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                if(ocafeProfileDraft0 instanceof OcafeCreateProfileDraft) {
                    ProfileType profileType0 = ((OcafeCreateProfileDraft)ocafeProfileDraft0).getProfileType();
                    switch((profileType0 == null ? -1 : m.$EnumSwitchMapping$0[profileType0.ordinal()])) {
                        case 1: {
                            OcafeProfileCreateOrEditFragment.this.m().navigationBar.setTitleText(Z0.table);
                            break;
                        }
                        case 2: {
                            OcafeProfileCreateOrEditFragment.this.m().navigationBar.setTitleText(Z0.NavigationBar_string_title_ocafe_certified_profile_create);
                        }
                    }
                }
                else if(ocafeProfileDraft0 instanceof OcafeEditProfileDraft) {
                    OcafeProfileCreateOrEditFragment.this.m().navigationBar.setTitleText(Z0.NavigationBar_string_title_ocafe_edit_profile);
                }
                OcafeImage ocafeImage0 = ocafeProfileDraft0.toProfileImage();
                if(OcafeImageKt.isNotEmpty(ocafeImage0)) {
                    x0 x00 = OcafeProfileCreateOrEditFragment.this.m();
                    A.checkNotNullExpressionValue(x00.sivImage, "sivImage");
                    String s = ocafeImage0.getMedium();
                    Qb.z z0 = Qb.z.Companion.getBorderCropKeepRatio().placeholder(O7.a.boxInt(S0.image_default));
                    Qb.m.loadImage$default(x00.sivImage, s, z0, null, null, null, 28, null);
                }
                else {
                    OcafeProfileCreateOrEditFragment.this.m().sivImage.setImageResource(S0.image_default);
                }
                OcafeInputTextLayout.setText$default(OcafeProfileCreateOrEditFragment.this.m().inputNickName, ocafeProfileDraft0.getName(), false, 2, null);
                OcafeInputTextLayout.setText$default(OcafeProfileCreateOrEditFragment.this.m().inputDescription, ocafeProfileDraft0.getDescription(), false, 2, null);
                return L.INSTANCE;
            }
        }, 2, null);
        FlowKt.launchWithLifecycle$default(this.n().getDraftValidityEvent(), this, null, new p(null) {
            Object L$0;
            int label;

            {
                OcafeProfileCreateOrEditFragment.this = ocafeProfileCreateOrEditFragment0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.OcafeProfileCreateOrEditFragment.observeViewModel.3(OcafeProfileCreateOrEditFragment.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((q)object0), ((d)object1));
            }

            public final Object invoke(q q0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.OcafeProfileCreateOrEditFragment.observeViewModel.3)this.create(q0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                q q0 = (q)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                u u0 = q0.getNicknameValidity();
                if(A.areEqual(u0, net.daum.android.cafe.v5.presentation.screen.ocafe.profile.t.INSTANCE)) {
                    OcafeProfileCreateOrEditFragment.this.m().inputNickName.clearDesc();
                    OcafeProfileCreateOrEditFragment.access$navigationButtonConfirmEnabled(OcafeProfileCreateOrEditFragment.this, true);
                }
                else if(A.areEqual(u0, s.INSTANCE)) {
                    OcafeProfileCreateOrEditFragment.this.m().inputNickName.clearDesc();
                    OcafeProfileCreateOrEditFragment.access$navigationButtonConfirmEnabled(OcafeProfileCreateOrEditFragment.this, false);
                }
                else if(A.areEqual(u0, net.daum.android.cafe.v5.presentation.screen.ocafe.profile.r.INSTANCE)) {
                    OcafeInputTextLayout.setDesc$default(OcafeProfileCreateOrEditFragment.this.m().inputNickName, Z0.ocafe_error_message_for_nickname_already_exists, Q0.type_red, false, 4, null);
                    OcafeProfileCreateOrEditFragment.access$navigationButtonConfirmEnabled(OcafeProfileCreateOrEditFragment.this, false);
                }
                else {
                    throw new NoWhenBranchMatchedException();
                }
                boolean z = q0.isValid();
                OcafeProfileCreateOrEditFragment.access$navigationButtonConfirmEnabled(OcafeProfileCreateOrEditFragment.this, z);
                return L.INSTANCE;
            }
        }, 2, null);
        FlowKt.launchWithLifecycle$default(this.n().getOnSuccessEvent(), this, null, new p(null) {
            Object L$0;
            int label;

            {
                OcafeProfileCreateOrEditFragment.this = ocafeProfileCreateOrEditFragment0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.OcafeProfileCreateOrEditFragment.observeViewModel.4(OcafeProfileCreateOrEditFragment.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((String)object0), ((d)object1));
            }

            public final Object invoke(String s, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.OcafeProfileCreateOrEditFragment.observeViewModel.4)this.create(s, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                String s = (String)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                Bundle bundle0 = f.bundleOf(new Pair[]{kotlin.t.to("EXTRA_OCAFE_PROFILE_ID", s)});
                Y.setFragmentResult(OcafeProfileCreateOrEditFragment.this, "RESULT_FOR_OCAFE_PROFILE", bundle0);
                OcafeProfileCreateOrEditFragment.access$finishOrBack(OcafeProfileCreateOrEditFragment.this);
                return L.INSTANCE;
            }
        }, 2, null);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        x0 x00 = x0.inflate(layoutInflater0);
        A.checkNotNullExpressionValue(x00, "inflate(...)");
        this.r.setValue(this, OcafeProfileCreateOrEditFragment.t[1], x00);
        View view0 = this.m().getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        this.initView();
        x0 x00 = this.m();
        Bb.c c0 = new Bb.c(this, 24);
        x00.navigationBar.setMenuClickListener(c0);
        x0 x01 = this.m();
        A.checkNotNullExpressionValue(x01.flChangeProfile, "flChangeProfile");
        g g0 = new g(this, 0);
        ViewKt.onClick$default(x01.flChangeProfile, 0L, 0, false, false, false, g0, 0x1F, null);
        x0 x02 = this.m();
        h h0 = new h(this, 0);
        x02.cbCafeTermsAgree.setListener(h0);
        x0 x03 = this.m();
        A.checkNotNullExpressionValue(x03.tvBtnSeeCafeTerms, "tvBtnSeeCafeTerms");
        g g1 = new g(this, 1);
        ViewKt.onClick$default(x03.tvBtnSeeCafeTerms, 0L, 0, false, false, false, g1, 0x1F, null);
        ((w)this.s.getValue()).setPickPhotoResultListener(new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.l(this));
        this.observeViewModel();
    }

    public final void setPickPhotoProcessorFactory(t t0) {
        A.checkNotNullParameter(t0, "<set-?>");
        this.pickPhotoProcessorFactory = t0;
    }
}

