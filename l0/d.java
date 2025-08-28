package L0;

import android.database.Cursor;

public interface d {
    void changeCursor(Cursor arg1);

    CharSequence convertToString(Cursor arg1);

    Cursor getCursor();

    Cursor runQueryOnBackgroundThread(CharSequence arg1);
}

