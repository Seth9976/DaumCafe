package I2;

import android.content.res.Resources.NotFoundException;
import android.content.res.Resources.Theme;
import android.content.res.Resources;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.data.e;
import java.io.IOException;

public final class x implements e {
    public final Resources.Theme b;
    public final Resources c;
    public final Object d;
    public final int e;
    public Object f;

    public x(Resources.Theme resources$Theme0, Resources resources0, y y0, int v) {
        super();
        this.b = resources$Theme0;
        this.c = resources0;
        this.d = y0;
        this.e = v;
    }

    @Override  // com.bumptech.glide.load.data.e
    public void cancel() {
    }

    @Override  // com.bumptech.glide.load.data.e
    public void cleanup() {
        Object object0 = this.f;
        if(object0 != null) {
            try {
                ((y)this.d).close(object0);
            }
            catch(IOException unused_ex) {
            }
        }
    }

    @Override  // com.bumptech.glide.load.data.e
    public Class getDataClass() {
        return ((y)this.d).getDataClass();
    }

    @Override  // com.bumptech.glide.load.data.e
    public DataSource getDataSource() {
        return DataSource.LOCAL;
    }

    @Override  // com.bumptech.glide.load.data.e
    public void loadData(Priority priority0, d d0) {
        try {
            Object object0 = ((y)this.d).open(this.b, this.c, this.e);
            this.f = object0;
            d0.onDataReady(object0);
        }
        catch(Resources.NotFoundException resources$NotFoundException0) {
            d0.onLoadFailed(resources$NotFoundException0);
        }
    }
}

