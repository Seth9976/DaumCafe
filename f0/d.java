package F0;

import android.text.Html.ImageGetter;
import android.text.Html.TagHandler;
import android.text.Html;
import android.text.Spanned;

public abstract class d {
    public static Spanned a(String s, int v) {
        return Html.fromHtml(s, v);
    }

    public static Spanned b(String s, int v, Html.ImageGetter html$ImageGetter0, Html.TagHandler html$TagHandler0) {
        return Html.fromHtml(s, v, html$ImageGetter0, html$TagHandler0);
    }

    public static String c(Spanned spanned0, int v) {
        return Html.toHtml(spanned0, v);
    }
}

