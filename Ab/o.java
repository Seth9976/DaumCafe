package Ab;

import android.content.Context;
import android.os.Handler;
import java.util.List;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.retrofit.v;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.write.AttachableData;
import net.daum.android.cafe.model.write.AttachableImage;
import net.daum.android.cafe.model.write.WriteArticleEntity;
import net.daum.android.cafe.push.NotificationController;
import net.daum.android.cafe.util.C0;
import pc.e;
import pc.n;
import xd.c;
import xd.q;

public final class o {
    public final Context a;
    public final Handler b;
    public String c;
    public n d;
    public final c e;
    public q f;
    public final zb.c g;
    public WriteArticleEntity h;
    public List i;
    public int j;
    public int k;
    public int l;
    public final l m;

    public o(Context context0, zb.c c0, String s) {
        super();
        this.b = new Handler();
        this.j = 0;
        this.l = -1;
        this.m = new l(this);
        this.a = context0;
        this.c = s;
        this.g = c0;
        c c1 = new c(context0);
        this.e = c1;
        c1.setOnDismissListener(new h(this, 0));
    }

    public final void a() {
        int v = this.j;
        if(v < this.k) {
            AttachableData attachableData0 = (AttachableData)this.i.get(v);
            if(attachableData0.isAlreadyUpload()) {
                ++this.j;
                this.a();
                return;
            }
            int v1 = attachableData0.getType().ordinal();
            Context context0 = this.a;
            n n0 = Ab.n.a[v1] == 1 ? new pc.c(context0, this.c) : e.builder(context0, this.c, "memo").build();
            this.d = n0;
            n0.setUploadListener(new m(this));
            this.e.setText("<font color=\'#e74337\'>" + (this.j + 1) + "</font> / " + this.k);
            this.e.showTextView(true);
            if(attachableData0.isImage()) {
                this.d.uploadFile(((AttachableImage)attachableData0).getWorkedPath());
                return;
            }
            this.d.uploadFile(attachableData0.getOriginalUri());
            return;
        }
        n n1 = this.d;
        if(n1 != null) {
            n1.cancel();
            this.d = null;
        }
        this.b();
    }

    public final void b() {
        boolean z = this.h.isUpdateArticle() || this.h.getSeq() > 0;
        new RetrofitManager().subscribe((z ? v.getMemoWriteApi().updateArticle(this.h) : v.getMemoWriteApi().createArticle(this.h)), new Ab.e(this, 0), new Ab.e(this, 1));
    }

    public void createNotification(Article article0) {
        NotificationController.INSTANCE.show(article0);
    }

    public void setGrpcode(String s) {
        this.c = s;
    }

    public void showCafeTextProgressDialog() {
        if(C0.isEnableToShowDialog(this.a)) {
            this.e.showTextView(false);
            this.e.show();
        }
    }

    public void writeArticle(WriteArticleEntity writeArticleEntity0) {
        this.showCafeTextProgressDialog();
        this.h = writeArticleEntity0;
        this.l = writeArticleEntity0.getTempArticleId();
        if(writeArticleEntity0.hasAttachable()) {
            List list0 = this.h.getAttachableDataList();
            this.i = list0;
            this.k = list0.size();
            this.a();
            return;
        }
        this.b();
    }
}

