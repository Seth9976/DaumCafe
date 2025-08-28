package g;

import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

public final class a implements c {
    public IBinder a;
    public static c sDefaultImpl;

    @Override  // android.os.IInterface
    public IBinder asBinder() {
        return this.a;
    }

    @Override  // g.c
    public void extraCallback(String s, Bundle bundle0) {
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.customtabs.ICustomTabsCallback");
            parcel0.writeString(s);
            if(bundle0 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(1);
                bundle0.writeToParcel(parcel0, 0);
            }
            if(!this.a.transact(3, parcel0, parcel1, 0) && b.getDefaultImpl() != null) {
                b.getDefaultImpl().extraCallback(s, bundle0);
                goto label_11;
            }
            goto label_14;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_11:
        parcel1.recycle();
        parcel0.recycle();
        return;
        try {
        label_14:
            parcel1.readException();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
    }

    @Override  // g.c
    public Bundle extraCallbackWithResult(String s, Bundle bundle0) {
        Bundle bundle2;
        Bundle bundle1;
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.customtabs.ICustomTabsCallback");
            parcel0.writeString(s);
            if(bundle0 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(1);
                bundle0.writeToParcel(parcel0, 0);
            }
            if(this.a.transact(7, parcel0, parcel1, 0) || b.getDefaultImpl() == null) {
                parcel1.readException();
                bundle1 = parcel1.readInt() == 0 ? null : ((Bundle)Bundle.CREATOR.createFromParcel(parcel1));
                goto label_12;
            }
            bundle2 = b.getDefaultImpl().extraCallbackWithResult(s, bundle0);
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
            bundle2 = b.getDefaultImpl().extraCallbackWithResult(s, bundle0);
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
        return "android.support.customtabs.ICustomTabsCallback";
    }

    @Override  // g.c
    public void onMessageChannelReady(Bundle bundle0) {
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.customtabs.ICustomTabsCallback");
            if(bundle0 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(1);
                bundle0.writeToParcel(parcel0, 0);
            }
            if(!this.a.transact(4, parcel0, parcel1, 0) && b.getDefaultImpl() != null) {
                b.getDefaultImpl().onMessageChannelReady(bundle0);
                goto label_10;
            }
            goto label_13;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_10:
        parcel1.recycle();
        parcel0.recycle();
        return;
        try {
        label_13:
            parcel1.readException();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
    }

    @Override  // g.c
    public void onNavigationEvent(int v, Bundle bundle0) {
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.customtabs.ICustomTabsCallback");
            parcel0.writeInt(v);
            if(bundle0 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(1);
                bundle0.writeToParcel(parcel0, 0);
            }
            if(!this.a.transact(2, parcel0, parcel1, 0) && b.getDefaultImpl() != null) {
                b.getDefaultImpl().onNavigationEvent(v, bundle0);
                goto label_11;
            }
            goto label_14;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_11:
        parcel1.recycle();
        parcel0.recycle();
        return;
        try {
        label_14:
            parcel1.readException();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
    }

    @Override  // g.c
    public void onPostMessage(String s, Bundle bundle0) {
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.customtabs.ICustomTabsCallback");
            parcel0.writeString(s);
            if(bundle0 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(1);
                bundle0.writeToParcel(parcel0, 0);
            }
            if(!this.a.transact(5, parcel0, parcel1, 0) && b.getDefaultImpl() != null) {
                b.getDefaultImpl().onPostMessage(s, bundle0);
                goto label_11;
            }
            goto label_14;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_11:
        parcel1.recycle();
        parcel0.recycle();
        return;
        try {
        label_14:
            parcel1.readException();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
    }

    @Override  // g.c
    public void onRelationshipValidationResult(int v, Uri uri0, boolean z, Bundle bundle0) {
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.customtabs.ICustomTabsCallback");
            parcel0.writeInt(v);
            if(uri0 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(1);
                uri0.writeToParcel(parcel0, 0);
            }
            parcel0.writeInt(((int)z));
            if(bundle0 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(1);
                bundle0.writeToParcel(parcel0, 0);
            }
            if(!this.a.transact(6, parcel0, parcel1, 0) && b.getDefaultImpl() != null) {
                b.getDefaultImpl().onRelationshipValidationResult(v, uri0, z, bundle0);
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
        return;
        try {
        label_20:
            parcel1.readException();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
    }
}

