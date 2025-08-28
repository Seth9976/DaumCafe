package com.google.android.gms.common.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import u4.q;
import u4.r;
import u4.s;
import v4.b;

public final class Status extends AbstractSafeParcelable implements v, ReflectedParcelable {
    public static final Parcelable.Creator CREATOR;
    public static final Status RESULT_CANCELED;
    public static final Status RESULT_DEAD_CLIENT;
    public static final Status RESULT_INTERNAL_ERROR;
    public static final Status RESULT_INTERRUPTED;
    public static final Status RESULT_SUCCESS;
    public static final Status RESULT_SUCCESS_CACHE;
    public static final Status RESULT_TIMEOUT;
    public final int b;
    public final int c;
    public final String d;
    public final PendingIntent e;
    public final ConnectionResult f;
    public static final Status zza;

    static {
        Status.RESULT_SUCCESS_CACHE = new Status(-1);
        Status.RESULT_SUCCESS = new Status(0);
        Status.RESULT_INTERRUPTED = new Status(14);
        Status.RESULT_INTERNAL_ERROR = new Status(8);
        Status.RESULT_TIMEOUT = new Status(15);
        Status.RESULT_CANCELED = new Status(16);
        Status.zza = new Status(17);
        Status.RESULT_DEAD_CLIENT = new Status(18);
        Status.CREATOR = new C();
    }

    public Status(int v) {
        this(v, null);
    }

    public Status(int v, int v1, String s, PendingIntent pendingIntent0, ConnectionResult connectionResult0) {
        super();
        this.b = v;
        this.c = v1;
        this.d = s;
        this.e = pendingIntent0;
        this.f = connectionResult0;
    }

    public Status(int v, String s) {
        this(1, v, s, null, null);
    }

    public Status(int v, String s, PendingIntent pendingIntent0) {
        this(1, v, s, pendingIntent0, null);
    }

    public Status(ConnectionResult connectionResult0, String s) {
        this(connectionResult0, s, 17);
    }

    @Deprecated
    public Status(ConnectionResult connectionResult0, String s, int v) {
        this(1, v, s, connectionResult0.getResolution(), connectionResult0);
    }

    // 去混淆评级： 低(40)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof Status ? this.b == ((Status)object0).b && this.c == ((Status)object0).c && r.equal(this.d, ((Status)object0).d) && r.equal(this.e, ((Status)object0).e) && r.equal(this.f, ((Status)object0).f) : false;
    }

    public ConnectionResult getConnectionResult() {
        return this.f;
    }

    public PendingIntent getResolution() {
        return this.e;
    }

    @Override  // com.google.android.gms.common.api.v
    public Status getStatus() {
        return this;
    }

    public int getStatusCode() {
        return this.c;
    }

    public String getStatusMessage() {
        return this.d;
    }

    public boolean hasResolution() {
        return this.e != null;
    }

    @Override
    public int hashCode() {
        return r.hashCode(new Object[]{this.b, this.c, this.d, this.e, this.f});
    }

    public boolean isCanceled() {
        return this.c == 16;
    }

    public boolean isInterrupted() {
        return this.c == 14;
    }

    public boolean isSuccess() {
        return this.c <= 0;
    }

    public void startResolutionForResult(Activity activity0, int v) {
        if(!this.hasResolution()) {
            return;
        }
        s.checkNotNull(this.e);
        activity0.startIntentSenderForResult(this.e.getIntentSender(), v, null, 0, 0, 0);
    }

    @Override
    public String toString() {
        q q0 = r.toStringHelper(this);
        q0.add("statusCode", this.zza());
        q0.add("resolution", this.e);
        return q0.toString();
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        int v1 = b.beginObjectHeader(parcel0);
        b.writeInt(parcel0, 1, this.getStatusCode());
        b.writeString(parcel0, 2, this.getStatusMessage(), false);
        b.writeParcelable(parcel0, 3, this.e, v, false);
        b.writeParcelable(parcel0, 4, this.getConnectionResult(), v, false);
        b.writeInt(parcel0, 1000, this.b);
        b.finishObjectHeader(parcel0, v1);
    }

    public final String zza() {
        return this.d == null ? k.getStatusCodeString(this.c) : this.d;
    }
}

