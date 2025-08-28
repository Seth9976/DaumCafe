package U6;

import L1.a;
import S6.b;
import V6.f;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

public final class e extends a {
    public final ArrayList d;
    public final Context e;

    public e(Context context0) {
        super();
        this.d = new ArrayList();
        this.e = context0;
    }

    @Override  // L1.a
    public void destroyItem(ViewGroup viewGroup0, int v, Object object0) {
        if(object0 instanceof View) {
            viewGroup0.removeView(((View)object0));
        }
    }

    @Override  // L1.a
    public int getCount() {
        return this.d.size();
    }

    @Override  // L1.a
    public int getItemPosition(Object object0) {
        return -2;
    }

    @Override  // L1.a
    public Object instantiateItem(ViewGroup viewGroup0, int v) {
        Object object0 = ((f)this.d.get(v)).provideView(this.e);
        if(object0 != null) {
            viewGroup0.addView(((View)object0));
        }
        return object0;
    }

    @Override  // L1.a
    public boolean isViewFromObject(View view0, Object object0) {
        return view0 == object0;
    }

    public void setEmoticonClickListener(b b0) {
    }

    public void setItems(List list0) {
        ArrayList arrayList0 = this.d;
        arrayList0.clear();
        for(Object object0: list0) {
            f f0 = (f)object0;
            if(f0.hasContentsView()) {
                arrayList0.add(f0);
            }
        }
        this.notifyDataSetChanged();
    }
}

