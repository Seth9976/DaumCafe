package net.daum.android.cafe.activity.myfeed;

import U7.a;
import U7.l;
import X7.f;
import androidx.lifecycle.ViewModelLazy;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.reflect.d;
import kotlin.reflect.z;
import net.daum.android.cafe.v5.presentation.base.CafeNewBaseAppCompatActivity;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.M;
import net.daum.android.cafe.v5.presentation.base.N;

public final class h implements f {
    public final Ref.ObjectRef a;
    public final a b;
    public final a c;
    public final a d;
    public final l e;
    public final CafeNewBaseAppCompatActivity f;

    public h(Ref.ObjectRef ref$ObjectRef0, a a0, a a1, a a2, l l0, CafeNewBaseAppCompatActivity cafeNewBaseAppCompatActivity0) {
        this.a = ref$ObjectRef0;
        this.b = a0;
        this.c = a1;
        this.d = a2;
        this.e = l0;
        this.f = cafeNewBaseAppCompatActivity0;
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
            d d0 = G.getOrCreateKotlinClass(MyFeedViewModel.class);
            CafeNewBaseAppCompatActivity cafeNewBaseAppCompatActivity0 = this.f;
            a a0 = this.c;
            if(a0 == null) {
                a0 = new net.daum.android.cafe.activity.myfeed.f(cafeNewBaseAppCompatActivity0);
            }
            a a1 = this.d;
            if(a1 == null) {
                l l1 = this.e;
                a1 = l1 == null ? null : new g(cafeNewBaseAppCompatActivity0, l1);
                if(a1 == null) {
                    a1 = N.INSTANCE;
                }
            }
            ViewModelLazy viewModelLazy0 = new ViewModelLazy(d0, this.b, a0, a1);
            ref$ObjectRef0.element = viewModelLazy0;
            cafeStateViewModel0 = (CafeStateViewModel)viewModelLazy0.getValue();
            cafeNewBaseAppCompatActivity0.registerEvent(cafeStateViewModel0);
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

