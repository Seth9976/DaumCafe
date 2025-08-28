package net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable;

import U7.l;
import androidx.compose.runtime.D0;
import androidx.compose.ui.text.input.Y;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S;

public final class g implements l {
    public final int b;
    public final Object c;

    public g(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        Object object1 = this.c;
        if(this.b != 0) {
            A.checkNotNullParameter(((Y)object0), "newKeyword");
            ((D0)object1).setValue(((Y)object0));
            return L.INSTANCE;
        }
        A.checkNotNullParameter(((p)object0), "factory");
        String s = ((OtableWriteSelectTableActivity)object1).getIntent().getStringExtra("TITLE");
        String s1 = "";
        if(s == null) {
            s = "";
        }
        String s2 = ((OtableWriteSelectTableActivity)object1).getIntent().getStringExtra("CONTENT");
        if(s2 == null) {
            s2 = "";
        }
        String s3 = ((OtableWriteSelectTableActivity)object1).getIntent().getStringExtra("SELECT_TABLE_ACTION_POSITION_NAME");
        if(s3 != null) {
            s1 = s3;
        }
        return ((S)(((p)object0))).create(s, s2, s1);
    }
}

