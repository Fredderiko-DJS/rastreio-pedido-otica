package com.example.appotica.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.appotica.R;
import com.example.appotica.model.OrdemServico;

import java.util.ArrayList;
import java.util.List;

/**
 * Adapter responsável por exibir as ordens de serviço em um RecyclerView
 * e notificar eventos de clique simples e clique longo.
 */
public class OrdemServicoAdapter extends RecyclerView.Adapter<OrdemServicoAdapter.OrdemServicoHolder> {

    /**
     * Interface para comunicar ações de toque em um item da lista para a Activity.
     */
    public interface OuvinteOrdemServico{
        void aoTocar(OrdemServico os);
        void aoSegurar(OrdemServico os);
    }

    private final List<OrdemServico> dados = new ArrayList<>();
    private OuvinteOrdemServico ouvinte;

    public OrdemServicoAdapter(List<OrdemServico> iniciais){
        if (iniciais != null){
            dados.addAll(iniciais);
        }
    }

    public void setOuvinte(OuvinteOrdemServico ouvinte) {
        this.ouvinte = ouvinte;
    }

    public void atualizar(List<OrdemServico> novaOrdens){
        dados.clear();
        if (novaOrdens != null){
            dados.addAll(novaOrdens);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public OrdemServicoHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_ordem_servico, parent, false);
        return new OrdemServicoHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull OrdemServicoHolder h, int position){
        OrdemServico os = dados.get(position);
        h.tvCliente.setText("OS #" + os.getId() + " - "+ os.getCliente());
        h.tvTipoServico.setText(os.getTipoServico());
        h.tvDescricao.setText(os.getDescricao());
        h.tvTelefoneValor.setText("Tel: "+ os.getTelefone() + " | R$ " + os.getValor());

        h.itemView.setOnClickListener(v -> ouvinte.aoTocar(os));
        h.itemView.setOnLongClickListener(v -> {
            ouvinte.aoSegurar(os);
            return true;
        });
    }
    public int getItemCount(){
        return dados.size();
    }


    static class OrdemServicoHolder extends RecyclerView.ViewHolder{
        final TextView tvCliente, tvTipoServico, tvDescricao, tvTelefoneValor;

        OrdemServicoHolder(View itemView){
            super(itemView);
            tvCliente = itemView.findViewById(R.id.tvCliente);
            tvTipoServico = itemView.findViewById(R.id.tvTipoServico);
            tvDescricao = itemView.findViewById(R.id.tvDescricao);
            tvTelefoneValor = itemView.findViewById(R.id.tvTelefoneValor);
        }
    }
}
