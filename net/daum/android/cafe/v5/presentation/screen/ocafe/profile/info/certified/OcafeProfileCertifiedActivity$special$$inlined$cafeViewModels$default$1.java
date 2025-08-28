package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.certified;

import U7.a;
import U7.l;
import X7.f;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.ViewModelLazy;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.reflect.z;
import n1.c;
import net.daum.android.cafe.v5.presentation.base.CafeNewBaseAppCompatActivity;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.M;

public final class OcafeProfileCertifiedActivity.special..inlined.cafeViewModels.default.1 implements f {
    public final Ref.ObjectRef a;
    public final a b;
    public final l c;
    public final CafeNewBaseAppCompatActivity d;
    public final a e;

    public OcafeProfileCertifiedActivity.special..inlined.cafeViewModels.default.1(Ref.ObjectRef ref$ObjectRef0, a a0, l l0, CafeNewBaseAppCompatActivity cafeNewBaseAppCompatActivity0, a a1) {
        this.a = ref$ObjectRef0;
        this.b = a0;
        this.c = l0;
        this.d = cafeNewBaseAppCompatActivity0;
        this.e = a1;
        super();
    }

    @Override  // X7.f
    public Object getValue(Object object0, z z0) {
        return this.getValue(((M)object0), z0);
    }

    public final CafeStateViewModel getValue(M m0, z z0) {
        A.checkNotNullParameter(m0, "thisRef");
        A.checkNotNullParameter(z0, "property");
        Ref.ObjectRef ref$ObjectRef0 = this.a;
        kotlin.l l0 = (kotlin.l)ref$ObjectRef0.element;
        if(l0 != null) {
            CafeStateViewModel cafeStateViewModel0 = (CafeStateViewModel)l0.getValue();
            if(cafeStateViewModel0 != null) {
                return cafeStateViewModel0;
            }
        }
        CafeNewBaseAppCompatActivity cafeNewBaseAppCompatActivity0 = this.d;
        a a0 = this.b;
        if(a0 == null) {
            a0 = null;
            net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.certified.f f0 = this.c == null ? null : new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.certified.f(cafeNewBaseAppCompatActivity0, this.c);
            if(f0 != null) {
                a0 = f0;
            }
        }
        a a1 = this.e;
        if(a1 == null) {
            a1 = new a() {
                final ComponentActivity $this_viewModels;

                {
                    this.$this_viewModels = componentActivity0;
                    super(0);
                }

                public final J0 invoke() {
                    return this.$this_viewModels.getDefaultViewModelProviderFactory();
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }
            };
        }
        ViewModelLazy viewModelLazy0 = new ViewModelLazy(G.getOrCreateKotlinClass(OcafeProfileCertifiedViewModel.class), new a() {
            final ComponentActivity $this_viewModels;

            {
                this.$this_viewModels = componentActivity0;
                super(0);
            }

            public final O0 invoke() {
                return this.$this_viewModels.getViewModelStore();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, a1, new a(cafeNewBaseAppCompatActivity0) {
            final a $extrasProducer;
            final ComponentActivity $this_viewModels;

            {
                this.$extrasProducer = a0;
                this.$this_viewModels = componentActivity0;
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
                    return c0 == null ? this.$this_viewModels.getDefaultViewModelCreationExtras() : c0;
                }
                return this.$this_viewModels.getDefaultViewModelCreationExtras();
            }
        });
        ref$ObjectRef0.element = viewModelLazy0;
        CafeStateViewModel cafeStateViewModel1 = (CafeStateViewModel)viewModelLazy0.getValue();
        cafeNewBaseAppCompatActivity0.registerEvent(cafeStateViewModel1);
        return cafeStateViewModel1;
    }
}

