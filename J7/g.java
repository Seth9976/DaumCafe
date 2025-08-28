package J7;

import B.e;
import androidx.recyclerview.widget.z1;

public final class g {
    public int fromX;
    public int fromY;
    public z1 newHolder;
    public z1 oldHolder;
    public int toX;
    public int toY;

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("ChangeInfo{oldHolder=");
        stringBuilder0.append(this.oldHolder);
        stringBuilder0.append(", newHolder=");
        stringBuilder0.append(this.newHolder);
        stringBuilder0.append(", fromX=");
        stringBuilder0.append(this.fromX);
        stringBuilder0.append(", fromY=");
        stringBuilder0.append(this.fromY);
        stringBuilder0.append(", toX=");
        stringBuilder0.append(this.toX);
        stringBuilder0.append(", toY=");
        return e.r(stringBuilder0, this.toY, '}');
    }
}

