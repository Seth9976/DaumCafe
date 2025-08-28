package com.google.android.gms.common.api;

import android.content.Intent;
import android.os.IBinder;
import com.google.android.gms.common.Feature;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Set;
import u4.e;
import u4.g;
import u4.n;

public interface h extends b {
    void connect(e arg1);

    void disconnect();

    void disconnect(String arg1);

    void dump(String arg1, FileDescriptor arg2, PrintWriter arg3, String[] arg4);

    Feature[] getAvailableFeatures();

    String getEndpointPackageName();

    String getLastDisconnectMessage();

    int getMinApkVersion();

    void getRemoteService(n arg1, Set arg2);

    Feature[] getRequiredFeatures();

    Set getScopesForConnectionlessNonSignIn();

    IBinder getServiceBrokerBinder();

    Intent getSignInIntent();

    boolean isConnected();

    boolean isConnecting();

    void onUserSignOut(g arg1);

    boolean providesSignIn();

    boolean requiresAccount();

    boolean requiresGooglePlayServices();

    boolean requiresSignIn();
}

