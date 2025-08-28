package Bc;

import Pc.a;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.util.x0;

public final class e {
    public static final int $stable;
    public static final e INSTANCE;

    static {
        e.INSTANCE = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final void redirectWebBrowser(Context context0, String s) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "url");
        if(!a.INSTANCE.isValidScheme(s)) {
            return;
        }
        try {
            Charset charset0 = Charset.forName("UTF-8");
            A.checkNotNullExpressionValue(charset0, "forName(...)");
            byte[] arr_b = s.getBytes(charset0);
            int v = 0;
            A.checkNotNullExpressionValue(arr_b, "getBytes(...)");
            v = arr_b.length;
        }
        catch(UnsupportedEncodingException unused_ex) {
        }
        if(v > 0x19000) {
            x0.showToast(context0, Z0.ArticleURL_toast_error);
            return;
        }
        Intent intent0 = new Intent("android.intent.action.VIEW", Uri.parse(s));
        try {
            context0.startActivity(intent0);
        }
        catch(ActivityNotFoundException unused_ex) {
        }
    }
}

