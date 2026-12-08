package com.example.androidpracticals;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;

public class MyContentProvider extends ContentProvider {
    private static final String AUTHORITY =
        "com.example.androidpracticals.provider";

    private static final Uri CONTENT_URI =
        Uri.parse("content://" + AUTHORITY + "/items");

    @Override
    public boolean onCreate() {
        return true;
    }

    @Override
    public Cursor query(Uri uri, String[] projection, String selection,
                        String[] selectionArgs, String sortOrder) {
        MatrixCursor cursor = new MatrixCursor(
            new String[]{"_id", "name"}
        );

        cursor.addRow(new Object[]{1, "Java"});
        cursor.addRow(new Object[]{2, "Android"});
        cursor.addRow(new Object[]{3, "SQLite"});

        return cursor;
    }

    @Override
    public String getType(Uri uri) {
        return "vnd.android.cursor.dir/vnd.example.items";
    }

    @Override
    public Uri insert(Uri uri, ContentValues values) {
        throw new UnsupportedOperationException("Insert not implemented");
    }

    @Override
    public int delete(Uri uri, String selection, String[] selectionArgs) {
        throw new UnsupportedOperationException("Delete not implemented");
    }

    @Override
    public int update(Uri uri, ContentValues values, String selection,
                      String[] selectionArgs) {
        throw new UnsupportedOperationException("Update not implemented");
    }
}
