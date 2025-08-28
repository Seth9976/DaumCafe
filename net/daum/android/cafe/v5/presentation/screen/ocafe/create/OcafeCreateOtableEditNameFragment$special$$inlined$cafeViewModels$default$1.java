package net.daum.android.cafe.v5.presentation.screen.ocafe.create;

import U7.a;
import U7.l;
import X7.f;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.J;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.P0;
import androidx.lifecycle.r;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.n;
import kotlin.reflect.d;
import kotlin.reflect.z;
import n1.c;
import net.daum.android.cafe.v5.presentation.base.CafeNewBaseFragment;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.M;
import net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableEditNameViewModel;

public final class OcafeCreateOtableEditNameFragment.special..inlined.cafeViewModels.default.1 implements f {
    public final Ref.ObjectRef a;
    public final CafeNewBaseFragment b;
    public final a c;
    public final a d;
    public final l e;
    public final a f;

    public OcafeCreateOtableEditNameFragment.special..inlined.cafeViewModels.default.1(Ref.ObjectRef ref$ObjectRef0, CafeNewBaseFragment cafeNewBaseFragment0, a a0, a a1, l l0, a a2) {
        this.a = ref$ObjectRef0;
        this.b = cafeNewBaseFragment0;
        this.c = a0;
        this.d = a1;
        this.e = l0;
        this.f = a2;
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
        kotlin.l l0 = (kotlin.l)ref$ObjectRef0.element;
        if(l0 == null) {
        label_7:
            a a0 = this.c;
            a a1 = this.d;
            if(a1 == null) {
                a1 = null;
                w w0 = this.e == null ? null : new w(a0, this.e);
                if(w0 != null) {
                    a1 = w0;
                }
            }
            net.daum.android.cafe.v5.presentation.screen.ocafe.create.OcafeCreateOtableEditNameFragment.special..inlined.cafeViewModels.default.1.2 ocafeCreateOtableEditNameFragment$special$$inlined$cafeViewModels$default$1$20 = new a() {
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
            kotlin.l l1 = n.lazy(LazyThreadSafetyMode.NONE, ocafeCreateOtableEditNameFragment$special$$inlined$cafeViewModels$default$1$20);
            d d0 = G.getOrCreateKotlinClass(OcafeCreateOtableEditNameViewModel.class);
            net.daum.android.cafe.v5.presentation.screen.ocafe.create.OcafeCreateOtableEditNameFragment.special..inlined.cafeViewModels.default.1.3 ocafeCreateOtableEditNameFragment$special$$inlined$cafeViewModels$default$1$30 = new a() {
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
            };
            net.daum.android.cafe.v5.presentation.screen.ocafe.create.OcafeCreateOtableEditNameFragment.special..inlined.cafeViewModels.default.1.4 ocafeCreateOtableEditNameFragment$special$$inlined$cafeViewModels$default$1$40 = new a(l1) {
                final a $extrasProducer;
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
            };
            CafeNewBaseFragment cafeNewBaseFragment0 = this.b;
            a a2 = this.f;
            if(a2 == null) {
                a2 = new a(l1) {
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
                };
            }
            kotlin.l l2 = FragmentViewModelLazyKt.createViewModelLazy(cafeNewBaseFragment0, d0, ocafeCreateOtableEditNameFragment$special$$inlined$cafeViewModels$default$1$30, ocafeCreateOtableEditNameFragment$special$$inlined$cafeViewModels$default$1$40, a2);
            ref$ObjectRef0.element = l2;
            cafeStateViewModel0 = (CafeStateViewModel)l2.getValue();
            cafeNewBaseFragment0.registerEvent(cafeStateViewModel0);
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

