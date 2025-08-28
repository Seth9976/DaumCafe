package Ab;

import A7.g;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.model.write.WriteArticleEntity;
import net.daum.android.cafe.util.x0;

public final class q implements g {
    public final int b;
    public final u c;

    public q(u u0, int v) {
        this.b = v;
        this.c = u0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        switch(this.b) {
            case 0: {
                this.c.b.setTempWriteArticleCount(((int)(((Integer)object0))));
                return;
            }
            case 1: {
                u u0 = this.c;
                u0.e.dismiss();
                if(((WriteArticleEntity)object0) != null) {
                    u0.setTempWriteArticleEntity(((WriteArticleEntity)object0));
                    return;
                }
                x0.showToast(u0.c, Z0.WriteActivity_load_temp_write_fail);
                return;
            }
            case 2: {
                Throwable throwable1 = (Throwable)object0;
                this.c.e.dismiss();
                x0.showToast(this.c.c, Z0.WriteActivity_load_temp_write_fail);
                return;
            }
            default: {
                Throwable throwable0 = (Throwable)object0;
                this.c.e.dismiss();
            }
        }
    }
}

