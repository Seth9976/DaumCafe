package g;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.List;

public abstract class e extends Binder implements f {
    public e() {
        super();
        this.attachInterface(this, "android.support.customtabs.ICustomTabsService");
    }

    @Override  // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    public static f asInterface(IBinder iBinder0) {
        if(iBinder0 == null) {
            return null;
        }
        IInterface iInterface0 = iBinder0.queryLocalInterface("android.support.customtabs.ICustomTabsService");
        if(iInterface0 != null && iInterface0 instanceof f) {
            return (f)iInterface0;
        }
        f f0 = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
        f0.a = iBinder0;
        return f0;
    }

    @Override  // g.f
    public abstract Bundle extraCommand(String arg1, Bundle arg2);

    public static f getDefaultImpl() {
        return d.sDefaultImpl;
    }

    @Override  // g.f
    public abstract boolean mayLaunchUrl(c arg1, Uri arg2, Bundle arg3, List arg4);

    @Override  // g.f
    public abstract boolean newSession(c arg1);

    @Override  // g.f
    public abstract boolean newSessionWithExtras(c arg1, Bundle arg2);

    @Override  // android.os.Binder
    public boolean onTransact(int v, Parcel parcel0, Parcel parcel1, int v1) {
        if(v != 0x5F4E5446) {
            Bundle bundle0 = null;
            switch(v) {
                case 2: {
                    parcel0.enforceInterface("android.support.customtabs.ICustomTabsService");
                    boolean z = this.warmup(parcel0.readLong());
                    parcel1.writeNoException();
                    parcel1.writeInt(((int)z));
                    return true;
                }
                case 3: {
                    parcel0.enforceInterface("android.support.customtabs.ICustomTabsService");
                    boolean z1 = this.newSession(b.asInterface(parcel0.readStrongBinder()));
                    parcel1.writeNoException();
                    parcel1.writeInt(((int)z1));
                    return true;
                }
                case 4: {
                    parcel0.enforceInterface("android.support.customtabs.ICustomTabsService");
                    c c0 = b.asInterface(parcel0.readStrongBinder());
                    Uri uri0 = parcel0.readInt() == 0 ? null : ((Uri)Uri.CREATOR.createFromParcel(parcel0));
                    if(parcel0.readInt() != 0) {
                        bundle0 = (Bundle)Bundle.CREATOR.createFromParcel(parcel0);
                    }
                    boolean z2 = this.mayLaunchUrl(c0, uri0, bundle0, parcel0.createTypedArrayList(Bundle.CREATOR));
                    parcel1.writeNoException();
                    parcel1.writeInt(((int)z2));
                    return true;
                }
                case 5: {
                    parcel0.enforceInterface("android.support.customtabs.ICustomTabsService");
                    String s = parcel0.readString();
                    if(parcel0.readInt() != 0) {
                        bundle0 = (Bundle)Bundle.CREATOR.createFromParcel(parcel0);
                    }
                    Bundle bundle1 = this.extraCommand(s, bundle0);
                    parcel1.writeNoException();
                    if(bundle1 != null) {
                        parcel1.writeInt(1);
                        bundle1.writeToParcel(parcel1, 1);
                        return true;
                    }
                    parcel1.writeInt(0);
                    return true;
                }
                case 6: {
                    parcel0.enforceInterface("android.support.customtabs.ICustomTabsService");
                    c c1 = b.asInterface(parcel0.readStrongBinder());
                    if(parcel0.readInt() != 0) {
                        bundle0 = (Bundle)Bundle.CREATOR.createFromParcel(parcel0);
                    }
                    boolean z3 = this.updateVisuals(c1, bundle0);
                    parcel1.writeNoException();
                    parcel1.writeInt(((int)z3));
                    return true;
                }
                case 7: {
                    parcel0.enforceInterface("android.support.customtabs.ICustomTabsService");
                    c c2 = b.asInterface(parcel0.readStrongBinder());
                    if(parcel0.readInt() != 0) {
                        bundle0 = (Uri)Uri.CREATOR.createFromParcel(parcel0);
                    }
                    boolean z4 = this.requestPostMessageChannel(c2, ((Uri)bundle0));
                    parcel1.writeNoException();
                    parcel1.writeInt(((int)z4));
                    return true;
                }
                case 8: {
                    parcel0.enforceInterface("android.support.customtabs.ICustomTabsService");
                    c c3 = b.asInterface(parcel0.readStrongBinder());
                    String s1 = parcel0.readString();
                    if(parcel0.readInt() != 0) {
                        bundle0 = (Bundle)Bundle.CREATOR.createFromParcel(parcel0);
                    }
                    int v2 = this.postMessage(c3, s1, bundle0);
                    parcel1.writeNoException();
                    parcel1.writeInt(v2);
                    return true;
                }
                case 9: {
                    parcel0.enforceInterface("android.support.customtabs.ICustomTabsService");
                    c c4 = b.asInterface(parcel0.readStrongBinder());
                    int v3 = parcel0.readInt();
                    Uri uri1 = parcel0.readInt() == 0 ? null : ((Uri)Uri.CREATOR.createFromParcel(parcel0));
                    if(parcel0.readInt() != 0) {
                        bundle0 = (Bundle)Bundle.CREATOR.createFromParcel(parcel0);
                    }
                    boolean z5 = this.validateRelationship(c4, v3, uri1, bundle0);
                    parcel1.writeNoException();
                    parcel1.writeInt(((int)z5));
                    return true;
                }
                case 10: {
                    parcel0.enforceInterface("android.support.customtabs.ICustomTabsService");
                    c c5 = b.asInterface(parcel0.readStrongBinder());
                    if(parcel0.readInt() != 0) {
                        bundle0 = (Bundle)Bundle.CREATOR.createFromParcel(parcel0);
                    }
                    boolean z6 = this.newSessionWithExtras(c5, bundle0);
                    parcel1.writeNoException();
                    parcel1.writeInt(((int)z6));
                    return true;
                }
                case 11: {
                    parcel0.enforceInterface("android.support.customtabs.ICustomTabsService");
                    c c6 = b.asInterface(parcel0.readStrongBinder());
                    Uri uri2 = parcel0.readInt() == 0 ? null : ((Uri)Uri.CREATOR.createFromParcel(parcel0));
                    if(parcel0.readInt() != 0) {
                        bundle0 = (Bundle)Bundle.CREATOR.createFromParcel(parcel0);
                    }
                    boolean z7 = this.requestPostMessageChannelWithExtras(c6, uri2, bundle0);
                    parcel1.writeNoException();
                    parcel1.writeInt(((int)z7));
                    return true;
                }
                case 12: {
                    parcel0.enforceInterface("android.support.customtabs.ICustomTabsService");
                    c c7 = b.asInterface(parcel0.readStrongBinder());
                    Uri uri3 = parcel0.readInt() == 0 ? null : ((Uri)Uri.CREATOR.createFromParcel(parcel0));
                    int v4 = parcel0.readInt();
                    if(parcel0.readInt() != 0) {
                        bundle0 = (Bundle)Bundle.CREATOR.createFromParcel(parcel0);
                    }
                    boolean z8 = this.receiveFile(c7, uri3, v4, bundle0);
                    parcel1.writeNoException();
                    parcel1.writeInt(((int)z8));
                    return true;
                }
                default: {
                    return super.onTransact(v, parcel0, parcel1, v1);
                }
            }
        }
        parcel1.writeString("android.support.customtabs.ICustomTabsService");
        return true;
    }

    @Override  // g.f
    public abstract int postMessage(c arg1, String arg2, Bundle arg3);

    @Override  // g.f
    public abstract boolean receiveFile(c arg1, Uri arg2, int arg3, Bundle arg4);

    @Override  // g.f
    public abstract boolean requestPostMessageChannel(c arg1, Uri arg2);

    @Override  // g.f
    public abstract boolean requestPostMessageChannelWithExtras(c arg1, Uri arg2, Bundle arg3);

    public static boolean setDefaultImpl(f f0) {
        if(d.sDefaultImpl != null) {
            throw new IllegalStateException("setDefaultImpl() called twice");
        }
        if(f0 != null) {
            d.sDefaultImpl = f0;
            return true;
        }
        return false;
    }

    @Override  // g.f
    public abstract boolean updateVisuals(c arg1, Bundle arg2);

    @Override  // g.f
    public abstract boolean validateRelationship(c arg1, int arg2, Uri arg3, Bundle arg4);

    @Override  // g.f
    public abstract boolean warmup(long arg1);
}

