package net.daum.android.cafe.v5.presentation.screen.otable.enter;

import O7.d;
import U7.l;
import U7.p;
import androidx.fragment.app.A0;
import androidx.room.S;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import net.daum.android.cafe.v5.presentation.model.OtableHome;
import net.daum.android.cafe.v5.presentation.model.TableJoinConditionOfUser;
import net.daum.android.cafe.v5.presentation.screen.ocafe.certified.CertifiedTableEnterFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.G;
import net.daum.android.cafe.v5.presentation.screen.otable.J;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableActivity;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.enter.OtableStartDelegator$1", f = "OtableStartDelegator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/presentation/screen/otable/enter/OtableEnterAction;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableStartDelegator.1 extends SuspendLambda implements p {
    final OtableActivity $activity;
    final A0 $fragmentManager;
    final l $onError;
    final l $onStart;
    final OtableViewModel $viewModel;
    Object L$0;
    int label;

    public OtableStartDelegator.1(r r0, A0 a00, l l0, l l1, OtableActivity otableActivity0, OtableViewModel otableViewModel0, kotlin.coroutines.d d0) {
        r.this = r0;
        this.$fragmentManager = a00;
        this.$onStart = l0;
        this.$onError = l1;
        this.$activity = otableActivity0;
        this.$viewModel = otableViewModel0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OtableStartDelegator.1(r.this, this.$fragmentManager, this.$onStart, this.$onError, this.$activity, this.$viewModel, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((g)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(g g0, kotlin.coroutines.d d0) {
        return ((OtableStartDelegator.1)this.create(g0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        g g0 = (g)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        kotlin.r.throwOnFailure(object0);
        if(g0 instanceof f) {
            String s = ((f)g0).getTableName();
            String s1 = ((f)g0).getTableDescription();
            TableJoinConditionOfUser tableJoinConditionOfUser0 = ((f)g0).getTableJoinConditionOfUser();
            net.daum.android.cafe.v5.presentation.screen.otable.enter.p p0 = new net.daum.android.cafe.v5.presentation.screen.otable.enter.p(g0, r.this, this.$activity);
            r.access$showCertifiedTableCertifyDialog(r.this, this.$fragmentManager, s, s1, tableJoinConditionOfUser0, p0);
            return L.INSTANCE;
        }
        if(g0 instanceof net.daum.android.cafe.v5.presentation.screen.otable.enter.d) {
            String s2 = ((net.daum.android.cafe.v5.presentation.screen.otable.enter.d)g0).getTableName();
            String s3 = ((net.daum.android.cafe.v5.presentation.screen.otable.enter.d)g0).getTableDescription();
            TableJoinConditionOfUser tableJoinConditionOfUser1 = ((net.daum.android.cafe.v5.presentation.screen.otable.enter.d)g0).getTableJoinConditionOfUser();
            net.daum.android.cafe.v5.presentation.screen.otable.enter.p p1 = new net.daum.android.cafe.v5.presentation.screen.otable.enter.p(r.this, g0, this.$viewModel);
            r.access$showCertifiedTableEnterDialog(r.this, this.$fragmentManager, s2, s3, tableJoinConditionOfUser1, true, p1);
            return L.INSTANCE;
        }
        if(g0 instanceof e) {
            String s4 = ((e)g0).getTableName();
            String s5 = ((e)g0).getTableDescription();
            TableJoinConditionOfUser tableJoinConditionOfUser2 = ((e)g0).getTableJoinConditionOfUser();
            r.this.getClass();
            S s6 = new S(null, 13);
            o o0 = new o(r.this, 2);
            CertifiedTableEnterFragment.Companion.create(s4, s5, tableJoinConditionOfUser2, false, s6, o0).show(this.$fragmentManager, CertifiedTableEnterFragment.Companion.getTAG());
            return L.INSTANCE;
        }
        if(g0 instanceof a) {
            OtableHome otableHome0 = ((a)g0).getOtableHome();
            r.access$getOnEnterInternal$p(r.this).invoke(otableHome0);
            return L.INSTANCE;
        }
        if(g0 instanceof c) {
            J j0 = new J(((c)g0).getRestrictedType());
            this.$onStart.invoke(j0);
            return L.INSTANCE;
        }
        if(!(g0 instanceof b)) {
            throw new NoWhenBranchMatchedException();
        }
        this.$onError.invoke(G.INSTANCE);
        return L.INSTANCE;
    }

    private static final L invokeSuspend$lambda$0(g g0, r r0, OtableActivity otableActivity0) {
        if(!((f)g0).getTableJoinConditionOfUser().isGenderBirthdayCertified()) {
            r.access$startRealNameCheckActivity(r0, otableActivity0);
        }
        return L.INSTANCE;
    }

    private static final L invokeSuspend$lambda$1(r r0, g g0, OtableViewModel otableViewModel0) {
        r.access$getOnEnterInternal$p(r0).invoke(((net.daum.android.cafe.v5.presentation.screen.otable.enter.d)g0).getOtableHome());
        otableViewModel0.setTableEntered();
        return L.INSTANCE;
    }
}

