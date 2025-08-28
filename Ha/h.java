package ha;

import A9.a;
import Qb.m;
import android.text.Html;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.text.method.MovementMethod;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.join.JoinActivity;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.model.join.Join;
import net.daum.android.cafe.util.z;

public final class h {
    public final JoinActivity a;
    public final ImageView b;
    public final EditText c;
    public final TextView d;
    public final CheckBox e;
    public final View f;
    public final TextView g;
    public final CheckBox h;
    public boolean i;
    public String j;
    public boolean k;
    public final boolean l;

    public h(JoinActivity joinActivity0, Join join0) {
        super();
        this.j = "";
        this.a = joinActivity0;
        this.k = false;
        this.b = (ImageView)joinActivity0.findViewById(T0.fragment_join_form_image);
        this.g = (TextView)joinActivity0.findViewById(T0.fragment_join_form_text_link_provision);
        this.f = joinActivity0.findViewById(T0.fragment_join_form_layout_stipulation);
        this.h = (CheckBox)joinActivity0.findViewById(T0.fragment_join_form_checkbox_provision);
        this.d = (TextView)joinActivity0.findViewById(T0.fragment_join_form_text_nickname_count);
        CheckBox checkBox0 = (CheckBox)joinActivity0.findViewById(T0.fragment_join_form_checkbox_mail);
        this.e = checkBox0;
        checkBox0.setOnClickListener(new a(24, this, join0));
        this.c = (EditText)joinActivity0.findViewById(T0.fragment_join_form_edit_nickname);
        joinActivity0.findViewById(T0.fragment_join_form_layout_image).setOnClickListener(new c(this));
        d d0 = new d(this);
        this.c.addTextChangedListener(d0);
        joinActivity0.getMediator().setOnUpdateImageListener(new e(this));
        boolean z = z.isNotEmpty(join0.getUserStipulation());
        this.l = z;
        if(z) {
            this.f.setVisibility(0);
            MovementMethod movementMethod0 = LinkMovementMethod.getInstance();
            this.g.setMovementMethod(movementMethod0);
            Spanned spanned0 = Html.fromHtml(joinActivity0.getString(Z0.JoinFormFragment_link_provision));
            this.g.setText(spanned0);
            return;
        }
        this.f.setVisibility(8);
    }

    public final void a() {
        if(this.k) {
            return;
        }
        this.k = true;
        t.click(Section.cafe, Page.cafe_join, Layer.profile_add_btn);
        f f0 = new f(this);
        JoinActivity joinActivity0 = this.a;
        if(this.i) {
            net.daum.android.cafe.activity.photo.e.show(joinActivity0, f0);
            return;
        }
        net.daum.android.cafe.activity.photo.e.showWithoutDelete(joinActivity0, f0);
    }

    public final void b(String s) {
        if(z.isEmpty(s)) {
            this.j = "";
            this.b.setImageResource(S0.profile_81x81);
            this.i = false;
            return;
        }
        Qb.z z0 = Qb.z.Companion.getProfileRoundedIcon();
        Ea.d d0 = new Ea.d(this, 3);
        m.loadImage(this.b, s, z0, d0);
        this.j = s;
        this.i = true;
    }

    public String getImageUrl() {
        return this.j;
    }

    // 去混淆评级： 低(20)
    public String getMail() {
        return this.e.isChecked() ? "Y" : "N";
    }

    public String getNickname() {
        return this.c.getEditableText().toString();
    }

    public boolean isCheckedStipulation() {
        return this.h.isChecked();
    }

    public boolean isExistsUserStipulation() {
        return this.l;
    }

    public void nicknameRequestFocus() {
        this.c.requestFocus();
    }
}

