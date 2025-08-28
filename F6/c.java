package f6;

import A5.i;
import android.content.SharedPreferences;
import android.util.Base64;
import android.util.Log;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import org.json.JSONException;
import org.json.JSONObject;

public final class c {
    public final SharedPreferences a;
    public final String b;
    public static final String[] c;

    static {
        c.c = new String[]{"*", "FCM", "GCM", ""};
    }

    public c(i i0) {
        super();
        this.a = i0.getApplicationContext().getSharedPreferences("com.google.android.gms.appid", 0);
        String s = i0.getOptions().getGcmSenderId();
        if(s == null) {
            s = i0.getOptions().getApplicationId();
            if(s.startsWith("1:") || s.startsWith("2:")) {
                String[] arr_s = s.split(":");
                if(arr_s.length == 4) {
                    s = arr_s[1];
                    if(s.isEmpty()) {
                        s = null;
                    }
                }
                else {
                    s = null;
                }
            }
        }
        this.b = s;
    }

    public c(SharedPreferences sharedPreferences0, String s) {
        super();
        this.a = sharedPreferences0;
        this.b = s;
    }

    public final String a() {
        PublicKey publicKey0;
        String s1;
        String s;
        SharedPreferences sharedPreferences0 = this.a;
        __monitor_enter(sharedPreferences0);
        try {
            s = null;
            s1 = this.a.getString("|S||P|", null);
            if(s1 == null) {
                goto label_5;
            }
            goto label_7;
        }
        catch(Throwable throwable0) {
            __monitor_exit(sharedPreferences0);
            throw throwable0;
        }
    label_5:
        __monitor_exit(sharedPreferences0);
        return null;
        try {
            try {
            label_7:
                byte[] arr_b = Base64.decode(s1, 8);
                publicKey0 = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(arr_b));
            }
            catch(IllegalArgumentException | InvalidKeySpecException | NoSuchAlgorithmException illegalArgumentException0) {
                Log.w("ContentValues", "Invalid key stored " + illegalArgumentException0);
                publicKey0 = null;
            }
            if(publicKey0 != null) {
                byte[] arr_b1 = publicKey0.getEncoded();
                try {
                    byte[] arr_b2 = MessageDigest.getInstance("SHA1").digest(arr_b1);
                    arr_b2[0] = (byte)((arr_b2[0] & 15) + 0x70 & 0xFF);
                    s = Base64.encodeToString(arr_b2, 0, 8, 11);
                }
                catch(NoSuchAlgorithmException unused_ex) {
                    Log.w("ContentValues", "Unexpected error, device missing required algorithms");
                }
                goto label_24;
            }
            goto label_26;
        }
        catch(Throwable throwable0) {
            __monitor_exit(sharedPreferences0);
            throw throwable0;
        }
    label_24:
        __monitor_exit(sharedPreferences0);
        return s;
    label_26:
        __monitor_exit(sharedPreferences0);
        return null;
    }

    public String readIid() {
        String s1;
        String s;
        SharedPreferences sharedPreferences0 = this.a;
        __monitor_enter(sharedPreferences0);
        try {
            SharedPreferences sharedPreferences1 = this.a;
            __monitor_enter(sharedPreferences1);
            try {
                s = this.a.getString("|S|id", null);
            }
            catch(Throwable throwable1) {
                __monitor_exit(sharedPreferences1);
                throw throwable1;
            }
            __monitor_exit(sharedPreferences1);
            if(s == null) {
                s1 = this.a();
                goto label_16;
            }
            goto label_18;
        }
        catch(Throwable throwable0) {
            __monitor_exit(sharedPreferences0);
            throw throwable0;
        }
    label_16:
        __monitor_exit(sharedPreferences0);
        return s1;
    label_18:
        __monitor_exit(sharedPreferences0);
        return s;
    }

    public String readToken() {
        String s1;
        String s;
        SharedPreferences sharedPreferences0 = this.a;
        __monitor_enter(sharedPreferences0);
        try {
            String[] arr_s = c.c;
            int v = 0;
            while(true) {
                s = null;
                if(v >= 4) {
                    goto label_19;
                }
                s1 = this.a.getString("|T|" + this.b + "|" + arr_s[v], null);
                if(s1 != null && !s1.isEmpty()) {
                    break;
                }
                ++v;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(sharedPreferences0);
            throw throwable0;
        }
        if(s1.startsWith("{")) {
            try {
                s = new JSONObject(s1).getString("token");
                goto label_16;
            }
            catch(JSONException unused_ex) {
                goto label_16;
            }
            catch(Throwable throwable0) {
            }
            __monitor_exit(sharedPreferences0);
            throw throwable0;
        label_16:
            s1 = s;
        }
        __monitor_exit(sharedPreferences0);
        return s1;
    label_19:
        __monitor_exit(sharedPreferences0);
        return null;
    }
}

