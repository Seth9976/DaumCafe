package com.google.android.gms.common.api;

import android.os.Bundle;
import t4.h;

public interface p extends h {
    public static final int CAUSE_NETWORK_LOST = 2;
    public static final int CAUSE_SERVICE_DISCONNECTED = 1;

    @Override  // t4.h
    void onConnected(Bundle arg1);

    @Override  // t4.h
    void onConnectionSuspended(int arg1);
}

