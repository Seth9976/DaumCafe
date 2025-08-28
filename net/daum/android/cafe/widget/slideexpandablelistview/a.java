package net.daum.android.cafe.widget.slideexpandablelistview;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import java.util.BitSet;

public final class a implements Parcelable.Creator {
    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public AbstractSlideExpandableListAdapter.SavedState createFromParcel(Parcel parcel0) {
        AbstractSlideExpandableListAdapter.SavedState abstractSlideExpandableListAdapter$SavedState0 = new AbstractSlideExpandableListAdapter.SavedState(parcel0);  // 初始化器: Landroid/view/View$BaseSavedState;-><init>(Landroid/os/Parcel;)V
        abstractSlideExpandableListAdapter$SavedState0.openItems = null;
        abstractSlideExpandableListAdapter$SavedState0.lastOpenPosition = -1;
        abstractSlideExpandableListAdapter$SavedState0.lastOpenPosition = parcel0.readInt();
        BitSet bitSet0 = new BitSet();
        int v = parcel0.readInt();
        for(int v1 = 0; v1 < v; ++v1) {
            bitSet0.set(parcel0.readInt());
        }
        abstractSlideExpandableListAdapter$SavedState0.openItems = bitSet0;
        return abstractSlideExpandableListAdapter$SavedState0;
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }

    public AbstractSlideExpandableListAdapter.SavedState[] newArray(int v) {
        return new AbstractSlideExpandableListAdapter.SavedState[v];
    }
}

