package net.daum.android.cafe.model;

import androidx.compose.ui.contentcapture.a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class JoinWaiters implements Serializable {
    private List joinWaiter;
    private int totalSize;

    public JoinWaiters() {
        super();
        this.totalSize = 0;
        this.joinWaiter = new ArrayList();
    }

    public List getJoinWaiter() {
        return this.joinWaiter;
    }

    public int getTotalSize() {
        return this.totalSize;
    }

    public void setTotalSize(int v) {
        this.totalSize = v;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("JoinWaiters{totalSize=");
        stringBuilder0.append(this.totalSize);
        stringBuilder0.append(", joinWaiter=");
        return a.u(stringBuilder0, this.joinWaiter, '}');
    }
}

