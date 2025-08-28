package net.daum.android.cafe.v5.data.repository;

import Cc.a;
import O7.i;
import U7.p;
import Yb.c;
import java.util.List;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.BooleanRef;
import kotlin.r;
import kotlin.text.T;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.db.history.visit.VisitLogDao;
import net.daum.android.cafe.db.history.visit.VisitLogDao_Impl;
import net.daum.android.cafe.db.history.visit.b;
import net.daum.android.cafe.db.history.visit.e;
import net.daum.android.cafe.feature.login.daum.repository.DaumLoginRepositoryImpl;
import net.daum.android.cafe.v5.data.model.EmptyDTO;
import net.daum.android.cafe.v5.data.model.request.CafeRescoreRequestDTO;
import retrofit2.HttpException;

public final class VisitLogRepositoryImpl implements U, V, W {
    public static final int $stable = 8;
    public final VisitLogDao a;
    public final a b;
    public final net.daum.android.cafe.feature.login.domain.repository.a c;

    public VisitLogRepositoryImpl(VisitLogDao visitLogDao0, a a0, net.daum.android.cafe.feature.login.domain.repository.a a1) {
        A.checkNotNullParameter(visitLogDao0, "visitLogDao");
        A.checkNotNullParameter(a0, "homeApi");
        A.checkNotNullParameter(a1, "loginRepository");
        super();
        this.a = visitLogDao0;
        this.b = a0;
        this.c = a1;
    }

