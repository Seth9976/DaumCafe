package v;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.O;
import androidx.fragment.app.v;
import androidx.lifecycle.N0;
import androidx.lifecycle.X;
import com.bumptech.glide.h;
import l.s;

public class e0 extends v {
    public final Handler b;
    public final Y c;
    public Q d;
    public int e;
    public int f;
    public ImageView g;
    public TextView h;

    public e0() {
        super();
        this.b = new Handler(Looper.getMainLooper());
        this.c = new Y(this);
    }

    public final int g(int v) {
        Context context0 = this.getContext();
        O o0 = this.getActivity();
        if(context0 != null && o0 != null) {
            TypedValue typedValue0 = new TypedValue();
            context0.getTheme().resolveAttribute(v, typedValue0, true);
            TypedArray typedArray0 = o0.obtainStyledAttributes(typedValue0.data, new int[]{v});
            int v1 = typedArray0.getColor(0, 0);
            typedArray0.recycle();
            return v1;
        }
        Log.w("FingerprintFragment", "Unable to get themed color. Context or activity is null.");
        return 0;
    }

    @Override  // androidx.fragment.app.v
    public void onCancel(DialogInterface dialogInterface0) {
        super.onCancel(dialogInterface0);
        Q q0 = this.d;
        if(q0.y == null) {
            q0.y = new X();
        }
        Q.f(q0.y, Boolean.TRUE);
    }

    @Override  // androidx.fragment.app.v
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        O o0 = this.getActivity();
        if(o0 != null) {
            Q q0 = (Q)new N0(o0).get(Q.class);
            this.d = q0;
            if(q0.A == null) {
                q0.A = new X();
            }
            q0.A.observe(this, new a0(this));
            Q q1 = this.d;
            if(q1.B == null) {
                q1.B = new X();
            }
            q1.B.observe(this, new b0(this));
        }
        this.e = this.g(d0.a());
        this.f = this.g(0x1010038);
    }

    @Override  // androidx.fragment.app.v
    public Dialog onCreateDialog(Bundle bundle0) {
        s s0 = new s(this.requireContext());
        J j0 = this.d.g;
        CharSequence charSequence0 = null;
        s0.setTitle((j0 == null ? null : j0.getTitle()));
        View view0 = LayoutInflater.from(s0.getContext()).inflate(l0.fingerprint_dialog_layout, null);
        TextView textView0 = (TextView)view0.findViewById(k0.fingerprint_subtitle);
        if(textView0 != null) {
            J j1 = this.d.g;
            CharSequence charSequence1 = j1 == null ? null : j1.getSubtitle();
            if(TextUtils.isEmpty(charSequence1)) {
                textView0.setVisibility(8);
            }
            else {
                textView0.setVisibility(0);
                textView0.setText(charSequence1);
            }
        }
        TextView textView1 = (TextView)view0.findViewById(k0.fingerprint_description);
        if(textView1 != null) {
            J j2 = this.d.g;
            CharSequence charSequence2 = j2 == null ? null : j2.getDescription();
            if(TextUtils.isEmpty(charSequence2)) {
                textView1.setVisibility(8);
            }
            else {
                textView1.setVisibility(0);
                textView1.setText(charSequence2);
            }
        }
        this.g = (ImageView)view0.findViewById(k0.fingerprint_icon);
        this.h = (TextView)view0.findViewById(k0.fingerprint_error);
        if(h.M(this.d.a())) {
            charSequence0 = this.getString(m0.confirm_device_credential_password);
        }
        else {
            Q q0 = this.d;
            String s1 = q0.l;
            if(s1 == null) {
                J j3 = q0.g;
                if(j3 != null) {
                    charSequence0 = j3.getNegativeButtonText();
                }
            }
            else {
                charSequence0 = s1;
            }
        }
        s0.setNegativeButton(charSequence0, new Z(this));
        s0.setView(view0);
        Dialog dialog0 = s0.create();
        dialog0.setCanceledOnTouchOutside(false);
        return dialog0;
    }

    @Override  // androidx.fragment.app.J
    public void onPause() {
        super.onPause();
        this.b.removeCallbacksAndMessages(null);
    }

    @Override  // androidx.fragment.app.J
    public void onResume() {
        super.onResume();
        this.d.z = 0;
        this.d.d(1);
        this.d.c(this.getString(m0.fingerprint_dialog_touch_sensor));
    }
}

