package net.daum.android.cafe.util.linkable;

import Bc.a;
import android.annotation.SuppressLint;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.util.Log;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.util.x0;

@SuppressLint({"ParcelCreator"})
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\tH\u0016J\u0010\u0010\n\u001A\u00020\u00072\u0006\u0010\u000B\u001A\u00020\fH\u0016J\u0018\u0010\r\u001A\u00020\u00072\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0011H\u0002¨\u0006\u0012"}, d2 = {"Lnet/daum/android/cafe/util/linkable/CafeURLSpan;", "Landroid/text/style/URLSpan;", "url", "", "<init>", "(Ljava/lang/String;)V", "updateDrawState", "", "ds", "Landroid/text/TextPaint;", "onClick", "widget", "Landroid/view/View;", "open", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CafeURLSpan extends URLSpan {
    public static final int $stable = 8;

    public CafeURLSpan(String s) {
        super(s);
    }

    @Override  // android.text.style.URLSpan
    public void onClick(View view0) {
        A.checkNotNullParameter(view0, "widget");
        Context context0 = view0.getContext();
        A.checkNotNullExpressionValue(context0, "getContext(...)");
        Uri uri0 = Uri.parse(this.getURL());
        A.checkNotNullExpressionValue(uri0, "parse(...)");
        if(!a.checkThenStartScheme(context0, uri0)) {
            Intent intent0 = new Intent("android.intent.action.VIEW", uri0);
            try {
                context0.startActivity(intent0);
            }
            catch(ActivityNotFoundException unused_ex) {
                Log.w("CafeURLSpan", "Actvity was not found for intent, " + intent0);
                x0.showToast(context0, Z0.CommentPopUpMenu_url_not_exist_application);
            }
        }
    }

    @Override  // android.text.style.ClickableSpan
    public void updateDrawState(TextPaint textPaint0) {
        A.checkNotNullParameter(textPaint0, "ds");
        super.updateDrawState(textPaint0);
        textPaint0.setUnderlineText(false);
    }
}

