package com.example.appotica.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.example.appotica.model.OrdemServico;

import java.util.ArrayList;
import java.util.List;

/**
 * Realiza as operações de CRUD da entidade {@link OrdemServico} no SQLite.
 */
public class OrdemServicoDao {
    private static final String TAG = "DB_OS";
    private final DbHelper helper;

    /**
     * Cria o DAO com o helper do banco de dados.
     *
     * @param context contexto da aplicação ou Activity
     */
    public OrdemServicoDao(Context context){
        this.helper = new DbHelper(context);
    }

    /**
     * Cadastra uma nova ordem de serviço no banco.
     *
     * @param cliente nome do cliente
     * @param telefone telefone do cliente
     * @param tipoServico tipo do serviço (conserto ou conjunto armação e lente)
     * @param descricao descrição do serviço
     * @param valor valor do serviço
     * @return id da linha inserida, ou -1 se falhar
     */
    public long adicionar(String cliente, String telefone, String tipoServico,
                          String descricao, double valor){
        try {
            SQLiteDatabase db = helper.getWritableDatabase();
            ContentValues valores = new ContentValues();
            valores.put(DbHelper.CLIENTE, cliente.trim());
            valores.put(DbHelper.TELEFONE, telefone.trim());
            valores.put(DbHelper.TIPO_SERVICO, tipoServico.trim());
            valores.put(DbHelper.DESCRICAO, descricao.trim());
            valores.put(DbHelper.VALOR, valor);

            long id = db.insert(DbHelper.TABELA_OS, null, valores);
            db.close();
            Log.i(TAG, "OS inserida com id = " + id);
            return id;
        }catch (SQLException e){
            Log.e(TAG, "Erro ao inserir OS", e);
            return -1;
        }
    }

    /**
     * Lista todas as ordens de serviço cadastradas.
     *
     * @return lista de ordens de serviço
     */
    public List<OrdemServico> listar(){
        List<OrdemServico> lista = new ArrayList<>();
        try {
            SQLiteDatabase db = helper.getReadableDatabase();
            Cursor c = db.rawQuery(
                    "SELECT " + DbHelper.ID + ", " + DbHelper.CLIENTE + ", "
                            + DbHelper.TELEFONE + ", " + DbHelper.TIPO_SERVICO + ", "
                            + DbHelper.DESCRICAO + ", " + DbHelper.VALOR
                            + " FROM " + DbHelper.TABELA_OS
                            + " ORDER BY " + DbHelper.ID + " DESC",
                    null
            );
            while (c.moveToNext()){
                lista.add(montarOrdemServiço(c));
            }
            c.close();
            db.close();
        }catch (SQLException e){
            Log.e(TAG, "Erro ao listar os", e);
        }
        return lista;
    }

    /**
     * Busca uma ordem de serviço pelo id.
     *
     * @param id identificador da ordem de serviço
     * @return a {@link OrdemServico} encontrada, ou {@code null} se não existir
     */
    public OrdemServico buscarPorId(int id){
        OrdemServico achada = null;
        try {
            SQLiteDatabase db = helper.getReadableDatabase();
            Cursor c = db.rawQuery(
                    "SELECT " + DbHelper.ID + ", " + DbHelper.CLIENTE + ", "
                            + DbHelper.TELEFONE + ", " + DbHelper.TIPO_SERVICO + ", "
                            + DbHelper.DESCRICAO + ", " + DbHelper.VALOR
                            + " FROM " + DbHelper.TABELA_OS
                            + " WHERE " + DbHelper.ID + " = ?",
                    new String[]{String.valueOf(id)}
            );
            if (c.moveToFirst()){
                achada = montarOrdemServiço(c);
            } else{
                Log.w(TAG, "Nenhuma OS encontrada com o id = " + id);
            }
            c.close();
            db.close();
        }catch (SQLException e){
            Log.e(TAG, "Erro ao buscar OS por id = " + id, e);
        }
        return achada;
    }

    /**
     * Atualiza uma ordem de serviço existente.
     *
     * @param os objeto com o id e os novos dados
     * @return quantidade de linhas alteradas
     */
    public int atualizar(OrdemServico os){
        try {


        SQLiteDatabase db = helper.getWritableDatabase();
        ContentValues valores = new ContentValues();
        valores.put(DbHelper.CLIENTE, os.getCliente());
        valores.put(DbHelper.TELEFONE, os.getTelefone());
        valores.put(DbHelper.TIPO_SERVICO, os.getTipoServico());
        valores.put(DbHelper.DESCRICAO, os.getDescricao());
        valores.put(DbHelper.VALOR, os.getValor());

        int linhas = db.update(
                DbHelper.TABELA_OS,
                valores,
                DbHelper.ID + " = ?",
                new String[]{String.valueOf(os.getId())}
        );
        db.close();
        return linhas;
        }catch (SQLException e){
            Log.e(TAG,"Erro ao atualizar lista OS id = "+ os.getId(),e);
            return 0;
        }
    }

    /**
     * Exclui uma ordem de serviço pelo id.
     *
     * @param id identificador da ordem de serviço
     * @return quantidade de linhas removidas
     */
    public int excluir(int id){
        try {
            SQLiteDatabase db = helper.getWritableDatabase();
            int linhas = db.delete(
                    DbHelper.TABELA_OS,
                    DbHelper.ID + " = ?",
                    new String[]{String.valueOf(id)}
            );
            db.close();
            return linhas;
        }catch (SQLException e){
            Log.e(TAG, "Error ao excluir OS id = "+ id, e);
            return 0;
        }
    }

    private OrdemServico montarOrdemServiço(Cursor c){
        return new OrdemServico(
                c.getInt(0),
                c.getString(1),
                c.getString(2),
                c.getString(3),
                c.getString(4),
                c.getDouble(5)
        );
    }
}
