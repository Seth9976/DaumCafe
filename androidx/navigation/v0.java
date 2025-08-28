package androidx.navigation;

import android.os.Bundle;
import android.view.View.OnClickListener;
import android.view.View;
import com.kakao.kphotopicker.preview.PreviewPagerAdapter;
import kotlin.jvm.internal.A;
import va.e;
import xa.a;

public final class v0 implements View.OnClickListener {
    public final int b;
    public final int c;
    public final Object d;

    public v0(int v, Bundle bundle0) {
        this.b = 0;
        super();
        this.c = v;
        this.d = bundle0;
    }

    public v0(Object object0, int v, int v1) {
        this.b = v1;
        this.d = object0;
        this.c = v;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        switch(this.b) {
            case 0: {
                A.checkNotNullExpressionValue(view0, "view");
                w0.findNavController(view0).navigate(this.c, ((Bundle)this.d));
                return;
            }
            case 1: {
                PreviewPagerAdapter.a(((PreviewPagerAdapter)this.d), this.c, view0);
                return;
            }
            default: {
                a a0 = ((e)this.d).b;
                if(a0 != null) {
                    a0.onEditClick(this.c);
                }
            }
        }
    }
}

