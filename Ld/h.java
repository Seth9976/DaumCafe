package Ld;

import androidx.recyclerview.widget.Q0;

public abstract class h extends Q0 {
    public static final int $stable = 8;

    public h() {
        super();
    }

    public final void notifySingleItemChanged() {
        this.notifyItemChanged(0);
    }

    public final void notifySingleItemInserted() {
        this.notifyItemInserted(0);
    }

    public final void notifySingleItemRemoved() {
        this.notifyItemRemoved(0);
    }
}

