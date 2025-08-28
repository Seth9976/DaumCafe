package pa;

import Ib.B2;
import U7.p;
import android.widget.TextView;
import androidx.recyclerview.widget.z1;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.P0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.myfeed.subscribe.entity.FilterType;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.certified.d;
import net.daum.android.cafe.v5.presentation.screen.otable.search.composable.j;

public final class x extends z1 {
    public static final int $stable;
    public static final v Companion;
    public final B2 b;
    public final p c;
    public final String[] d;
    public final String e;

    static {
        x.Companion = new v(null);
        x.$stable = 8;
    }

    public x(B2 b20, p p0) {
        A.checkNotNullParameter(b20, "binding");
        A.checkNotNullParameter(p0, "onSelectListener");
        super(b20.getRoot());
        this.b = b20;
        this.c = p0;
        String[] arr_s = this.itemView.getContext().getResources().getStringArray(P0.filter_type);
        A.checkNotNullExpressionValue(arr_s, "getStringArray(...)");
        this.d = arr_s;
        String s = this.itemView.getContext().getString(Z0.all);
        A.checkNotNullExpressionValue(s, "getString(...)");
        this.e = s;
    }

    public final void bind(FilterType filterType0, String s, String[] arr_s) {
        A.checkNotNullParameter(filterType0, "type");
        A.checkNotNullParameter(s, "keyword");
        A.checkNotNullParameter(arr_s, "keywordArray");
        B2 b20 = this.b;
        b20.typeText.setText(this.d[filterType0.ordinal()]);
        CharSequence charSequence0 = b20.typeText.getText();
        String s1 = ViewKt.context(b20).getString(Z0.acc_select_feed);
        b20.typeText.setContentDescription(charSequence0 + ", " + s1);
        A.checkNotNullExpressionValue(b20.typeText, "typeText");
        d d0 = new d(this, 10);
        ViewKt.onClick$default(b20.typeText, 0L, 0, false, false, false, d0, 0x1F, null);
        boolean z = filterType0.isKeyword();
        ViewKt.setVisibleOrGone(b20.keywordText, z);
        TextView textView0 = b20.keywordText;
        if(A.areEqual(s, "")) {
            s = this.e;
        }
        textView0.setText(s);
        CharSequence charSequence1 = b20.keywordText.getText();
        String s2 = ViewKt.context(b20).getString(Z0.acc_select_keyword);
        b20.keywordText.setContentDescription(charSequence1 + ", " + s2);
        A.checkNotNullExpressionValue(b20.keywordText, "keywordText");
        j j0 = new j(5, this, arr_s);
        ViewKt.onClick$default(b20.keywordText, 0L, 0, false, false, false, j0, 0x1F, null);
    }
}

