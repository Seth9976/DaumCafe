package net.daum.android.cafe.activity.profile.view;

import android.text.Html;
import android.widget.EditText;
import android.widget.TextView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.profile.ProfileSettingRenameActivity;
import net.daum.android.cafe.model.profile.ProfileModel;
import net.daum.android.cafe.util.z;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;

public final class d {
    public final ProfileSettingRenameActivity a;
    public TextView b;
    public TextView c;
    public EditText d;
    public TextView e;
    public final a f;

    public d(ProfileSettingRenameActivity profileSettingRenameActivity0) {
        super();
        this.f = new a(this);
        this.a = profileSettingRenameActivity0;
    }

    public void afterSetContentView() {
        this.c = (TextView)this.a.findViewById(T0.activity_profile_setting_rename_text_please_rename);
        CafeLayout cafeLayout0 = (CafeLayout)this.a.findViewById(T0.cafe_layout);
        this.e = (TextView)this.a.findViewById(T0.activity_profile_setting_rename_cannot_use);
        this.b = (TextView)this.a.findViewById(T0.activity_profile_setting_rename_text_name_count);
        EditText editText0 = (EditText)this.a.findViewById(T0.activity_profile_setting_rename_edit_name);
        this.d = editText0;
        editText0.addTextChangedListener(new b(this));
        cafeLayout0.setOnClickNavigationBarMenuListener(this.f);
    }

    public static d getInstance(ProfileSettingRenameActivity profileSettingRenameActivity0) {
        return new d(profileSettingRenameActivity0);
    }

    public void onUpdateData(ProfileModel profileModel0) {
        String s = Html.fromHtml(profileModel0.getProfile().getMember().getName()).toString();
        this.d.setText(s);
        this.d.setSelection(s.length());
        String s1 = Integer.toString(z.lengthBaseKorean(this.d.getEditableText().toString()));
        this.b.setText(s1);
        this.c.setText(Z0.ProfileSettingRenameView_please_rename);
        this.e.setText(Z0.ProfileSettingRenameView_cannot_use);
    }
}

