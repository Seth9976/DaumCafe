package net.daum.android.cafe.activity.cafe.home;

import Ib.X;
import U7.a;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.J;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.l;
import net.daum.android.cafe.activity.CafeBaseFragment;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\f\u001A\u0004\u0018\u00010\r2\u0006\u0010\u000E\u001A\u00020\u000F2\b\u0010\u0010\u001A\u0004\u0018\u00010\u00112\b\u0010\u0012\u001A\u0004\u0018\u00010\u0013H\u0016J\u001A\u0010\u0014\u001A\u00020\u00152\u0006\u0010\u0016\u001A\u00020\r2\b\u0010\u0012\u001A\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0017\u001A\u00020\u0015H\u0002J\u0010\u0010\u0018\u001A\u00020\u00152\u0006\u0010\u0019\u001A\u00020\u001AH\u0002J\b\u0010\u001B\u001A\u00020\u0015H\u0016R\u001B\u0010\u0004\u001A\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\u0006\u0010\u0007R\u0010\u0010\n\u001A\u0004\u0018\u00010\u000BX\u0082\u000E¢\u0006\u0002\n\u0000¨\u0006\u001C"}, d2 = {"Lnet/daum/android/cafe/activity/cafe/home/CafeCompanyInfoFragment;", "Lnet/daum/android/cafe/activity/CafeBaseFragment;", "<init>", "()V", "cafeCompanyInfoViewModel", "Lnet/daum/android/cafe/activity/cafe/home/CafeCompanyInfoViewModel;", "getCafeCompanyInfoViewModel", "()Lnet/daum/android/cafe/activity/cafe/home/CafeCompanyInfoViewModel;", "cafeCompanyInfoViewModel$delegate", "Lkotlin/Lazy;", "binding", "Lnet/daum/android/cafe/databinding/FragmentCafeCompanyInfoBinding;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "initObserve", "startActivityValid", "intent", "Landroid/content/Intent;", "onDestroyView", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CafeCompanyInfoFragment extends CafeBaseFragment {
    public static final int $stable = 8;
    public final l h;
    public X i;

    public CafeCompanyInfoFragment() {
        super();
        this.h = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(c.class), new a() {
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
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        X x0 = X.inflate(this.getLayoutInflater());
        this.i = x0;
        return x0 != null ? x0.getRoot() : null;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onDestroyView() {
        super.onDestroyView();
        this.i = null;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        ((c)this.h.getValue()).getCafeBizInfo().observe(this.getViewLifecycleOwner(), new b(new Ac.c(this, 25)));
    }
}

