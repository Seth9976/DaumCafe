package net.daum.android.cafe.activity.profile.view;

import android.content.DialogInterface.OnClickListener;
import android.widget.TextView;
import db.o;
import java.util.HashMap;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.profile.ProfileSettingActivity;
import net.daum.android.cafe.model.profile.Member;
import vd.g;
import xd.m;

public final class ProfileSettingViewInfoOpen {
    public final int[] a;
    public final ProfileSettingActivity b;
    public TextView c;
    public TextView d;
    public TextView e;
    public r f;
    public t g;
    public s h;
    public String[] i;
    public String[] j;
    public String[] k;
    public HashMap l;
    public Member m;

    public ProfileSettingViewInfoOpen(ProfileSettingActivity profileSettingActivity0) {
        super();
        this.a = new int[]{Z0.ProfileSetting_open_admin_only, Z0.ProfileSetting_open_member_only, Z0.ProfileSetting_open_private};
        this.b = profileSettingActivity0;
    }

    public final void a(int v, int v1, DialogInterface.OnClickListener dialogInterface$OnClickListener0, String[] arr_s) {
        m m0 = new m(this.b).setTitle(v);
        db.m m1 = new db.m();
        g g0 = o.getBuilder();
        m1.initialize(this.b, g0);
        m1.setItem(arr_s);
        m1.setSelectedPosition(v1);
        m0.setAdapter(m1, dialogInterface$OnClickListener0).setCancelable(true).show();
    }

    public void afterSetContentView() {
        this.e = (TextView)this.b.findViewById(T0.activity_profile_setting_text_ldt_open_info);
        this.c = (TextView)this.b.findViewById(T0.activity_profile_setting_text_id_open_info);
        this.d = (TextView)this.b.findViewById(T0.activity_profile_setting_text_sa_open_info);
        this.i = new String[]{this.b.getString(Z0.ProfileSetting_open_admin_only), this.b.getString(Z0.ProfileSetting_open_private)};
        this.j = new String[]{this.b.getString(Z0.ProfileSetting_open_member_only), this.b.getString(Z0.ProfileSetting_open_admin_only), this.b.getString(Z0.ProfileSetting_open_private)};
        this.k = new String[]{this.b.getString(Z0.ProfileSetting_open_member_only), this.b.getString(Z0.ProfileSetting_open_admin_only)};
        this.l = new HashMap() {
            {
                ProfileSettingViewInfoOpen.this = profileSettingViewInfoOpen0;
                super();
                this.put(profileSettingViewInfoOpen0.b.getString(Z0.ProfileSetting_open_member_only), "1");
                this.put(profileSettingViewInfoOpen0.b.getString(Z0.ProfileSetting_open_admin_only), "0");
                this.put(profileSettingViewInfoOpen0.b.getString(Z0.ProfileSetting_open_private), "2");
            }
        };
        this.b.findViewById(T0.activity_profile_setting_layout_ldt_open).setOnClickListener(new q(this, 0));
        this.b.findViewById(T0.activity_profile_setting_layout_id_open).setOnClickListener(new q(this, 1));
        this.b.findViewById(T0.activity_profile_setting_layout_sa_open).setOnClickListener(new q(this, 2));
    }

    public static ProfileSettingViewInfoOpen getInstance(ProfileSettingActivity profileSettingActivity0) {
        return new ProfileSettingViewInfoOpen(profileSettingActivity0);
    }

    public int getPosition(String[] arr_s, String s) {
        for(int v = 0; v < arr_s.length; ++v) {
            if(arr_s[v].equals(s)) {
                return v;
            }
        }
        return arr_s.length - 1;
    }

    public void onUpdateData(Member member0) {
        int v2;
        int v1;
        int v;
        int[] arr_v = this.a;
        this.m = member0;
        TextView textView0 = this.c;
        String s = member0.getIdopenlvl();
        try {
            v = arr_v[Integer.parseInt(s)];
        }
        catch(Exception unused_ex) {
            v = Z0.ProfileSetting_open_empty;
        }
        textView0.setText(v);
        TextView textView1 = this.d;
        try {
            v1 = arr_v[Integer.parseInt(member0.getSaopenlvl())];
        }
        catch(Exception unused_ex) {
            v1 = Z0.ProfileSetting_open_empty;
        }
        textView1.setText(v1);
        TextView textView2 = this.e;
        try {
            v2 = arr_v[Integer.parseInt(member0.getLdtopenlvl())];
        }
        catch(Exception unused_ex) {
            v2 = Z0.ProfileSetting_open_empty;
        }
        textView2.setText(v2);
        this.f = new r(this);
        this.g = new t(this);
        this.h = new s(this);
    }

    public void selectIdOpenLevel() {
        r r0 = this.f;
        String[] arr_s = this.i;
        this.a(Z0.ProfileSetting_user_info_id, this.getPosition(arr_s, this.c.getText().toString()), r0, arr_s);
    }

    public void selectLdtOpenLevel() {
        s s0 = this.h;
        String[] arr_s = this.k;
        this.a(Z0.ProfileSetting_user_info_ldt, this.getPosition(arr_s, this.e.getText().toString()), s0, arr_s);
    }

    public void selectSaOpenLevel() {
        t t0 = this.g;
        String[] arr_s = this.j;
        this.a(Z0.ProfileSetting_user_info_sa, this.getPosition(arr_s, this.d.getText().toString()), t0, arr_s);
    }
}

