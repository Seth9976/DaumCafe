package com.kakao.tiara;

import android.os.SystemClock;

final class TiaraSession {
    interface SessionCallback {
        void onStartNewSession(SessionIds arg1);
    }

    private boolean isForeground;
    private boolean isHeld;
    private long lastActTime;
    private SessionCallback sessionCallback;
    private SessionIds sessionIds;
    private long timeout;

    public TiaraSession(SessionCallback tiaraSession$SessionCallback0, int v) {
        super();
        this.sessionIds = SessionIds.generateNewIds();
        this.sessionCallback = tiaraSession$SessionCallback0;
        this.timeout = (long)(v * 1000);
        this.lastActTime = SystemClock.elapsedRealtime();
        this.isForeground = false;
        this.isHeld = false;
    }

    public SessionIds getSessionIds() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.sessionIds;
    }

    public void hold() {
        __monitor_enter(this);
        try {
            if(!this.isHeld) {
                this.startNewSessionIfExpired();
                this.isHeld = true;
                goto label_8;
            }
            goto label_10;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_8:
        __monitor_exit(this);
        return;
    label_10:
        __monitor_exit(this);
    }

    private boolean isExpired() {
        return SystemClock.elapsedRealtime() - this.lastActTime > this.timeout;
    }

    public void onBackground() {
        __monitor_enter(this);
        try {
            this.updateLastActTime();
            this.isForeground = false;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public void onForeground() {
        __monitor_enter(this);
        try {
            this.startNewSessionIfExpired();
            this.isForeground = true;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public void release() {
        __monitor_enter(this);
        try {
            if(this.isHeld) {
                this.updateLastActTime();
                this.isHeld = false;
                goto label_8;
            }
            goto label_10;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_8:
        __monitor_exit(this);
        return;
    label_10:
        __monitor_exit(this);
    }

    private void startNewSession() {
        SessionIds sessionIds0 = SessionIds.generateNewIds();
        this.sessionIds = sessionIds0;
        this.sessionCallback.onStartNewSession(sessionIds0);
    }

    public void startNewSessionIfExpired() {
        __monitor_enter(this);
        try {
            if(!this.isForeground && !this.isHeld) {
                if(this.isExpired()) {
                    this.startNewSession();
                }
                this.updateLastActTime();
                goto label_9;
            }
            goto label_11;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_9:
        __monitor_exit(this);
        return;
    label_11:
        __monitor_exit(this);
    }

    private void updateLastActTime() {
        this.lastActTime = SystemClock.elapsedRealtime();
    }
}

