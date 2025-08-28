package j;

import android.content.Context;
import android.content.Intent;
import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;

public final class d extends b {
    public static final c Companion;

    static {
        d.Companion = new c(null);
    }

    public d() {
        super();
    }

    @Override  // j.b
    public Intent createIntent(Context context0, Object object0) {
        return this.createIntent(context0, ((String)object0));
    }

    public Intent createIntent(Context context0, String s) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "input");
        Intent intent0 = new Intent("android.intent.action.GET_CONTENT").addCategory("android.intent.category.OPENABLE").setType(s).putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        A.checkNotNullExpressionValue(intent0, "Intent(Intent.ACTION_GET…TRA_ALLOW_MULTIPLE, true)");
        return intent0;
    }

    @Override  // j.b
    public a getSynchronousResult(Context context0, Object object0) {
        return this.getSynchronousResult(context0, ((String)object0));
    }

    public final a getSynchronousResult(Context context0, String s) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "input");
        return null;
    }

    @Override  // j.b
    public Object parseResult(int v, Intent intent0) {
        return this.parseResult(v, intent0);
    }

    public final List parseResult(int v, Intent intent0) {
        if(v != -1) {
            intent0 = null;
        }
        if(intent0 != null) {
            List list0 = d.Companion.getClipDataUris$activity_release(intent0);
            return list0 == null ? h0.emptyList() : list0;
        }
        return h0.emptyList();
    }
}

