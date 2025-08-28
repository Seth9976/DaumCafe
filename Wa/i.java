package Wa;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import net.daum.android.cafe.activity.select.SelectHotplaceActivity;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.Cafe;

public final class i {
    public static final int $stable = 8;
    public final Context a;
    public final Intent b;

    public i(Context context0) {
        super();
        this.a = context0;
        this.b = new Intent(context0, SelectHotplaceActivity.class);
    }

    public final i flags(int v) {
        this.b.setFlags(v);
        return this;
    }

    public final Intent get() {
        return this.b;
    }

    public final i setBoard(Board board0) {
        this.b.putExtra("Board", board0);
        return this;
    }

    public final i setCafe(Cafe cafe0) {
        this.b.putExtra("Cafe", cafe0);
        return this;
    }

    public final i setPushOffAlert(boolean z) {
        this.b.putExtra("PushOffAlert", z);
        return this;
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

