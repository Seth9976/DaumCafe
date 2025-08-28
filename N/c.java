package N;

import android.util.Log;
import android.util.SparseArray;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import androidx.compose.ui.autofill.AutofillType;
import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.A;

public abstract class c {
    public static final void performAutofill(a a0, SparseArray sparseArray0) {
        int v = sparseArray0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = sparseArray0.keyAt(v1);
            AutofillValue autofillValue0 = (AutofillValue)sparseArray0.get(v2);
            f f0 = f.INSTANCE;
            if(f0.isText(autofillValue0)) {
                a0.getAutofillTree().performAutofill(v2, f0.textValue(autofillValue0).toString());
            }
            else {
                if(f0.isDate(autofillValue0)) {
                    throw new NotImplementedError("An operation is not implemented: b/138604541: Add onFill() callback for date");
                }
                if(f0.isList(autofillValue0)) {
                    throw new NotImplementedError("An operation is not implemented: b/138604541: Add onFill() callback for list");
                }
                if(f0.isToggle(autofillValue0)) {
                    throw new NotImplementedError("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                }
                continue;
            }
        }
    }

    public static final void populateViewStructure(a a0, ViewStructure viewStructure0) {
        int v = a0.getAutofillTree().getChildren().size();
        int v1 = e.INSTANCE.addChildCount(viewStructure0, v);
        for(Object object0: a0.getAutofillTree().getChildren().entrySet()) {
            int v2 = ((Number)((Map.Entry)object0).getKey()).intValue();
            i i0 = (i)((Map.Entry)object0).getValue();
            e e0 = e.INSTANCE;
            ViewStructure viewStructure1 = e0.newChild(viewStructure0, v1);
            if(viewStructure1 != null) {
                f f0 = f.INSTANCE;
                AutofillId autofillId0 = f0.getAutofillId(viewStructure0);
                A.checkNotNull(autofillId0);
                f0.setAutofillId(viewStructure1, autofillId0, v2);
                e0.setId(viewStructure1, v2, a0.getView().getContext().getPackageName(), null, null);
                f0.setAutofillType(viewStructure1, l.Companion.getText-A48pgw8());
                List list0 = i0.getAutofillTypes();
                ArrayList arrayList0 = new ArrayList(list0.size());
                int v3 = list0.size();
                for(int v4 = 0; v4 < v3; ++v4) {
                    arrayList0.add(b.getAndroidType(((AutofillType)list0.get(v4))));
                }
                f0.setAutofillHints(viewStructure1, ((String[])arrayList0.toArray(new String[0])));
                O.l l0 = i0.getBoundingBox();
                if(l0 == null) {
                    Log.w("Autofill Warning", "Bounding box not set.\n                        Did you call perform autofillTree before the component was positioned? ");
                }
                else {
                    int v5 = Math.round(l0.getLeft());
                    int v6 = Math.round(l0.getTop());
                    e.INSTANCE.setDimens(viewStructure1, v5, v6, 0, 0, Math.round(l0.getRight()) - v5, Math.round(l0.getBottom()) - v6);
                }
            }
            ++v1;
        }
    }
}

