package net.daum.android.cafe.v5.presentation.screen.ocafe.certified;

import U7.l;
import Vc.u0;
import Z.k;
import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.J;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.P0;
import androidx.lifecycle.r;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Lambda;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.v5.presentation.model.TableJoinUniversityConditionOfUser;

public final class CertifiedTableCertifyFragment extends m {
    public static final int $stable;
    public static final a Companion;
    public final l h;
    public final U7.a i;
    public final kotlin.l j;
    public final n k;
    public static final String l;

    static {
        CertifiedTableCertifyFragment.Companion = new a(null);
        CertifiedTableCertifyFragment.$stable = 8;
        String s = CertifiedTableCertifyFragment.class.getSimpleName();
        A.checkNotNullExpressionValue(s, "getSimpleName(...)");
        CertifiedTableCertifyFragment.l = s;
    }

    public CertifiedTableCertifyFragment(l l0, U7.a a0) {
        A.checkNotNullParameter(l0, "onCertify");
        A.checkNotNullParameter(a0, "onCancel");
        super();
        this.h = l0;
        this.i = a0;
        net.daum.android.cafe.v5.presentation.screen.ocafe.certified.CertifiedTableCertifyFragment.special..inlined.viewModels.default.2 certifiedTableCertifyFragment$special$$inlined$viewModels$default$20 = new U7.a() {
            final U7.a $ownerProducer;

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
        kotlin.l l1 = kotlin.n.lazy(LazyThreadSafetyMode.NONE, certifiedTableCertifyFragment$special$$inlined$viewModels$default$20);
        this.j = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(c.class), new U7.a() {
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
        }, new U7.a(l1) {
            final U7.a $extrasProducer;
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

            public final n1.c invoke() {
                U7.a a0 = this.$extrasProducer;
                if(a0 != null) {
                    n1.c c0 = (n1.c)a0.invoke();
                    if(c0 != null) {
                        return c0;
                    }
                }
                P0 p00 = FragmentViewModelLazyKt.access$viewModels$lambda-1(this.$owner$delegate);
                r r0 = p00 instanceof r ? ((r)p00) : null;
                return r0 != null ? r0.getDefaultViewModelCreationExtras() : n1.a.INSTANCE;
            }
        }, new U7.a(l1) {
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
        });
        this.k = new n(Section.table, Page.table_join, null, true, false, 20, null);

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/fragment/app/Fragment;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$5"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        public final class net.daum.android.cafe.v5.presentation.screen.ocafe.certified.CertifiedTableCertifyFragment.special..inlined.viewModels.default.1 extends Lambda implements U7.a {
            final J $this_viewModels;

            public net.daum.android.cafe.v5.presentation.screen.ocafe.certified.CertifiedTableCertifyFragment.special..inlined.viewModels.default.1(J j0) {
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

    @Override  // Id.h
    public void ComposeView(o o0, int v) {
        int v1;
        o o1 = ((s)o0).startRestartGroup(2074527055);
        if((((v & 6) == 0 ? (((s)o1).changedInstance(this) ? 4 : 2) | v : v) & 3) != 2 || !((s)o1).getSkipping()) {
            if(this.k().getUniversityCondition() == null) {
                v1 = 0;
            }
            else {
                TableJoinUniversityConditionOfUser tableJoinUniversityConditionOfUser0 = this.k().getUniversityCondition();
                v1 = tableJoinUniversityConditionOfUser0 == null || tableJoinUniversityConditionOfUser0.isCertified() ? 0 : 1;
            }
            String s = this.k().getTableName();
            String s1 = this.k().getTableDescription();
            String s2 = k.stringResource(Z0.CertifiedTableEnterFragment_certify, o1, 0);
            boolean z = ((s)o1).changedInstance(this);
            Object object0 = ((s)o1).rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = new net.daum.android.cafe.activity.cafe.menu.view.a(this, 27);
                ((s)o1).updateRememberedValue(object0);
            }
            Xc.c.CertifiedTableContent(null, s, s1, s2, ((boolean)(v1 ^ 1)), ((U7.a)object0), b.rememberComposableLambda(0xAE7EFF9E, true, new u0(this, 13), ((s)o1), 54), ((s)o1), 0x180000, 1);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Ad.b(this, v, 15));
        }
    }

    @Override  // Id.e
    public final n h() {
        return this.k;
    }

    public final String j(boolean z) {
        String s;
        if(z) {
            s = this.getString(Z0.CertifiedTableEnterFragment_certified);
            A.checkNotNull(s);
            return s;
        }
        s = this.getString(Z0.CertifiedTableEnterFragment_need_certify);
        A.checkNotNull(s);
        return s;
    }

    public final c k() {
        return (c)this.j.getValue();
    }

    @Override  // Id.e
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        this.requireDialog().setOnCancelListener(new Ab.c(this, 5));
    }
}

