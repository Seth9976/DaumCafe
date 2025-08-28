package Zc;

import U7.l;
import Z7.q;
import android.widget.NumberPicker;
import androidx.compose.runtime.D0;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import kotlin.L;
import kotlin.collections.A0;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.v5.presentation.model.CertifiedTableYearOfBirth;

public final class d implements l {
    public final int b;
    public final CertifiedTableYearOfBirth c;
    public final int d;
    public final int e;
    public final D0 f;
    public final D0 g;
    public final D0 h;

    public d(CertifiedTableYearOfBirth certifiedTableYearOfBirth0, int v, int v1, D0 d00, D0 d01, D0 d02, int v2) {
        this.b = v2;
        this.c = certifiedTableYearOfBirth0;
        this.d = v;
        this.e = v1;
        this.f = d00;
        this.g = d01;
        this.h = d02;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        NumberPicker numberPicker0 = (NumberPicker)object0;
        if(this.b != 0) {
            A.checkNotNullParameter(numberPicker0, "$this$CafeNumberPicker");
            int v = this.c.getBirthYear();
            int v1 = Calendar.getInstance().get(1);
            numberPicker0.setMinValue(v - 1);
            numberPicker0.setMaxValue(Math.min(v + 60, Math.max(v1, v)));
            Integer integer0 = this.c.getYearPair().getToYear();
            numberPicker0.setValue((integer0 == null ? numberPicker0.getMinValue() : ((int)integer0)));
            q q0 = new q(numberPicker0.getMinValue(), numberPicker0.getMaxValue());
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(q0, 10));
            Iterator iterator0 = q0.iterator();
            while(iterator0.hasNext()) {
                int v2 = ((A0)iterator0).nextInt();
                arrayList0.add((v2 == numberPicker0.getMinValue() ? numberPicker0.getContext().getString(Z0.CertifiedTableYearOfBirthFragment_no_limit) : String.valueOf(v2)));
            }
            numberPicker0.setDisplayedValues(((String[])arrayList0.toArray(new String[0])));
            numberPicker0.setWrapSelectorWheel(false);
            numberPicker0.setOnValueChangedListener(new f(this.d, this.e, this.f, this.g, this.h, 1));
            return L.INSTANCE;
        }
        A.checkNotNullParameter(numberPicker0, "$this$CafeNumberPicker");
        int v3 = this.c.getBirthYear();
        numberPicker0.setMinValue(Math.max(1900, v3 - 60));
        numberPicker0.setMaxValue(v3 + 1);
        Integer integer1 = this.c.getYearPair().getFromYear();
        numberPicker0.setValue((integer1 == null ? numberPicker0.getMaxValue() : ((int)integer1)));
        q q1 = new q(numberPicker0.getMinValue(), numberPicker0.getMaxValue());
        ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(q1, 10));
        Iterator iterator1 = q1.iterator();
        while(iterator1.hasNext()) {
            int v4 = ((A0)iterator1).nextInt();
            arrayList1.add((v4 == numberPicker0.getMaxValue() ? numberPicker0.getContext().getString(Z0.CertifiedTableYearOfBirthFragment_no_limit) : String.valueOf(v4)));
        }
        numberPicker0.setDisplayedValues(((String[])arrayList1.toArray(new String[0])));
        numberPicker0.setWrapSelectorWheel(false);
        numberPicker0.setOnValueChangedListener(new f(this.d, this.e, this.f, this.g, this.h, 0));
        return L.INSTANCE;
    }
}

