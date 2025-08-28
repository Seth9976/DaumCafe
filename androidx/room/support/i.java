package androidx.room.support;

import android.content.ContentResolver;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.net.Uri;
import android.os.Bundle;
import kotlin.f;
import kotlin.jvm.internal.A;

public final class i implements Cursor {
    public final Cursor b;
    public final AutoCloser c;

    public i(Cursor cursor0, AutoCloser autoCloser0) {
        A.checkNotNullParameter(cursor0, "delegate");
        A.checkNotNullParameter(autoCloser0, "autoCloser");
        super();
        this.b = cursor0;
        this.c = autoCloser0;
    }

    @Override  // android.database.Cursor
    public void close() {
        this.b.close();
        this.c.decrementCountAndScheduleClose();
    }

    @Override  // android.database.Cursor
    public void copyStringToBuffer(int v, CharArrayBuffer charArrayBuffer0) {
        this.b.copyStringToBuffer(v, charArrayBuffer0);
    }

    @Override  // android.database.Cursor
    @f
    public void deactivate() {
        this.b.deactivate();
    }

    @Override  // android.database.Cursor
    public byte[] getBlob(int v) {
        return this.b.getBlob(v);
    }

    @Override  // android.database.Cursor
    public int getColumnCount() {
        return this.b.getColumnCount();
    }

    @Override  // android.database.Cursor
    public int getColumnIndex(String s) {
        return this.b.getColumnIndex(s);
    }

    @Override  // android.database.Cursor
    public int getColumnIndexOrThrow(String s) {
        return this.b.getColumnIndexOrThrow(s);
    }

    @Override  // android.database.Cursor
    public String getColumnName(int v) {
        return this.b.getColumnName(v);
    }

    @Override  // android.database.Cursor
    public String[] getColumnNames() {
        return this.b.getColumnNames();
    }

    @Override  // android.database.Cursor
    public int getCount() {
        return this.b.getCount();
    }

    @Override  // android.database.Cursor
    public double getDouble(int v) {
        return this.b.getDouble(v);
    }

    @Override  // android.database.Cursor
    public Bundle getExtras() {
        return this.b.getExtras();
    }

    @Override  // android.database.Cursor
    public float getFloat(int v) {
        return this.b.getFloat(v);
    }

    @Override  // android.database.Cursor
    public int getInt(int v) {
        return this.b.getInt(v);
    }

    @Override  // android.database.Cursor
    public long getLong(int v) {
        return this.b.getLong(v);
    }

    @Override  // android.database.Cursor
    public Uri getNotificationUri() {
        return this.b.getNotificationUri();
    }

    @Override  // android.database.Cursor
    public int getPosition() {
        return this.b.getPosition();
    }

    @Override  // android.database.Cursor
    public short getShort(int v) {
        return this.b.getShort(v);
    }

    @Override  // android.database.Cursor
    public String getString(int v) {
        return this.b.getString(v);
    }

    @Override  // android.database.Cursor
    public int getType(int v) {
        return this.b.getType(v);
    }

    @Override  // android.database.Cursor
    public boolean getWantsAllOnMoveCalls() {
        return this.b.getWantsAllOnMoveCalls();
    }

    @Override  // android.database.Cursor
    public boolean isAfterLast() {
        return this.b.isAfterLast();
    }

    @Override  // android.database.Cursor
    public boolean isBeforeFirst() {
        return this.b.isBeforeFirst();
    }

    @Override  // android.database.Cursor
    public boolean isClosed() {
        return this.b.isClosed();
    }

    @Override  // android.database.Cursor
    public boolean isFirst() {
        return this.b.isFirst();
    }

    @Override  // android.database.Cursor
    public boolean isLast() {
        return this.b.isLast();
    }

    @Override  // android.database.Cursor
    public boolean isNull(int v) {
        return this.b.isNull(v);
    }

    @Override  // android.database.Cursor
    public boolean move(int v) {
        return this.b.move(v);
    }

    @Override  // android.database.Cursor
    public boolean moveToFirst() {
        return this.b.moveToFirst();
    }

    @Override  // android.database.Cursor
    public boolean moveToLast() {
        return this.b.moveToLast();
    }

    @Override  // android.database.Cursor
    public boolean moveToNext() {
        return this.b.moveToNext();
    }

    @Override  // android.database.Cursor
    public boolean moveToPosition(int v) {
        return this.b.moveToPosition(v);
    }

    @Override  // android.database.Cursor
    public boolean moveToPrevious() {
        return this.b.moveToPrevious();
    }

    @Override  // android.database.Cursor
    public void registerContentObserver(ContentObserver contentObserver0) {
        this.b.registerContentObserver(contentObserver0);
    }

    @Override  // android.database.Cursor
    public void registerDataSetObserver(DataSetObserver dataSetObserver0) {
        this.b.registerDataSetObserver(dataSetObserver0);
    }

    @Override  // android.database.Cursor
    @f
    public boolean requery() {
        return this.b.requery();
    }

    @Override  // android.database.Cursor
    public Bundle respond(Bundle bundle0) {
        return this.b.respond(bundle0);
    }

    @Override  // android.database.Cursor
    public void setExtras(Bundle bundle0) {
        this.b.setExtras(bundle0);
    }

    @Override  // android.database.Cursor
    public void setNotificationUri(ContentResolver contentResolver0, Uri uri0) {
        this.b.setNotificationUri(contentResolver0, uri0);
    }

    @Override  // android.database.Cursor
    public void unregisterContentObserver(ContentObserver contentObserver0) {
        this.b.unregisterContentObserver(contentObserver0);
    }

    @Override  // android.database.Cursor
    public void unregisterDataSetObserver(DataSetObserver dataSetObserver0) {
        this.b.unregisterDataSetObserver(dataSetObserver0);
    }
}

