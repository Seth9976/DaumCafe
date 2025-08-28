package r4;

import F4.d;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.util.Log;
import androidx.collection.z0;
import com.google.android.gms.cloudmessaging.zze;
import java.util.regex.Matcher;

public final class g extends d {
    public final b a;

    public g(b b0, Looper looper0) {
        this.a = b0;
        super(looper0);
    }

    @Override  // android.os.Handler
    public final void handleMessage(Message message0) {
        b b0 = this.a;
        if(message0 == null) {
            Log.w("Rpc", "Dropping invalid message");
        }
        else {
            Object object0 = message0.obj;
            if(!(object0 instanceof Intent)) {
                Log.w("Rpc", "Dropping invalid message");
                return;
            }
            ((Intent)object0).setExtrasClassLoader(new j());
            if(((Intent)object0).hasExtra("google.messenger")) {
                Parcelable parcelable0 = ((Intent)object0).getParcelableExtra("google.messenger");
                if(parcelable0 instanceof zze) {
                    b0.g = (zze)parcelable0;
                }
                if(parcelable0 instanceof Messenger) {
                    b0.f = (Messenger)parcelable0;
                }
            }
            Intent intent0 = (Intent)message0.obj;
            String s = intent0.getAction();
            if(x.zza(s, "com.google.android.c2dm.intent.REGISTRATION")) {
                String s1 = intent0.getStringExtra("registration_id");
                if(s1 == null) {
                    s1 = intent0.getStringExtra("unregistered");
                }
                if(s1 == null) {
                    String s2 = intent0.getStringExtra("error");
                    if(s2 == null) {
                        Log.w("Rpc", "Unexpected response, no error or registration id " + intent0.getExtras());
                        return;
                    }
                    if(Log.isLoggable("Rpc", 3)) {
                        Log.d("Rpc", "Received InstanceID error " + s2);
                    }
                    if(s2.startsWith("|")) {
                        String[] arr_s = s2.split("\\|");
                        if(arr_s.length > 2 && x.zza(arr_s[1], "ID")) {
                            String s3 = arr_s[2];
                            String s4 = arr_s[3];
                            if(s4.startsWith(":")) {
                                s4 = s4.substring(1);
                            }
                            b0.b(intent0.putExtra("error", s4).getExtras(), s3);
                            return;
                        }
                        Log.w("Rpc", "Unexpected structured response " + s2);
                        return;
                    }
                    z0 z00 = b0.a;
                    __monitor_enter(z00);
                    try {
                        for(int v = 0; v < b0.a.size(); ++v) {
                            String s5 = (String)b0.a.keyAt(v);
                            b0.b(intent0.getExtras(), s5);
                        }
                    }
                    catch(Throwable throwable0) {
                        __monitor_exit(z00);
                        throw throwable0;
                    }
                    __monitor_exit(z00);
                    return;
                }
                Matcher matcher0 = b.k.matcher(s1);
                if(matcher0.matches()) {
                    String s6 = matcher0.group(1);
                    String s7 = matcher0.group(2);
                    if(s6 != null) {
                        Bundle bundle0 = intent0.getExtras();
                        bundle0.putString("registration_id", s7);
                        b0.b(bundle0, s6);
                    }
                }
                else if(Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Unexpected response string: " + s1);
                }
            }
            else if(Log.isLoggable("Rpc", 3)) {
                Log.d("Rpc", "Unexpected response action: " + s);
            }
        }
    }
}

