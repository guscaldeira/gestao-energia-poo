import java.util.ArrayList;
import java.util.List;

public class GerenciadorEnergia{
    private List<UnidadeConsumidora> unidades = new ArrayList<>();


    public void adicionar(UnidadeConsumidora unidade){
        unidades.add(unidade);
    }

    public void listarTodos(){
        if(unidades.isEmpty()){
            System.out.println("Nenhuma unidade cadastrada");
        } else {
            for (int i=0; i < unidades.size(); i++) {
                System.out.println(unidades.get(i).toString());
            }
        }
    }

    public UnidadeConsumidora buscarPorCodigo(String codigo){
        for(int i=0 ; i < unidades.size(); i++){
            if(unidades.get(i).getCodigo().equalsIgnoreCase(codigo)){
                return unidades.get(i);
            }
        } return null;
    }

    public double calcularTotalGeral(){
        double soma = 0;
        for(int i=0 ; i < unidades.size(); i++){
            soma= soma + unidades.get(i).calcularValorFinal();
        }
        return soma;
    }
}
