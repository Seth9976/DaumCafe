package aa;

import Ib.O;
import ba.e;
import net.daum.android.cafe.Z0;

public final class v implements e {
    public final O a;
    public final w b;

    public v(O o0, w w0) {
        super();
        this.a = o0;
        this.b = w0;
    }

    @Override  // ba.e
    public void onInvalid() {
        this.a.createCafeForm.tvNameSuggest.setTextColor(this.b.getPointColor());
        this.a.createCafeForm.tvNameSuggest.setText(Z0.CreateView_cafe_name_input_suggest_nomal);
    }

    @Override  // ba.e
    public void onValid() {
        this.a.createCafeForm.tvNameSuggest.setTextColor(this.b.getTextSubColor());
        this.a.createCafeForm.tvNameSuggest.setText(Z0.CreateView_cafe_name_input_suggest_nomal);
    }
}

