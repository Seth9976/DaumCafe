package net.daum.android.cafe.activity.addfile;

import K8.c;
import L8.d;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import java.util.ArrayList;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.a;
import net.daum.android.cafe.activity.image.ImageViewerActivity;
import net.daum.android.cafe.image.i;
import net.daum.android.cafe.model.Addfiles.Addfile;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.image.ImageItem;
import net.daum.android.cafe.util.x0;

public class AddFileActivity extends a {
    public final c r;
    public Article s;
    public d t;
    public Kd.c u;

    public AddFileActivity() {
        super();
        this.r = new c();
    }

    public void download(Addfile addfiles$Addfile0) {
        this.r.download(this, this.s, addfiles$Addfile0.getDownurl());
    }

    public static K8.a intent(Context context0) {
        return new K8.a(context0);
    }

    @Override  // net.daum.android.cafe.activity.a
    public void onCreate(Bundle bundle0) {
        Bundle bundle1 = this.getIntent().getExtras();
        if(bundle1 != null && bundle1.containsKey("article")) {
            this.s = (Article)bundle1.get("article");
        }
        this.u = Kd.c.getInstance(this);
        this.t = d.getInstance(this);
        super.onCreate(bundle0);
        this.setContentView(V0.activity_add_file);
        this.u.afterSetContentView();
        this.t.afterSetContentView();
        this.t.update(this.s.getAddfiles().getAddfile());
    }

    @Override  // androidx.fragment.app.O
    public void onRequestPermissionsResult(int v, String[] arr_s, int[] arr_v) {
        super.onRequestPermissionsResult(v, arr_s, arr_v);
        this.r.onRequestPermissionsResult(this, v, arr_v);
    }

    @Override  // android.app.Activity
    public void setIntent(Intent intent0) {
        super.setIntent(intent0);
        Bundle bundle0 = this.getIntent().getExtras();
        if(bundle0 != null && bundle0.containsKey("article")) {
            this.s = (Article)bundle0.get("article");
        }
    }

    public void startImageActivity() {
        this.startImageActivity(null);
    }

    public void startImageActivity(Addfile addfiles$Addfile0) {
        int v = addfiles$Addfile0 == null ? 0 : -1;
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: this.s.getAddfiles().getAddfile()) {
            Addfile addfiles$Addfile1 = (Addfile)object0;
            if(addfiles$Addfile1.isImage()) {
                String s = addfiles$Addfile1.getDownurl();
                arrayList0.add(new ImageItem((!net.daum.android.cafe.image.c.isDaumImagePattern(s) || !addfiles$Addfile1.isGifImage() ? addfiles$Addfile1.getDownurl() : net.daum.android.cafe.image.c.convertImageSize(s, i.INSTANCE))));
                if(v == -1 && addfiles$Addfile1 == addfiles$Addfile0) {
                    v = arrayList0.size() - 1;
                }
            }
        }
        if(arrayList0.size() > 0) {
            ImageViewerActivity.intent(this).imageItems(arrayList0).currentIndex(Math.max(0, Math.min(v, arrayList0.size() - 1))).isCopyEnabled(this.s.getCopy()).grpCode(this.s.getGrpcode()).fldId(this.s.getFldid()).dataId(this.s.getDataidToString()).start();
            return;
        }
        x0.showToast(this, Z0.AddFile_no_image_file);
    }
}

