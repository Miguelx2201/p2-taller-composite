import java.util.ArrayList;
import java.util.List;

public class Seccion implements ItemMenu{
    private String nombre;
    private List<ItemMenu> platos;

    public Seccion(String nombre) {
        this.nombre = nombre;
        this.platos = new ArrayList<>();
    }

    public void agregarItem(ItemMenu item){
        platos.add(item);
    }

    @Override
    public double getPrecio() {
        return platos.stream().mapToDouble(ItemMenu::getPrecio).sum();
    }

    @Override
    public void mostrar(String indent) {
        System.out.println(indent+ nombre + ": $"+getPrecio());
        for(ItemMenu item : platos){
            item.mostrar(indent);
        }
    }

    @Override
    public double contarItems() {
        return platos.stream().mapToDouble(ItemMenu::contarItems).sum();
    }
}
