package com.example.appotica.ui;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.appotica.R;
import com.example.appotica.database.OrdemServicoDao;
import com.example.appotica.exception.DadosInvalidosException;
import com.example.appotica.model.OrdemServico;
import com.example.appotica.validation.OrdemServicoValidador;

public class EditarActivity extends AppCompatActivity {

    private static final String TAG = "EDITAR_OS";

    private EditText etEditarCliente;
    private EditText etEditarTelefone;
    private EditText etEditarTipoServico;
    private EditText etEditarDescricao;
    private EditText etEditarValor;
    private Button btnAtualizar;

    private OrdemServicoDao dao;
    private int idOs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editar);

        dao = new OrdemServicoDao(this);

        etEditarCliente = findViewById(R.id.etEditarCliente);
        etEditarTelefone = findViewById(R.id.etEditarTelefone);
        etEditarTipoServico = findViewById(R.id.etEditarTipoServico);
        etEditarDescricao = findViewById(R.id.etEditarDescricao);
        etEditarValor = findViewById(R.id.etEditarValor);
        btnAtualizar = findViewById(R.id.btnAtualizar);

        idOs = getIntent().getIntExtra("id", -1);
        if (idOs == -1) {
            Log.w(TAG, "ID inválido recebido na Intent");
            mostrarAviso("Ordem de serviço não informada");
            finish();
            return;
        }

        OrdemServico os = dao.buscarPorId(idOs);
        if (os == null) {
            Log.w(TAG, "Ordem de serviço não encontrada para id=" + idOs);
            mostrarAviso("Ordem de serviço não encontrada");
            finish();
            return;
        }

        preencherCampos(os);
        btnAtualizar.setOnClickListener(v -> salvarAlteracoes());
    }

    private void preencherCampos(OrdemServico os) {
        etEditarCliente.setText(os.getCliente());
        etEditarTelefone.setText(os.getTelefone());
        etEditarTipoServico.setText(os.getTipoServico());
        etEditarDescricao.setText(os.getDescricao());
        etEditarValor.setText(String.valueOf(os.getValor()));
    }

    private void salvarAlteracoes() {
        String cliente = etEditarCliente.getText().toString();
        String telefone = etEditarTelefone.getText().toString();
        String tipoServico = etEditarTipoServico.getText().toString();
        String descricao = etEditarDescricao.getText().toString();
        String valorTexto = etEditarValor.getText().toString().trim().replace(",", ".");

        double valor;
        try {
            valor = Double.parseDouble(valorTexto);
        } catch (NumberFormatException e) {
            Log.w(TAG, "Valor inválido na edição: " + valorTexto);
            mostrarAviso("Informe um valor numérico válido");
            return;
        }

        try {
            OrdemServicoValidador.validar(cliente, telefone, tipoServico, descricao, valor);
            OrdemServico osAtualizada = new OrdemServico(
                    idOs, cliente, telefone, tipoServico, descricao, valor
            );

            int linhas = dao.atualizar(osAtualizada);
            if (linhas > 0) {
                mostrarAviso("Ordem de serviço atualizada");
                finish();
            } else {
                Log.w(TAG, "Nenhuma linha atualizada para id=" + idOs);
                mostrarAviso("Não foi possível atualizar a ordem de serviço");
            }
        } catch (DadosInvalidosException e) {
            Log.w(TAG, "Validação falhou na edição: " + e.getMessage());
            mostrarAviso(e.getMessage());
        } catch (Exception e) {
            Log.e(TAG, "Erro ao atualizar OS id=" + idOs, e);
            mostrarAviso("Erro ao salvar alterações");
        }
    }

    private void mostrarAviso(String mensagem) {
        Toast.makeText(this, mensagem, Toast.LENGTH_LONG).show();
    }
}