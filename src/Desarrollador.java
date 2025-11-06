class Desarrollador extends Empleado{
    private String lenguajedeprogramacion;

    public Desarrollador(String nombre, double salario, String departamento, String lenguajedeprogramacion) {
        super(nombre, salario, departamento);
        this.lenguajedeprogramacion = lenguajedeprogramacion;
    }

    @Override
    public void mostarInformacion() {
        super.mostarInformacion();
        System.out.println("Lenguajedeprogramacion: " + lenguajedeprogramacion);
    }
}
