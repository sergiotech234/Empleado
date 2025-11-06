//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class MainEmpleado {
    public static void main(String[] args) {
        Gerente g1 = new Gerente("pepe",1400, "Recursos Humanos", 200);
        Desarrollador d1 = new Desarrollador("Iker", 2000,"Informatica", "Python");

        System.out.println("======Informacion del gerente=====");
        g1.mostarInformacion();

        System.out.println("======Informacion del desarrollador=====");
        d1.mostarInformacion();
    }
}