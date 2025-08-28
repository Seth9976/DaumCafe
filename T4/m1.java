package t4;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.j;
import com.google.android.gms.common.api.p;

public interface m1 extends p {
    @Override  // com.google.android.gms.common.api.p
    void onConnected(Bundle arg1);

    @Override  // com.google.android.gms.common.api.p
    void onConnectionSuspended(int arg1);

    void zaa(ConnectionResult arg1, j arg2, boolean arg3);
}

