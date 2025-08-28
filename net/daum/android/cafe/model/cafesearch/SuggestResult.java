package net.daum.android.cafe.model.cafesearch;

import androidx.compose.ui.contentcapture.a;
import java.util.List;
import net.daum.android.cafe.model.RequestResult;

public class SuggestResult extends RequestResult {
    private List subkeys;

    public SuggestResult() {
        super();
    }

    public List getSubkeys() {
        return this.subkeys;
    }

    @Override  // net.daum.android.cafe.model.RequestResult
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(super.toString());
        stringBuilder0.append(" SuggestResult{subkeys=");
        return a.u(stringBuilder0, this.subkeys, '}');
    }
}

