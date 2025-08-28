package I2;

import W2.r;
import androidx.core.util.i;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.data.e;
import com.bumptech.glide.load.engine.GlideException;
import java.util.ArrayList;
import java.util.List;

public final class c0 implements d, e {
    public final ArrayList b;
    public final i c;
    public int d;
    public Priority e;
    public d f;
    public List g;
    public boolean h;

    public c0(ArrayList arrayList0, i i0) {
        super();
        this.c = i0;
        r.checkNotEmpty(arrayList0);
        this.b = arrayList0;
        this.d = 0;
    }

    public final void a() {
        if(this.h) {
            return;
        }
        if(this.d < this.b.size() - 1) {
            ++this.d;
            this.loadData(this.e, this.f);
            return;
        }
        r.checkNotNull(this.g);
        this.f.onLoadFailed(new GlideException("Fetch failed", new ArrayList(this.g)));
    }

    @Override  // com.bumptech.glide.load.data.e
    public void cancel() {
        this.h = true;
        for(Object object0: this.b) {
            ((e)object0).cancel();
        }
    }

    @Override  // com.bumptech.glide.load.data.e
    public void cleanup() {
        List list0 = this.g;
        if(list0 != null) {
            this.c.release(list0);
        }
        this.g = null;
        for(Object object0: this.b) {
            ((e)object0).cleanup();
        }
    }

    @Override  // com.bumptech.glide.load.data.e
    public Class getDataClass() {
        return ((e)this.b.get(0)).getDataClass();
    }

    @Override  // com.bumptech.glide.load.data.e
    public DataSource getDataSource() {
        return ((e)this.b.get(0)).getDataSource();
    }

    @Override  // com.bumptech.glide.load.data.e
    public void loadData(Priority priority0, d d0) {
        this.e = priority0;
        this.f = d0;
        this.g = (List)this.c.acquire();
        ((e)this.b.get(this.d)).loadData(priority0, this);
        if(this.h) {
            this.cancel();
        }
    }

    @Override  // com.bumptech.glide.load.data.d
    public void onDataReady(Object object0) {
        if(object0 != null) {
            this.f.onDataReady(object0);
            return;
        }
        this.a();
    }

    @Override  // com.bumptech.glide.load.data.d
    public void onLoadFailed(Exception exception0) {
        ((List)r.checkNotNull(this.g)).add(exception0);
        this.a();
    }
}

