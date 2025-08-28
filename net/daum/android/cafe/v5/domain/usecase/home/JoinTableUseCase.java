package net.daum.android.cafe.v5.domain.usecase.home;

import Dc.h;
import U7.p;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.v5.data.repository.OcafeRepositoryImpl;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.domain.model.EmptyModel;

public final class JoinTableUseCase extends BaseUseCase {
    public static final int $stable = 8;
    public final h a;

    public JoinTableUseCase(h h0) {
        A.checkNotNullParameter(h0, "repository");
        super();
        this.a = h0;
    }

    public final h getRepository() {
        return this.a;
    }

    public final kotlinx.coroutines.flow.h invoke(long v, String s) {
        A.checkNotNullParameter(s, "profileId");
        return BaseUseCase.toAsyncState$default(this, j.flatMapConcat(((OcafeRepositoryImpl)this.a).joinTable(v, s), new p(v, null) {
            final long $tableId;
            int label;

            {
                JoinTableUseCase.this = joinTableUseCase0;
                this.$tableId = v;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.domain.usecase.home.JoinTableUseCase.invoke.1(JoinTableUseCase.this, this.$tableId, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((EmptyModel)object0), ((d)object1));
            }

            public final Object invoke(EmptyModel emptyModel0, d d0) {
                return ((net.daum.android.cafe.v5.domain.usecase.home.JoinTableUseCase.invoke.1)this.create(emptyModel0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                return ((OcafeRepositoryImpl)JoinTableUseCase.this.getRepository()).getOtableHome(this.$tableId, false);
            }
        }), false, 1, null);
    }
}

