package v;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.TextView;
import androidx.lifecycle.Y;
import u0.h;

public final class a0 implements Y {
    public final e0 b;

    public a0(e0 e00) {
        super();
        this.b = e00;
    }

    public void onChanged(Integer integer0) {
        e0 e00 = this.b;
        v.Y y0 = e00.c;
        e00.b.removeCallbacks(y0);
        int v = (int)integer0;
        if(e00.g != null) {
            int v1 = e00.d.z;
            Context context0 = e00.getContext();
            Drawable drawable0 = null;
            if(context0 == null) {
                Log.w("FingerprintFragment", "Unable to get asset. Context is null.");
            }
            else if(v1 == 0 && v == 1) {
                drawable0 = h.getDrawable(context0, j0.fingerprint_dialog_fp_icon);
            }
            else if(v1 == 1 && v == 2) {
                drawable0 = h.getDrawable(context0, j0.fingerprint_dialog_error);
            }
            else if(v1 == 2 && v == 1) {
                drawable0 = h.getDrawable(context0, j0.fingerprint_dialog_fp_icon);
            }
            else if(v1 == 1 && v == 3) {
                drawable0 = h.getDrawable(context0, j0.fingerprint_dialog_fp_icon);
            }
            if(drawable0 != null) {
                e00.g.setImageDrawable(drawable0);
                if((v1 != 0 || v != 1) && (v1 == 1 && v == 2 || v1 == 2 && v == 1)) {
                    c0.a(drawable0);
                }
                e00.d.z = v;
            }
        }
        int v2 = (int)integer0;
        TextView textView0 = e00.h;
        if(textView0 != null) {
            textView0.setTextColor((v2 == 2 ? e00.e : e00.f));
        }
        e00.b.postDelayed(y0, 2000L);
    }

    @Override  // androidx.lifecycle.Y
    public void onChanged(Object object0) {
        this.onChanged(((Integer)object0));
    }
}

