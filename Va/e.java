package va;

import Ib.l1;
import android.content.Context;
import android.text.Spanned;
import android.widget.Button;
import android.widget.TextView;
import androidx.navigation.v0;
import androidx.recyclerview.widget.z1;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.s;
import kotlin.reflect.d;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.extension.j;
import net.daum.android.cafe.extension.x;
import net.daum.android.cafe.util.c0;
import net.daum.android.cafe.util.z;
import u0.h;
import xa.a;

public final class e extends z1 {
    public static final int $stable = 8;
    public final a b;
    public final int c;
    public final boolean d;
    public final Context e;
    public final TextView f;
    public final TextView g;

    public e(l1 l10, a a0, int v, boolean z) {
        A.checkNotNullParameter(l10, "itemView");
        super(l10.getRoot());
        this.b = a0;
        this.c = v;
        this.d = z;
        this.e = ViewKt.context(l10);
        A.checkNotNullExpressionValue(l10.itemMyCafeButtonEdit, "itemMyCafeButtonEdit");
        l10.itemMyCafeButtonEdit.setVisibility((z ? 0 : 8));
        this.f = l10.itemMyCafeButtonEdit;
        A.checkNotNullExpressionValue(l10.itemMyCafeTextSectionTitle, "itemMyCafeTextSectionTitle");
        this.g = l10.itemMyCafeTextSectionTitle;
    }

    public e(l1 l10, a a0, int v, boolean z, int v1, s s0) {
        if((v1 & 2) != 0) {
            a0 = null;
        }
        if((v1 & 8) != 0) {
            z = false;
        }
        this(l10, a0, v, z);
    }

    public final void bind(int v) {
        Context context0 = this.e;
        String[] arr_s = {x.toHexColor(h.getColor(context0, Q0.type_red)), String.valueOf(v)};
        Spanned spanned0 = z.getTemplateMessage(context0, this.c, arr_s);
        TextView textView0 = this.g;
        textView0.setText(spanned0);
        if(c0.isKo()) {
            textView0.setContentDescription(textView0.getText() + context0.getString(Z0.acc_count));
            textView0.setAccessibilityHeading(true);
        }
        d d0 = G.getOrCreateKotlinClass(Button.class);
        j.applyAccessibilityInfo$default(this.f, d0, null, null, null, null, null, 62, null);
        v0 v00 = new v0(this, v, 2);
        this.f.setOnClickListener(v00);
    }

    public final a getListener() {
        return this.b;
    }

    public final int getTitleResId() {
        return this.c;
    }

    public final boolean isVisibleEditButton() {
        return this.d;
    }
}

