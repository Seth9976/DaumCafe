package com.google.android.exoplayer2.drm;

import android.os.PersistableBundle;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import w3.r;
import w3.t;
import w3.v;
import w3.w;
import w3.y;

public interface e {
    public static final int EVENT_KEY_EXPIRED = 3;
    public static final int EVENT_KEY_REQUIRED = 2;
    public static final int EVENT_PROVISION_REQUIRED = 1;
    public static final int KEY_TYPE_OFFLINE = 2;
    public static final int KEY_TYPE_RELEASE = 3;
    public static final int KEY_TYPE_STREAMING = 1;

    void acquire();

    void closeSession(byte[] arg1);

    r createMediaCrypto(byte[] arg1);

    Class getExoMediaCryptoType();

    t getKeyRequest(byte[] arg1, List arg2, int arg3, HashMap arg4);

    PersistableBundle getMetrics();

    byte[] getPropertyByteArray(String arg1);

    String getPropertyString(String arg1);

    y getProvisionRequest();

    byte[] openSession();

    byte[] provideKeyResponse(byte[] arg1, byte[] arg2);

    void provideProvisionResponse(byte[] arg1);

    Map queryKeyStatus(byte[] arg1);

    void release();

    void restoreKeys(byte[] arg1, byte[] arg2);

    void setOnEventListener(v arg1);

    void setOnKeyStatusChangeListener(w arg1);

    void setPropertyByteArray(String arg1, byte[] arg2);

    void setPropertyString(String arg1, String arg2);
}

