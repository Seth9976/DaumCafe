package Ab;

import Eb.a;
import android.widget.Toast;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.webbrowser.WebBrowserType;
import net.daum.android.cafe.activity.webbrowser.i;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.util.z;
import xd.c;

public final class l extends a {
    public final o a;

    public l(o o0) {
        this.a = o0;
        super();
    }

    @Override  // Eb.a
    public void onFailed(Exception exception0) {
        ExceptionCode exceptionCode0 = ExceptionCode.getExceptionCode(exception0);
        boolean z = ExceptionCode.MSLEEP_CAFE_WRITE_RESTRICTION.equals(exceptionCode0);
        o o0 = this.a;
        if(z) {
            Toast.makeText(o0.a, Z0.MSLEEP_CAFE_WRITE_RESTRICTION, 0).show();
            return;
        }
        if(ExceptionCode.MSPAMWORD_ARTICLE_AUTO_MOVE_OK.equals(exceptionCode0)) {
            String s = ((NestedCafeException)exception0).getInternalResultMessage();
            o0.getClass();
            v7.a.fromCallable(new j(o0, 0)).subscribeOn(G7.j.io()).subscribe();
            o0.g.failedWriteWithSpam(s);
            return;
        }
        if(ExceptionCode.MCAFE_INTERNAL_NETWORK_ERROR.equals(exceptionCode0)) {
            String s1 = o0.a.getResources().getString(Z0.error_toast_bad_network);
            Toast.makeText(o0.a, s1, 0).show();
        }
        else if(exception0 instanceof NestedCafeException) {
            if("20056".equals(((NestedCafeException)exception0).getInternalResultCode()) && z.isUrlPattern(((NestedCafeException)exception0).getInternalRedirectUrl())) {
                String s2 = ((NestedCafeException)exception0).getInternalRedirectUrl();
                new i(o0.a).type(WebBrowserType.Default).url(s2).start();
                return;
            }
            String s3 = ((NestedCafeException)exception0).getInternalResultMessage();
            Toast.makeText(o0.a, s3, 0).show();
        }
        o0.j = 0;
    }

    @Override  // Eb.a
    public void onFinish() {
        c c0 = this.a.e;
        if(c0 != null) {
            c0.dismiss();
        }
    }

    @Override  // Eb.a
    public void onSuccess(Object object0) {
        this.onSuccess(((Article)object0));
    }

    public void onSuccess(Article article0) {
        boolean z = article0.isResultOk();
        o o0 = this.a;
        if(z) {
            o0.getClass();
            v7.a.fromCallable(new j(o0, 1)).subscribeOn(G7.j.io()).subscribe();
            x0.showToast(o0.a, Z0.WriteFragment_toast_success);
            o0.g.finishWriteActivityWithSuccess(article0);
            return;
        }
        if(z.isEmpty(article0.getResultMessage())) {
            Toast.makeText(o0.a, article0.getResultMessage(), 0).show();
        }
        o0.j = 0;
    }
}

