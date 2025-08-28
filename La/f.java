package la;

import Ib.J1;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.z1;
import ka.d;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.myfeed.bookmark.Mode;
import net.daum.android.cafe.extension.ViewKt;

public final class f extends z1 {
    public static final int $stable = 8;
    public final J1 b;
    public final d c;

    public f(J1 j10, d d0) {
        A.checkNotNullParameter(j10, "binding");
        A.checkNotNullParameter(d0, "itemClickListener");
        super(j10.getRoot());
        this.b = j10;
        this.c = d0;
    }

    public final void bind(boolean z, String s, Mode mode0) {
        int v;
        A.checkNotNullParameter(mode0, "mode");
        J1 j10 = this.b;
        LinearLayout linearLayout0 = j10.getRoot();
        boolean z1 = true;
        switch(e.$EnumSwitchMapping$0[mode0.ordinal()]) {
            case 1: {
                v = 1;
                break;
            }
            case 2: {
                v = 4;
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        linearLayout0.setImportantForAccessibility(v);
        j10.bookmarksHeaderTagBtn.setActivated(z);
        la.d d0 = new la.d(this, 0);
        j10.bookmarksHeaderTagBtn.setOnClickListener(d0);
        TextView textView0 = j10.bookmarksHeaderSelectedTagText;
        if(s == null) {
            z1 = false;
        }
        ViewKt.setVisibleOrGone(textView0, z1);
        j10.bookmarksHeaderSelectedTagText.setText(s);
        la.d d1 = new la.d(this, 1);
        j10.bookmarksHeaderSelectedTagText.setOnClickListener(d1);
        A.checkNotNullExpressionValue(j10.bookmarksHeaderChangeEditModeBtn, "bookmarksHeaderChangeEditModeBtn");
        E9.f f0 = new E9.f(this, 26);
        ViewKt.onClick$default(j10.bookmarksHeaderChangeEditModeBtn, 0L, 0, false, false, false, f0, 0x1F, null);
    }

    public final J1 getBinding() {
        return this.b;
    }

    public final d getItemClickListener() {
        return this.c;
    }
}

