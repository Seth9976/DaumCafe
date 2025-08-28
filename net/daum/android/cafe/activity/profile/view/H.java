package net.daum.android.cafe.activity.profile.view;

import android.text.Html;
import android.widget.EditText;
import android.widget.TextView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.activity.profile.ProfileSettingResetActivity;
import net.daum.android.cafe.model.profile.ProfileModel;
import net.daum.android.cafe.util.z;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;

public final class h {
    public final ProfileSettingResetActivity a;
    public TextView b;
    public EditText c;
    public String d;
    public final e e;

    public h(ProfileSettingResetActivity profileSettingResetActivity0) {
        super();
        this.d = "";
        this.e = new e(this);
        this.a = profileSettingResetActivity0;
    }

    public void afterSetContentView() {
        this.c = (EditText)this.a.findViewById(T0.activity_profile_setting_reset_edit_name);
        this.b = (TextView)this.a.findViewById(T0.activity_profile_setting_reset_text_name_count);
        CafeLayout cafeLayout0 = (CafeLayout)this.a.findViewById(T0.cafe_layout);
        this.c.addTextChangedListener(new f(this));
        cafeLayout0.setOnClickNavigationBarMenuListener(this.e);
    }

    public static h getInstance(ProfileSettingResetActivity profileSettingResetActivity0) {
        return new h(profileSettingResetActivity0);
    }

    public void onUpdateData(ProfileModel profileModel0) {
        String s = Html.fromHtml(profileModel0.getProfile().getMember().getName()).toString();
        this.d = s;
        this.c.setText(s);
        this.c.setSelection(s.length());
        String s1 = Integer.toString(z.lengthBaseKorean(this.c.getEditableText().toString()));
        this.b.setText(s1);
    }
}

