package android.support.v4.os;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.os.RemoteException;
import i.b;
import i.c;
import i.d;
import i.e;
import i.f;

@SuppressLint({"BanParcelableUsage"})
public class ResultReceiver implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public final boolean b;
    public final Handler c;
    public c d;

    static {
        ResultReceiver.CREATOR = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public ResultReceiver(Handler handler0) {
        super();
        this.b = true;
        this.c = handler0;
    }

    public ResultReceiver(Parcel parcel0) {
        super();
        this.b = false;
        this.c = null;
        this.d = b.asInterface(parcel0.readStrongBinder());
    }

    public void a(int v, Bundle bundle0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void send(int v, Bundle bundle0) {
        if(this.b) {
            Handler handler0 = this.c;
            if(handler0 != null) {
                handler0.post(new f(this, v, bundle0));
                return;
            }
            this.a(v, bundle0);
            return;
        }
        c c0 = this.d;
        if(c0 != null) {
            try {
                c0.send(v, bundle0);
            }
            catch(RemoteException unused_ex) {
            }
        }
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        __monitor_enter(this);
        try {
            if(this.d == null) {
                this.d = new e(this);
            }
            parcel0.writeStrongBinder(this.d.asBinder());
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }
}

