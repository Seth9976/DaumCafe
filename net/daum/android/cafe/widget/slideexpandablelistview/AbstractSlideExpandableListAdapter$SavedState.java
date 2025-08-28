package net.daum.android.cafe.widget.slideexpandablelistview;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.view.View.BaseSavedState;
import java.util.BitSet;

class AbstractSlideExpandableListAdapter.SavedState extends View.BaseSavedState {
    public static final Parcelable.Creator CREATOR;
    public int lastOpenPosition;
    public BitSet openItems;

    static {
        AbstractSlideExpandableListAdapter.SavedState.CREATOR = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // android.view.View$BaseSavedState
    public void writeToParcel(Parcel parcel0, int v) {
        super.writeToParcel(parcel0, v);
        parcel0.writeInt(this.lastOpenPosition);
        BitSet bitSet0 = this.openItems;
        if(bitSet0 != null) {
            parcel0.writeInt(bitSet0.cardinality());
            int v1 = -1;
            while(true) {
                v1 = bitSet0.nextSetBit(v1 + 1);
                if(v1 == -1) {
                    break;
                }
                parcel0.writeInt(v1);
            }
        }
    }
}

