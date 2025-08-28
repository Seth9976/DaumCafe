package net.daum.android.cafe.v5.domain.usecase.user;

import Dc.h;
import U7.p;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.v5.data.repository.OcafeRepositoryImpl;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.domain.model.WriteSelectTableModel;
import net.daum.android.cafe.v5.presentation.model.WriteSelectTableItem;

public final class GetWriteSelectTableUseCase extends BaseUseCase {
    public static final int $stable = 8;
    public final h a;

    public GetWriteSelectTableUseCase(h h0) {
        A.checkNotNullParameter(h0, "repository");
        super();
        this.a = h0;
    }

    public final h getRepository() {
        return this.a;
    }

    public final kotlinx.coroutines.flow.h invoke(String s, String s1) {
        A.checkNotNullParameter(s, "title");
        A.checkNotNullParameter(s1, "content");
        return BaseUseCase.toAsyncState$default(this, ((OcafeRepositoryImpl)this.a).getRecommendWriteTargetTables(s, s1), false, null, null, new p() {
            Object L$0;
            int label;

            {
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.domain.usecase.user.GetWriteSelectTableUseCase.invoke.1(d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((WriteSelectTableModel)object0), ((d)object1));
            }

            public final Object invoke(WriteSelectTableModel writeSelectTableModel0, d d0) {
                return ((net.daum.android.cafe.v5.domain.usecase.user.GetWriteSelectTableUseCase.invoke.1)this.create(writeSelectTableModel0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                WriteSelectTableModel writeSelectTableModel0 = (WriteSelectTableModel)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                return WriteSelectTableItem.Companion.from(writeSelectTableModel0);
            }
        }, 7, null);
    }
}