    public final Object a(p p0, d d0) {
        VisitLogRepositoryImpl.whenUserIdValid.1 visitLogRepositoryImpl$whenUserIdValid$10;
        if(d0 instanceof VisitLogRepositoryImpl.whenUserIdValid.1) {
            visitLogRepositoryImpl$whenUserIdValid$10 = (VisitLogRepositoryImpl.whenUserIdValid.1)d0;
            int v = visitLogRepositoryImpl$whenUserIdValid$10.label;
            if((v & 0x80000000) == 0) {
                visitLogRepositoryImpl$whenUserIdValid$10 = new VisitLogRepositoryImpl.whenUserIdValid.1(this, d0);
            }
            else {
                visitLogRepositoryImpl$whenUserIdValid$10.label = v ^ 0x80000000;
            }
        }
        else {
            visitLogRepositoryImpl$whenUserIdValid$10 = new VisitLogRepositoryImpl.whenUserIdValid.1(this, d0);
        }
        Object object0 = visitLogRepositoryImpl$whenUserIdValid$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(visitLogRepositoryImpl$whenUserIdValid$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                h h0 = ((DaumLoginRepositoryImpl)this.c).getLoginStateChangedFlow();
                visitLogRepositoryImpl$whenUserIdValid$10.L$0 = p0;
                visitLogRepositoryImpl$whenUserIdValid$10.label = 1;
                object0 = j.firstOrNull(h0, visitLogRepositoryImpl$whenUserIdValid$10);
                if(object0 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                p0 = (p)visitLogRepositoryImpl$whenUserIdValid$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            case 2: {
                String s = (String)visitLogRepositoryImpl$whenUserIdValid$10.L$2;
                c c0 = (c)visitLogRepositoryImpl$whenUserIdValid$10.L$1;
                p p1 = (p)visitLogRepositoryImpl$whenUserIdValid$10.L$0;
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(((c)object0) != null && ((c)object0) instanceof Yb.a) {
            String s1 = ((Yb.a)(((c)object0))).getData().getUserId();
            if(s1 != null && !T.isBlank(s1)) {
                visitLogRepositoryImpl$whenUserIdValid$10.L$0 = null;
                visitLogRepositoryImpl$whenUserIdValid$10.L$1 = i.nullOutSpilledVariable(((c)object0));
                visitLogRepositoryImpl$whenUserIdValid$10.L$2 = null;
                visitLogRepositoryImpl$whenUserIdValid$10.I$0 = 0;
                visitLogRepositoryImpl$whenUserIdValid$10.I$1 = 0;
                visitLogRepositoryImpl$whenUserIdValid$10.label = 2;
                if(p0.invoke(s1, visitLogRepositoryImpl$whenUserIdValid$10) == object1) {
                    return object1;
                }
            }
        }
        return L.INSTANCE;
    }

    public static final Object access$rescoreQuickIcon(VisitLogRepositoryImpl visitLogRepositoryImpl0, CafeRescoreRequestDTO cafeRescoreRequestDTO0, d d0) {
        VisitLogRepositoryImpl.rescoreQuickIcon.1 visitLogRepositoryImpl$rescoreQuickIcon$10;
        visitLogRepositoryImpl0.getClass();
        if(d0 instanceof VisitLogRepositoryImpl.rescoreQuickIcon.1) {
            visitLogRepositoryImpl$rescoreQuickIcon$10 = (VisitLogRepositoryImpl.rescoreQuickIcon.1)d0;
            int v = visitLogRepositoryImpl$rescoreQuickIcon$10.label;
            if((v & 0x80000000) == 0) {
                visitLogRepositoryImpl$rescoreQuickIcon$10 = new VisitLogRepositoryImpl.rescoreQuickIcon.1(visitLogRepositoryImpl0, d0);
            }
            else {
                visitLogRepositoryImpl$rescoreQuickIcon$10.label = v ^ 0x80000000;
            }
        }
        else {
            visitLogRepositoryImpl$rescoreQuickIcon$10 = new VisitLogRepositoryImpl.rescoreQuickIcon.1(visitLogRepositoryImpl0, d0);
        }
        Object object0 = visitLogRepositoryImpl$rescoreQuickIcon$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(visitLogRepositoryImpl$rescoreQuickIcon$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    h h0 = visitLogRepositoryImpl0.b.rescoreQuickIcon(cafeRescoreRequestDTO0);
                    visitLogRepositoryImpl$rescoreQuickIcon$10.L$0 = null;
                    visitLogRepositoryImpl$rescoreQuickIcon$10.label = 1;
                    object0 = j.first(h0, visitLogRepositoryImpl$rescoreQuickIcon$10);
                    if(object0 == object1) {
                        return object1;
                    }
                    goto label_23;
                }
                catch(Exception exception0) {
                    break;
                }
            }
            case 1: {
                CafeRescoreRequestDTO cafeRescoreRequestDTO1 = (CafeRescoreRequestDTO)visitLogRepositoryImpl$rescoreQuickIcon$10.L$0;
                try {
                    r.throwOnFailure(object0);
                label_23:
                    EmptyDTO emptyDTO0 = (EmptyDTO)object0;
                    return L.INSTANCE;
                }
                catch(Exception exception0) {
                    break;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        RescoreFailedException rescoreFailedException0 = new RescoreFailedException(exception0);
        if(exception0 instanceof HttpException) {
            try {
                S5.a.getCrashlytics(j6.a.INSTANCE).recordException(rescoreFailedException0);
                throw rescoreFailedException0;
            }
            catch(Throwable throwable0) {
            }
            r.createFailure(throwable0);
        }
        throw rescoreFailedException0;
    }

    public static final Object access$whenUserIdValid(VisitLogRepositoryImpl visitLogRepositoryImpl0, p p0, d d0) {
        return visitLogRepositoryImpl0.a(p0, d0);
    }

    @Override  // net.daum.android.cafe.v5.data.repository.U
    public Object removeLogsExceptForMine(d d0) {
        Object object0 = this.a(new p(null) {
            Object L$0;
            int label;

            {
                VisitLogRepositoryImpl.this = visitLogRepositoryImpl0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.data.repository.VisitLogRepositoryImpl.removeLogsExceptForMine.2(VisitLogRepositoryImpl.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((String)object0), ((d)object1));
            }

            public final Object invoke(String s, d d0) {
                return ((net.daum.android.cafe.v5.data.repository.VisitLogRepositoryImpl.removeLogsExceptForMine.2)this.create(s, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                String s = (String)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.L$0 = null;
                        this.label = 1;
                        object0 = ((VisitLogDao_Impl)VisitLogRepositoryImpl.this.a).removeLogsExceptUserId(s, this);
                        return object0 == object1 ? object1 : object0;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return object0;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // net.daum.android.cafe.v5.data.repository.W
    public Object sendLogs(d d0) {
        net.daum.android.cafe.v5.data.repository.VisitLogRepositoryImpl.sendLogs.1 visitLogRepositoryImpl$sendLogs$10;
        if(d0 instanceof net.daum.android.cafe.v5.data.repository.VisitLogRepositoryImpl.sendLogs.1) {
            visitLogRepositoryImpl$sendLogs$10 = (net.daum.android.cafe.v5.data.repository.VisitLogRepositoryImpl.sendLogs.1)d0;
            int v = visitLogRepositoryImpl$sendLogs$10.label;
            if((v & 0x80000000) == 0) {
                visitLogRepositoryImpl$sendLogs$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        VisitLogRepositoryImpl.this = visitLogRepositoryImpl0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return VisitLogRepositoryImpl.this.sendLogs(this);
                    }
                };
            }
            else {
                visitLogRepositoryImpl$sendLogs$10.label = v ^ 0x80000000;
            }
        }
        else {
            visitLogRepositoryImpl$sendLogs$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    VisitLogRepositoryImpl.this = visitLogRepositoryImpl0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return VisitLogRepositoryImpl.this.sendLogs(this);
                }
            };
        }
        Object object0 = visitLogRepositoryImpl$sendLogs$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(visitLogRepositoryImpl$sendLogs$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                Ref.BooleanRef ref$BooleanRef0 = new Ref.BooleanRef();
                net.daum.android.cafe.v5.data.repository.VisitLogRepositoryImpl.sendLogs.2 visitLogRepositoryImpl$sendLogs$20 = new p(this, null) {
                    final Ref.BooleanRef $ret;
                    Object L$0;
                    Object L$1;
                    int label;

                    {
                        this.$ret = ref$BooleanRef0;
                        VisitLogRepositoryImpl.this = visitLogRepositoryImpl0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        d d1 = new net.daum.android.cafe.v5.data.repository.VisitLogRepositoryImpl.sendLogs.2(this.$ret, VisitLogRepositoryImpl.this, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((String)object0), ((d)object1));
                    }

                    public final Object invoke(String s, d d0) {
                        return ((net.daum.android.cafe.v5.data.repository.VisitLogRepositoryImpl.sendLogs.2)this.create(s, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Ref.BooleanRef ref$BooleanRef0;
                        String s = (String)this.L$0;
                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                ref$BooleanRef0 = this.$ret;
                                net.daum.android.cafe.v5.data.repository.VisitLogRepositoryImpl.sendLogs.2.1 visitLogRepositoryImpl$sendLogs$2$10 = new p(null) {
                                    Object L$0;
                                    Object L$1;
                                    int label;

                                    {
                                        VisitLogRepositoryImpl.this = visitLogRepositoryImpl0;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final d create(Object object0, d d0) {
                                        d d1 = new net.daum.android.cafe.v5.data.repository.VisitLogRepositoryImpl.sendLogs.2.1(VisitLogRepositoryImpl.this, d0);
                                        d1.L$0 = object0;
                                        return d1;
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        return this.invoke(((List)object0), ((d)object1));
                                    }

                                    public final Object invoke(List list0, d d0) {
                                        return ((net.daum.android.cafe.v5.data.repository.VisitLogRepositoryImpl.sendLogs.2.1)this.create(list0, d0)).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        VisitLogRepositoryImpl visitLogRepositoryImpl0;
                                        List list0 = (List)this.L$0;
                                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                        switch(this.label) {
                                            case 0: {
                                                r.throwOnFailure(object0);
                                                visitLogRepositoryImpl0 = VisitLogRepositoryImpl.this;
                                                this.L$0 = null;
                                                this.L$1 = visitLogRepositoryImpl0;
                                                this.label = 1;
                                                object0 = CafeRescoreRequestDTO.Companion.create(list0, this);
                                                if(object0 == object1) {
                                                    return object1;
                                                }
                                                break;
                                            }
                                            case 1: {
                                                visitLogRepositoryImpl0 = (VisitLogRepositoryImpl)this.L$1;
                                                r.throwOnFailure(object0);
                                                break;
                                            }
                                            case 2: {
                                                r.throwOnFailure(object0);
                                                return L.INSTANCE;
                                            }
                                            default: {
                                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                            }
                                        }
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.label = 2;
                                        return VisitLogRepositoryImpl.access$rescoreQuickIcon(visitLogRepositoryImpl0, ((CafeRescoreRequestDTO)object0), this) == object1 ? object1 : L.INSTANCE;
                                    }
                                };
                                this.L$0 = s;
                                this.L$1 = ref$BooleanRef0;
                                this.label = 1;
                                object0 = ((VisitLogDao_Impl)VisitLogRepositoryImpl.this.a).getLogsAndClear(s, visitLogRepositoryImpl$sendLogs$2$10, this);
                                if(object0 == object1) {
                                    return object1;
                                }
                                goto label_15;
                            }
                            case 1: {
                                ref$BooleanRef0 = (Ref.BooleanRef)this.L$1;
                                r.throwOnFailure(object0);
                            label_15:
                                ref$BooleanRef0.element = ((Boolean)object0).booleanValue();
                                if(this.$ret.element) {
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.label = 2;
                                    object0 = ((VisitLogDao_Impl)VisitLogRepositoryImpl.this.a).getCount(s, this);
                                    if(object0 == object1) {
                                        return object1;
                                    }
                                    goto label_24;
                                }
                                break;
                            }
                            case 2: {
                                r.throwOnFailure(object0);
                            label_24:
                                if(((Number)object0).intValue() > 0) {
                                    this.$ret.element = false;
                                }
                                break;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                        return L.INSTANCE;
                    }
                };
                visitLogRepositoryImpl$sendLogs$10.L$0 = ref$BooleanRef0;
                visitLogRepositoryImpl$sendLogs$10.label = 1;
                return this.a(visitLogRepositoryImpl$sendLogs$20, visitLogRepositoryImpl$sendLogs$10) == object1 ? object1 : O7.a.boxBoolean(ref$BooleanRef0.element);
            }
            case 1: {
                Ref.BooleanRef ref$BooleanRef1 = (Ref.BooleanRef)visitLogRepositoryImpl$sendLogs$10.L$0;
                r.throwOnFailure(object0);
                return O7.a.boxBoolean(ref$BooleanRef1.element);
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    @Override  // net.daum.android.cafe.v5.data.repository.V
    public Object visitCafeArticle(String s, String s1, String s2, d d0) {
        Object object0 = this.a(new p(s, s1, s2, null) {
            final String $dataid;
            final String $fldid;
            final String $grpcode;
            Object L$0;
            int label;

            {
                VisitLogRepositoryImpl.this = visitLogRepositoryImpl0;
                this.$grpcode = s;
                this.$fldid = s1;
                this.$dataid = s2;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.data.repository.VisitLogRepositoryImpl.visitCafeArticle.2(VisitLogRepositoryImpl.this, this.$grpcode, this.$fldid, this.$dataid, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((String)object0), ((d)object1));
            }

            public final Object invoke(String s, d d0) {
                return ((net.daum.android.cafe.v5.data.repository.VisitLogRepositoryImpl.visitCafeArticle.2)this.create(s, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                String s = (String)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        net.daum.android.cafe.db.history.visit.a a0 = new net.daum.android.cafe.db.history.visit.a(s, this.$grpcode, this.$fldid, this.$dataid);
                        this.L$0 = null;
                        this.label = 1;
                        return ((VisitLogDao_Impl)VisitLogRepositoryImpl.this.a).insertLog(a0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // net.daum.android.cafe.v5.data.repository.V
    public Object visitCafeFolder(String s, String s1, d d0) {
        Object object0 = this.a(new p(s, s1, null) {
            final String $fldid;
            final String $grpcode;
            Object L$0;
            int label;

            {
                VisitLogRepositoryImpl.this = visitLogRepositoryImpl0;
                this.$grpcode = s;
                this.$fldid = s1;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.data.repository.VisitLogRepositoryImpl.visitCafeFolder.2(VisitLogRepositoryImpl.this, this.$grpcode, this.$fldid, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((String)object0), ((d)object1));
            }

            public final Object invoke(String s, d d0) {
                return ((net.daum.android.cafe.v5.data.repository.VisitLogRepositoryImpl.visitCafeFolder.2)this.create(s, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                String s = (String)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        b b0 = new b(s, this.$grpcode, this.$fldid);
                        this.L$0 = null;
                        this.label = 1;
                        return ((VisitLogDao_Impl)VisitLogRepositoryImpl.this.a).insertLog(b0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // net.daum.android.cafe.v5.data.repository.V
    public Object visitCafeHome(String s, d d0) {
        Object object0 = this.a(new p(s, null) {
            final String $grpcode;
            Object L$0;
            int label;

            {
                VisitLogRepositoryImpl.this = visitLogRepositoryImpl0;
                this.$grpcode = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.data.repository.VisitLogRepositoryImpl.visitCafeHome.2(VisitLogRepositoryImpl.this, this.$grpcode, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((String)object0), ((d)object1));
            }

            public final Object invoke(String s, d d0) {
                return ((net.daum.android.cafe.v5.data.repository.VisitLogRepositoryImpl.visitCafeHome.2)this.create(s, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                String s = (String)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        net.daum.android.cafe.db.history.visit.c c0 = new net.daum.android.cafe.db.history.visit.c(s, this.$grpcode);
                        this.L$0 = null;
                        this.label = 1;
                        return ((VisitLogDao_Impl)VisitLogRepositoryImpl.this.a).insertLog(c0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // net.daum.android.cafe.v5.data.repository.V
    public Object visitOcafeHome(long v, d d0) {
        Object object0 = this.a(new p(v, null) {
            final long $tableId;
            Object L$0;
            int label;

            {
                VisitLogRepositoryImpl.this = visitLogRepositoryImpl0;
                this.$tableId = v;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.data.repository.VisitLogRepositoryImpl.visitOcafeHome.2(VisitLogRepositoryImpl.this, this.$tableId, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((String)object0), ((d)object1));
            }

            public final Object invoke(String s, d d0) {
                return ((net.daum.android.cafe.v5.data.repository.VisitLogRepositoryImpl.visitOcafeHome.2)this.create(s, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                String s = (String)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        net.daum.android.cafe.db.history.visit.d d0 = new net.daum.android.cafe.db.history.visit.d(s, O7.a.boxLong(this.$tableId));
                        this.L$0 = null;
                        this.label = 1;
                        return ((VisitLogDao_Impl)VisitLogRepositoryImpl.this.a).insertLog(d0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // net.daum.android.cafe.v5.data.repository.V
    public Object visitOcafePost(long v, String s, d d0) {
        Object object0 = this.a(new p(v, s, null) {
            final String $postId;
            final long $tableId;
            Object L$0;
            int label;

            {
                VisitLogRepositoryImpl.this = visitLogRepositoryImpl0;
                this.$tableId = v;
                this.$postId = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.data.repository.VisitLogRepositoryImpl.visitOcafePost.2(VisitLogRepositoryImpl.this, this.$tableId, this.$postId, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((String)object0), ((d)object1));
            }

            public final Object invoke(String s, d d0) {
                return ((net.daum.android.cafe.v5.data.repository.VisitLogRepositoryImpl.visitOcafePost.2)this.create(s, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                String s = (String)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        e e0 = new e(s, O7.a.boxLong(this.$tableId), this.$postId);
                        this.L$0 = null;
                        this.label = 1;
                        return ((VisitLogDao_Impl)VisitLogRepositoryImpl.this.a).insertLog(e0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

