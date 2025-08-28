package aa;

import Ib.O;
import ba.e;
import net.daum.android.cafe.Z0;

public final class r implements e {
    public final O a;
    public final w b;

    public r(O o0, w w0) {
        super();
        this.a = o0;
        this.b = w0;
    }

    @Override  // ba.e
    public void onInvalid() {
        int v = this.b.getPointColor();
        this.a.createCafeForm.tvAddressSuggest.setTextColor(v);
        this.a.createCafeForm.tvAddressSuggest.setText(Z0.CreateView_cafe_address_input_suggest_nomal);
    }

    @Override  // ba.e
    public void onValid() {
        this.a.createCafeForm.tvAddressSuggest.setTextColor(this.b.getTextSubColor());
        this.a.createCafeForm.tvAddressSuggest.setText(Z0.CreateView_cafe_address_input_suggest_nomal);
    }
}

