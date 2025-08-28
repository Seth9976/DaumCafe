package Bb;

import Ab.f;
import Fb.a;
import android.util.SparseArray;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.O;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.CafeInfo;
import net.daum.android.cafe.model.write.IWritableList;
import net.daum.android.cafe.model.write.WriteArticleSettingInfo;
import net.daum.android.cafe.util.C0;
import net.daum.android.cafe.widget.KeyboardDetectorLayout;
import xd.m;
import xd.r;
import zb.d;

public final class l extends a implements View.OnClickListener, r {
    public KeyboardDetectorLayout d;
    public final SparseArray e;
    public View f;
    public View g;
    public View h;
    public TextView i;
    public ImageView j;
    public IWritableList k;
    public d l;
    public Board m;
    public WriteArticleSettingInfo n;
    public CafeInfo o;
    public k p;

    public l(O o0, View view0) {
        super(o0, view0);
        SparseArray sparseArray0 = new SparseArray();
        this.e = sparseArray0;
        this.d.setOnKeyboardDetectorListener(this);
        this.f.setOnClickListener(this);
        this.g.setOnClickListener(this);
        this.j.setOnClickListener(this);
        sparseArray0.put(RequestCode.REQUEST_WRITE_EXTERNAL_STORAGE_FOR_PHOTO.getCode(), this.f);
    }

    @Override  // Fb.a
    public final void a() {
        this.d = (KeyboardDetectorLayout)this.b.findViewById(T0.fragment_write_layout_bottom);
        this.f = this.b.findViewById(T0.fragment_write_editor_bottom_photo_button);
        this.g = this.b.findViewById(T0.fragment_write_layout_temp_cabinet);
        this.h = this.b.findViewById(T0.fragment_write_editor_bottom_temp_cabinet_button);
        this.i = (TextView)this.b.findViewById(T0.fragment_write_text_attach_temp_count);
        this.j = (ImageView)this.b.findViewById(T0.fragment_write_editor_bottom_article_setting_button);
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        int v = view0.getId();
        boolean z = true;
        O o0 = this.c;
        if(v != T0.fragment_write_editor_bottom_photo_button) {
            if(v == T0.fragment_write_layout_temp_cabinet) {
                this.l.startTempWriteArticleListActivity();
                t.click(Section.write, Page.write_page, Layer.save_box_btn);
                return;
            }
            if(v == T0.fragment_write_editor_bottom_article_setting_button && C0.isEnableToShowDialog(o0, view0)) {
                k k0 = this.p;
                if(k0 != null) {
                    ((v)k0).onRequestHideKeyboard();
                }
                CafeInfo cafeInfo0 = this.o;
                if(this.n != null) {
                    if(cafeInfo0 != null && !cafeInfo0.getPublic()) {
                        z = false;
                    }
                    this.n.setIsPublicCafe(z);
                }
                if(!this.j.isSelected()) {
                    this.l.goToWriteArticleSetting(this.n);
                }
            }
        }
        else if(C0.isEnableToShowDialog(o0, view0) && this.m != null) {
            int v1 = this.k.getImageCount();
            if(v1 >= 1) {
                int v2 = Z0.Common_button_image_attach_limit_for_single;
                new m(o0).setTitle(v2).setPositiveButton(Z0.ok, new f(2)).setCancelable(true).show();
            }
            else {
                this.l.startPickPhotoActivity(v1);
            }
            t.click(Section.write, Page.write_page, Layer.img_add_btn);
        }
    }

    @Override  // xd.r
    public void onKeyboardHidden() {
        k k0 = this.p;
        if(k0 != null) {
            ((v)k0).onKeyboardVisibilityChanged(false);
        }
        this.j.setSelected(false);
    }

    @Override  // xd.r
    public void onKeyboardShown() {
        k k0 = this.p;
        if(k0 != null) {
            ((v)k0).onKeyboardVisibilityChanged(true);
        }
        this.j.setSelected(true);
    }

    public void onSelectBoard(WriteArticleSettingInfo writeArticleSettingInfo0) {
        this.n = writeArticleSettingInfo0;
        this.m = writeArticleSettingInfo0.getBoard();
    }

    public void performIconClick(int v) {
        C0.performClickWithNoSound(((View)this.e.get(v, null)));
    }

    public void setBoardInfo(WriteArticleSettingInfo writeArticleSettingInfo0) {
        this.n = writeArticleSettingInfo0;
        this.m = writeArticleSettingInfo0.getBoard();
    }

    public void setBottomBarVisibility(int v) {
        this.d.setVisibility(v);
    }

    public void setCafeInfo(CafeInfo cafeInfo0) {
        this.o = cafeInfo0;
    }

    public void setOnBottomViewCallback(k k0) {
        this.p = k0;
    }

    public void setWriteEditorInfo(IWritableList iWritableList0, d d0) {
        this.k = iWritableList0;
        this.l = d0;
    }

    public void showTempCabinetIcon() {
        this.g.setVisibility(0);
        if(this.i.length() > 0) {
            this.i.setVisibility(0);
            return;
        }
        this.i.setVisibility(8);
    }

    public void updateTempCabinetCount(int v) {
        if(v == 0) {
            this.i.setVisibility(8);
            return;
        }
        if(this.g.getVisibility() == 0) {
            this.i.setVisibility(0);
        }
        this.i.setText(String.valueOf(v));
    }
}

