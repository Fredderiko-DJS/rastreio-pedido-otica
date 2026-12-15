package com.example.appotica.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/**
 * Gerecia a criação e a versao do banco de dados SQLite do app
 */

public class DbHelper extends SQLiteOpenHelper {
    public static final String NOME_BANCO = "otica.db";
    public static final int VERSAO_BANCO=  1;

    public static final String TABELA_OS = "ordem_servico";
    public static final String ID = "id";
    public static final String CLIENTE = "cliente";
    public static final String TELEFONE = "telefone";
    public static final String TIPO_SERVICO = "tipo_servico";
    public static final String DESCRICAO = "descricao";
    public static final String VALOR = "valor";

    /**
     * Cria uma instância do helper para o banco de ordens de serviço.
     *
     * @param context contexto da aplicação ou Activity
     */
    public DbHelper(Context context){
        super(context,NOME_BANCO, null, VERSAO_BANCO);
    }

    @Override
    public void onCreate(SQLiteDatabase db){
        String sql = "CREATE TABLE " + TABELA_OS + "("
                + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + CLIENTE + " TEXT, "
                + TELEFONE + " TEXT, "
                + TIPO_SERVICO + " TEXT, "
                + DESCRICAO + " TEXT, "
                + VALOR + " REAL)";
        db.execSQL(sql);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int versaoAntiga, int novaVersao){
        db.execSQL("DROP TABLE IF EXISTS "+ TABELA_OS);
        onCreate(db);
    }
}
