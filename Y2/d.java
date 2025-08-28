package y2;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.RemoteException;
import java.util.List;
import m4.c;
import z2.a;

public final class d extends b {
    public int a;
    public final Context b;
    public c c;
    public y2.c d;

    public d(Context context0) {
        super();
        this.a = 0;
        this.b = context0.getApplicationContext();
    }

    @Override  // y2.b
    public void endConnection() {
        this.a = 3;
        if(this.d != null) {
            a.logVerbose("InstallReferrerClient", "Unbinding from service.");
            this.b.unbindService(this.d);
            this.d = null;
        }
        this.c = null;
    }

    @Override  // y2.b
    public f getInstallReferrer() {
        if(this.isReady()) {
            Bundle bundle0 = new Bundle();
            bundle0.putString("package_name", this.b.getPackageName());
            try {
                return new f(((m4.a)this.c).a(bundle0));
            }
            catch(RemoteException remoteException0) {
                a.logWarn("InstallReferrerClient", "RemoteException getting install referrer information");
                this.a = 0;
                throw remoteException0;
            }
        }
        throw new IllegalStateException("Service not connected. Please start a connection before using the service.");
    }

    @Override  // y2.b
    public boolean isReady() {
        return this.a == 2 && this.c != null && this.d != null;
    }

    @Override  // y2.b
    public void startConnection(e e0) {
        if(!this.isReady()) {
            int v = this.a;
            if(v == 1) {
                a.logWarn("InstallReferrerClient", "Client is already in the process of connecting to the service.");
                e0.onInstallReferrerSetupFinished(3);
                return;
            }
            if(v != 3) {
                a.logVerbose("InstallReferrerClient", "Starting install referrer service setup.");
                Intent intent0 = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
                intent0.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
                Context context0 = this.b;
                List list0 = context0.getPackageManager().queryIntentServices(intent0, 0);
                if(list0 != null && !list0.isEmpty()) {
                    ServiceInfo serviceInfo0 = ((ResolveInfo)list0.get(0)).serviceInfo;
                    if(serviceInfo0 != null) {
                        if("com.android.vending".equals(serviceInfo0.packageName) && serviceInfo0.name != null) {
                            PackageManager packageManager0 = context0.getPackageManager();
                            try {
                                if(packageManager0.getPackageInfo("com.android.vending", 0x80).versionCode >= 80837300) {
                                    goto label_18;
                                }
                            }
                            catch(PackageManager.NameNotFoundException unused_ex) {
                            }
                            a.logWarn("InstallReferrerClient", "Play Store missing or incompatible. Version 8.3.73 or later required.");
                            this.a = 0;
                            e0.onInstallReferrerSetupFinished(2);
                            return;
                        label_18:
                            Intent intent1 = new Intent(intent0);
                            y2.c c0 = new y2.c(this, e0);
                            this.d = c0;
                            if(context0.bindService(intent1, c0, 1)) {
                                a.logVerbose("InstallReferrerClient", "Service was bonded successfully.");
                                return;
                            }
                            a.logWarn("InstallReferrerClient", "Connection to service is blocked.");
                            this.a = 0;
                            e0.onInstallReferrerSetupFinished(1);
                            return;
                        }
                        a.logWarn("InstallReferrerClient", "Play Store missing or incompatible. Version 8.3.73 or later required.");
                        this.a = 0;
                        e0.onInstallReferrerSetupFinished(2);
                        return;
                    }
                }
                this.a = 0;
                a.logVerbose("InstallReferrerClient", "Install Referrer service unavailable on device.");
                e0.onInstallReferrerSetupFinished(2);
                return;
            }
            a.logWarn("InstallReferrerClient", "Client was already closed and can\'t be reused. Please create another instance.");
            e0.onInstallReferrerSetupFinished(3);
            return;
        }
        a.logVerbose("InstallReferrerClient", "Service connection is valid. No need to re-initialize.");
        e0.onInstallReferrerSetupFinished(0);
    }
}

