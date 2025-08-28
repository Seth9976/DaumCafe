package net.daum.android.cafe.v5.presentation.screen.ocafe.create;

import Ib.v0;
import U7.p;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import androidx.compose.ui.contentcapture.a;
import androidx.fragment.app.Y;
import androidx.navigation.fragment.g;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;
import kotlin.reflect.z;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.util.i;
import net.daum.android.cafe.util.k;
import net.daum.android.cafe.v5.presentation.base.O;
import net.daum.android.cafe.v5.presentation.model.OtableNameHint;
import net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableEditNameViewModel;
import net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.j;
import net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.o;
import net.daum.android.cafe.v5.presentation.screen.view.OcafeInputTextLayout;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\b\u0007\u0018\u0000 22\u00020\u0001:\u00012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u001F\u001A\u00020 2\u0006\u0010!\u001A\u00020\"2\b\u0010#\u001A\u0004\u0018\u00010$2\b\u0010%\u001A\u0004\u0018\u00010&H\u0016J\u0006\u0010\'\u001A\u00020(J\b\u0010)\u001A\u00020(H\u0002J\u0006\u0010*\u001A\u00020(J\u0010\u0010+\u001A\u00020(2\u0006\u0010,\u001A\u00020-H\u0002J\u0006\u0010.\u001A\u00020(J\u0010\u0010/\u001A\u00020(2\u0006\u00100\u001A\u000201H\u0002R+\u0010\u0006\u001A\u00020\u00052\u0006\u0010\u0004\u001A\u00020\u00058B@BX\u0082\u008E\u0002¢\u0006\u0012\n\u0004\b\u000B\u0010\f\u001A\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0014\u0010\r\u001A\u00020\u000EX\u0094\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u001B\u0010\u0011\u001A\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001A\u0004\b\u0013\u0010\u0014R\u001E\u0010\u0017\u001A\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u000E\n\u0000\u001A\u0004\b\u0019\u0010\u001A\"\u0004\b\u001B\u0010\u001CR\u000E\u0010\u001D\u001A\u00020\u001EX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/create/OcafeCreateOtableEditNameFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseFragment;", "<init>", "()V", "<set-?>", "Lnet/daum/android/cafe/databinding/FragmentOcafeCreateOtableEditNameBinding;", "binding", "getBinding", "()Lnet/daum/android/cafe/databinding/FragmentOcafeCreateOtableEditNameBinding;", "setBinding", "(Lnet/daum/android/cafe/databinding/FragmentOcafeCreateOtableEditNameBinding;)V", "binding$delegate", "Lnet/daum/android/cafe/util/AutoClearedValue;", "tiaraSection", "Lnet/daum/android/cafe/external/tiara/TiaraSection;", "getTiaraSection", "()Lnet/daum/android/cafe/external/tiara/TiaraSection;", "viewModel", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/create/viewmodel/OcafeCreateOtableEditNameViewModel;", "getViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/ocafe/create/viewmodel/OcafeCreateOtableEditNameViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "inputManager", "Landroid/view/inputmethod/InputMethodManager;", "getInputManager", "()Landroid/view/inputmethod/InputMethodManager;", "setInputManager", "(Landroid/view/inputmethod/InputMethodManager;)V", "nameAdapter", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/create/adapter/OcafeCreateOtableNameAdapter;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initView", "", "navigateUp", "observeViewModel", "navigationButtonFinishEnabled", "isEnabled", "", "setData", "startOtableActivityToHome", "tableId", "", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeCreateOtableEditNameFragment extends d {
    public static final int $stable = 0;
    public static final u Companion = null;
    public static final String IS_EDIT = "IS_EDIT";
    public static final int MAX_NAME_COUNT = 15;
    public static final String NAME = "NAME";
    public static final String REQUEST_KEY = "OCAFE_CREATE_OTABLE_EDIT_NAME_REQUEST_KEY";
    public InputMethodManager inputManager;
    public final i q;
    public final n r;
    public final OcafeCreateOtableEditNameFragment.special..inlined.cafeViewModels.default.1 s;
    public final Yc.d t;
    public static final z[] u;

    static {
        OcafeCreateOtableEditNameFragment.u = new z[]{a.z(OcafeCreateOtableEditNameFragment.class, "binding", "getBinding()Lnet/daum/android/cafe/databinding/FragmentOcafeCreateOtableEditNameBinding;", 0), com.google.common.base.z.t(OcafeCreateOtableEditNameFragment.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/v5/presentation/screen/ocafe/create/viewmodel/OcafeCreateOtableEditNameViewModel;", 0)};
        OcafeCreateOtableEditNameFragment.Companion = new u(null);
        OcafeCreateOtableEditNameFragment.$stable = 8;
    }

    public OcafeCreateOtableEditNameFragment() {
        super();
        this.q = k.autoCleared(this);
        this.r = new n(Section.table, Page.table_create, null, false, false, 28, null);
        O o0 = new O(this);
        this.s = new OcafeCreateOtableEditNameFragment.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), this, o0, null, null, null);
        this.t = new Yc.d(new s(this, 1));
    }

    public static final void access$navigateUp(OcafeCreateOtableEditNameFragment ocafeCreateOtableEditNameFragment0) {
        ocafeCreateOtableEditNameFragment0.getClass();
        g.findNavController(ocafeCreateOtableEditNameFragment0).navigateUp();
    }

    public static final void access$navigationButtonFinishEnabled(OcafeCreateOtableEditNameFragment ocafeCreateOtableEditNameFragment0, boolean z) {
        View view0 = ocafeCreateOtableEditNameFragment0.m().navigationBar.findButtonByType(NavigationButtonType.OK);
        if(view0 != null) {
            view0.setEnabled(z);
        }
    }

    public final InputMethodManager getInputManager() {
        InputMethodManager inputMethodManager0 = this.inputManager;
        if(inputMethodManager0 != null) {
            return inputMethodManager0;
        }
        A.throwUninitializedPropertyAccessException("inputManager");
        return null;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public final n i() {
        return this.r;
    }

    public final void initView() {
        this.m().navigationBar.setTemplate(NavigationBarTemplate.OCAFE_CREATE_OTABLE_EDIT);
        v0 v00 = this.m();
        m m0 = new m(this, 1);
        v00.navigationBar.setMenuClickListener(m0);
        this.m().rcvRecommendTables.setAdapter(this.t);
        this.m().inputText.setDesc(Z0.OcafeCreateProfileActivity_hint_for_table_name, Q0.type_3, true);
        this.m().inputText.setHintTextColor(Q0.type_5_disable);
        v0 v01 = this.m();
        InputMethodManager inputMethodManager0 = this.getInputManager();
        v01.inputText.showKeyboard(inputMethodManager0);
        this.m().inputText.setMaxInputCount(15);
        v0 v02 = this.m();
        net.daum.android.cafe.v5.presentation.screen.view.A a0 = new net.daum.android.cafe.v5.presentation.screen.view.A();
        v02.inputText.addFilter(a0);
        v0 v03 = this.m();
        net.daum.android.cafe.v5.presentation.screen.view.g g0 = new net.daum.android.cafe.v5.presentation.screen.view.g();
        v03.inputText.addFilter(g0);
        v0 v04 = this.m();
        net.daum.android.cafe.v5.presentation.screen.ocafe.create.g g1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.create.g(this, 1);
        OcafeInputTextLayout.onTextChangedWithDebounce$default(v04.inputText, 0L, g1, null, 5, null).subscribe(new t(new s(this, 0)));
    }

    public final v0 m() {
        return (v0)this.q.getValue(this, OcafeCreateOtableEditNameFragment.u[0]);
    }

    public final OcafeCreateOtableEditNameViewModel n() {
        return (OcafeCreateOtableEditNameViewModel)this.s.getValue(this, OcafeCreateOtableEditNameFragment.u[1]);
    }

    public final void observeViewModel() {
        FlowKt.launchWithLifecycle$default(this.n().getSuggestedItemsFlow(), this, null, new p(null) {
            Object L$0;
            int label;

            {
                OcafeCreateOtableEditNameFragment.this = ocafeCreateOtableEditNameFragment0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.create.OcafeCreateOtableEditNameFragment.observeViewModel.1(OcafeCreateOtableEditNameFragment.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((OtableNameHint)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(OtableNameHint otableNameHint0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.create.OcafeCreateOtableEditNameFragment.observeViewModel.1)this.create(otableNameHint0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                OtableNameHint otableNameHint0 = (OtableNameHint)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                List list0 = s0.plus(otableNameHint0.getDuplicateTableList(OcafeCreateOtableEditNameFragment.this.n().getInitName()), otableNameHint0.getRecommendTables());
                OcafeCreateOtableEditNameFragment.this.t.submitList(list0);
                ViewKt.setVisibleOrInVisible(OcafeCreateOtableEditNameFragment.this.m().rcvRecommendTables, !list0.isEmpty());
                return L.INSTANCE;
            }
        }, 2, null);
        FlowKt.launchWithLifecycle$default(this.n().getDraftTableNameFlow(), this, null, new p(null) {
            Object L$0;
            int label;

            {
                OcafeCreateOtableEditNameFragment.this = ocafeCreateOtableEditNameFragment0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.create.OcafeCreateOtableEditNameFragment.observeViewModel.2(OcafeCreateOtableEditNameFragment.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((o)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(o o0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.create.OcafeCreateOtableEditNameFragment.observeViewModel.2)this.create(o0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                o o0 = (o)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                v0 v00 = OcafeCreateOtableEditNameFragment.this.m();
                String s = o0.getString();
                v00.inputText.setText(s, true);
                return L.INSTANCE;
            }
        }, 2, null);
        FlowKt.launchWithLifecycle$default(this.n().getFinishEditNameEvent(), this, null, new p(null) {
            Object L$0;
            int label;

            {
                OcafeCreateOtableEditNameFragment.this = ocafeCreateOtableEditNameFragment0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.create.OcafeCreateOtableEditNameFragment.observeViewModel.3(OcafeCreateOtableEditNameFragment.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((String)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(String s, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.create.OcafeCreateOtableEditNameFragment.observeViewModel.3)this.create(s, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                String s = (String)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                Bundle bundle0 = new Bundle();
                bundle0.putString("EDIT_NAME", s);
                Y.setFragmentResult(OcafeCreateOtableEditNameFragment.this, "OCAFE_CREATE_OTABLE_EDIT_NAME_REQUEST_KEY", bundle0);
                OcafeCreateOtableEditNameFragment.access$navigateUp(OcafeCreateOtableEditNameFragment.this);
                return L.INSTANCE;
            }
        }, 2, null);
        FlowKt.launchWithLifecycle$default(this.n().isAvailableDataFlow(), this, null, new p(null) {
            boolean Z$0;
            int label;

            {
                OcafeCreateOtableEditNameFragment.this = ocafeCreateOtableEditNameFragment0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.create.OcafeCreateOtableEditNameFragment.observeViewModel.4(OcafeCreateOtableEditNameFragment.this, d0);
                d1.Z$0 = ((Boolean)object0).booleanValue();
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Boolean)object0).booleanValue(), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(boolean z, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.create.OcafeCreateOtableEditNameFragment.observeViewModel.4)this.create(Boolean.valueOf(z), d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                boolean z = this.Z$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                OcafeCreateOtableEditNameFragment.access$navigationButtonFinishEnabled(OcafeCreateOtableEditNameFragment.this, z);
                return L.INSTANCE;
            }
        }, 2, null);
        FlowKt.launchWithLifecycle$default(this.n().getNameDraftErrorTypeEvent(), this, null, new p(null) {
            Object L$0;
            int label;

            {
                OcafeCreateOtableEditNameFragment.this = ocafeCreateOtableEditNameFragment0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.create.OcafeCreateOtableEditNameFragment.observeViewModel.5(OcafeCreateOtableEditNameFragment.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.n)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.n n0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.create.OcafeCreateOtableEditNameFragment.observeViewModel.5)this.create(n0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.n n0 = (net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.n)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                if(n0 instanceof net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.k) {
                    OcafeCreateOtableEditNameFragment.this.m().inputText.clearDesc();
                    return L.INSTANCE;
                }
                if(n0 instanceof j) {
                    OcafeInputTextLayout.setDesc$default(OcafeCreateOtableEditNameFragment.this.m().inputText, Z0.ocafe_error_message_for_table_name_already_in_use, Q0.type_red, false, 4, null);
                    return L.INSTANCE;
                }
                if(n0 instanceof net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.m) {
                    OcafeCreateOtableEditNameFragment.this.m().inputText.clearDesc();
                }
                return L.INSTANCE;
            }
        }, 2, null);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        v0 v00 = v0.inflate(layoutInflater0, viewGroup0, false);
        A.checkNotNullExpressionValue(v00, "inflate(...)");
        this.q.setValue(this, OcafeCreateOtableEditNameFragment.u[0], v00);
        this.initView();
        this.observeViewModel();
        this.setData();
        View view0 = this.m().getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    public final void setData() {
        if(!this.n().isEditMode()) {
            this.m().inputText.setHint(Z0.OcafeCreateOtableActivity_guide_for_create_table_name);
        }
        this.m().navigationBar.setTitleText(Z0.OcafeCreateOtableActivity_table_name);
    }

    public final void setInputManager(InputMethodManager inputMethodManager0) {
        A.checkNotNullParameter(inputMethodManager0, "<set-?>");
        this.inputManager = inputMethodManager0;
    }
}

