package s1;

import B.e;
import android.app.PendingIntent;
import android.content.BroadcastReceiver.PendingResult;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.support.v4.media.A;
import android.support.v4.media.session.E;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Log;
import android.view.KeyEvent;
import java.util.List;

public final class b extends BroadcastReceiver {
    public b() {
        super();
    }

    public static ComponentName a(Context context0, String s) {
        PackageManager packageManager0 = context0.getPackageManager();
        Intent intent0 = new Intent(s);
        intent0.setPackage(context0.getPackageName());
        List list0 = packageManager0.queryIntentServices(intent0, 0);
        if(list0.size() == 1) {
            ServiceInfo serviceInfo0 = ((ResolveInfo)list0.get(0)).serviceInfo;
            return new ComponentName(serviceInfo0.packageName, serviceInfo0.name);
        }
        if(list0.isEmpty()) {
            return null;
        }
        StringBuilder stringBuilder0 = e.y("Expected 1 service that handles ", s, ", found ");
        stringBuilder0.append(list0.size());
        throw new IllegalStateException(stringBuilder0.toString());
    }

    public static PendingIntent buildMediaButtonPendingIntent(Context context0, long v) {
        ComponentName componentName0 = b.getMediaButtonReceiverComponent(context0);
        if(componentName0 == null) {
            Log.w("MediaButtonReceiver", "A unique media button receiver could not be found in the given context, so couldn\'t build a pending intent.");
            return null;
        }
        return b.buildMediaButtonPendingIntent(context0, componentName0, v);
    }

    public static PendingIntent buildMediaButtonPendingIntent(Context context0, ComponentName componentName0, long v) {
        if(componentName0 == null) {
            Log.w("MediaButtonReceiver", "The component name of media button receiver should be provided.");
            return null;
        }
        int v1 = PlaybackStateCompat.toKeyCode(v);
        if(v1 == 0) {
            Log.w("MediaButtonReceiver", "Cannot build a media button pending intent with the given action: " + v);
            return null;
        }
        Intent intent0 = new Intent("android.intent.action.MEDIA_BUTTON");
        intent0.setComponent(componentName0);
        intent0.putExtra("android.intent.extra.KEY_EVENT", new KeyEvent(0, v1));
        return PendingIntent.getBroadcast(context0, v1, intent0, 0);
    }

    public static ComponentName getMediaButtonReceiverComponent(Context context0) {
        Intent intent0 = new Intent("android.intent.action.MEDIA_BUTTON");
        intent0.setPackage(context0.getPackageName());
        List list0 = context0.getPackageManager().queryBroadcastReceivers(intent0, 0);
        if(list0.size() == 1) {
            ActivityInfo activityInfo0 = ((ResolveInfo)list0.get(0)).activityInfo;
            return new ComponentName(activityInfo0.packageName, activityInfo0.name);
        }
        if(list0.size() > 1) {
            Log.w("MediaButtonReceiver", "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null.");
        }
        return null;
    }

    public static KeyEvent handleIntent(E e0, Intent intent0) {
        if(e0 != null && intent0 != null && "android.intent.action.MEDIA_BUTTON".equals(intent0.getAction()) && intent0.hasExtra("android.intent.extra.KEY_EVENT")) {
            KeyEvent keyEvent0 = (KeyEvent)intent0.getParcelableExtra("android.intent.extra.KEY_EVENT");
            e0.getController().dispatchMediaButtonEvent(keyEvent0);
            return keyEvent0;
        }
        return null;
    }

    @Override  // android.content.BroadcastReceiver
    public void onReceive(Context context0, Intent intent0) {
        if(intent0 != null && "android.intent.action.MEDIA_BUTTON".equals(intent0.getAction()) && intent0.hasExtra("android.intent.extra.KEY_EVENT")) {
            ComponentName componentName0 = b.a(context0, "android.intent.action.MEDIA_BUTTON");
            if(componentName0 != null) {
                intent0.setComponent(componentName0);
                context0.startForegroundService(intent0);
                return;
            }
            ComponentName componentName1 = b.a(context0, "android.media.browse.MediaBrowserService");
            if(componentName1 == null) {
                throw new IllegalStateException("Could not find any Service that handles android.intent.action.MEDIA_BUTTON or implements a media browser service.");
            }
            BroadcastReceiver.PendingResult broadcastReceiver$PendingResult0 = this.goAsync();
            Context context1 = context0.getApplicationContext();
            a a0 = new a(broadcastReceiver$PendingResult0, context1, intent0);
            A a1 = new A(context1, componentName1, a0, null);
            a0.f = a1;
            a1.connect();
            return;
        }
        Log.d("MediaButtonReceiver", "Ignore unsupported intent: " + intent0);
    }
}

