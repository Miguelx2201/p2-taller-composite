public class Main {
    public static void main(String[] args) {
        ItemMenu empanada = new Plato("Empanada", 5000);
        ItemMenu patacon = new Plato("Patacon", 3500);
        ItemMenu bandejaPaisa = new Plato("Bandeja Paisa", 18000);
        ItemMenu trucha = new Plato("Trucha", 15000);
        ItemMenu limonada = new Plato("Limonada", 4000);
        ItemMenu tinto = new Plato("Tinto", 2000);

        Seccion entradas = new Seccion("Entradas");
        entradas.agregarItem(empanada);
        entradas.agregarItem(patacon);

        Seccion platosFuertes = new Seccion("Plato fuerte");
        platosFuertes.agregarItem(bandejaPaisa);
        platosFuertes.agregarItem(trucha);

        //Seccion general
        Seccion bebidas = new Seccion("Bebidas");

        //Subsecciones
        Seccion bebidasFrias = new Seccion("Bebidas frias");
        Seccion bebidasCalientes = new Seccion("Bebidas calientes");

        //Agregacion de items a subsecciones
        bebidasFrias.agregarItem(limonada);
        bebidasCalientes.agregarItem(tinto);

        //Agregacion de subsecciones a seccion general.
        bebidas.agregarItem(bebidasFrias);
        bebidas.agregarItem(bebidasCalientes);


        //Pruebas de funcionamiento.
        bebidasFrias.mostrar("  ");
        bebidas.mostrar("  ");
        platosFuertes.mostrar("  ");

        //Prueba del metodo del apartado bonus.
        System.out.println("Items de bebidas: "+bebidas.contarItems());
        System.out.println("Items de bebidas frias: "+bebidasFrias.contarItems());
        System.out.println("Items de trucha: "+trucha.contarItems());
    }
}
