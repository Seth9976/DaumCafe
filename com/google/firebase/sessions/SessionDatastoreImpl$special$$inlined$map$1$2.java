package com.google.firebase.sessions;

import androidx.datastore.preferences.core.e;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.flow.i;

public final class SessionDatastoreImpl.special..inlined.map.1.2 implements i {
    public final i b;
    public final SessionDatastoreImpl c;

    public SessionDatastoreImpl.special..inlined.map.1.2(i i0, SessionDatastoreImpl sessionDatastoreImpl0) {
        this.b = i0;
        this.c = sessionDatastoreImpl0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        com.google.firebase.sessions.SessionDatastoreImpl.special..inlined.map.1.2.1 sessionDatastoreImpl$special$$inlined$map$1$2$10;
        if(d0 instanceof com.google.firebase.sessions.SessionDatastoreImpl.special..inlined.map.1.2.1) {
            sessionDatastoreImpl$special$$inlined$map$1$2$10 = (com.google.firebase.sessions.SessionDatastoreImpl.special..inlined.map.1.2.1)d0;
            int v = sessionDatastoreImpl$special$$inlined$map$1$2$10.label;
            if((v & 0x80000000) == 0) {
                sessionDatastoreImpl$special$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        SessionDatastoreImpl.special..inlined.map.1.2.this = sessionDatastoreImpl$special$$inlined$map$1$20;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return SessionDatastoreImpl.special..inlined.map.1.2.this.emit(null, this);
                    }
                };
            }
            else {
                sessionDatastoreImpl$special$$inlined$map$1$2$10.label = v ^ 0x80000000;
            }
        }
        else {
            sessionDatastoreImpl$special$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    SessionDatastoreImpl.special..inlined.map.1.2.this = sessionDatastoreImpl$special$$inlined$map$1$20;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return SessionDatastoreImpl.special..inlined.map.1.2.this.emit(null, this);
                }
            };
        }
        Object object1 = sessionDatastoreImpl$special$$inlined$map$1$2$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(sessionDatastoreImpl$special$$inlined$map$1$2$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                p p0 = SessionDatastoreImpl.access$mapSessionsData(this.c, ((e)object0));
                sessionDatastoreImpl$special$$inlined$map$1$2$10.label = 1;
                return this.b.emit(p0, sessionDatastoreImpl$special$$inlined$map$1$2$10) == object2 ? object2 : L.INSTANCE;
            }
            case 1: {
                r.throwOnFailure(object1);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

