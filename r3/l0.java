package r3;

import android.content.Context;
import android.net.wifi.WifiManager.WifiLock;
import android.net.wifi.WifiManager;
import j4.v;

public final class l0 {
    public final WifiManager a;
    public WifiManager.WifiLock b;
    public boolean c;
    public boolean d;

    public l0(Context context0) {
        super();
        this.a = (WifiManager)context0.getApplicationContext().getSystemService("wifi");
    }

    public void setEnabled(boolean z) {
        if(z && this.b == null) {
            WifiManager wifiManager0 = this.a;
            if(wifiManager0 == null) {
                v.w("WifiLockManager", "WifiManager is null, therefore not creating the WifiLock.");
                return;
            }
            WifiManager.WifiLock wifiManager$WifiLock0 = wifiManager0.createWifiLock(3, "ExoPlayer:WifiLockManager");
            this.b = wifiManager$WifiLock0;
            wifiManager$WifiLock0.setReferenceCounted(false);
        }
        this.c = z;
        WifiManager.WifiLock wifiManager$WifiLock1 = this.b;
        if(wifiManager$WifiLock1 != null) {
            if(z && this.d) {
                wifiManager$WifiLock1.acquire();
                return;
            }
            wifiManager$WifiLock1.release();
        }
    }

    public void setStayAwake(boolean z) {
        this.d = z;
        WifiManager.WifiLock wifiManager$WifiLock0 = this.b;
        if(wifiManager$WifiLock0 != null) {
            if(this.c && z) {
                wifiManager$WifiLock0.acquire();
                return;
            }
            wifiManager$WifiLock0.release();
        }
    }
}

