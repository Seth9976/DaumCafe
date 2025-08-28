package net.daum.android.cafe.activity.cafe.apply;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import g9.v;
import java.util.ArrayList;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.activity.cafe.apply.event.d;

public class ApplyListGalleryView extends LinearLayout {
    public ArrayList b;
    public final RecyclerView c;
    public boolean d;
    public d e;

    public ApplyListGalleryView(Context context0) {
        super(context0);
        this.d = false;
    }

    public ApplyListGalleryView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.d = false;
        LayoutInflater.from(context0).inflate(V0.view_apply_list_head_galleryview, this);
        this.c = (RecyclerView)this.findViewById(T0.view_apply_list_head_galleryview_recycler_view);
    }

    public ArrayList getData() {
        return this.b;
    }

    // 去混淆评级： 低(20)
    private String getTiaraSection() {
        return this.d ? "BOARD_LEVEL" : "BOARD_FORM";
    }

    public void setGalleryPhotoEventListener(d d0) {
        this.e = d0;
    }

    public void setImageLists(ArrayList arrayList0) {
        this.b = arrayList0;
        this.getContext();
        v v0 = new v(this, this.b);
        LinearLayoutManager linearLayoutManager0 = new LinearLayoutManager(this.getContext(), 0, false);
        this.c.setLayoutManager(linearLayoutManager0);
        this.c.setAdapter(v0);
    }

    public void setIsLevelUp(boolean z) {
        this.d = z;
    }
}

