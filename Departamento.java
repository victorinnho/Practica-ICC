public class Departamento {
    private String [] departamentos;

    public Departamento() {
        departamentos = new String[]{
            "Ropa", "Electrónica y tecnología", 
            "Higiene y cuidado personal", "Alimentos"
        };
    }

    public String obtenerDepartamento(int indice){
        if (indice >= 0 && indice < departamentos.length) {
            return departamentos[indice];
        } else {
            return "Departamento desconocido";
        }
    }
}
