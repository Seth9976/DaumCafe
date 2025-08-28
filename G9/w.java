package g9;

import ac.d;
import android.os.Bundle;
import androidx.lifecycle.D0;

public final class w extends D0 {
    public static final int $stable = 8;
    public String e;
    public String f;
    public int g;
    public final d h;

    public w() {
        super();
        this.g = -1;
        this.h = new d();
    }

    public final d getAction() {
        return this.h;
    }

    public final int getArticleId() {
        return this.g;
    }

    public final String getFldId() {
        return this.e;
    }

    public final String getTitle() {
        return this.f;
    }

    public final void setArticleId(int v) {
        this.g = v;
    }

    public final void setFldId(String s) {
        this.e = s;
    }

    public final void setTitle(String s) {
        this.f = s;
    }

    public final void update(Bundle bundle0) {
        String s = null;
        this.e = bundle0 == null ? null : bundle0.getString("FLDID");
        if(bundle0 != null) {
            s = bundle0.getString("TITLE");
        }
        this.f = s;
        this.g = bundle0 == null ? -1 : bundle0.getInt("ARTICLE_ID", -1);
    }
}

