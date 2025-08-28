package net.daum.android.cafe.v5.presentation.screen.otable.write;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.flow.i;
import net.daum.android.cafe.model.history.ReadUnreadCheckable.Table;
import net.daum.android.cafe.model.history.ReadUnreadCheckable;
import net.daum.android.cafe.v5.domain.model.PostIdModel;

public final class OtableWriteViewModel.write.1.1.2 implements i {
    public final OtableWriteViewModel b;
    public final long c;
    public final String d;

    public OtableWriteViewModel.write.1.1.2(OtableWriteViewModel otableWriteViewModel0, long v, String s) {
        super();
        this.b = otableWriteViewModel0;
        this.c = v;
        this.d = s;
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        return this.emit(((PostIdModel)object0), d0);
    }

    public final Object emit(PostIdModel postIdModel0, d d0) {
        net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteViewModel.write.1.1.2.emit.1 otableWriteViewModel$write$1$1$2$emit$10;
        if(d0 instanceof net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteViewModel.write.1.1.2.emit.1) {
            otableWriteViewModel$write$1$1$2$emit$10 = (net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteViewModel.write.1.1.2.emit.1)d0;
            int v = otableWriteViewModel$write$1$1$2$emit$10.label;
            if((v & 0x80000000) == 0) {
                otableWriteViewModel$write$1$1$2$emit$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        OtableWriteViewModel.write.1.1.2.this = otableWriteViewModel$write$1$1$20;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return OtableWriteViewModel.write.1.1.2.this.emit(null, this);
                    }
                };
            }
            else {
                otableWriteViewModel$write$1$1$2$emit$10.label = v ^ 0x80000000;
            }
        }
        else {
            otableWriteViewModel$write$1$1$2$emit$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    OtableWriteViewModel.write.1.1.2.this = otableWriteViewModel$write$1$1$20;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return OtableWriteViewModel.write.1.1.2.this.emit(null, this);
                }
            };
        }
        Object object0 = otableWriteViewModel$write$1$1$2$emit$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        long v1 = this.c;
        OtableWriteViewModel otableWriteViewModel0 = this.b;
        switch(otableWriteViewModel$write$1$1$2$emit$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                v v2 = new v(v1, postIdModel0.getPostId(), this.d);
                otableWriteViewModel$write$1$1$2$emit$10.L$0 = postIdModel0;
                otableWriteViewModel$write$1$1$2$emit$10.label = 1;
                if(otableWriteViewModel0.emit(otableWriteViewModel0.getUiEvent(), v2, otableWriteViewModel$write$1$1$2$emit$10) == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                postIdModel0 = (PostIdModel)otableWriteViewModel$write$1$1$2$emit$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            case 2: {
                PostIdModel postIdModel1 = (PostIdModel)otableWriteViewModel$write$1$1$2$emit$10.L$0;
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        Table readUnreadCheckable$Table0 = ReadUnreadCheckable.Companion.createTableParam(v1, postIdModel0.getPostId());
        otableWriteViewModel$write$1$1$2$emit$10.L$0 = null;
        otableWriteViewModel$write$1$1$2$emit$10.label = 2;
        return OtableWriteViewModel.access$getUpdateReadPostUseCase$p(otableWriteViewModel0).invoke(readUnreadCheckable$Table0, otableWriteViewModel$write$1$1$2$emit$10) == object1 ? object1 : L.INSTANCE;
    }
}

