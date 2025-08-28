package com.google.android.datatransport.runtime.backends;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

public class TransportBackendDiscovery extends Service {
    public TransportBackendDiscovery() {
        super();
    }

    @Override  // android.app.Service
    public IBinder onBind(Intent intent0) {
        return null;
    }
}

