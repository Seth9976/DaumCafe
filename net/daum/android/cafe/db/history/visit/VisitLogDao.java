package net.daum.android.cafe.db.history.visit;

import U7.p;
import java.util.List;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;

public interface VisitLogDao {
    static Object access$getLogsAndClear$jd(VisitLogDao visitLogDao0, String s, p p0, d d0) {
        return visitLogDao0.super.getLogsAndClear(s, p0, d0);
    }

    Object getCount(String arg1, d arg2);

    Object getLogs(String arg1, d arg2);

    default Object getLogsAndClear(String s, p p0, d d0) {
        return VisitLogDao.getLogsAndClear$suspendImpl(this, s, p0, d0);
    }

    static Object getLogsAndClear$suspendImpl(VisitLogDao visitLogDao0, String s, p p0, d d0) {
        String s1;
        List list0;
        VisitLogDao visitLogDao1;
        net.daum.android.cafe.db.history.visit.VisitLogDao.getLogsAndClear.1 visitLogDao$getLogsAndClear$10;
        if(d0 instanceof net.daum.android.cafe.db.history.visit.VisitLogDao.getLogsAndClear.1) {
            visitLogDao$getLogsAndClear$10 = (net.daum.android.cafe.db.history.visit.VisitLogDao.getLogsAndClear.1)d0;
            int v = visitLogDao$getLogsAndClear$10.label;
            if((v & 0x80000000) == 0) {
                visitLogDao$getLogsAndClear$10 = new ContinuationImpl(visitLogDao0, d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    Object result;

                    {
                        VisitLogDao.this = visitLogDao0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return VisitLogDao.getLogsAndClear$suspendImpl(VisitLogDao.this, null, null, this);
                    }
                };
            }
            else {
                visitLogDao$getLogsAndClear$10.label = v ^ 0x80000000;
            }
        }
        else {
            visitLogDao$getLogsAndClear$10 = new ContinuationImpl(visitLogDao0, d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int label;
                Object result;

                {
                    VisitLogDao.this = visitLogDao0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return VisitLogDao.getLogsAndClear$suspendImpl(VisitLogDao.this, null, null, this);
                }
            };
        }
        Object object0 = visitLogDao$getLogsAndClear$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(visitLogDao$getLogsAndClear$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                visitLogDao$getLogsAndClear$10.L$0 = visitLogDao0;
                visitLogDao$getLogsAndClear$10.L$1 = s;
                visitLogDao$getLogsAndClear$10.L$2 = p0;
                visitLogDao$getLogsAndClear$10.label = 1;
                object0 = ((VisitLogDao_Impl)visitLogDao0).getLogs(s, visitLogDao$getLogsAndClear$10);
                if(object0 == object1) {
                    return object1;
                }
                visitLogDao1 = (VisitLogDao_Impl)visitLogDao0;
                goto label_28;
            }
            case 1: {
                p0 = (p)visitLogDao$getLogsAndClear$10.L$2;
                s = (String)visitLogDao$getLogsAndClear$10.L$1;
                VisitLogDao visitLogDao2 = (VisitLogDao)visitLogDao$getLogsAndClear$10.L$0;
                r.throwOnFailure(object0);
                visitLogDao1 = visitLogDao2;
            label_28:
                list0 = (List)object0;
                if(!list0.isEmpty()) {
                    visitLogDao$getLogsAndClear$10.L$0 = visitLogDao1;
                    visitLogDao$getLogsAndClear$10.L$1 = s;
                    visitLogDao$getLogsAndClear$10.L$2 = null;
                    visitLogDao$getLogsAndClear$10.L$3 = list0;
                    visitLogDao$getLogsAndClear$10.label = 2;
                    if(p0.invoke(list0, visitLogDao$getLogsAndClear$10) == object1) {
                        return object1;
                    }
                    s1 = s;
                    goto label_45;
                }
                return O7.a.boxBoolean(false);
            }
            case 2: {
                list0 = (List)visitLogDao$getLogsAndClear$10.L$3;
                p p1 = (p)visitLogDao$getLogsAndClear$10.L$2;
                s1 = (String)visitLogDao$getLogsAndClear$10.L$1;
                visitLogDao1 = (VisitLogDao)visitLogDao$getLogsAndClear$10.L$0;
                r.throwOnFailure(object0);
            label_45:
                long v1 = ((h)s0.last(list0)).getAutoId();
                visitLogDao$getLogsAndClear$10.L$0 = null;
                visitLogDao$getLogsAndClear$10.L$1 = null;
                visitLogDao$getLogsAndClear$10.L$2 = null;
                visitLogDao$getLogsAndClear$10.L$3 = null;
                visitLogDao$getLogsAndClear$10.label = 3;
                object0 = ((VisitLogDao_Impl)visitLogDao1).removeLogs(s1, v1, visitLogDao$getLogsAndClear$10);
                if(object0 == object1) {
                    return object1;
                }
                break;
            }
            case 3: {
                List list1 = (List)visitLogDao$getLogsAndClear$10.L$3;
                p p2 = (p)visitLogDao$getLogsAndClear$10.L$2;
                String s2 = (String)visitLogDao$getLogsAndClear$10.L$1;
                VisitLogDao visitLogDao3 = (VisitLogDao)visitLogDao$getLogsAndClear$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        ((Number)object0).intValue();
        return O7.a.boxBoolean(true);
    }

    Object insertLog(h arg1, d arg2);

    Object removeLogs(String arg1, long arg2, d arg3);

    Object removeLogsExceptUserId(String arg1, d arg2);
}

