package net.daum.android.cafe.activity.cafe.view;

import Qb.m;
import android.content.Context;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.text.ParseException;
import java.util.Date;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.activity.cafe.PendingJoinActivity;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.image.ProfileImageType;
import net.daum.android.cafe.model.JoinWaiter;
import net.daum.android.cafe.util.K;
import net.daum.android.cafe.util.u0;
import net.daum.android.cafe.util.z;
import vd.a;
import vd.f;
import vd.g;

public final class h extends LinearLayout implements f {
    public final ImageView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public JoinWaiter f;

    public h(Context context0) {
        super(context0);
        View.inflate(this.getContext(), V0.item_pending_join, this);
        this.e = (TextView)this.findViewById(T0.item_pending_join_text_info);
        this.b = (ImageView)this.findViewById(T0.item_pending_join_image);
        this.d = (TextView)this.findViewById(T0.item_pending_join_text_date);
        this.c = (TextView)this.findViewById(T0.item_pending_join_text_name);
        ViewKt.onClick(this.findViewById(T0.item_pending_join_button_accept), new net.daum.android.cafe.activity.cafe.view.f(this, 0));
        ViewKt.onClick(this.findViewById(T0.item_pending_join_button_deny), new net.daum.android.cafe.activity.cafe.view.f(this, 1));
    }

    public static void a(h h0) {
        h0.getActivity().joinAllow(h0.f.getUserid());
    }

    public static void b(h h0) {
        h0.getActivity().joinDeny(h0.f.getUserid());
    }

    @Override  // vd.f
    public void bind(a a0, Object object0, int v) {
        this.bind(a0, ((JoinWaiter)object0), v);
    }

    public void bind(a a0, JoinWaiter joinWaiter0, int v) {
        this.f = joinWaiter0;
        this.setImage(joinWaiter0);
        this.setName(joinWaiter0);
        this.setDate(joinWaiter0);
        this.setInfo(joinWaiter0);
    }

    private PendingJoinActivity getActivity() {
        return (PendingJoinActivity)this.getContext();
    }

    public static g getBuilder() {
        return new net.daum.android.cafe.activity.cafe.view.g();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    private void setDate(JoinWaiter joinWaiter0) {
        Date date0;
        try {
            date0 = K.parseYYYYMMdd(joinWaiter0.getRegdt());
        }
        catch(ParseException parseException0) {
            bc.a.e(parseException0);
            date0 = new Date();
        }
        String s = K.defaultMobileDate(date0);
        this.d.setText(s);
    }

    private void setImage(JoinWaiter joinWaiter0) {
        boolean z = z.isEmpty(joinWaiter0.getProfileimg());
        ImageView imageView0 = this.b;
        if(z) {
            imageView0.setImageResource(S0.profile_48x48);
            return;
        }
        m.loadImage(imageView0, ProfileImageType.MEDIUM.getProfileImageUrl(joinWaiter0.getProfileimg()), new Qb.z().placeholder(ProfileImageType.MEDIUM.getDefaultProfileResId()));
    }

    private void setInfo(JoinWaiter joinWaiter0) {
        u0 u00 = new u0(this.getContext());
        u00.addText(this.getResources().getString(joinWaiter0.getSexValue()));
        u00.addText(joinWaiter0.getAddress());
        for(Object object0: joinWaiter0.getAnswer()) {
            u00.addText(((String)object0));
        }
        SpannableStringBuilder spannableStringBuilder0 = u00.build();
        this.e.setText(spannableStringBuilder0);
    }

    private void setName(JoinWaiter joinWaiter0) {
        Spanned spanned0 = Html.fromHtml(joinWaiter0.getUsername());
        this.c.setText(spanned0);
    }
}

