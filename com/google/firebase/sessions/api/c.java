package com.google.firebase.sessions.api;

public interface c {
    SessionSubscriber.Name getSessionSubscriberName();

    boolean isDataCollectionEnabled();

    void onSessionChanged(b arg1);
}

