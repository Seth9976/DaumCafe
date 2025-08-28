package s0;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.os.DeadObjectException;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import h.b;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import java.util.Set;

public final class e1 implements ServiceConnection, Handler.Callback {
    public final Context b;
    public final Handler c;
    public final HashMap d;
    public Set e;

    public e1(Context context0) {
        super();
        this.d = new HashMap();
        this.e = new HashSet();
        this.b = context0;
        HandlerThread handlerThread0 = new HandlerThread("NotificationManagerCompat");
        handlerThread0.start();
        this.c = new Handler(handlerThread0.getLooper(), this);
    }

    public final void a(d1 d10) {
        boolean z1;
        boolean z = Log.isLoggable("NotifManCompat", 3);
        ComponentName componentName0 = d10.a;
        if(z) {
            Log.d("NotifManCompat", "Processing component " + componentName0 + ", " + d10.d.size() + " queued tasks");
        }
        if(d10.d.isEmpty()) {
            return;
        }
        if(d10.b) {
            z1 = true;
        }
        else {
            Intent intent0 = new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(componentName0);
            Context context0 = this.b;
            boolean z2 = context0.bindService(intent0, this, 33);
            d10.b = z2;
            if(z2) {
                d10.e = 0;
            }
            else {
                Log.w("NotifManCompat", "Unable to bind to listener " + componentName0);
                context0.unbindService(this);
            }
            z1 = d10.b;
        }
        if(z1 && d10.c != null) {
            while(true) {
                ArrayDeque arrayDeque0 = d10.d;
                f1 f10 = (f1)arrayDeque0.peek();
                if(f10 == null) {
                    break;
                }
                try {
                    if(Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Sending task " + f10);
                    }
                    ((b1)f10).send(d10.c);
                    arrayDeque0.remove();
                    continue;
                }
                catch(DeadObjectException unused_ex) {
                }
                catch(RemoteException remoteException0) {
                    Log.w("NotifManCompat", "RemoteException communicating with " + componentName0, remoteException0);
                    break;
                }
                if(!Log.isLoggable("NotifManCompat", 3)) {
                    break;
                }
                Log.d("NotifManCompat", "Remote service has died: " + componentName0);
                break;
            }
            if(!arrayDeque0.isEmpty()) {
                this.b(d10);
            }
            return;
        }
        this.b(d10);
    }

    public final void b(d1 d10) {
        Handler handler0 = this.c;
        ComponentName componentName0 = d10.a;
        if(handler0.hasMessages(3, componentName0)) {
            return;
        }
        int v = d10.e;
        d10.e = v + 1;
        if(v + 1 > 6) {
            Log.w("NotifManCompat", "Giving up on delivering " + d10.d.size() + " tasks to " + componentName0 + " after " + d10.e + " retries");
            d10.d.clear();
            return;
        }
        int v1 = (1 << v) * 1000;
        if(Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Scheduling retry for " + v1 + " ms");
        }
        handler0.sendMessageDelayed(handler0.obtainMessage(3, componentName0), ((long)v1));
    }

    @Override  // android.os.Handler$Callback
    public boolean handleMessage(Message message0) {
        HashMap hashMap0 = this.d;
        Context context0 = this.b;
        switch(message0.what) {
            case 0: {
                f1 f10 = (f1)message0.obj;
                Set set0 = g1.getEnabledListenerPackages(context0);
                if(!set0.equals(this.e)) {
                    this.e = set0;
                    List list0 = context0.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
                    HashSet hashSet0 = new HashSet();
                    for(Object object0: list0) {
                        ResolveInfo resolveInfo0 = (ResolveInfo)object0;
                        if(set0.contains(resolveInfo0.serviceInfo.packageName)) {
                            ComponentName componentName0 = new ComponentName(resolveInfo0.serviceInfo.packageName, resolveInfo0.serviceInfo.name);
                            if(resolveInfo0.serviceInfo.permission == null) {
                                hashSet0.add(componentName0);
                            }
                            else {
                                Log.w("NotifManCompat", "Permission present on component " + componentName0 + ", not adding listener record.");
                            }
                        }
                    }
                    for(Object object1: hashSet0) {
                        ComponentName componentName1 = (ComponentName)object1;
                        if(!hashMap0.containsKey(componentName1)) {
                            if(Log.isLoggable("NotifManCompat", 3)) {
                                Log.d("NotifManCompat", "Adding listener record for " + componentName1);
                            }
                            hashMap0.put(componentName1, new d1(componentName1));
                        }
                    }
                    Iterator iterator2 = hashMap0.entrySet().iterator();
                    while(iterator2.hasNext()) {
                        Object object2 = iterator2.next();
                        Map.Entry map$Entry0 = (Map.Entry)object2;
                        if(!hashSet0.contains(map$Entry0.getKey())) {
                            if(Log.isLoggable("NotifManCompat", 3)) {
                                Log.d("NotifManCompat", "Removing listener record for " + map$Entry0.getKey());
                            }
                            d1 d10 = (d1)map$Entry0.getValue();
                            if(d10.b) {
                                context0.unbindService(this);
                                d10.b = false;
                            }
                            d10.c = null;
                            iterator2.remove();
                        }
                    }
                }
                for(Object object3: hashMap0.values()) {
                    ((d1)object3).d.add(f10);
                    this.a(((d1)object3));
                }
                return true;
            }
            case 1: {
                c1 c10 = (c1)message0.obj;
                d1 d11 = (d1)hashMap0.get(c10.a);
                if(d11 != null) {
                    d11.c = b.asInterface(c10.b);
                    d11.e = 0;
                    this.a(d11);
                }
                return true;
            }
            case 2: {
                d1 d12 = (d1)hashMap0.get(((ComponentName)message0.obj));
                if(d12 != null) {
                    if(d12.b) {
                        context0.unbindService(this);
                        d12.b = false;
                    }
                    d12.c = null;
                }
                return true;
            }
            case 3: {
                d1 d13 = (d1)hashMap0.get(((ComponentName)message0.obj));
                if(d13 != null) {
                    this.a(d13);
                }
                return true;
            }
            default: {
                return false;
            }
        }
    }

    @Override  // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName0, IBinder iBinder0) {
        if(Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Connected to service " + componentName0);
        }
        c1 c10 = new c1(componentName0, iBinder0);
        this.c.obtainMessage(1, c10).sendToTarget();
    }

    @Override  // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName0) {
        if(Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Disconnected from service " + componentName0);
        }
        this.c.obtainMessage(2, componentName0).sendToTarget();
    }

    public void queueTask(f1 f10) {
        this.c.obtainMessage(0, f10).sendToTarget();
    }
}

