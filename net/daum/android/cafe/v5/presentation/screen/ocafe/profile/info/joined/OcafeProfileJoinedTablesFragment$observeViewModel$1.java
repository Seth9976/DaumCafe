package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.v5.domain.model.OcafeProfileLookupModel;

@d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined.OcafeProfileJoinedTablesFragment$observeViewModel$1", f = "OcafeProfileJoinedTablesFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/domain/model/OcafeProfileLookupModel;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OcafeProfileJoinedTablesFragment.observeViewModel.1 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public OcafeProfileJoinedTablesFragment.observeViewModel.1(OcafeProfileJoinedTablesFragment ocafeProfileJoinedTablesFragment0, kotlin.coroutines.d d0) {
        OcafeProfileJoinedTablesFragment.this = ocafeProfileJoinedTablesFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OcafeProfileJoinedTablesFragment.observeViewModel.1(OcafeProfileJoinedTablesFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((OcafeProfileLookupModel)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(OcafeProfileLookupModel ocafeProfileLookupModel0, kotlin.coroutines.d d0) {
        return ((OcafeProfileJoinedTablesFragment.observeViewModel.1)this.create(ocafeProfileLookupModel0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        OcafeProfileLookupModel ocafeProfileLookupModel0 = (OcafeProfileLookupModel)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        OcafeProfileJoinedTablesFragment.access$getViewModel(OcafeProfileJoinedTablesFragment.this).fetchJoinedTables(ocafeProfileLookupModel0);
        return L.INSTANCE;
    }
}

