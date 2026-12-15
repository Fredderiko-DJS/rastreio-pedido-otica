package com.example.appotica.ui;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.appotica.R;
import com.example.appotica.database.OrdemServicoDao;
import com.example.appotica.exception.DadosInvalidosException;
import com.example.appotica.model.OrdemServico;
import com.example.appotica.validation.OrdemServicoValidador;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MAIN_OS";

    private EditText etCliente;
    private EditText etTelefone;
    private EditText etTipoServico;
    private EditText etDescricao;
    private EditText etValor;
    private Button btnSalvar;
    private RecyclerView rvOrdensServico;

    private OrdemServicoDao dao;
    private OrdemServicoAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dao = new OrdemServicoDao(this);

        etCliente = findViewById(R.id.etCliente);
        etTelefone = findViewById(R.id.etTelefone);
        etTipoServico = findViewById(R.id.etTipoServico);
        etDescricao = findViewById(R.id.etDescricao);
        etValor = findViewById(R.id.etValor);
        btnSalvar = findViewById(R.id.btnSalvar);
        rvOrdensServico = findViewById(R.id.rvOrdensServico);

        rvOrdensServico.setLayoutManager(new LinearLayoutManager(this));
        adapter = new OrdemServicoAdapter(dao.listar());
        rvOrdensServico.setAdapter(adapter);

        configurarEventosLista();

        btnSalvar.setOnClickListener(v -> salvarOrdemServico());
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (adapter != null && dao != null) {
            adapter.atualizar(dao.listar());
        }
    }

    private void configurarEventosLista() {
        adapter.setOuvinte(new OrdemServicoAdapter.OuvinteOrdemServico() {
            @Override
            public void aoTocar(OrdemServico os) {
                Intent intent = new Intent(MainActivity.this, EditarActivity.class);
                intent.putExtra("id", os.getId());
                startActivity(intent);
            }

            @Override
            public void aoSegurar(OrdemServico os) {
                confirmarExclusao(os);
            }
        });
    }

    private void salvarOrdemServico() {
        String cliente = etCliente.getText().toString();
        String telefone = etTelefone.getText().toString();
        String tipoServico = etTipoServico.getText().toString();
        String descricao = etDescricao.getText().toString();
        String valorTexto = etValor.getText().toString().trim().replace(",", ".");

        double valor;
        try {
            valor = Double.parseDouble(valorTexto);
        } catch (NumberFormatException e) {
            Log.w(TAG, "Valor inválido digitado: " + valorTexto);
            mostrarAviso("Informe um valor numérico válido");
            return;
        }

        try {
            OrdemServicoValidador.validar(cliente, telefone, tipoServico, descricao, valor);
            long idInserido = dao.adicionar(cliente, telefone, tipoServico, descricao, valor);

            if (idInserido != -1) {
                mostrarAviso("Ordem de serviço cadastrada");
                limparCampos();
                adapter.atualizar(dao.listar());
            } else {
                Log.e(TAG, "Falha ao inserir OS no banco (retorno -1)");
                mostrarAviso("Não foi possível salvar a ordem de serviço");
            }
        } catch (DadosInvalidosException e) {
            Log.w(TAG, "Validação falhou: " + e.getMessage());
            mostrarAviso(e.getMessage());
        } catch (Exception e) {
            Log.e(TAG, "Erro inesperado ao salvar OS", e);
            mostrarAviso("Erro ao salvar. Tente novamente.");
        }
    }

    private void confirmarExclusao(OrdemServico os) {
        new AlertDialog.Builder(this)
                .setTitle("Excluir ordem de serviço")
                .setMessage("Deseja excluir a OS #" + os.getId() + " de " + os.getCliente() + "?")
                .setPositiveButton("Excluir", (dialog, which) -> {
                    int removidas = dao.excluir(os.getId());
                    if (removidas > 0) {
                        mostrarAviso("Ordem de serviço excluída");
                        adapter.atualizar(dao.listar());
                    } else {
                        Log.e(TAG, "Falha ao excluir OS id=" + os.getId());
                        mostrarAviso("Não foi possível excluir a ordem de serviço");
                    }
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }

    private void limparCampos() {
        etCliente.setText("");
        etTelefone.setText("");
        etTipoServico.setText("");
        etDescricao.setText("");
        etValor.setText("");
        etCliente.requestFocus();
    }

    private void mostrarAviso(String mensagem) {
        Toast.makeText(this, mensagem, Toast.LENGTH_LONG).show();
    }
}