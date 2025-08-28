package D9;

import androidx.recyclerview.widget.z1;
import net.daum.android.cafe.widget.list.DefaultMoreListFooter;

public final class h extends z1 {
    public final DefaultMoreListFooter b;

    public h(DefaultMoreListFooter defaultMoreListFooter0) {
        super(defaultMoreListFooter0);
        this.b = defaultMoreListFooter0;
    }

    public void bind(boolean z) {
        DefaultMoreListFooter defaultMoreListFooter0 = this.b;
        if(z) {
            defaultMoreListFooter0.showLoadingBar();
            return;
        }
        defaultMoreListFooter0.hideLoadingBar();
    }

    public DefaultMoreListFooter getView() {
        return this.b;
    }
}

