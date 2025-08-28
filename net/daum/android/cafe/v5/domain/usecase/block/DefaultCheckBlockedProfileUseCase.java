package net.daum.android.cafe.v5.domain.usecase.block;

import Dc.h;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.collections.i0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.v5.data.repository.OcafeRepositoryImpl;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.domain.model.StringIdModel;

public final class DefaultCheckBlockedProfileUseCase extends BaseUseCase implements c {
    public static final int $stable;
    public static final e Companion;
    public final h a;
    public static ArrayList b;

    static {
        DefaultCheckBlockedProfileUseCase.Companion = new e(null);
        DefaultCheckBlockedProfileUseCase.$stable = 8;
    }

    public DefaultCheckBlockedProfileUseCase(h h0) {
        A.checkNotNullParameter(h0, "repository");
        super();
        this.a = h0;
    }

    public final h getRepository() {
        return this.a;
    }

    @Override  // net.daum.android.cafe.v5.domain.usecase.block.c
    public boolean invoke(String s) {
        A.checkNotNullParameter(s, "profileId");
        ArrayList arrayList0 = DefaultCheckBlockedProfileUseCase.b;
        Object object0 = null;
        if(arrayList0 != null) {
            for(Object object1: arrayList0) {
                if(A.areEqual(((String)object1), s)) {
                    object0 = object1;
                    break;
                }
                if(false) {
                    break;
                }
            }
            object0 = (String)object0;
        }
        return object0 != null;
    }

    @Override  // net.daum.android.cafe.v5.domain.usecase.block.c
    public Object prepare(d d0) {
        net.daum.android.cafe.v5.domain.usecase.block.DefaultCheckBlockedProfileUseCase.prepare.1 defaultCheckBlockedProfileUseCase$prepare$10;
        if(d0 instanceof net.daum.android.cafe.v5.domain.usecase.block.DefaultCheckBlockedProfileUseCase.prepare.1) {
            defaultCheckBlockedProfileUseCase$prepare$10 = (net.daum.android.cafe.v5.domain.usecase.block.DefaultCheckBlockedProfileUseCase.prepare.1)d0;
            int v = defaultCheckBlockedProfileUseCase$prepare$10.label;
            if((v & 0x80000000) == 0) {
                defaultCheckBlockedProfileUseCase$prepare$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        DefaultCheckBlockedProfileUseCase.this = defaultCheckBlockedProfileUseCase0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return DefaultCheckBlockedProfileUseCase.this.prepare(this);
                    }
                };
            }
            else {
                defaultCheckBlockedProfileUseCase$prepare$10.label = v ^ 0x80000000;
            }
        }
        else {
            defaultCheckBlockedProfileUseCase$prepare$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    DefaultCheckBlockedProfileUseCase.this = defaultCheckBlockedProfileUseCase0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return DefaultCheckBlockedProfileUseCase.this.prepare(this);
                }
            };
        }
        Object object0 = defaultCheckBlockedProfileUseCase$prepare$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(defaultCheckBlockedProfileUseCase$prepare$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(DefaultCheckBlockedProfileUseCase.b == null) {
                    defaultCheckBlockedProfileUseCase$prepare$10.label = 1;
                    if(this.reload(defaultCheckBlockedProfileUseCase$prepare$10) == object1) {
                        return object1;
                    }
                }
                return this;
            }
            case 1: {
                r.throwOnFailure(object0);
                return this;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    @Override  // net.daum.android.cafe.v5.domain.usecase.block.c
    public Object reload(d d0) {
        net.daum.android.cafe.v5.domain.usecase.block.DefaultCheckBlockedProfileUseCase.reload.1 defaultCheckBlockedProfileUseCase$reload$10;
        if(d0 instanceof net.daum.android.cafe.v5.domain.usecase.block.DefaultCheckBlockedProfileUseCase.reload.1) {
            defaultCheckBlockedProfileUseCase$reload$10 = (net.daum.android.cafe.v5.domain.usecase.block.DefaultCheckBlockedProfileUseCase.reload.1)d0;
            int v = defaultCheckBlockedProfileUseCase$reload$10.label;
            if((v & 0x80000000) == 0) {
                defaultCheckBlockedProfileUseCase$reload$10 = new ContinuationImpl(d0) {
                    int I$0;
                    Object L$0;
                    int label;
                    Object result;

                    {
                        DefaultCheckBlockedProfileUseCase.this = defaultCheckBlockedProfileUseCase0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return DefaultCheckBlockedProfileUseCase.this.reload(this);
                    }
                };
            }
            else {
                defaultCheckBlockedProfileUseCase$reload$10.label = v ^ 0x80000000;
            }
        }
        else {
            defaultCheckBlockedProfileUseCase$reload$10 = new ContinuationImpl(d0) {
                int I$0;
                Object L$0;
                int label;
                Object result;

                {
                    DefaultCheckBlockedProfileUseCase.this = defaultCheckBlockedProfileUseCase0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return DefaultCheckBlockedProfileUseCase.this.reload(this);
                }
            };
        }
        Object object0 = defaultCheckBlockedProfileUseCase$reload$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(defaultCheckBlockedProfileUseCase$reload$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    kotlinx.coroutines.flow.h h0 = ((OcafeRepositoryImpl)this.a).getOcafeProfileBlockedIds();
                    defaultCheckBlockedProfileUseCase$reload$10.L$0 = null;
                    defaultCheckBlockedProfileUseCase$reload$10.I$0 = 0;
                    defaultCheckBlockedProfileUseCase$reload$10.label = 1;
                    object0 = j.firstOrNull(h0, defaultCheckBlockedProfileUseCase$reload$10);
                    if(object0 == object1) {
                        return object1;
                    }
                    goto label_23;
                }
                catch(Throwable throwable0) {
                    break;
                }
            }
            case 1: {
                DefaultCheckBlockedProfileUseCase defaultCheckBlockedProfileUseCase0 = (DefaultCheckBlockedProfileUseCase)defaultCheckBlockedProfileUseCase$reload$10.L$0;
                try {
                    r.throwOnFailure(object0);
                label_23:
                    if(((List)object0) != null) {
                        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(((List)object0), 10));
                        for(Object object2: ((List)object0)) {
                            arrayList0.add(((StringIdModel)object2).getId());
                        }
                        DefaultCheckBlockedProfileUseCase.b = arrayList0;
                        return L.INSTANCE;
                    }
                    return L.INSTANCE;
                }
                catch(Throwable throwable0) {
                    break;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        r.createFailure(throwable0);
        return L.INSTANCE;
    }
}

