package net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result;

import O7.d;
import U7.l;
import U7.p;
import android.content.Context;
import androidx.compose.runtime.D0;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import net.daum.android.cafe.v5.domain.model.OcafeSearchShotResultOrder;

@d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.OcafeSearchShotResultScreenKt$ShotSearchResultItem$1$1", f = "OcafeSearchShotResultScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OcafeSearchShotResultScreenKt.ShotSearchResultItem.1.1 extends SuspendLambda implements p {
    final Context $context;
    final l $onSortOrderChanged;
    final D0 $showDialog$delegate;
    final OcafeSearchShotResultOrder $sortOrder;
    int label;

    public OcafeSearchShotResultScreenKt.ShotSearchResultItem.1.1(Context context0, OcafeSearchShotResultOrder ocafeSearchShotResultOrder0, l l0, D0 d00, kotlin.coroutines.d d0) {
        this.$context = context0;
        this.$sortOrder = ocafeSearchShotResultOrder0;
        this.$onSortOrderChanged = l0;
        this.$showDialog$delegate = d00;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new OcafeSearchShotResultScreenKt.ShotSearchResultItem.1.1(this.$context, this.$sortOrder, this.$onSortOrderChanged, this.$showDialog$delegate, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((OcafeSearchShotResultScreenKt.ShotSearchResultItem.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        i i0 = new i(0, this.$onSortOrderChanged, this.$showDialog$delegate);
        j j0 = new j(this.$showDialog$delegate, 0);
        net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.l.access$showChangeSortOrderDialog(this.$context, this.$sortOrder.ordinal(), i0, j0);
        return L.INSTANCE;
    }

    private static final L invokeSuspend$lambda$0(l l0, D0 d00, int v) {
        l0.invoke(OcafeSearchShotResultOrder.Companion.get(v));
        net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.l.access$ShotSearchResultItem$lambda$23(d00, false);
        return L.INSTANCE;
    }

    private static final L invokeSuspend$lambda$1(D0 d00) {
        net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.l.access$ShotSearchResultItem$lambda$23(d00, false);
        return L.INSTANCE;
    }
}

