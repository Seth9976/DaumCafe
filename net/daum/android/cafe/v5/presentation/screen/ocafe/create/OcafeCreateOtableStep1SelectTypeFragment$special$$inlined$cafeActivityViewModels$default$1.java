package net.daum.android.cafe.v5.presentation.screen.ocafe.create;

import U7.a;
import X7.f;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.J;
import androidx.fragment.app.O;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.l;
import kotlin.reflect.d;
import kotlin.reflect.z;
import n1.c;
import net.daum.android.cafe.v5.presentation.base.CafeNewBaseAppCompatActivity;
import net.daum.android.cafe.v5.presentation.base.CafeNewBaseFragment;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.M;
import net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableViewModel;

public final class OcafeCreateOtableStep1SelectTypeFragment.special..inlined.cafeActivityViewModels.default.1 implements f {
    public final Ref.ObjectRef a;
    public final CafeNewBaseFragment b;
    public final a c;
    public final a d;

    public OcafeCreateOtableStep1SelectTypeFragment.special..inlined.cafeActivityViewModels.default.1(Ref.ObjectRef ref$ObjectRef0, CafeNewBaseFragment cafeNewBaseFragment0, a a0, a a1) {
        this.a = ref$ObjectRef0;
        this.b = cafeNewBaseFragment0;
        this.c = a0;
        this.d = a1;
        super();
    }

    @Override  // X7.f
    public Object getValue(Object object0, z z0) {
        return this.getValue(((M)object0), z0);
    }

    public final CafeStateViewModel getValue(M m0, z z0) {
        CafeStateViewModel cafeStateViewModel0;
        A.checkNotNullParameter(m0, "thisRef");
        A.checkNotNullParameter(z0, "property");
        Ref.ObjectRef ref$ObjectRef0 = this.a;
        l l0 = (l)ref$ObjectRef0.element;
        if(l0 == null) {
        label_7:
            d d0 = G.getOrCreateKotlinClass(OcafeCreateOtableViewModel.class);
            CafeNewBaseFragment cafeNewBaseFragment0 = this.b;
            net.daum.android.cafe.v5.presentation.screen.ocafe.create.OcafeCreateOtableStep1SelectTypeFragment.special..inlined.cafeActivityViewModels.default.1.1 ocafeCreateOtableStep1SelectTypeFragment$special$$inlined$cafeActivityViewModels$default$1$10 = new a() {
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
            };
            net.daum.android.cafe.v5.presentation.screen.ocafe.create.OcafeCreateOtableStep1SelectTypeFragment.special..inlined.cafeActivityViewModels.default.1.2 ocafeCreateOtableStep1SelectTypeFragment$special$$inlined$cafeActivityViewModels$default$1$20 = new a(cafeNewBaseFragment0) {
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
            };
            a a0 = this.d;
            if(a0 == null) {
                a0 = new a() {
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
                };
            }
            l l1 = FragmentViewModelLazyKt.createViewModelLazy(cafeNewBaseFragment0, d0, ocafeCreateOtableStep1SelectTypeFragment$special$$inlined$cafeActivityViewModels$default$1$10, ocafeCreateOtableStep1SelectTypeFragment$special$$inlined$cafeActivityViewModels$default$1$20, a0);
            ref$ObjectRef0.element = l1;
            cafeStateViewModel0 = (CafeStateViewModel)l1.getValue();
            O o0 = cafeNewBaseFragment0.getActivity();
            CafeNewBaseAppCompatActivity cafeNewBaseAppCompatActivity0 = o0 instanceof CafeNewBaseAppCompatActivity ? ((CafeNewBaseAppCompatActivity)o0) : null;
            if(cafeNewBaseAppCompatActivity0 != null) {
                cafeNewBaseAppCompatActivity0.registerEvent(cafeStateViewModel0);
            }
        }
        else {
            cafeStateViewModel0 = (CafeStateViewModel)l0.getValue();
            if(cafeStateViewModel0 == null) {
                goto label_7;
            }
        }
        return cafeStateViewModel0;
    }
}

