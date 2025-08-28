package r3;

import android.content.Context;
import android.os.PowerManager.WakeLock;
import android.os.PowerManager;
import j4.v;

public final class k0 {
    public final PowerManager a;
    public PowerManager.WakeLock b;
    public boolean c;
    public boolean d;

    public k0(Context context0) {
        super();
        this.a = (PowerManager)context0.getApplicationContext().getSystemService("power");
    }

    public void setEnabled(boolean z) {
        if(z && this.b == null) {
            PowerManager powerManager0 = this.a;
            if(powerManager0 == null) {
                v.w("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                return;
            }
            PowerManager.WakeLock powerManager$WakeLock0 = powerManager0.newWakeLock(1, "ExoPlayer:WakeLockManager");
            this.b = powerManager$WakeLock0;
            powerManager$WakeLock0.setReferenceCounted(false);
        }
        this.c = z;
        PowerManager.WakeLock powerManager$WakeLock1 = this.b;
        if(powerManager$WakeLock1 != null) {
            if(z && this.d) {
                powerManager$WakeLock1.acquire();
                return;
            }
            powerManager$WakeLock1.release();
        }
    }

    public void setStayAwake(boolean z) {
        this.d = z;
        PowerManager.WakeLock powerManager$WakeLock0 = this.b;
        if(powerManager$WakeLock0 != null) {
            if(this.c && z) {
                powerManager$WakeLock0.acquire();
                return;
            }
            powerManager$WakeLock0.release();
        }
    }
}

