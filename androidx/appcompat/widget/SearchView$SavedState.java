package androidx.appcompat.widget;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import androidx.customview.view.AbsSavedState;
import com.google.common.base.z;

class SearchView.SavedState extends AbsSavedState {
    public static final Parcelable.Creator CREATOR;
    public boolean c;

    static {
        SearchView.SavedState.CREATOR = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public SearchView.SavedState(Parcel parcel0, ClassLoader classLoader0) {
        super(parcel0, classLoader0);
        this.c = ((Boolean)parcel0.readValue(null)).booleanValue();
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("SearchView.SavedState{");
        stringBuilder0.append(Integer.toHexString(System.identityHashCode(this)));
        stringBuilder0.append(" isIconified=");
        return z.l(stringBuilder0, this.c, "}");
    }

    @Override  // androidx.customview.view.AbsSavedState
    public void writeToParcel(Parcel parcel0, int v) {
        super.writeToParcel(parcel0, v);
        parcel0.writeValue(Boolean.valueOf(this.c));
    }
}

