package V4;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import java.util.Comparator;

public final class d implements Comparator {
    public final MaterialButtonToggleGroup b;

    public d(MaterialButtonToggleGroup materialButtonToggleGroup0) {
        super();
        this.b = materialButtonToggleGroup0;
    }

    public int compare(MaterialButton materialButton0, MaterialButton materialButton1) {
        int v = Boolean.valueOf(materialButton0.isChecked()).compareTo(Boolean.valueOf(materialButton1.isChecked()));
        if(v != 0) {
            return v;
        }
        int v1 = Boolean.valueOf(materialButton0.isPressed()).compareTo(Boolean.valueOf(materialButton1.isPressed()));
        return v1 == 0 ? this.b.indexOfChild(materialButton0).compareTo(this.b.indexOfChild(materialButton1)) : v1;
    }

    @Override
    public int compare(Object object0, Object object1) {
        return this.compare(((MaterialButton)object0), ((MaterialButton)object1));
    }
}

