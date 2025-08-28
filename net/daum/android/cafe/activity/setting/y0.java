package net.daum.android.cafe.activity.setting;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import net.daum.android.cafe.activity.cafe.CafeFragmentType;

public final class y0 {
    public static final int $stable = 8;
    public final Context a;
    public final Intent b;

    public y0(Context context0) {
        super();
        this.a = context0;
        this.b = new Intent(context0, SettingActivity.class);
    }

    public final y0 flags(int v) {
        this.b.setFlags(v);
        return this;
    }

    public final y0 fldId(String s) {
        this.b.putExtra("fldId", s);
        return this;
    }

    public final y0 fragmentType(CafeFragmentType cafeFragmentType0) {
        this.b.putExtra("fragmentType", cafeFragmentType0);
        return this;
    }

    public final Intent get() {
        return this.b;
    }

    public final y0 grpCode(String s) {
        this.b.putExtra("grpCode", s);
        return this;
    }

    public final y0 keyword(String s) {
        this.b.putExtra("keyword", s);
        return this;
    }

    public final void start() {
        Context context0 = this.a;
        if(context0 != null) {
            context0.startActivity(this.b);
        }
    }

    public final void startForResult(int v) {
        Context context0 = this.a;
        Intent intent0 = this.b;
        if(context0 instanceof Activity) {
            ((Activity)context0).startActivityForResult(intent0, v);
            return;
        }
        if(context0 != null) {
            context0.startActivity(intent0);
        }
    }
}

