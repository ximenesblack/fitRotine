package com.example.senselife;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String NAME = "rotina";
    private static final int VERSION = 1;

    public DatabaseHelper(Context context) {
        super(context, NAME, null, VERSION);
    }

    @Override
    public void onConfigure(SQLiteDatabase db) {
        super.onConfigure(db);
        db.setForeignKeyConstraintsEnabled(true);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS usuario (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nome TEXT NOT NULL, " +
                "email TEXT UNIQUE NOT NULL, " +
                "senha TEXT NOT NULL, " +
                "peso REAL, " +
                "altura REAL, " +
                "idade INTEGER, " +
                "sexo TEXT);");

        db.execSQL("CREATE TABLE IF NOT EXISTS rotina_sono (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "id_usuario INTEGER NOT NULL, " +
                "dormir TEXT, acordar TEXT, " +
                "FOREIGN KEY(id_usuario) REFERENCES usuario(id));");

        db.execSQL("CREATE TABLE IF NOT EXISTS exercicio_carga (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "id_usuario INTEGER NOT NULL, " +
                "exercicio TEXT NOT NULL, " +
                "carga REAL NOT NULL, " +
                "repeticoes INTEGER, " +
                "FOREIGN KEY(id_usuario) REFERENCES usuario(id) ON DELETE CASCADE);");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        onCreate(db);
    }
}