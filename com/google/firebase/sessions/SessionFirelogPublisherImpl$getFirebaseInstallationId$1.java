package com.google.firebase.sessions;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "com.google.firebase.sessions.SessionFirelogPublisherImpl", f = "SessionFirelogPublisher.kt", i = {}, l = {0x6F}, m = "getFirebaseInstallationId", n = {}, s = {})
@Metadata(k = 3, mv = {1, 7, 1}, xi = 0x30)
final class SessionFirelogPublisherImpl.getFirebaseInstallationId.1 extends ContinuationImpl {
    int label;
    Object result;

    public SessionFirelogPublisherImpl.getFirebaseInstallationId.1(SessionFirelogPublisherImpl sessionFirelogPublisherImpl0, kotlin.coroutines.d d0) {
        SessionFirelogPublisherImpl.this = sessionFirelogPublisherImpl0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return SessionFirelogPublisherImpl.access$getFirebaseInstallationId(SessionFirelogPublisherImpl.this, this);
    }
}

