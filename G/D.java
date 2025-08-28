package g;

import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import java.util.List;

public final class d implements f {
    public IBinder a;
    public static f sDefaultImpl;

    @Override  // android.os.IInterface
    public IBinder asBinder() {
        return this.a;
    }

    @Override  // g.f
    public Bundle extraCommand(String s, Bundle bundle0) {
        Bundle bundle2;
        Bundle bundle1;
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.customtabs.ICustomTabsService");
            parcel0.writeString(s);
            if(bundle0 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(1);
                bundle0.writeToParcel(parcel0, 0);
            }
            if(this.a.transact(5, parcel0, parcel1, 0) || e.getDefaultImpl() == null) {
                parcel1.readException();
                bundle1 = parcel1.readInt() == 0 ? null : ((Bundle)Bundle.CREATOR.createFromParcel(parcel1));
                goto label_12;
            }
            bundle2 = e.getDefaultImpl().extraCommand(s, bundle0);
            goto label_21;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_12:
        parcel1.recycle();
        parcel0.recycle();
        return bundle1;
        try {
            bundle2 = e.getDefaultImpl().extraCommand(s, bundle0);
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_21:
        parcel1.recycle();
        parcel0.recycle();
        return bundle2;
    }

    public String getInterfaceDescriptor() {
        return "android.support.customtabs.ICustomTabsService";
    }

    @Override  // g.f
    public boolean mayLaunchUrl(c c0, Uri uri0, Bundle bundle0, List list0) {
        boolean z1;
        boolean z;
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.customtabs.ICustomTabsService");
            parcel0.writeStrongBinder((c0 == null ? null : c0.asBinder()));
            z = true;
            if(uri0 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(1);
                uri0.writeToParcel(parcel0, 0);
            }
            if(bundle0 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(1);
                bundle0.writeToParcel(parcel0, 0);
            }
            parcel0.writeTypedList(list0);
            if(!this.a.transact(4, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                z1 = e.getDefaultImpl().mayLaunchUrl(c0, uri0, bundle0, list0);
                goto label_18;
            }
            goto label_21;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_18:
        parcel1.recycle();
        parcel0.recycle();
        return z1;
        try {
        label_21:
            parcel1.readException();
            if(parcel1.readInt() == 0) {
                goto label_28;
            }
            goto label_29;
        }
        catch(Throwable throwable0) {
        }
        parcel1.recycle();
        parcel0.recycle();
        throw throwable0;
    label_28:
        z = false;
    label_29:
        parcel1.recycle();
        parcel0.recycle();
        return z;
    }

    @Override  // g.f
    public boolean newSession(c c0) {
        boolean z1;
        boolean z;
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.customtabs.ICustomTabsService");
            parcel0.writeStrongBinder((c0 == null ? null : c0.asBinder()));
            z = false;
            if(!this.a.transact(3, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                z1 = e.getDefaultImpl().newSession(c0);
                goto label_7;
            }
            goto label_10;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_7:
        parcel1.recycle();
        parcel0.recycle();
        return z1;
        try {
        label_10:
            parcel1.readException();
            if(parcel1.readInt() != 0) {
                goto label_17;
            }
            goto label_18;
        }
        catch(Throwable throwable0) {
        }
        parcel1.recycle();
        parcel0.recycle();
        throw throwable0;
    label_17:
        z = true;
    label_18:
        parcel1.recycle();
        parcel0.recycle();
        return z;
    }

    @Override  // g.f
    public boolean newSessionWithExtras(c c0, Bundle bundle0) {
        boolean z1;
        boolean z;
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.customtabs.ICustomTabsService");
            parcel0.writeStrongBinder((c0 == null ? null : c0.asBinder()));
            z = true;
            if(bundle0 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(1);
                bundle0.writeToParcel(parcel0, 0);
            }
            if(!this.a.transact(10, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                z1 = e.getDefaultImpl().newSessionWithExtras(c0, bundle0);
                goto label_12;
            }
            goto label_15;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_12:
        parcel1.recycle();
        parcel0.recycle();
        return z1;
        try {
        label_15:
            parcel1.readException();
            if(parcel1.readInt() == 0) {
                goto label_22;
            }
            goto label_23;
        }
        catch(Throwable throwable0) {
        }
        parcel1.recycle();
        parcel0.recycle();
        throw throwable0;
    label_22:
        z = false;
    label_23:
        parcel1.recycle();
        parcel0.recycle();
        return z;
    }

    @Override  // g.f
    public int postMessage(c c0, String s, Bundle bundle0) {
        int v1;
        int v;
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.customtabs.ICustomTabsService");
            parcel0.writeStrongBinder((c0 == null ? null : c0.asBinder()));
            parcel0.writeString(s);
            if(bundle0 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(1);
                bundle0.writeToParcel(parcel0, 0);
            }
            if(!this.a.transact(8, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                v = e.getDefaultImpl().postMessage(c0, s, bundle0);
                goto label_12;
            }
            goto label_15;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_12:
        parcel1.recycle();
        parcel0.recycle();
        return v;
        try {
        label_15:
            parcel1.readException();
            v1 = parcel1.readInt();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
        return v1;
    }

    @Override  // g.f
    public boolean receiveFile(c c0, Uri uri0, int v, Bundle bundle0) {
        boolean z1;
        boolean z;
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.customtabs.ICustomTabsService");
            parcel0.writeStrongBinder((c0 == null ? null : c0.asBinder()));
            z = true;
            if(uri0 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(1);
                uri0.writeToParcel(parcel0, 0);
            }
            parcel0.writeInt(v);
            if(bundle0 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(1);
                bundle0.writeToParcel(parcel0, 0);
            }
            if(!this.a.transact(12, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                z1 = e.getDefaultImpl().receiveFile(c0, uri0, v, bundle0);
                goto label_18;
            }
            goto label_21;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_18:
        parcel1.recycle();
        parcel0.recycle();
        return z1;
        try {
        label_21:
            parcel1.readException();
            if(parcel1.readInt() == 0) {
                goto label_28;
            }
            goto label_29;
        }
        catch(Throwable throwable0) {
        }
        parcel1.recycle();
        parcel0.recycle();
        throw throwable0;
    label_28:
        z = false;
    label_29:
        parcel1.recycle();
        parcel0.recycle();
        return z;
    }

    @Override  // g.f
    public boolean requestPostMessageChannel(c c0, Uri uri0) {
        boolean z1;
        boolean z;
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.customtabs.ICustomTabsService");
            parcel0.writeStrongBinder((c0 == null ? null : c0.asBinder()));
            z = true;
            if(uri0 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(1);
                uri0.writeToParcel(parcel0, 0);
            }
            if(!this.a.transact(7, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                z1 = e.getDefaultImpl().requestPostMessageChannel(c0, uri0);
                goto label_12;
            }
            goto label_15;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_12:
        parcel1.recycle();
        parcel0.recycle();
        return z1;
        try {
        label_15:
            parcel1.readException();
            if(parcel1.readInt() == 0) {
                goto label_22;
            }
            goto label_23;
        }
        catch(Throwable throwable0) {
        }
        parcel1.recycle();
        parcel0.recycle();
        throw throwable0;
    label_22:
        z = false;
    label_23:
        parcel1.recycle();
        parcel0.recycle();
        return z;
    }

    @Override  // g.f
    public boolean requestPostMessageChannelWithExtras(c c0, Uri uri0, Bundle bundle0) {
        boolean z1;
        boolean z;
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.customtabs.ICustomTabsService");
            parcel0.writeStrongBinder((c0 == null ? null : c0.asBinder()));
            z = true;
            if(uri0 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(1);
                uri0.writeToParcel(parcel0, 0);
            }
            if(bundle0 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(1);
                bundle0.writeToParcel(parcel0, 0);
            }
            if(!this.a.transact(11, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                z1 = e.getDefaultImpl().requestPostMessageChannelWithExtras(c0, uri0, bundle0);
                goto label_17;
            }
            goto label_20;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_17:
        parcel1.recycle();
        parcel0.recycle();
        return z1;
        try {
        label_20:
            parcel1.readException();
            if(parcel1.readInt() == 0) {
                goto label_27;
            }
            goto label_28;
        }
        catch(Throwable throwable0) {
        }
        parcel1.recycle();
        parcel0.recycle();
        throw throwable0;
    label_27:
        z = false;
    label_28:
        parcel1.recycle();
        parcel0.recycle();
        return z;
    }

    @Override  // g.f
    public boolean updateVisuals(c c0, Bundle bundle0) {
        boolean z1;
        boolean z;
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.customtabs.ICustomTabsService");
            parcel0.writeStrongBinder((c0 == null ? null : c0.asBinder()));
            z = true;
            if(bundle0 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(1);
                bundle0.writeToParcel(parcel0, 0);
            }
            if(!this.a.transact(6, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                z1 = e.getDefaultImpl().updateVisuals(c0, bundle0);
                goto label_12;
            }
            goto label_15;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_12:
        parcel1.recycle();
        parcel0.recycle();
        return z1;
        try {
        label_15:
            parcel1.readException();
            if(parcel1.readInt() == 0) {
                goto label_22;
            }
            goto label_23;
        }
        catch(Throwable throwable0) {
        }
        parcel1.recycle();
        parcel0.recycle();
        throw throwable0;
    label_22:
        z = false;
    label_23:
        parcel1.recycle();
        parcel0.recycle();
        return z;
    }

    @Override  // g.f
    public boolean validateRelationship(c c0, int v, Uri uri0, Bundle bundle0) {
        boolean z1;
        boolean z;
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.customtabs.ICustomTabsService");
            parcel0.writeStrongBinder((c0 == null ? null : c0.asBinder()));
            parcel0.writeInt(v);
            z = true;
            if(uri0 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(1);
                uri0.writeToParcel(parcel0, 0);
            }
            if(bundle0 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(1);
                bundle0.writeToParcel(parcel0, 0);
            }
            if(!this.a.transact(9, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                z1 = e.getDefaultImpl().validateRelationship(c0, v, uri0, bundle0);
                goto label_18;
            }
            goto label_21;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_18:
        parcel1.recycle();
        parcel0.recycle();
        return z1;
        try {
        label_21:
            parcel1.readException();
            if(parcel1.readInt() == 0) {
                goto label_28;
            }
            goto label_29;
        }
        catch(Throwable throwable0) {
        }
        parcel1.recycle();
        parcel0.recycle();
        throw throwable0;
    label_28:
        z = false;
    label_29:
        parcel1.recycle();
        parcel0.recycle();
        return z;
    }

    @Override  // g.f
    public boolean warmup(long v) {
        boolean z1;
        boolean z;
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.customtabs.ICustomTabsService");
            parcel0.writeLong(v);
            z = false;
            if(!this.a.transact(2, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                z1 = e.getDefaultImpl().warmup(v);
                goto label_7;
            }
            goto label_10;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_7:
        parcel1.recycle();
        parcel0.recycle();
        return z1;
        try {
        label_10:
            parcel1.readException();
            if(parcel1.readInt() != 0) {
                z = true;
            }
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
        return z;
    }
}

