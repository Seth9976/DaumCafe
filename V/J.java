package v;

import android.app.KeyguardManager;
import android.content.Context;
import android.os.Build.VERSION;
import android.os.Build;
import android.os.Handler;
import androidx.lifecycle.Y;
import com.bumptech.glide.h;

public final class j implements Y {
    public final z b;

    public j(z z0) {
        super();
        this.b = z0;
    }

    @Override  // androidx.lifecycle.Y
    public void onChanged(Object object0) {
        this.onChanged(((f)object0));
    }

    public void onChanged(f f0) {
        if(f0 != null) {
            z z0 = this.b;
            z0.getClass();
            int v = f0.a;
            switch(v) {
                case 1: 
                case 2: 
                case 3: 
                case 4: 
                case 5: 
                case 7: 
                case 8: 
                case 9: 
                case 10: 
                case 11: 
                case 12: 
                case 13: 
                case 14: 
                case 15: {
                    break;
                }
                default: {
                    v = 8;
                }
            }
            Context context0 = z0.getContext();
            int v1 = Build.VERSION.SDK_INT;
            int v2 = 0;
            if(v1 >= 29 || v != 7 && v != 9 || context0 == null) {
            label_14:
                boolean z1 = z0.i();
                CharSequence charSequence0 = f0.b;
                if(z1) {
                    if(charSequence0 == null) {
                        charSequence0 = h.C(z0.getContext(), v);
                    }
                    if(v == 5) {
                        if(z0.c.m == 0 || z0.c.m == 3) {
                            z0.l(5, charSequence0);
                        }
                        z0.dismiss();
                    }
                    else {
                        if(z0.c.x) {
                            z0.k(v, charSequence0);
                        }
                        else {
                            z0.n(charSequence0);
                            Handler handler0 = z0.b;
                            p p0 = new p(z0, v, charSequence0);
                            Context context1 = z0.getContext();
                            if(context1 == null) {
                                v2 = 2000;
                            }
                            else {
                                boolean z2 = false;
                                String s = Build.MODEL;
                                if(v1 == 28) {
                                    int v3 = h0.hide_fingerprint_instantly_prefixes;
                                    if(s != null) {
                                        String[] arr_s = context1.getResources().getStringArray(v3);
                                        for(int v4 = 0; v4 < arr_s.length; ++v4) {
                                            if(s.startsWith(arr_s[v4])) {
                                                z2 = true;
                                                break;
                                            }
                                        }
                                    }
                                }
                                if(!z2) {
                                    v2 = 2000;
                                }
                            }
                            handler0.postDelayed(p0, ((long)v2));
                        }
                        z0.c.x = true;
                    }
                }
                else {
                    if(charSequence0 == null) {
                        charSequence0 = z0.getString(m0.default_error_msg) + " " + v;
                    }
                    z0.k(v, charSequence0);
                }
            }
            else {
                KeyguardManager keyguardManager0 = f0.a(context0);
                if((keyguardManager0 == null ? false : f0.b(keyguardManager0)) && h.M(z0.c.a())) {
                    z0.j();
                    z0.c.b(null);
                    return;
                }
                goto label_14;
            }
            z0.c.b(null);
        }
    }
}

