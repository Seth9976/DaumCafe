package com.google.firebase.crashlytics.internal.common;

import I5.g;
import com.google.firebase.sessions.api.SessionSubscriber.Name;
import com.google.firebase.sessions.api.b;
import com.google.firebase.sessions.api.c;

public final class k implements c {
    public final P a;
    public final j b;

    public k(P p0, P5.c c0) {
        super();
        this.a = p0;
        this.b = new j(c0);
    }

    public String getAppQualitySessionId(String s) {
        return this.b.getAppQualitySessionId(s);
    }

    @Override  // com.google.firebase.sessions.api.c
    public SessionSubscriber.Name getSessionSubscriberName() {
        return SessionSubscriber.Name.CRASHLYTICS;
    }

    @Override  // com.google.firebase.sessions.api.c
    public boolean isDataCollectionEnabled() {
        return this.a.isAutomaticDataCollectionEnabled();
    }

    @Override  // com.google.firebase.sessions.api.c
    public void onSessionChanged(b b0) {
        g.getLogger().d("App Quality Sessions session changed: " + b0);
        this.b.rotateAppQualitySessionId(b0.getSessionId());
    }

    public void setSessionId(String s) {
        this.b.rotateSessionId(s);
    }
}

