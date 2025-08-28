package net.daum.android.cafe.activity.cafe.apply;

import Bb.h;
import android.content.Context;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.cafe.apply.event.d;
import net.daum.android.cafe.extension.U;
import net.daum.android.cafe.extension.X;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.model.apply.ApplyObject;
import net.daum.android.cafe.util.z;

public class ApplyListHeadView extends LinearLayout {
    public ApplyObject b;
    public String c;
    public String d;
    public final TextView e;
    public final TextView f;
    public final TextView g;
    public final ApplyListGalleryView h;
    public final TextView i;
    public final ImageView j;
    public final View k;
    public final View l;
    public final View m;

    public ApplyListHeadView(Context context0) {
        super(context0);
    }

    public ApplyListHeadView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        LayoutInflater.from(context0).inflate(V0.view_apply_header_notice, this);
        this.b = null;
        this.e = (TextView)this.findViewById(T0.view_apply_header_notice_title);
        this.f = (TextView)this.findViewById(T0.view_apply_header_notice_range);
        this.g = (TextView)this.findViewById(T0.view_apply_header_notice_description);
        this.h = (ApplyListGalleryView)this.findViewById(T0.view_apply_header_notice_gallery_view);
        this.l = this.findViewById(T0.view_apply_header_description_layout);
        this.k = this.findViewById(T0.view_apply_header_description_line);
        this.j = (ImageView)this.findViewById(T0.view_apply_header_btn_open_imageview);
        this.m = this.findViewById(T0.view_apply_header_btn_open);
        this.i = (TextView)this.findViewById(T0.view_apply_header_btn_open_textview);
        h h0 = new h(this, 24);
        this.m.setOnClickListener(h0);
    }

    public static void a(ApplyListHeadView applyListHeadView0) {
        boolean z = applyListHeadView0.l.getVisibility() == 0;
        t.click(applyListHeadView0.getSection(), Page.article_list, Layer.noti_fold_btn);
        if(z) {
            applyListHeadView0.close();
            return;
        }
        applyListHeadView0.open();
    }

    public void close() {
        this.j.setImageResource(S0.ico_36_full_down);
        this.i.setText(Z0.ApplyBoard_btn_open_notice);
        this.k.setVisibility(8);
        this.l.setVisibility(8);
    }

    public ArrayList getImages() {
        return this.h.getData();
    }

    public String getPeriod() {
        return this.d;
    }

    // 去混淆评级： 低(20)
    private Section getSection() {
        return this.b.isLevelUp() ? Section.level : Section.apply;
    }

    public String getTitle() {
        return this.c;
    }

    public void open() {
        this.j.setImageResource(S0.ico_36_full_up);
        this.i.setText(Z0.ApplyBoard_btn_close_notice);
        this.k.setVisibility(0);
        this.l.setVisibility(0);
    }

    public void setGalleryPhotoEventListener(d d0) {
        this.h.setGalleryPhotoEventListener(d0);
    }

    public void setHeadData(ApplyObject applyObject0, String s) {
        if(applyObject0 != null && !applyObject0.equals(this.b)) {
            this.b = applyObject0;
            this.c = s;
            this.d = applyObject0.getPeriod().isHasPeriod() ? this.b.getPeriod().getPeriod() : this.getContext().getResources().getString(Z0.ApplyBoard_text_not_period_in_list);
            this.e.setText(this.c);
            Spanned spanned0 = z.getTemplateMessage(this.getContext(), Z0.ApplyBoard_text_period, new String[]{this.d});
            this.f.setText(spanned0);
            String s1 = this.b.getForm().getDescription();
            if(z.isNotEmpty(s1)) {
                Spanned spanned1 = U.rawContentToHtml(s1);
                X.initTextWithCafeLinkify(this.g, spanned1);
                this.g.setVisibility(0);
            }
            else {
                this.g.setVisibility(8);
            }
            ArrayList arrayList0 = this.b.getForm().getImages();
            if(arrayList0 != null && arrayList0.size() != 0) {
                this.h.setVisibility(0);
                boolean z = this.b.isLevelUp();
                this.h.setIsLevelUp(z);
                this.h.setImageLists(arrayList0);
                return;
            }
            this.h.setVisibility(8);
        }
    }
}

