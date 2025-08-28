package r;

import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import androidx.core.util.l;

public final class e0 {
    public final TextView a;
    public TextClassifier b;

    public e0(TextView textView0) {
        super();
        this.a = (TextView)l.checkNotNull(textView0);
    }

    public TextClassifier getTextClassifier() {
        return this.b == null ? d0.a(this.a) : this.b;
    }

    public void setTextClassifier(TextClassifier textClassifier0) {
        this.b = textClassifier0;
    }
}

