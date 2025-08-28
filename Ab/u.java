package Ab;

import Bd.d;
import G7.j;
import Kd.c;
import android.content.Context;
import android.content.Intent;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.activity.write.article.G;
import net.daum.android.cafe.activity.write.memo.TempWriteListActivity;
import net.daum.android.cafe.db.g;
import net.daum.android.cafe.extension.k;
import net.daum.android.cafe.model.write.TempWriteArticle;
import net.daum.android.cafe.model.write.WriteArticleEntity;
import net.daum.android.cafe.util.C0;
import v7.N;
import v7.a;

public final class u {
    public static final int AUTO_SAVE_INDEX;
    public final g a;
    public final v b;
    public final Context c;
    public int d;
    public final c e;
    public boolean f;

    public u(Context context0, c c0, v v0) {
        super();
        this.a = g.getInstance();
        this.d = -1;
        this.f = false;
        this.c = context0;
        this.e = c0;
        this.b = v0;
    }

    public final void a(boolean z) {
        N.fromCallable(new p(this, z)).subscribeOn(j.io()).observeOn(y7.c.mainThread()).subscribe(new q(this, 0), new d(2));
    }

    public void autoSaveTempWriteArticle(WriteArticleEntity writeArticleEntity0) {
        TempWriteArticle tempWriteArticle0 = new TempWriteArticle();
        tempWriteArticle0.set_id(0);
        tempWriteArticle0.setAutoSave(true);
        tempWriteArticle0.setTmpWrite(writeArticleEntity0);
        a.fromCallable(new t(this, tempWriteArticle0, 0)).subscribeOn(j.io()).subscribe();
    }

    public void exceptItemSavedBy316AfterVersion() {
        this.f = true;
    }

    public void initTempWriteCount() {
        this.a(this.f);
    }

    public void removeAutoSaveTempWriteArticle() {
        a.fromCallable(new r(this, 0)).subscribeOn(j.io()).subscribe();
    }

    public void saveTempWriteArticle(WriteArticleEntity writeArticleEntity0, boolean z) {
        TempWriteArticle tempWriteArticle0 = new TempWriteArticle();
        int v = this.d;
        if(v > -1) {
            tempWriteArticle0.set_id(v);
        }
        tempWriteArticle0.setTmpWrite(writeArticleEntity0);
        N.fromCallable(new t(this, tempWriteArticle0, 1)).subscribeOn(j.io()).observeOn(y7.c.mainThread()).subscribe(new G(this, z, 2), new q(this, 3));
    }

    public void setTempWriteArticle(int v) {
        if(!C0.isEnableToShowDialog(this.c)) {
            return;
        }
        this.e.show();
        N.fromCallable(new s(this, v, 0)).subscribeOn(j.io()).observeOn(y7.c.mainThread()).subscribe(new q(this, 1), new q(this, 2));
    }

    public void setTempWriteArticleEntity(WriteArticleEntity writeArticleEntity0) {
        this.b.tempWriteArticleInit(writeArticleEntity0);
    }

    public void startTempWriteArticleListActivity() {
        Intent intent0 = new Intent(this.c, TempWriteListActivity.class);
        intent0.putExtra("WITHOUTAFTER316", this.f);
        k.scanForActivity(this.c).startActivityForResult(intent0, RequestCode.WRITE_ACTIVITY_MEMO_TEMP_WRITE_ARTICLE_LIST.getCode());
    }
}

