package Cb;

import Bb.p;
import Bb.v;
import android.content.Context;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import net.daum.android.cafe.P0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.write.memo.view.WriteEditorImageView;
import net.daum.android.cafe.model.write.AttachableImage.AttachImageInfo;
import net.daum.android.cafe.model.write.AttachableImage;
import net.daum.android.cafe.model.write.WritableData;
import net.daum.android.cafe.util.C0;
import net.daum.android.cafe.util.z;
import xd.m;
import zb.a;
import zb.b;

public final class h extends i implements p {
    public View d;
    public ImageView e;
    public TextView f;
    public TextView g;
    public AttachableImage h;
    public g i;
    public f j;

    public h(Context context0) {
        super(context0);
    }

    public h(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
    }

    public h(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
    }

    @Override  // Cb.i
    public final void a(Context context0) {
        LayoutInflater.from(context0).inflate(V0.view_write_editor_image, this, true);
        this.b = (WriteEditorImageView)this.findViewById(T0.view_write_editor_image_thumb);
        this.e = (ImageView)this.findViewById(T0.view_write_editor_link);
        this.d = this.findViewById(T0.view_write_editor_image_info);
        this.f = (TextView)this.findViewById(T0.view_write_editor_image_size);
        this.g = (TextView)this.findViewById(T0.view_write_editor_image_volume);
    }

    @Override  // Cb.i
    public final void c(WritableData writableData0, b b0) {
        this.h = (AttachableImage)writableData0;
        if(b0 instanceof g) {
            this.i = (g)b0;
        }
        this.b.setOnImageInfoCallback(this);
        this.b.initImageInfo(this.h);
        this.f(this.h.getAttachImageInfo());
    }

    @Override  // Cb.i
    public final void d() {
        this.b.setOnClickListener(this);
    }

    public static void e(h h0, DialogInterface dialogInterface0, int v) {
        h0.getClass();
        dialogInterface0.dismiss();
        Context context0 = h0.getContext();
        String[] arr_s = context0.getResources().getStringArray(h0.getMenuResId());
        if(arr_s.length > v) {
            if(context0.getString(Z0.WriteFragment_attach_photo_action_preview).equals(arr_s[v])) {
                g g0 = h0.i;
                if(g0 != null) {
                    ((v)g0).onPreviewClick(h0.h);
                }
            }
            else if(context0.getString(Z0.WriteFragment_attach_photo_action_edit).equals(arr_s[v])) {
                g g1 = h0.i;
                if(g1 != null) {
                    ((v)g1).onImageEditClick(h0.h);
                }
            }
            else if(context0.getString(Z0.WriteFragment_attach_photo_action_delete).equals(arr_s[v]) && C0.isEnableToShowDialog(h0.getContext(), h0)) {
                new m(h0.getContext()).setTitle(Z0.WriteFragment_attach_photo_delete_message).setPositiveButton(Z0.ok, new f(h0, 1)).setNegativeButton(Z0.cancel, new Ab.f(7)).setCancelable(true).show();
            }
        }
    }

    public final void f(AttachImageInfo attachableImage$AttachImageInfo0) {
        int v = 8;
        if(attachableImage$AttachImageInfo0 != null) {
            ImageView imageView0 = this.e;
            if(this.h.hasLink()) {
                v = 0;
            }
            imageView0.setVisibility(v);
            this.d.setVisibility(0);
            this.f.setText(this.h.getImageInfo());
            this.g.setText(z.convertByteLongToSimpleText(this.h.getImageSize()));
            return;
        }
        this.d.setVisibility(8);
    }

    private int getMenuResId() {
        boolean z = false;
        boolean z1 = this.i == null ? false : ((v)this.i).isUpdateArticleMode();
        if(this.h.isGifImage() || z1) {
            z = true;
        }
        if(this.h.hasLink()) {
            return z ? P0.image_part_actions_has_link_memo_board : P0.image_full_actions_has_link_memo_board;
        }
        return z ? P0.image_part_actions_memo_board : P0.image_full_actions_memo_board;
    }

    @Override  // Cb.i
    public DialogInterface.OnClickListener getOnClickListener() {
        if(this.j == null) {
            this.j = new f(this, 0);
        }
        return this.j;
    }

    @Override  // Cb.i
    public WritableData getWritableData() {
        return this.h;
    }

    public boolean hasAttachableImageLink() {
        return this.h.hasLink();
    }

    @Override  // Cb.i
    public void onClick(View view0) {
        super.onClick(view0);
        if(view0.getId() == T0.view_write_editor_image_thumb) {
            int v = this.getMenuResId();
            int v1 = Z0.WriteFragment_attach_photo_action_title;
            a a0 = this.c;
            if(a0 != null) {
                ((v)a0).onThumbClick();
            }
            DialogInterface.OnClickListener dialogInterface$OnClickListener0 = this.getOnClickListener();
            Context context0 = this.getContext();
            if(C0.isEnableToShowDialog(context0, this)) {
                String[] arr_s = context0.getResources().getStringArray(v);
                ArrayAdapter arrayAdapter0 = new ArrayAdapter(context0, V0.item_cafe_flatdialog_list, 0x1020014, arr_s);
                new m(context0).setTitle(v1).setAdapter(arrayAdapter0, dialogInterface$OnClickListener0).setCancelable(true).show();
            }
        }
    }

    @Override  // Bb.p
    public void onImageInfoLoaded(AttachImageInfo attachableImage$AttachImageInfo0) {
        this.h.setAttachImageInfo(attachableImage$AttachImageInfo0);
        this.f(attachableImage$AttachImageInfo0);
    }
}

