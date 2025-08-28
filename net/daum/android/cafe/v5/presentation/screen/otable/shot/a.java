package net.daum.android.cafe.v5.presentation.screen.otable.shot;

import U7.l;
import android.text.InputFilter.LengthFilter;
import android.text.InputFilter;
import androidx.compose.ui.focus.D;
import androidx.compose.ui.text.input.Y;
import kd.h;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.Shot;
import net.daum.android.cafe.v5.presentation.model.WriteSelectTableInfo;
import xd.t;

public final class a implements l {
    public final int b;

    public a(int v) {
        this.b = v;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((Y)object0), "it");
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((D)object0), "it");
                return L.INSTANCE;
            }
            case 2: {
                A.checkNotNullParameter(((Shot)object0), "it");
                return L.INSTANCE;
            }
            case 3: {
                A.checkNotNullParameter(((String)object0), "it");
                return L.INSTANCE;
            }
            case 4: {
                A.checkNotNullParameter(((String)object0), "it");
                return L.INSTANCE;
            }
            case 5: {
                A.checkNotNullParameter(((Y)object0), "it");
                return L.INSTANCE;
            }
            case 6: {
                A.checkNotNullParameter(((Y)object0), "it");
                return L.INSTANCE;
            }
            case 7: {
                A.checkNotNullParameter(((WriteSelectTableInfo)object0), "it");
                return L.INSTANCE;
            }
            case 8: {
                A.checkNotNullParameter(((InputFilter)object0), "it");
                return Boolean.valueOf(((InputFilter)object0) instanceof t);
            }
            case 9: {
                A.checkNotNullParameter(((InputFilter)object0), "it");
                return Boolean.valueOf(((InputFilter)object0) instanceof InputFilter.LengthFilter);
            }
            default: {
                A.checkNotNullParameter(((h)object0), "it");
                return L.INSTANCE;
            }
        }
    }
}

