package xb;

import java.util.ArrayList;
import java.util.List;
import net.daum.android.cafe.model.write.TempWriteArticle;
import vd.b;

public final class a extends b {
    public boolean g;

    public a() {
        super();
    }

    public int getCheckedCount() {
        int v = 0;
        for(Object object0: this.getAllItems()) {
            if(((TempWriteArticle)object0).isCheckedForRemove()) {
                ++v;
            }
        }
        return v;
    }

    public boolean isAllItemChecked() {
        return this.getCount() == this.getCheckedCount();
    }

    public boolean isEditMode() {
        return this.g;
    }

    public List removeCheckedItems() {
        List list0 = new ArrayList();
        for(int v = this.getCount() - 1; v > -1; --v) {
            if(((TempWriteArticle)this.getItem(v)).isCheckedForRemove()) {
                ((ArrayList)list0).add(((TempWriteArticle)this.getItem(v)).get_id());
                this.remove(v);
            }
        }
        this.notifyDataSetChanged();
        return list0;
    }

    public void setIsEditMode(boolean z) {
        this.g = z;
    }

    public void toggleAllItemCheck() {
        boolean z = this.isAllItemChecked();
        for(Object object0: this.getAllItems()) {
            ((TempWriteArticle)object0).setCheckedForRemove(!z);
        }
        this.notifyDataSetChanged();
    }
}

