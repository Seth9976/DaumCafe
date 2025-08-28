package g;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

public abstract class b extends Binder implements c {
    public b() {
        super();
        this.attachInterface(this, "android.support.customtabs.ICustomTabsCallback");
    }

    @Override  // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    public static c asInterface(IBinder iBinder0) {
        if(iBinder0 == null) {
            return null;
        }
        IInterface iInterface0 = iBinder0.queryLocalInterface("android.support.customtabs.ICustomTabsCallback");
        if(iInterface0 != null && iInterface0 instanceof c) {
            return (c)iInterface0;
        }
        c c0 = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
        c0.a = iBinder0;
        return c0;
    }

    @Override  // g.c
    public abstract void extraCallback(String arg1, Bundle arg2);

    @Override  // g.c
    public abstract Bundle extraCallbackWithResult(String arg1, Bundle arg2);

    public static c getDefaultImpl() {
        return a.sDefaultImpl;
    }

    @Override  // g.c
    public abstract void onMessageChannelReady(Bundle arg1);

    @Override  // g.c
    public abstract void onNavigationEvent(int arg1, Bundle arg2);

    @Override  // g.c
    public abstract void onPostMessage(String arg1, Bundle arg2);

    @Override  // g.c
    public abstract void onRelationshipValidationResult(int arg1, Uri arg2, boolean arg3, Bundle arg4);

    @Override  // android.os.Binder
    public boolean onTransact(int v, Parcel parcel0, Parcel parcel1, int v1) {
        if(v != 0x5F4E5446) {
            boolean z = false;
            Bundle bundle0 = null;
            switch(v) {
                case 2: {
                    parcel0.enforceInterface("android.support.customtabs.ICustomTabsCallback");
                    int v2 = parcel0.readInt();
                    if(parcel0.readInt() != 0) {
                        bundle0 = (Bundle)Bundle.CREATOR.createFromParcel(parcel0);
                    }
                    this.onNavigationEvent(v2, bundle0);
                    parcel1.writeNoException();
                    return true;
                }
                case 3: {
                    parcel0.enforceInterface("android.support.customtabs.ICustomTabsCallback");
                    String s = parcel0.readString();
                    if(parcel0.readInt() != 0) {
                        bundle0 = (Bundle)Bundle.CREATOR.createFromParcel(parcel0);
                    }
                    this.extraCallback(s, bundle0);
                    parcel1.writeNoException();
                    return true;
                }
                case 4: {
                    parcel0.enforceInterface("android.support.customtabs.ICustomTabsCallback");
                    if(parcel0.readInt() != 0) {
                        bundle0 = (Bundle)Bundle.CREATOR.createFromParcel(parcel0);
                    }
                    this.onMessageChannelReady(bundle0);
                    parcel1.writeNoException();
                    return true;
                }
                case 5: {
                    parcel0.enforceInterface("android.support.customtabs.ICustomTabsCallback");
                    String s1 = parcel0.readString();
                    if(parcel0.readInt() != 0) {
                        bundle0 = (Bundle)Bundle.CREATOR.createFromParcel(parcel0);
                    }
                    this.onPostMessage(s1, bundle0);
                    parcel1.writeNoException();
                    return true;
                }
                case 6: {
                    parcel0.enforceInterface("android.support.customtabs.ICustomTabsCallback");
                    int v3 = parcel0.readInt();
                    Uri uri0 = parcel0.readInt() == 0 ? null : ((Uri)Uri.CREATOR.createFromParcel(parcel0));
                    if(parcel0.readInt() != 0) {
                        z = true;
                    }
                    if(parcel0.readInt() != 0) {
                        bundle0 = (Bundle)Bundle.CREATOR.createFromParcel(parcel0);
                    }
                    this.onRelationshipValidationResult(v3, uri0, z, bundle0);
                    parcel1.writeNoException();
                    return true;
                }
                case 7: {
                    parcel0.enforceInterface("android.support.customtabs.ICustomTabsCallback");
                    String s2 = parcel0.readString();
                    if(parcel0.readInt() != 0) {
                        bundle0 = (Bundle)Bundle.CREATOR.createFromParcel(parcel0);
                    }
                    Bundle bundle1 = this.extraCallbackWithResult(s2, bundle0);
                    parcel1.writeNoException();
                    if(bundle1 != null) {
                        parcel1.writeInt(1);
                        bundle1.writeToParcel(parcel1, 1);
                        return true;
                    }
                    parcel1.writeInt(0);
                    return true;
                }
                default: {
                    return super.onTransact(v, parcel0, parcel1, v1);
                }
            }
        }
        parcel1.writeString("android.support.customtabs.ICustomTabsCallback");
        return true;
    }

    public static boolean setDefaultImpl(c c0) {
        if(a.sDefaultImpl != null) {
            throw new IllegalStateException("setDefaultImpl() called twice");
        }
        if(c0 != null) {
            a.sDefaultImpl = c0;
            return true;
        }
        return false;
    }
}

