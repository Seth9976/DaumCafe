package com.google.android.gms.common.api;

import android.text.TextUtils;
import androidx.collection.f;
import com.google.android.gms.common.ConnectionResult;
import java.util.ArrayList;
import t4.b;
import u4.s;

public class AvailabilityException extends Exception {
    private final f zaa;

    public AvailabilityException(f f0) {
        this.zaa = f0;
    }

    public ConnectionResult getConnectionResult(n n0) {
        b b0 = n0.getApiKey();
        s.checkArgument(this.zaa.get(b0) != null, "The given API (" + b0.zab() + ") was not part of the availability request.");
        return (ConnectionResult)s.checkNotNull(((ConnectionResult)this.zaa.get(b0)));
    }

    public ConnectionResult getConnectionResult(com.google.android.gms.common.api.s s0) {
        b b0 = ((n)s0).getApiKey();
        s.checkArgument(this.zaa.get(b0) != null, "The given API (" + b0.zab() + ") was not part of the availability request.");
        return (ConnectionResult)s.checkNotNull(((ConnectionResult)this.zaa.get(b0)));
    }

    @Override
    public String getMessage() {
        ArrayList arrayList0 = new ArrayList();
        int v = 1;
        for(Object object0: this.zaa.keySet()) {
            ConnectionResult connectionResult0 = (ConnectionResult)s.checkNotNull(((ConnectionResult)this.zaa.get(((b)object0))));
            v &= !connectionResult0.isSuccess();
            arrayList0.add(((b)object0).zab() + ": " + connectionResult0);
        }
        StringBuilder stringBuilder0 = new StringBuilder();
        if(v == 0) {
            stringBuilder0.append("Some of the queried APIs are unavailable. ");
        }
        else {
            stringBuilder0.append("None of the queried APIs are available. ");
        }
        stringBuilder0.append(TextUtils.join("; ", arrayList0));
        return stringBuilder0.toString();
    }
}

