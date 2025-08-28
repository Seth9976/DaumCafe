package x;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import g.e;

public abstract class o implements ServiceConnection {
    private Context mApplicationContext;

    public o() {
        super();
    }

    public Context getApplicationContext() {
        return this.mApplicationContext;
    }

    public abstract void onCustomTabsServiceConnected(ComponentName arg1, k arg2);

    @Override  // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName0, IBinder iBinder0) {
        if(this.mApplicationContext == null) {
            throw new IllegalStateException("Custom Tabs Service connected before an applicationcontext has been provided.");
        }
        this.onCustomTabsServiceConnected(componentName0, new n(e.asInterface(iBinder0), componentName0, this.mApplicationContext));  // 初始化器: Lx/k;-><init>(Lg/f;Landroid/content/ComponentName;Landroid/content/Context;)V
    }

    public void setApplicationContext(Context context0) {
        this.mApplicationContext = context0;
    }
}

