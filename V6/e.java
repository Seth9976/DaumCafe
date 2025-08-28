package V6;

import A9.b;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.z1;
import com.kakao.emoticon.controller.EmoticonManager;
import com.kakao.emoticon.util.ActionTracker;
import java.util.List;

public final class e extends Q0 implements q {
    public List b;
    public int c;
    public c d;
    public int e;

    public e() {
        super();
        this.c = 0;
        this.e = -1;
    }

    public f getItem(int v) {
        return v < 0 || (this.b == null || v > this.b.size() - 1) ? null : ((f)this.b.get(v));
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        return this.b == null ? 0 : this.b.size();
    }

    @Override  // androidx.recyclerview.widget.Q0
    public long getItemId(int v) {
        return this.getItem(v) == null ? 0L : ((long)this.getItem(v).getItemId().hashCode());
    }

    public f getSelectedItem() {
        return this.getItem(this.c);
    }

    public int getSelectedPosition() {
        return this.c;
    }

    public void onBindViewHolder(d d0, int v) {
        f f0 = this.getItem(d0.getAdapterPosition());
        b b0 = new b(this, 2, d0, f0);
        ImageView imageView0 = d0.b;
        imageView0.setOnClickListener(b0);
        imageView0.setContentDescription(f0.getDisplayName());
        boolean z = false;
        FrameLayout frameLayout0 = d0.c;
        if(this.c == v) {
            frameLayout0.setSelected(true);
            f0.setIconOnImage(imageView0);
        }
        else {
            frameLayout0.setSelected(false);
            f0.setIconImage(imageView0);
        }
        if(this.c == v) {
            z = true;
        }
        frameLayout0.setSelected(z);
    }

    public void onBindViewHolder(d d0, int v, List list0) {
        this.onBindViewHolder(d0, v);
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        this.onBindViewHolder(((d)z10), v);
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v, List list0) {
        this.onBindViewHolder(((d)z10), v, list0);
    }

    public d onCreateViewHolder(ViewGroup viewGroup0, int v) {
        return new d(LayoutInflater.from(viewGroup0.getContext()).inflate(B6.f.emoticon_set_item, viewGroup0, false));
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        return this.onCreateViewHolder(viewGroup0, v);
    }

    @Override  // V6.q
    public void onItemDismiss(int v) {
        this.remove(v);
        ActionTracker.pushLog("A001", "14", null);
    }

    public void onItemDismiss(String s) {
        int v;
        for(v = 0; true; ++v) {
            if(v >= this.b.size()) {
                v = -1;
                break;
            }
            if(((f)this.b.get(v)).getItemId().equals(s)) {
                break;
            }
        }
        if(v > -1) {
            this.remove(v);
        }
    }

    @Override  // V6.q
    public void onItemIdle(int v) {
        ActionTracker.pushLog("A001", "13", null);
        int v1 = this.c;
        if(v1 != v) {
            this.c = v;
            new Handler().post(new V6.b(v, v1, 0, this));
        }
        c c0 = this.d;
        if(c0 != null && this.e != v) {
            ((U6.f)c0).onTabMoved(this.b, v);
        }
        EmoticonManager.INSTANCE.updateEmoticonTab(this.b);
    }

    @Override  // V6.q
    public void onItemMove(int v, int v1) {
        f f0 = (f)this.b.get(v);
        if(f0 != null) {
            this.b.remove(v);
            this.b.add(v1, f0);
        }
        int v2 = this.c;
        if(v == v2) {
            this.c = v1;
        }
        else if(v < v2 && v1 >= v2) {
            this.c = v2 - 1;
        }
        else if(v > v2 && v1 <= v2) {
            this.c = v2 + 1;
        }
        this.notifyItemMoved(v, v1);
    }

    @Override  // V6.q
    public void onItemSelected(int v) {
        this.e = v;
    }

    public void release() {
        List list0 = this.b;
        if(list0 == null) {
            return;
        }
        list0.clear();
        this.b = null;
    }

    public void remove(int v) {
        this.b.remove(v);
        this.notifyItemRemoved(v);
        EmoticonManager.INSTANCE.updateEmoticonTab(this.b);
        int v1 = this.c;
        int v2 = 1;
        if(v < v1) {
            this.c = v1 - 1;
        }
        else if(v1 == v) {
            int v3 = v - 1;
            while(v3 > 0) {
                f f0 = (f)this.b.get(v3);
                if(!(f0 instanceof a) && !(f0 instanceof h)) {
                    --v3;
                }
                else {
                    v2 = v3;
                    if(true) {
                        break;
                    }
                }
            }
            this.c = v2;
            if(v2 != -1) {
                this.notifyItemChanged(v2);
            }
        }
        c c0 = this.d;
        if(c0 != null) {
            ((U6.f)c0).onTabDeleted(this.b, this.c);
        }
    }

    public void scrollToTabPageIndex(LinearLayoutManager linearLayoutManager0, String s) {
        if(this.b != null && !this.b.isEmpty()) {
            for(int v = 0; v < this.b.size(); ++v) {
                if(s.equals(((f)this.b.get(v)).getItemId())) {
                    this.c = v;
                    linearLayoutManager0.scrollToPosition(v);
                    return;
                }
            }
        }
    }

    public void setItems(List list0) {
        this.b = list0;
    }

    public void setOnTabListener(c c0) {
        this.d = c0;
    }

    public void setSelectedPosition(String s) {
        if(this.b == null) {
            this.c = -1;
            return;
        }
        if(s != null) {
            for(int v1 = 0; v1 < this.b.size(); ++v1) {
                if(s.equals(((f)this.b.get(v1)).getItemId())) {
                    this.c = v1;
                    return;
                }
            }
        }
        for(int v = 0; v < this.b.size(); ++v) {
            if(((f)this.b.get(v)) instanceof a) {
                this.c = v;
                return;
            }
        }
        this.c = -1;
    }

    public void updateSelectedPosition(int v) {
        if(this.b.size() > v) {
            int v1 = this.c;
            if(((f)this.b.get(v)).isSelectable()) {
                this.c = v;
            }
            this.notifyItemChanged(v1, "item_update");
            this.notifyItemChanged(this.c, "item_update");
        }
    }
}

