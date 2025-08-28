package I2;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.data.e;

public final class v0 implements e {
    public final Object b;

    public v0(Object object0) {
        super();
        this.b = object0;
    }

    @Override  // com.bumptech.glide.load.data.e
    public void cancel() {
    }

    @Override  // com.bumptech.glide.load.data.e
    public void cleanup() {
    }

    @Override  // com.bumptech.glide.load.data.e
    public Class getDataClass() {
        return this.b.getClass();
    }

    @Override  // com.bumptech.glide.load.data.e
    public DataSource getDataSource() {
        return DataSource.LOCAL;
    }

    @Override  // com.bumptech.glide.load.data.e
    public void loadData(Priority priority0, d d0) {
        d0.onDataReady(this.b);
    }
}

