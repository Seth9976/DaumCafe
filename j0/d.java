package J0;

import I0.a;
import android.os.Build.VERSION;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import androidx.core.view.G0;
import androidx.core.view.f1;
import java.util.List;
import java.util.Objects;

public final class d {
    public final Object a;
    public final View b;

    public d(ContentCaptureSession contentCaptureSession0, View view0) {
        super();
        this.a = contentCaptureSession0;
        this.b = view0;
    }

    public AutofillId newAutofillId(long v) {
        if(Build.VERSION.SDK_INT >= 29) {
            a a0 = G0.getAutofillId(this.b);
            Objects.requireNonNull(a0);
            return b.a(((ContentCaptureSession)this.a), a0.toAutofillId(), v);
        }
        return null;
    }

    public f1 newVirtualViewStructure(AutofillId autofillId0, long v) {
        return Build.VERSION.SDK_INT < 29 ? null : f1.toViewStructureCompat(b.c(((ContentCaptureSession)this.a), autofillId0, v));
    }

    public void notifyViewTextChanged(AutofillId autofillId0, CharSequence charSequence0) {
        if(Build.VERSION.SDK_INT >= 29) {
            b.notifyViewTextChanged(((ContentCaptureSession)this.a), autofillId0, charSequence0);
        }
    }

    public void notifyViewsAppeared(List list0) {
        int v = Build.VERSION.SDK_INT;
        Object object0 = this.a;
        if(v >= 34) {
            c.a(((ContentCaptureSession)object0), list0);
            return;
        }
        if(v >= 29) {
            View view0 = this.b;
            ViewStructure viewStructure0 = b.b(((ContentCaptureSession)object0), view0);
            J0.a.a(viewStructure0).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
            b.d(((ContentCaptureSession)object0), viewStructure0);
            for(int v1 = 0; v1 < list0.size(); ++v1) {
                b.d(((ContentCaptureSession)object0), ((ViewStructure)list0.get(v1)));
            }
            ViewStructure viewStructure1 = b.b(((ContentCaptureSession)object0), view0);
            J0.a.a(viewStructure1).putBoolean("TREAT_AS_VIEW_TREE_APPEARED", true);
            b.d(((ContentCaptureSession)object0), viewStructure1);
        }
    }

    public void notifyViewsDisappeared(long[] arr_v) {
        int v = Build.VERSION.SDK_INT;
        Object object0 = this.a;
        View view0 = this.b;
        if(v >= 34) {
            a a0 = G0.getAutofillId(view0);
            Objects.requireNonNull(a0);
            b.e(((ContentCaptureSession)object0), a0.toAutofillId(), arr_v);
            return;
        }
        if(v >= 29) {
            ViewStructure viewStructure0 = b.b(((ContentCaptureSession)object0), view0);
            J0.a.a(viewStructure0).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
            b.d(((ContentCaptureSession)object0), viewStructure0);
            a a1 = G0.getAutofillId(view0);
            Objects.requireNonNull(a1);
            b.e(((ContentCaptureSession)object0), a1.toAutofillId(), arr_v);
            ViewStructure viewStructure1 = b.b(((ContentCaptureSession)object0), view0);
            J0.a.a(viewStructure1).putBoolean("TREAT_AS_VIEW_TREE_APPEARED", true);
            b.d(((ContentCaptureSession)object0), viewStructure1);
        }
    }

    public ContentCaptureSession toContentCaptureSession() {
        return (ContentCaptureSession)this.a;
    }

    public static d toContentCaptureSessionCompat(ContentCaptureSession contentCaptureSession0, View view0) {
        return new d(contentCaptureSession0, view0);
    }
}

