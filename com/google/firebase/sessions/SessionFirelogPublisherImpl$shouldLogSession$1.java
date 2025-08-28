package com.google.firebase.sessions;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "com.google.firebase.sessions.SessionFirelogPublisherImpl", f = "SessionFirelogPublisher.kt", i = {0}, l = {93}, m = "shouldLogSession", n = {"this"}, s = {"L$0"})
@Metadata(k = 3, mv = {1, 7, 1}, xi = 0x30)
final class SessionFirelogPublisherImpl.shouldLogSession.1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;

    public SessionFirelogPublisherImpl.shouldLogSession.1(SessionFirelogPublisherImpl sessionFirelogPublisherImpl0, kotlin.coroutines.d d0) {
        SessionFirelogPublisherImpl.this = sessionFirelogPublisherImpl0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return SessionFirelogPublisherImpl.access$shouldLogSession(SessionFirelogPublisherImpl.this, this);
    }
}

