package com.kakao.tiara;

import android.content.Context;
import android.os.RemoteException;
import y2.b;
import y2.e;
import y2.f;

final class TiaraInstallReferrer implements e {
    private static final int RETRY_LIMIT = 3;
    private static final String TAG = "TiaraInstallReferrer";
    private b referrerClient;
    private int retry_count;
    private TiaraTracker tracker;

    public TiaraInstallReferrer(TiaraTracker tiaraTracker0) {
        super();
        this.retry_count = 0;
        this.tracker = tiaraTracker0;
    }

    @Override  // y2.e
    public void onInstallReferrerServiceDisconnected() {
        String s = TiaraInstallReferrer.TAG;
        Logger.warn(s, "Install referrer service is disconnected.", new Object[0]);
        if(this.retry_count >= 3) {
            Logger.error(s, "failed to connect to install referrer service.", new Object[0]);
            this.referrerClient.endConnection();
        }
        Logger.warn(s, "retry to connect to install referrer service.", new Object[0]);
        ++this.retry_count;
        this.referrerClient.startConnection(this);
    }

    @Override  // y2.e
    public void onInstallReferrerSetupFinished(int v) {
        switch(v) {
            case 0: {
                Logger.info(TiaraInstallReferrer.TAG, "Install referrer service: OK", new Object[0]);
                if(this.setInstall(this.referrerClient)) {
                    this.tracker.trackAppInstall();
                }
                break;
            }
            case 1: {
                Logger.info(TiaraInstallReferrer.TAG, "Install referrer service: SERVICE_UNAVAILABLE", new Object[0]);
                break;
            }
            case 2: {
                Logger.info(TiaraInstallReferrer.TAG, "Install referrer service: FEATURE_NOT_SUPPORTED", new Object[0]);
            }
        }
        this.referrerClient.endConnection();
    }

    private boolean setInstall(b b0) {
        try {
            f f0 = b0.getInstallReferrer();
            TiaraManager.getInstance().setInstallFromReferrer(f0.getInstallReferrer(), String.valueOf(f0.getReferrerClickTimestampSeconds()), String.valueOf(f0.getInstallBeginTimestampSeconds()));
            return true;
        }
        catch(RemoteException unused_ex) {
            Logger.error(TiaraInstallReferrer.TAG, "failed to get InstallReferrer", new Object[0]);
            return false;
        }
    }

    public static void startConnection(Context context0, TiaraTracker tiaraTracker0) {
        try {
            TiaraInstallReferrer tiaraInstallReferrer0 = new TiaraInstallReferrer(tiaraTracker0);
            b b0 = b.newBuilder(context0).build();
            tiaraInstallReferrer0.referrerClient = b0;
            b0.startConnection(tiaraInstallReferrer0);
        }
        catch(Exception exception0) {
            Logger.error(TiaraInstallReferrer.TAG, exception0.toString(), new Object[0]);
        }
    }
}

