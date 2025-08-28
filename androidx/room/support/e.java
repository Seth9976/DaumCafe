package androidx.room.support;

import C1.d;
import U7.a;
import U7.l;
import android.content.ContentValues;
import android.content.Context;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.w;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;

public final class e implements l {
    public final int b;
    public final int c;
    public final Object d;
    public final Object e;

    public e(a a0, Context context0, int v) {
        this.b = 2;
        super();
        this.d = a0;
        this.e = context0;
        this.c = v;
    }

    public e(CharSequence charSequence0, int v, l l0) {
        this.b = 1;
        super();
        this.c = v;
        this.d = charSequence0;
        this.e = l0;
    }

    public e(String s, int v, ContentValues contentValues0) {
        this.b = 0;
        super();
        this.d = s;
        this.c = v;
        this.e = contentValues0;
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((d)object0), "db");
                return ((d)object0).insert(((String)this.d), this.c, ((ContentValues)this.e));
            }
            case 1: {
                int v1 = (int)(((Integer)object0));
                int v2 = this.c + v1;
                CharSequence charSequence0 = (CharSequence)this.d;
                if(v2 < 0 || v2 > charSequence0.length()) {
                    v2 = charSequence0.length();
                }
                CharSequence charSequence1 = charSequence0.subSequence(v1, v2);
                return ((l)this.e).invoke(charSequence1);
            }
            default: {
                A.checkNotNullParameter(((w)object0), "$this$semantics");
                int v = ((int)((Number)((a)this.d).invoke()).floatValue()) + 1;
                String s = ((Context)this.e).getString(Z0.acc_pager_indicator_description, new Object[]{this.c, v});
                A.checkNotNullExpressionValue(s, "getString(...)");
                SemanticsPropertiesKt.setContentDescription(((w)object0), s);
                return L.INSTANCE;
            }
        }
    }
}

